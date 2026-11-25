package defpackage;

import android.os.Process;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nn60 extends Thread {
    public final Object b;
    public final BlockingQueue c;
    public boolean d = false;
    public final /* synthetic */ dn60 e;

    public nn60(dn60 dn60Var, String str, BlockingQueue blockingQueue) {
        this.e = dn60Var;
        cn1.x(blockingQueue);
        this.b = new Object();
        this.c = blockingQueue;
        setName(str);
    }

    public final void a(InterruptedException interruptedException) {
        this.e.j().k.a(interruptedException, getName() + " was interrupted");
    }

    public final void b() {
        synchronized (this.e.k) {
            try {
                if (!this.d) {
                    this.e.l.release();
                    this.e.k.notifyAll();
                    dn60 dn60Var = this.e;
                    if (this == dn60Var.e) {
                        dn60Var.e = null;
                    } else if (this == dn60Var.f) {
                        dn60Var.f = null;
                    } else {
                        dn60Var.j().h.b("Current scheduler thread is neither worker nor network");
                    }
                    this.d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z = false;
        while (!z) {
            try {
                this.e.l.acquire();
                z = true;
            } catch (InterruptedException e) {
                a(e);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                gn60 gn60Var = (gn60) this.c.poll();
                if (gn60Var != null) {
                    Process.setThreadPriority(gn60Var.c ? threadPriority : 10);
                    gn60Var.run();
                } else {
                    synchronized (this.b) {
                        if (this.c.peek() == null) {
                            try {
                                this.b.wait(30000L);
                            } catch (InterruptedException e2) {
                                a(e2);
                            }
                        }
                    }
                    synchronized (this.e.k) {
                        if (this.c.peek() == null) {
                            b();
                            b();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            b();
            throw th;
        }
    }
}
