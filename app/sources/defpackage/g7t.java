package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Looper;
import ch.qos.logback.classic.Level;
import com.bumptech.glide.load.engine.GlideException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g7t implements k7t, Future, ydy {
    public Object b;
    public o6t c;
    public boolean d;
    public boolean e;
    public boolean f;
    public GlideException g;

    @Override // defpackage.k7t
    public final synchronized void b(Object obj) {
        this.e = true;
        this.b = obj;
        notifyAll();
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.d = true;
                notifyAll();
                o6t o6tVar = null;
                if (z) {
                    o6t o6tVar2 = this.c;
                    this.c = null;
                    o6tVar = o6tVar2;
                }
                if (o6tVar != null) {
                    o6tVar.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ydy
    public final synchronized void d(Object obj, np00 np00Var) {
    }

    @Override // defpackage.k7t
    public final synchronized boolean f(GlideException glideException) {
        this.f = true;
        this.g = glideException;
        notifyAll();
        return false;
    }

    @Override // defpackage.ydy
    public final void g(tfw tfwVar) {
        tfwVar.l(Level.ALL_INT, Level.ALL_INT);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return j(Long.valueOf(timeUnit.toMillis(j)));
    }

    @Override // defpackage.ydy
    public final synchronized o6t getRequest() {
        return this.c;
    }

    @Override // defpackage.ydy
    public final synchronized void h(o6t o6tVar) {
        this.c = o6tVar;
    }

    @Override // defpackage.ydy
    public final synchronized void i(Drawable drawable) {
    }

    @Override // java.util.concurrent.Future
    public final synchronized boolean isCancelled() {
        return this.d;
    }

    @Override // java.util.concurrent.Future
    public final synchronized boolean isDone() {
        return this.d || this.e || this.f;
    }

    public final synchronized Object j(Long l) {
        if (!isDone() && Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalArgumentException("You must call this method on a background thread");
        }
        if (this.d) {
            throw new CancellationException();
        }
        if (this.f) {
            throw new ExecutionException(this.g);
        }
        if (this.e) {
            return this.b;
        }
        if (l == null) {
            wait(0L);
        } else if (l.longValue() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jLongValue = l.longValue() + jCurrentTimeMillis;
            while (!isDone() && jCurrentTimeMillis < jLongValue) {
                wait(jLongValue - jCurrentTimeMillis);
                jCurrentTimeMillis = System.currentTimeMillis();
            }
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        if (this.f) {
            throw new ExecutionException(this.g);
        }
        if (this.d) {
            throw new CancellationException();
        }
        if (!this.e) {
            throw new TimeoutException();
        }
        return this.b;
    }

    public final String toString() {
        o6t o6tVar;
        String str;
        String strP = u.p(new StringBuilder(), super.toString(), "[status=");
        synchronized (this) {
            try {
                o6tVar = null;
                if (this.d) {
                    str = "CANCELLED";
                } else if (this.f) {
                    str = "FAILURE";
                } else if (this.e) {
                    str = "SUCCESS";
                } else {
                    str = "PENDING";
                    o6tVar = this.c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (o6tVar == null) {
            return d6e.B(strP, str, "]");
        }
        return strP + str + ", request=[" + o6tVar + "]]";
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        try {
            return j(null);
        } catch (TimeoutException e) {
            k530.h(e);
            return null;
        }
    }

    @Override // defpackage.i8i
    public final void onDestroy() {
    }

    @Override // defpackage.i8i
    public final void onStart() {
    }

    @Override // defpackage.i8i
    public final void onStop() {
    }

    @Override // defpackage.ydy
    public final void a(tfw tfwVar) {
    }

    @Override // defpackage.ydy
    public final void c(Drawable drawable) {
    }

    @Override // defpackage.ydy
    public final void e(Drawable drawable) {
    }
}
