package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class i270 implements y270, x270 {
    public final s270 b;
    public x270 c;
    public h270[] d = new h270[0];
    public long e = 0;
    public long f;

    public i270(s270 s270Var, long j) {
        this.b = s270Var;
        this.f = j;
    }

    @Override // defpackage.y270
    public final void a() {
        this.b.a();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    @Override // defpackage.y270
    public final long b(b670[] b670VarArr, boolean[] zArr, o470[] o470VarArr, boolean[] zArr2, long j) {
        int length = o470VarArr.length;
        this.d = new h270[length];
        o470[] o470VarArr2 = new o470[length];
        int i = 0;
        while (true) {
            o470 o470Var = null;
            if (i >= o470VarArr.length) {
                break;
            }
            h270[] h270VarArr = this.d;
            h270 h270Var = (h270) o470VarArr[i];
            h270VarArr[i] = h270Var;
            if (h270Var != null) {
                o470Var = h270Var.a;
            }
            o470VarArr2[i] = o470Var;
            i++;
        }
        long jB = this.b.b(b670VarArr, zArr, o470VarArr2, zArr2, j);
        long j2 = -9223372036854775807L;
        if (o() && jB != 0) {
            for (b670 b670Var : b670VarArr) {
                if (b670Var != null) {
                    r670 r670VarD = b670Var.d();
                    if (!x540.f(r670VarD.m, r670VarD.j)) {
                        j2 = jB;
                        break;
                    }
                }
            }
        }
        this.e = j2;
        boolean z = true;
        if (jB != j) {
            if (jB >= 0) {
                long j3 = this.f;
                if (j3 != Long.MIN_VALUE && jB > j3) {
                    z = false;
                }
            } else {
                z = false;
            }
        }
        i150.f(z);
        for (int i2 = 0; i2 < o470VarArr.length; i2++) {
            o470 o470Var2 = o470VarArr2[i2];
            h270[] h270VarArr2 = this.d;
            if (o470Var2 == null) {
                h270VarArr2[i2] = null;
            } else {
                h270 h270Var2 = h270VarArr2[i2];
                if (h270Var2 == null || h270Var2.a != o470Var2) {
                    h270VarArr2[i2] = new h270(this, o470Var2);
                }
            }
            o470VarArr[i2] = h270VarArr2[i2];
        }
        return jB;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    @Override // defpackage.y270
    public final long c(long j) {
        this.e = -9223372036854775807L;
        boolean z = false;
        for (h270 h270Var : this.d) {
            if (h270Var != null) {
                h270Var.b = false;
            }
        }
        long jC = this.b.c(j);
        if (jC == j) {
            z = true;
        } else if (jC >= 0) {
            long j2 = this.f;
            if (j2 == Long.MIN_VALUE || jC <= j2) {
                z = true;
            }
        }
        i150.f(z);
        return jC;
    }

    @Override // defpackage.y270
    public final void d(x270 x270Var, long j) {
        this.c = x270Var;
        this.b.d(this, j);
    }

    @Override // defpackage.y270
    public final void e(long j) {
        this.b.e(j);
    }

    @Override // defpackage.y270
    public final e570 f() {
        return this.b.f();
    }

    @Override // defpackage.p470
    public final long g() {
        long jG = this.b.g();
        if (jG != Long.MIN_VALUE) {
            long j = this.f;
            if (j == Long.MIN_VALUE || jG < j) {
                return jG;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // defpackage.p470
    public final boolean h(hs60 hs60Var) {
        return this.b.h(hs60Var);
    }

    @Override // defpackage.p470
    public final long i() {
        long jI = this.b.i();
        if (jI != Long.MIN_VALUE) {
            long j = this.f;
            if (j == Long.MIN_VALUE || jI < j) {
                return jI;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // defpackage.x270
    public final /* bridge */ /* synthetic */ void j(p470 p470Var) {
        x270 x270Var = this.c;
        x270Var.getClass();
        x270Var.j(this);
    }

    @Override // defpackage.y270
    public final long k() {
        if (o()) {
            long j = this.e;
            this.e = -9223372036854775807L;
            long jK = k();
            return jK != -9223372036854775807L ? jK : j;
        }
        long jK2 = this.b.k();
        if (jK2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        i150.f(jK2 >= 0);
        long j2 = this.f;
        i150.f(j2 == Long.MIN_VALUE || jK2 <= j2);
        return jK2;
    }

    @Override // defpackage.p470
    public final void l(long j) {
        this.b.l(j);
    }

    @Override // defpackage.y270
    public final long m(long j, zt60 zt60Var) {
        if (j == 0) {
            return 0L;
        }
        long j2 = zt60Var.a;
        long j3 = zt60Var.b;
        int i = vi50.a;
        long jMax = Math.max(0L, Math.min(j2, j));
        long j4 = this.f;
        long jMax2 = Math.max(0L, Math.min(j3, j4 == Long.MIN_VALUE ? Long.MAX_VALUE : j4 - j));
        if (jMax != zt60Var.a || jMax2 != j3) {
            zt60Var = new zt60(jMax, jMax2);
        }
        return this.b.m(j, zt60Var);
    }

    @Override // defpackage.x270
    public final void n(y270 y270Var) {
        x270 x270Var = this.c;
        x270Var.getClass();
        x270Var.n(this);
    }

    public final boolean o() {
        return this.e != -9223372036854775807L;
    }

    @Override // defpackage.p470
    public final boolean s() {
        return this.b.s();
    }
}
