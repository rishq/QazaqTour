package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ge50 implements Runnable {
    public final long b;
    public final long c;
    public final boolean d;
    public final /* synthetic */ je50 e;

    public ge50(je50 je50Var, boolean z) {
        this.e = je50Var;
        je50Var.b.getClass();
        this.b = System.currentTimeMillis();
        je50Var.b.getClass();
        this.c = SystemClock.elapsedRealtime();
        this.d = z;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        je50 je50Var = this.e;
        if (je50Var.g) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e) {
            je50Var.f(e, false, this.d);
            b();
        }
    }

    public void b() {
    }

    public ge50(je50 je50Var) {
        this(je50Var, true);
    }
}
