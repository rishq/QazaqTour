package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dq8 {
    public final String a;
    public int b;
    public long c;
    public final ark d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ eq8 g;

    public dq8(eq8 eq8Var, String str, int i, ark arkVar) {
        this.g = eq8Var;
        this.a = str;
        this.b = i;
        this.c = arkVar == null ? -1L : arkVar.d;
        if (arkVar == null || !arkVar.c()) {
            return;
        }
        this.d = arkVar;
    }

    public final boolean a(fz0 fz0Var) {
        ark arkVar = fz0Var.d;
        avy avyVar = fz0Var.b;
        if (arkVar == null) {
            return this.b != fz0Var.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (arkVar.d > j) {
            return true;
        }
        ark arkVar2 = this.d;
        if (arkVar2 == null) {
            return false;
        }
        int i = arkVar2.b;
        int iB = avyVar.b(arkVar.a);
        int iB2 = avyVar.b(arkVar2.a);
        if (arkVar.d < arkVar2.d || iB < iB2) {
            return false;
        }
        if (iB > iB2) {
            return true;
        }
        if (!arkVar.c()) {
            int i2 = arkVar.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = arkVar.b;
        int i4 = arkVar.c;
        if (i3 <= i) {
            return i3 == i && i4 > arkVar2.c;
        }
        return true;
    }

    public final boolean b(avy avyVar, avy avyVar2) {
        ark arkVar;
        int i = this.b;
        if (i < avyVar.o()) {
            eq8 eq8Var = this.g;
            tuy tuyVar = eq8Var.a;
            avyVar.n(i, tuyVar);
            int i2 = tuyVar.m;
            while (true) {
                if (i2 > tuyVar.n) {
                    i = -1;
                    break;
                }
                int iB = avyVar2.b(avyVar.l(i2));
                if (iB != -1) {
                    i = avyVar2.f(iB, eq8Var.b, false).c;
                    break;
                }
                i2++;
            }
        } else if (i >= avyVar2.o()) {
            i = -1;
            break;
        }
        this.b = i;
        return i != -1 && ((arkVar = this.d) == null || avyVar2.b(arkVar.a) != -1);
    }
}
