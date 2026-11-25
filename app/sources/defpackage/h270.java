package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class h270 implements o470 {
    public final o470 a;
    public boolean b;
    public final /* synthetic */ i270 c;

    public h270(i270 i270Var, o470 o470Var) {
        this.c = i270Var;
        this.a = o470Var;
    }

    @Override // defpackage.o470
    public final int a(long j) {
        if (this.c.o()) {
            return -3;
        }
        return this.a.a(j);
    }

    @Override // defpackage.o470
    public final int b(f000 f000Var, vj60 vj60Var, int i) {
        i270 i270Var = this.c;
        if (i270Var.o()) {
            return -3;
        }
        if (this.b) {
            vj60Var.a = 4;
            return -4;
        }
        long jG = i270Var.g();
        int iB = this.a.b(f000Var, vj60Var, i);
        if (iB != -5) {
            long j = i270Var.f;
            if (j == Long.MIN_VALUE || ((iB != -4 || vj60Var.f < j) && !(iB == -3 && jG == Long.MIN_VALUE && !vj60Var.e))) {
                return iB;
            }
            vj60Var.a();
            vj60Var.a = 4;
            this.b = true;
            return -4;
        }
        r670 r670Var = (r670) f000Var.c;
        r670Var.getClass();
        int i2 = r670Var.G;
        int i3 = r670Var.F;
        if (i3 == 0) {
            if (i2 == 0) {
                return -5;
            }
            i3 = 0;
        }
        if (i270Var.f != Long.MIN_VALUE) {
            i2 = 0;
        }
        r570 r570Var = new r570(r670Var);
        r570Var.E = i3;
        r570Var.F = i2;
        f000Var.c = new r670(r570Var);
        return -5;
    }

    @Override // defpackage.o470
    public final boolean c() {
        return !this.c.o() && this.a.c();
    }

    @Override // defpackage.o470
    public final void k() {
        this.a.k();
    }
}
