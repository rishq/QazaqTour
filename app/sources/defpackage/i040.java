package defpackage;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.internal.ads.zzaoy;
import java.util.concurrent.PriorityBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class i040 extends Thread {
    public final PriorityBlockingQueue b;
    public final gfz c;
    public final w040 d;
    public volatile boolean e = false;
    public final qvy f;

    public i040(PriorityBlockingQueue priorityBlockingQueue, gfz gfzVar, w040 w040Var, qvy qvyVar) {
        this.b = priorityBlockingQueue;
        this.c = gfzVar;
        this.d = w040Var;
        this.f = qvyVar;
    }

    public final void a() {
        qvy qvyVar = this.f;
        k040 k040Var = (k040) this.b.take();
        SystemClock.elapsedRealtime();
        k040Var.i();
        byte b = 9;
        Object obj = null;
        try {
            try {
                try {
                    k040Var.d("network-queue-take");
                    synchronized (k040Var.f) {
                    }
                    TrafficStats.setThreadStatsTag(k040Var.e);
                    j040 j040VarE = this.c.e(k040Var);
                    k040Var.d("network-http-complete");
                    if (j040VarE.e && k040Var.j()) {
                        k040Var.f("not-modified");
                        k040Var.g();
                    } else {
                        rc2 rc2VarA = k040Var.a(j040VarE);
                        k040Var.d("network-parse-complete");
                        if (((a040) rc2VarA.d) != null) {
                            this.d.c(k040Var.b(), (a040) rc2VarA.d);
                            k040Var.d("network-cache-written");
                        }
                        synchronized (k040Var.f) {
                            k040Var.j = true;
                        }
                        qvyVar.u(k040Var, rc2VarA, null);
                        k040Var.h(rc2VarA);
                    }
                } catch (zzaoy e) {
                    SystemClock.elapsedRealtime();
                    k040Var.d("post-error");
                    ((c71) qvyVar.c).c.post(new c86(k040Var, new rc2(e), obj, b));
                    k040Var.g();
                }
            } catch (Exception e2) {
                Log.e("Volley", s040.d("Unhandled exception %s", e2.toString()), e2);
                zzaoy zzaoyVar = new zzaoy(e2);
                SystemClock.elapsedRealtime();
                k040Var.d("post-error");
                ((c71) qvyVar.c).c.post(new c86(k040Var, new rc2(zzaoyVar), obj, b));
                k040Var.g();
            }
            k040Var.i();
        } catch (Throwable th) {
            k040Var.i();
            throw th;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                a();
            } catch (InterruptedException unused) {
                if (this.e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                s040.b("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
