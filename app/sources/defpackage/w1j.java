package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.exoplayer.upstream.Loader$UnexpectedLoaderException;
import ch.qos.logback.classic.Level;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class w1j extends Handler implements Runnable {
    public final int b;
    public final x1j c;
    public final long d;
    public v1j e;
    public IOException f;
    public int g;
    public Thread h;
    public boolean i;
    public volatile boolean j;
    public final /* synthetic */ mq50 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1j(mq50 mq50Var, Looper looper, x1j x1jVar, v1j v1jVar, int i, long j) {
        super(looper);
        this.k = mq50Var;
        this.c = x1jVar;
        this.e = v1jVar;
        this.b = i;
        this.d = j;
    }

    public final void a(boolean z) {
        this.j = z;
        this.f = null;
        if (hasMessages(1)) {
            this.i = true;
            removeMessages(1);
            if (!z) {
                sendEmptyMessage(2);
            }
        } else {
            synchronized (this) {
                try {
                    this.i = true;
                    this.c.b();
                    Thread thread = this.h;
                    if (thread != null) {
                        thread.interrupt();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z) {
            this.k.d = null;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            v1j v1jVar = this.e;
            v1jVar.getClass();
            v1jVar.b(this.c, jElapsedRealtime, jElapsedRealtime - this.d, true);
            this.e = null;
        }
    }

    public final void b() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - this.d;
        v1j v1jVar = this.e;
        v1jVar.getClass();
        v1jVar.p(this.c, jElapsedRealtime, j, this.g);
        this.f = null;
        mq50 mq50Var = this.k;
        exs exsVar = (exs) mq50Var.c;
        w1j w1jVar = (w1j) mq50Var.d;
        w1jVar.getClass();
        exsVar.execute(w1jVar);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.j) {
            return;
        }
        int i = message.what;
        if (i == 1) {
            b();
            return;
        }
        if (i == 4) {
            throw ((Error) message.obj);
        }
        this.k.d = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - this.d;
        v1j v1jVar = this.e;
        v1jVar.getClass();
        if (this.i) {
            v1jVar.b(this.c, jElapsedRealtime, j, false);
            return;
        }
        int i2 = message.what;
        if (i2 == 2) {
            try {
                v1jVar.g(this.c, jElapsedRealtime, j);
                return;
            } catch (RuntimeException e) {
                sm30.u("LoadTask", "Unexpected exception handling load completed", e);
                this.k.e = new Loader$UnexpectedLoaderException(e);
                return;
            }
        }
        if (i2 != 3) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.f = iOException;
        int i3 = this.g + 1;
        this.g = i3;
        tsg tsgVarU = v1jVar.u(this.c, jElapsedRealtime, j, iOException, i3);
        int i4 = tsgVarU.a;
        if (i4 == 3) {
            this.k.e = this.f;
            return;
        }
        if (i4 != 2) {
            if (i4 == 1) {
                this.g = 1;
            }
            long jMin = tsgVarU.b;
            if (jMin == -9223372036854775807L) {
                jMin = Math.min((this.g - 1) * 1000, Level.TRACE_INT);
            }
            mq50 mq50Var = this.k;
            ln1.F(((w1j) mq50Var.d) == null);
            mq50Var.d = this;
            if (jMin > 0) {
                sendEmptyMessageDelayed(1, jMin);
            } else {
                b();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        try {
            synchronized (this) {
                z = this.i;
                this.h = Thread.currentThread();
            }
            if (!z) {
                Trace.beginSection("load:".concat(this.c.getClass().getSimpleName()));
                try {
                    this.c.a();
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
            synchronized (this) {
                this.h = null;
                Thread.interrupted();
            }
            if (this.j) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e) {
            if (this.j) {
                return;
            }
            obtainMessage(3, e).sendToTarget();
        } catch (Exception e2) {
            if (this.j) {
                return;
            }
            sm30.u("LoadTask", "Unexpected exception loading stream", e2);
            obtainMessage(3, new Loader$UnexpectedLoaderException(e2)).sendToTarget();
        } catch (OutOfMemoryError e3) {
            if (this.j) {
                return;
            }
            sm30.u("LoadTask", "OutOfMemory error loading stream", e3);
            obtainMessage(3, new Loader$UnexpectedLoaderException(e3)).sendToTarget();
        } catch (Error e4) {
            if (!this.j) {
                sm30.u("LoadTask", "Unexpected error loading stream", e4);
                obtainMessage(4, e4).sendToTarget();
            }
            throw e4;
        }
    }
}
