package defpackage;

import android.os.Process;
import com.google.android.gms.internal.ads.zzaoy;
import java.util.Map;
import java.util.concurrent.PriorityBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class f040 extends Thread {
    public static final boolean h = s040.a;
    public final PriorityBlockingQueue b;
    public final PriorityBlockingQueue c;
    public final w040 d;
    public volatile boolean e = false;
    public final euw f;
    public final qvy g;

    public f040(PriorityBlockingQueue priorityBlockingQueue, PriorityBlockingQueue priorityBlockingQueue2, w040 w040Var, qvy qvyVar) {
        this.b = priorityBlockingQueue;
        this.c = priorityBlockingQueue2;
        this.d = w040Var;
        this.g = qvyVar;
        this.f = new euw(this, priorityBlockingQueue2, qvyVar);
    }

    public final void a() {
        k040 k040Var = (k040) this.b.take();
        k040Var.d("cache-queue-take");
        k040Var.i();
        try {
            synchronized (k040Var.f) {
            }
            a040 a040VarA = this.d.a(k040Var.b());
            if (a040VarA == null) {
                k040Var.d("cache-miss");
                if (!this.f.F(k040Var)) {
                    this.c.put(k040Var);
                }
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (a040VarA.e < jCurrentTimeMillis) {
                    k040Var.d("cache-hit-expired");
                    k040Var.k = a040VarA;
                    if (!this.f.F(k040Var)) {
                        this.c.put(k040Var);
                    }
                } else {
                    k040Var.d("cache-hit");
                    byte[] bArr = a040VarA.a;
                    Map map = a040VarA.g;
                    rc2 rc2VarA = k040Var.a(new j040(200, bArr, map, j040.a(map), false));
                    k040Var.d("cache-hit-parsed");
                    if (!(((zzaoy) rc2VarA.e) == null)) {
                        k040Var.d("cache-parsing-failed");
                        w040 w040Var = this.d;
                        String strB = k040Var.b();
                        synchronized (w040Var) {
                            try {
                                a040 a040VarA2 = w040Var.a(strB);
                                if (a040VarA2 != null) {
                                    a040VarA2.f = 0L;
                                    a040VarA2.e = 0L;
                                    w040Var.c(strB, a040VarA2);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        k040Var.k = null;
                        if (!this.f.F(k040Var)) {
                            this.c.put(k040Var);
                        }
                    } else if (a040VarA.f < jCurrentTimeMillis) {
                        k040Var.d("cache-hit-refresh-needed");
                        k040Var.k = a040VarA;
                        rc2VarA.b = true;
                        boolean zF = this.f.F(k040Var);
                        qvy qvyVar = this.g;
                        if (zF) {
                            qvyVar.u(k040Var, rc2VarA, null);
                        } else {
                            qvyVar.u(k040Var, rc2VarA, new b6e(this, k040Var, false, (byte) 18));
                        }
                    } else {
                        this.g.u(k040Var, rc2VarA, null);
                    }
                }
            }
            k040Var.i();
        } catch (Throwable th2) {
            k040Var.i();
            throw th2;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (h) {
            s040.c("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.d.b();
        while (true) {
            try {
                a();
            } catch (InterruptedException unused) {
                if (this.e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                s040.b("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
