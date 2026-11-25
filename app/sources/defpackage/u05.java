package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class u05 {
    public static final bx9 a = new bx9(new bk((byte) 4), (byte) 1);

    public static final long a(t05 t05Var, long j) {
        long jD = t05Var.d();
        uhl uhlVar = t05Var.i;
        uhl uhlVar2 = t05Var.h;
        int i = vz4.k;
        if (l610.a(j, jD)) {
            return ((vz4) ((nqw) uhlVar2).getValue()).a;
        }
        if (l610.a(j, ((vz4) ((nqw) t05Var.b).getValue()).a)) {
            return ((vz4) ((nqw) uhlVar2).getValue()).a;
        }
        if (l610.a(j, t05Var.e())) {
            return ((vz4) ((nqw) uhlVar).getValue()).a;
        }
        if (l610.a(j, ((vz4) ((nqw) t05Var.d).getValue()).a)) {
            return ((vz4) ((nqw) uhlVar).getValue()).a;
        }
        if (l610.a(j, t05Var.a())) {
            return ((vz4) ((nqw) t05Var.j).getValue()).a;
        }
        if (l610.a(j, t05Var.f())) {
            return t05Var.c();
        }
        return l610.a(j, t05Var.b()) ? ((vz4) ((nqw) t05Var.l).getValue()).a : vz4.j;
    }

    public static final long b(long j, rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        wceVar.F0(-583917585);
        long jA = a((t05) wceVar.n(a), j);
        if (jA == 16) {
            jA = ((vz4) wceVar.n(wa6.a)).a;
        }
        wceVar.C();
        return jA;
    }
}
