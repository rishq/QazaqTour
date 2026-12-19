package com.qazaqtour.app.feature.tracker

import android.content.Context
import com.qazaqtour.app.core.domain.model.GeoPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.async
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.encodeToStream
import kotlinx.serialization.json.Json
import java.io.File
import java.nio.file.AtomicMoveNotSupportedException
import java.nio.file.Files
import java.nio.file.StandardCopyOption
import java.util.concurrent.atomic.AtomicBoolean

/** Everything needed to resume a recording. Defaults keep files from older versions readable. */
@Serializable
data class TrackingSession(
    val points: List<GeoPoint>,
    val paused: Boolean,
    val clock: SessionClock = SessionClock(),
    /** Indices in [points] where recording resumed after a pause. */
    val breaks: List<Int> = emptyList(),
    val activityType: String = "HIKE"
)

/** Wall-clock based so elapsed time survives process death and excludes pauses. */
@Serializable
data class SessionClock(
    val startedAtMillis: Long = 0,
    val activeMillis: Long = 0,
    val runningSinceMillis: Long = 0
) {
    fun elapsedMillis(now: Long): Long =
        activeMillis + if (runningSinceMillis > 0) (now - runningSinceMillis).coerceAtLeast(0) else 0

    fun running(now: Long): SessionClock = if (runningSinceMillis > 0) this else copy(
        startedAtMillis = if (startedAtMillis > 0) startedAtMillis else now,
        runningSinceMillis = now
    )

    fun paused(now: Long): SessionClock = copy(activeMillis = elapsedMillis(now), runningSinceMillis = 0)
}

/**
 * Durable session snapshot so a killed foreground service does not lose recorded fixes.
 * File access runs on IO, one operation at a time, in the order requested. Call from the main thread.
 */
internal object TrackingSessionStore {
    private val json = Json { ignoreUnknownKeys = true }
    private const val FILE_NAME = "tracking_session.json"

    // Outlives the service, so a final save is never cancelled by onDestroy().
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val mutex = Mutex()

    /** The save still waiting for its turn, if any; later requests merge into it. */
    private var queuedSave: Pair<Job, AtomicBoolean>? = null

    private fun file(context: Context) = File(context.filesDir, FILE_NAME)

    /** UNDISPATCHED joins the lock queue on the caller's thread, which keeps call order. */
    private fun <T> enqueue(block: () -> T): Deferred<T> = scope.async(start = CoroutineStart.UNDISPATCHED) {
        mutex.withLock { withContext(Dispatchers.IO) { block() } }
    }

    /** Non-blocking. [snapshot] is read when the write starts, so merged requests stay current. */
    fun save(context: Context, snapshot: () -> TrackingSession): Job {
        queuedSave?.let { (job, started) -> if (!started.get()) return job }
        val app = context.applicationContext
        val started = AtomicBoolean(false)
        val job = enqueue {
            started.set(true)
            write(app, snapshot())
        }
        queuedSave = job to started
        return job
    }

    suspend fun load(context: Context): TrackingSession? {
        val app = context.applicationContext
        return enqueue {
            runCatching {
                file(app).takeIf { it.exists() }?.let {
                    json.decodeFromString<TrackingSession>(it.readText(Charsets.UTF_8))
                }
            }.getOrNull()
        }.await()
    }

    fun clear(context: Context): Deferred<Unit> {
        val app = context.applicationContext
        // A save requested after this clear must not merge into one queued before it.
        queuedSave = null
        return enqueue {
            Files.deleteIfExists(file(app).toPath())
            Files.deleteIfExists(File(app.filesDir, "$FILE_NAME.tmp").toPath())
            Unit
        }
    }

    @OptIn(ExperimentalSerializationApi::class)
    private fun write(context: Context, session: TrackingSession) {
        val target = file(context)
        // An empty session has nothing to recover; never leave a stale file behind.
        if (session.points.isEmpty() && session.clock.startedAtMillis == 0L) {
            runCatching { target.delete() }
            return
        }
        val temp = File(context.filesDir, "$FILE_NAME.tmp")
        runCatching {
            temp.outputStream().buffered().use { json.encodeToStream(session, it) }
            try {
                Files.move(
                    temp.toPath(),
                    target.toPath(),
                    StandardCopyOption.ATOMIC_MOVE,
                    StandardCopyOption.REPLACE_EXISTING
                )
            } catch (_: AtomicMoveNotSupportedException) {
                Files.move(temp.toPath(), target.toPath(), StandardCopyOption.REPLACE_EXISTING)
            }
        }.onFailure { runCatching { temp.delete() } }
    }
}
