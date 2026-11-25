package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class s270 implements y270, x270 {
    public final z270 b;
    public final long c;
    public v170 d;
    public y270 e;
    public x270 f;
    public long g = -9223372036854775807L;
    public final m670 h;

    public s270(z270 z270Var, m670 m670Var, long j) {
        this.b = z270Var;
        this.h = m670Var;
        this.c = j;
    }

    @Override // defpackage.y270
    public final void a() {
        y270 y270Var = this.e;
        if (y270Var != null) {
            y270Var.a();
            return;
        }
        v170 v170Var = this.d;
        if (v170Var != null) {
            v170Var.r();
        }
    }

    @Override // defpackage.y270
    public final long b(b670[] b670VarArr, boolean[] zArr, o470[] o470VarArr, boolean[] zArr2, long j) {
        long j2 = this.g;
        if (j2 != -9223372036854775807L && j == this.c) {
            j = j2;
        }
        this.g = -9223372036854775807L;
        y270 y270Var = this.e;
        int i = vi50.a;
        return y270Var.b(b670VarArr, zArr, o470VarArr, zArr2, j);
    }

    @Override // defpackage.y270
    public final long c(long j) {
        y270 y270Var = this.e;
        int i = vi50.a;
        return y270Var.c(j);
    }

    @Override // defpackage.y270
    public final void d(x270 x270Var, long j) {
        this.f = x270Var;
        y270 y270Var = this.e;
        if (y270Var != null) {
            long j2 = this.g;
            if (j2 == -9223372036854775807L) {
                j2 = this.c;
            }
            y270Var.d(this, j2);
        }
    }

    @Override // defpackage.y270
    public final void e(long j) {
        y270 y270Var = this.e;
        int i = vi50.a;
        y270Var.e(j);
    }

    @Override // defpackage.y270
    public final e570 f() {
        y270 y270Var = this.e;
        int i = vi50.a;
        return y270Var.f();
    }

    @Override // defpackage.p470
    public final long g() {
        y270 y270Var = this.e;
        int i = vi50.a;
        return y270Var.g();
    }

    @Override // defpackage.p470
    public final boolean h(hs60 hs60Var) {
        y270 y270Var = this.e;
        return y270Var != null && y270Var.h(hs60Var);
    }

    @Override // defpackage.p470
    public final long i() {
        y270 y270Var = this.e;
        int i = vi50.a;
        return y270Var.i();
    }

    @Override // defpackage.x270
    public final /* bridge */ /* synthetic */ void j(p470 p470Var) {
        x270 x270Var = this.f;
        int i = vi50.a;
        x270Var.j(this);
    }

    @Override // defpackage.y270
    public final long k() {
        y270 y270Var = this.e;
        int i = vi50.a;
        return y270Var.k();
    }

    @Override // defpackage.p470
    public final void l(long j) {
        y270 y270Var = this.e;
        int i = vi50.a;
        y270Var.l(j);
    }

    @Override // defpackage.y270
    public final long m(long j, zt60 zt60Var) {
        y270 y270Var = this.e;
        int i = vi50.a;
        return y270Var.m(j, zt60Var);
    }

    @Override // defpackage.x270
    public final void n(y270 y270Var) {
        x270 x270Var = this.f;
        int i = vi50.a;
        x270Var.n(this);
    }

    @Override // defpackage.p470
    public final boolean s() {
        y270 y270Var = this.e;
        return y270Var != null && y270Var.s();
    }
}
