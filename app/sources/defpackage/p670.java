package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import ch.qos.logback.classic.Level;
import com.google.android.gms.internal.ads.zzaz;
import com.google.android.gms.internal.ads.zzfs;
import com.google.android.gms.internal.ads.zzgh;
import com.google.android.gms.internal.ads.zzyq;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class p670 extends Handler implements Runnable {
    public final u370 b;
    public j470 c;
    public IOException d;
    public int e;
    public Thread f;
    public boolean g;
    public volatile boolean h;
    public final /* synthetic */ mq50 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p670(mq50 mq50Var, Looper looper, u370 u370Var, j470 j470Var, long j) {
        super(looper);
        this.i = mq50Var;
        this.b = u370Var;
        this.c = j470Var;
    }

    public final void a(boolean z) {
        this.h = z;
        this.d = null;
        if (hasMessages(1)) {
            this.g = true;
            removeMessages(1);
            if (!z) {
                sendEmptyMessage(2);
            }
        } else {
            synchronized (this) {
                try {
                    this.g = true;
                    this.b.g = true;
                    Thread thread = this.f;
                    if (thread != null) {
                        thread.interrupt();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z) {
            this.i.d = null;
            SystemClock.elapsedRealtime();
            j470 j470Var = this.c;
            j470Var.getClass();
            j470Var.j(this.b, true);
            this.c = null;
        }
    }

    public final void b() {
        r270 r270Var;
        SystemClock.elapsedRealtime();
        j470 j470Var = this.c;
        j470Var.getClass();
        int i = this.e;
        u370 u370Var = this.b;
        xd60 xd60Var = u370Var.b;
        if (i == 0) {
            Uri uri = u370Var.j.a;
            r270Var = new r270();
        } else {
            Uri uri2 = xd60Var.c;
            r270Var = new r270();
        }
        m370 m370Var = j470Var.d;
        m370Var.a(new uc50(m370Var, r270Var, new w270(-1, null, vi50.w(u370Var.i), vi50.w(j470Var.y)), i));
        this.d = null;
        mq50 mq50Var = this.i;
        exs exsVar = (exs) mq50Var.c;
        p670 p670Var = (p670) mq50Var.d;
        p670Var.getClass();
        exsVar.execute(p670Var);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        long jMin;
        tsg tsgVar;
        rs30 rs30Var;
        if (this.h) {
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
        this.i.d = null;
        SystemClock.elapsedRealtime();
        j470 j470Var = this.c;
        j470Var.getClass();
        if (this.g) {
            j470Var.j(this.b, false);
            return;
        }
        int i2 = message.what;
        if (i2 == 2) {
            try {
                j470Var.n(this.b);
                return;
            } catch (RuntimeException e) {
                uwm.R("LoadTask", "Unexpected exception handling load completed", e);
                this.i.e = new zzyq(e);
                return;
            }
        }
        if (i2 != 3) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.d = iOException;
        int i3 = this.e;
        this.e = i3 + 1;
        u370 u370Var = this.b;
        Uri uri = u370Var.b.c;
        r270 r270Var = new r270();
        int i4 = vi50.a;
        if ((iOException instanceof zzaz) || (iOException instanceof FileNotFoundException) || (iOException instanceof zzgh) || (iOException instanceof zzyq)) {
            jMin = -9223372036854775807L;
            break;
        }
        Throwable cause = iOException;
        while (true) {
            if (cause == null) {
                jMin = Math.min(i3 * 1000, Level.TRACE_INT);
                break;
            } else {
                if ((cause instanceof zzfs) && ((zzfs) cause).b == 2008) {
                    jMin = -9223372036854775807L;
                    break;
                }
                cause = cause.getCause();
            }
        }
        if (jMin == -9223372036854775807L) {
            tsgVar = mq50.k;
        } else {
            int iO = j470Var.o();
            int i5 = iO > j470Var.J ? 1 : 0;
            if (j470Var.F || !((rs30Var = j470Var.x) == null || rs30Var.b() == -9223372036854775807L)) {
                j470Var.J = iO;
            } else {
                boolean z = j470Var.t;
                if (!z || j470Var.B()) {
                    j470Var.C = z;
                    j470Var.G = 0L;
                    j470Var.J = 0;
                    for (n470 n470Var : j470Var.q) {
                        n470Var.m(false);
                    }
                    u370Var.f.b = 0L;
                    u370Var.i = 0L;
                    u370Var.h = true;
                    u370Var.l = false;
                } else {
                    j470Var.I = true;
                    tsgVar = mq50.j;
                }
            }
            tsgVar = new tsg(i5, jMin);
        }
        int i6 = tsgVar.a;
        boolean z2 = i6 == 0 || i6 == 1;
        m370 m370Var = j470Var.d;
        m370Var.a(new lp3(m370Var, r270Var, new w270(-1, null, vi50.w(u370Var.i), vi50.w(j470Var.y)), iOException, !z2));
        int i7 = tsgVar.a;
        if (i7 == 3) {
            this.i.e = this.d;
            return;
        }
        if (i7 != 2) {
            if (i7 == 1) {
                this.e = 1;
            }
            long jMin2 = tsgVar.b;
            if (jMin2 == -9223372036854775807L) {
                jMin2 = Math.min((this.e - 1) * 1000, Level.TRACE_INT);
            }
            mq50 mq50Var = this.i;
            i150.f(((p670) mq50Var.d) == null);
            mq50Var.d = this;
            if (jMin2 > 0) {
                sendEmptyMessageDelayed(1, jMin2);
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
                z = this.g;
                this.f = Thread.currentThread();
            }
            if (!z) {
                Trace.beginSection("load:".concat(u370.class.getSimpleName()));
                try {
                    this.b.a();
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
            synchronized (this) {
                this.f = null;
                Thread.interrupted();
            }
            if (this.h) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e) {
            if (this.h) {
                return;
            }
            obtainMessage(3, e).sendToTarget();
        } catch (Error e2) {
            if (!this.h) {
                uwm.R("LoadTask", "Unexpected error loading stream", e2);
                obtainMessage(4, e2).sendToTarget();
            }
            throw e2;
        } catch (Exception e3) {
            if (this.h) {
                return;
            }
            uwm.R("LoadTask", "Unexpected exception loading stream", e3);
            obtainMessage(3, new zzyq(e3)).sendToTarget();
        } catch (OutOfMemoryError e4) {
            if (this.h) {
                return;
            }
            uwm.R("LoadTask", "OutOfMemory error loading stream", e4);
            obtainMessage(3, new zzyq(e4)).sendToTarget();
        }
    }
}
