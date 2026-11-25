package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class io40 {
    public final mp60 a;

    public io40(mp60 mp60Var) {
        this.a = mp60Var;
    }

    public final void a(int i, long j) {
        long j2;
        qa40 qa40Var = xa40.u0;
        qb40 qb40Var = qb40.d;
        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
            return;
        }
        mp60 mp60Var = this.a;
        mp60Var.l();
        synchronized (mp60Var.a) {
            j2 = mp60Var.D;
        }
        if (j - j2 < 0) {
            zvz.N("Receiving npa decision in the past, ignoring.");
            return;
        }
        boolean zBooleanValue = ((Boolean) qb40Var.c.a(xa40.v0)).booleanValue();
        mp60 mp60Var2 = this.a;
        if (zBooleanValue) {
            mp60Var2.f(i);
            this.a.g(j);
        } else {
            mp60Var2.f(-1);
            this.a.g(j);
        }
    }
}
