package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ep50 {
    public final vl8 a;
    public final pa50 b;
    public final Object c = new Object();
    public volatile byte e = 1;
    public volatile long d = 0;

    public ep50(vl8 vl8Var, pa50 pa50Var) {
        this.a = vl8Var;
        this.b = pa50Var;
    }

    public final void a(boolean z) {
        if (((Boolean) qb40.d.c.a(xa40.Ec)).booleanValue()) {
            f000 f000VarA = this.b.a();
            f000VarA.B("action", "mbs_state");
            f000VarA.B("mbs_state", true != z ? "0" : "1");
            f000VarA.Q();
        }
        if (z) {
            c(1, 2);
        } else {
            c(2, 1);
        }
    }

    public final void b() {
        this.a.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.c) {
            try {
                if (this.e == 3) {
                    if (this.d + ((Long) qb40.d.c.a(xa40.E5)).longValue() <= jCurrentTimeMillis) {
                        this.e = (byte) 1;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i, int i2) {
        b();
        Object obj = this.c;
        this.a.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (obj) {
            try {
                if (this.e != i) {
                    return;
                }
                this.e = i2;
                if (this.e == 3) {
                    this.d = jCurrentTimeMillis;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
