package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class d570 implements y270, x270 {
    public final y270 b;
    public final long c;
    public x270 d;

    public d570(y270 y270Var, long j) {
        this.b = y270Var;
        this.c = j;
    }

    @Override // defpackage.y270
    public final void a() {
        this.b.a();
    }

    @Override // defpackage.y270
    public final long b(b670[] b670VarArr, boolean[] zArr, o470[] o470VarArr, boolean[] zArr2, long j) {
        o470[] o470VarArr2 = new o470[o470VarArr.length];
        int i = 0;
        while (true) {
            o470 o470Var = null;
            if (i >= o470VarArr.length) {
                break;
            }
            s470 s470Var = (s470) o470VarArr[i];
            if (s470Var != null) {
                o470Var = s470Var.a;
            }
            o470VarArr2[i] = o470Var;
            i++;
        }
        y270 y270Var = this.b;
        long j2 = this.c;
        long jB = y270Var.b(b670VarArr, zArr, o470VarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < o470VarArr.length; i2++) {
            o470 o470Var2 = o470VarArr2[i2];
            if (o470Var2 == null) {
                o470VarArr[i2] = null;
            } else {
                o470 o470Var3 = o470VarArr[i2];
                if (o470Var3 == null || ((s470) o470Var3).a != o470Var2) {
                    o470VarArr[i2] = new s470(o470Var2, j2);
                }
            }
        }
        return jB + j2;
    }

    @Override // defpackage.y270
    public final long c(long j) {
        y270 y270Var = this.b;
        long j2 = this.c;
        return y270Var.c(j - j2) + j2;
    }

    @Override // defpackage.y270
    public final void d(x270 x270Var, long j) {
        this.d = x270Var;
        this.b.d(this, j - this.c);
    }

    @Override // defpackage.y270
    public final void e(long j) {
        this.b.e(j - this.c);
    }

    @Override // defpackage.y270
    public final e570 f() {
        return this.b.f();
    }

    @Override // defpackage.p470
    public final long g() {
        long jG = this.b.g();
        if (jG == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jG + this.c;
    }

    @Override // defpackage.p470
    public final boolean h(hs60 hs60Var) {
        long j = hs60Var.a;
        l2j l2jVar = new l2j();
        l2jVar.b = hs60Var.b;
        l2jVar.c = hs60Var.c;
        l2jVar.a = j - this.c;
        return this.b.h(new hs60(l2jVar));
    }

    @Override // defpackage.p470
    public final long i() {
        long jI = this.b.i();
        if (jI == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jI + this.c;
    }

    @Override // defpackage.x270
    public final /* bridge */ /* synthetic */ void j(p470 p470Var) {
        x270 x270Var = this.d;
        x270Var.getClass();
        x270Var.j(this);
    }

    @Override // defpackage.y270
    public final long k() {
        long jK = this.b.k();
        if (jK == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return jK + this.c;
    }

    @Override // defpackage.p470
    public final void l(long j) {
        this.b.l(j - this.c);
    }

    @Override // defpackage.y270
    public final long m(long j, zt60 zt60Var) {
        y270 y270Var = this.b;
        long j2 = this.c;
        return y270Var.m(j - j2, zt60Var) + j2;
    }

    @Override // defpackage.x270
    public final void n(y270 y270Var) {
        x270 x270Var = this.d;
        x270Var.getClass();
        x270Var.n(this);
    }

    @Override // defpackage.p470
    public final boolean s() {
        return this.b.s();
    }
}
