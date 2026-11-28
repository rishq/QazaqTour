package com.qazaqtour.app.core.ui.components

import kotlin.math.abs
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.runtime.Stable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.unit.Velocity
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.launch

/** Space the floating bar covers; scrolling screens add it to their bottom content padding. */
val LocalBottomBarPadding = compositionLocalOf { 0.dp }

/**
 * Scroll-to-hide for the floating bar. While content scrolls the bar follows it 1:1;
 * on release a spring settles it fully shown or hidden. Any new scroll interrupts the spring.
 */
@Stable
class HideOnScrollState(private val scope: CoroutineScope) : NestedScrollConnection {
    /** Distance the bar is pushed down, from 0 (shown) to [hiddenOffset]. Read in draw only. */
    val offset = Animatable(0f)
    var hiddenOffset by mutableIntStateOf(0)

    override fun onPostScroll(consumed: Offset, available: Offset, source: NestedScrollSource): Offset {
        // Any leftover means an edge was reached, including the last frame of a fling that
        // coasts into it. Nothing more to scroll there, so bring the bar back.
        if (abs(available.y) > 0.5f) {
            settle(0f)
        } else if (consumed.y != 0f) {
            val target = (offset.value - consumed.y).coerceIn(0f, hiddenOffset.toFloat())
            scope.launch(start = CoroutineStart.UNDISPATCHED) { offset.snapTo(target) }
        }
        return Offset.Zero
    }

    override suspend fun onPostFling(consumed: Velocity, available: Velocity): Velocity {
        val atEdge = available.y != 0f
        settle(if (!atEdge && offset.value > hiddenOffset / 2f) hiddenOffset.toFloat() else 0f)
        return Velocity.Zero
    }

    fun show() = settle(0f)

    private fun settle(target: Float) {
        if (offset.targetValue == target && offset.isRunning) return
        if (offset.value == target && !offset.isRunning) return
        scope.launch { offset.animateTo(target, spring(stiffness = Spring.StiffnessMediumLow)) }
    }
}
