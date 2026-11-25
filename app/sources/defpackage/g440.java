package defpackage;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g440 {
    public static volatile jq30 d;
    public final sp60 a;
    public final b6e b;
    public volatile long c;

    public g440(sp60 sp60Var) {
        cn1.x(sp60Var);
        this.a = sp60Var;
        this.b = new b6e(this, sp60Var, false, (byte) 19);
    }

    public final void a() {
        this.c = 0L;
        d().removeCallbacks(this.b);
    }

    public final void b(long j) {
        a();
        if (j >= 0) {
            this.a.g().getClass();
            this.c = System.currentTimeMillis();
            if (d().postDelayed(this.b, j)) {
                return;
            }
            this.a.j().h.a(Long.valueOf(j), "Failed to schedule delayed post. time");
        }
    }

    public abstract void c();

    public final Handler d() {
        jq30 jq30Var;
        if (d != null) {
            return d;
        }
        synchronized (g440.class) {
            try {
                if (d == null) {
                    d = new jq30(this.a.b().getMainLooper(), (byte) 1);
                }
                jq30Var = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jq30Var;
    }
}
