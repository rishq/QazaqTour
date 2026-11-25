package defpackage;

import androidx.media3.common.a;
import androidx.media3.exoplayer.source.ClippingMediaSource$IllegalClippingException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zq4 implements uqk, tqk {
    public final uqk b;
    public tqk c;
    public yq4[] d = new yq4[0];
    public long e;
    public boolean f;
    public boolean g;
    public long h;
    public long i;
    public long j;
    public ClippingMediaSource$IllegalClippingException k;

    public zq4(uqk uqkVar, boolean z, long j, long j2, int i) {
        this.b = uqkVar;
        this.e = z ? j : -9223372036854775807L;
        this.h = -9223372036854775807L;
        this.i = j;
        this.j = j2;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007f  */
    @Override // defpackage.uqk
    public final long a(x2b[] x2bVarArr, boolean[] zArr, rgu[] rguVarArr, boolean[] zArr2, long j) {
        boolean z;
        boolean z2;
        x2b x2bVar;
        this.d = new yq4[rguVarArr.length];
        rgu[] rguVarArr2 = new rgu[rguVarArr.length];
        int i = 0;
        while (true) {
            rgu rguVar = null;
            if (i >= rguVarArr.length) {
                break;
            }
            yq4[] yq4VarArr = this.d;
            yq4 yq4Var = (yq4) rguVarArr[i];
            yq4VarArr[i] = yq4Var;
            if (yq4Var != null) {
                rguVar = yq4Var.a;
            }
            rguVarArr2[i] = rguVar;
            i++;
        }
        long jA = this.b.a(x2bVarArr, zArr, rguVarArr2, zArr2, j);
        long j2 = this.j;
        long jMax = Math.max(jA, j);
        if (j2 != Long.MIN_VALUE) {
            jMax = Math.min(jMax, j2);
        }
        int i2 = 0;
        boolean z3 = false;
        while (true) {
            if (i2 >= rguVarArr.length) {
                break;
            }
            rgu rguVar2 = rguVarArr2[i2];
            yq4[] yq4VarArr2 = this.d;
            if (rguVar2 == null) {
                yq4VarArr2[i2] = null;
            } else {
                yq4 yq4Var2 = yq4VarArr2[i2];
                if (yq4Var2 == null || yq4Var2.a != rguVar2) {
                    if (g()) {
                        if (jA < j) {
                            z2 = true;
                        } else if (jA == 0 || (x2bVar = x2bVarArr[i2]) == null) {
                            z2 = false;
                        } else {
                            a aVarR = x2bVar.r();
                            z2 = !b4l.a(aVarR.p, aVarR.l);
                        }
                        z = z2;
                    }
                    yq4[] yq4VarArr3 = this.d;
                    rgu rguVar3 = rguVarArr2[i2];
                    rguVar3.getClass();
                    yq4VarArr3[i2] = new yq4(this, rguVar3, z);
                    z3 |= z;
                }
            }
            rguVarArr[i2] = this.d[i2];
            i2++;
        }
        this.e = z3 ? jMax : -9223372036854775807L;
        if (this.g) {
            this.f = true;
        }
        return jMax;
    }

    @Override // defpackage.qlv
    public final void b(rlv rlvVar) {
        tqk tqkVar = this.c;
        tqkVar.getClass();
        tqkVar.b(this);
    }

    @Override // defpackage.rlv
    public final long c() {
        long jC = this.b.c();
        if (jC != Long.MIN_VALUE) {
            long j = this.j;
            if (j == Long.MIN_VALUE || jC < j) {
                return jC;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // defpackage.uqk
    public final long d(long j, wav wavVar) {
        long j2 = this.i;
        if (j == j2) {
            return j2;
        }
        long jK = va20.k(wavVar.a, 0L, j - j2);
        long j3 = wavVar.b;
        long j4 = this.j;
        long jK2 = va20.k(j3, 0L, j4 == Long.MIN_VALUE ? Long.MAX_VALUE : j4 - j);
        if (jK != wavVar.a || jK2 != wavVar.b) {
            wavVar = new wav(jK, jK2);
        }
        return this.b.d(j, wavVar);
    }

    @Override // defpackage.uqk
    public final long e(long j) {
        this.e = -9223372036854775807L;
        for (yq4 yq4Var : this.d) {
            if (yq4Var != null) {
                yq4Var.c = false;
            }
        }
        long jE = this.b.e(j);
        long j2 = this.i;
        long j3 = this.j;
        long jMax = Math.max(jE, j2);
        return j3 != Long.MIN_VALUE ? Math.min(jMax, j3) : jMax;
    }

    @Override // defpackage.rlv
    public final boolean f() {
        return this.b.f();
    }

    public final boolean g() {
        return (this.e == -9223372036854775807L || this.f) ? false : true;
    }

    @Override // defpackage.uqk
    public final long h() {
        if (g()) {
            this.f = true;
            long j = this.e;
            this.e = -9223372036854775807L;
            this.h = j;
            long jH = h();
            return jH != -9223372036854775807L ? jH : j;
        }
        long jH2 = this.b.h();
        if (jH2 != -9223372036854775807L) {
            long j2 = this.i;
            long j3 = this.j;
            long jMax = Math.max(jH2, j2);
            if (j3 != Long.MIN_VALUE) {
                jMax = Math.min(jMax, j3);
            }
            if (jMax != this.h) {
                this.h = jMax;
                return jMax;
            }
        }
        return -9223372036854775807L;
    }

    @Override // defpackage.tqk
    public final void i(uqk uqkVar) {
        if (this.k != null) {
            return;
        }
        tqk tqkVar = this.c;
        tqkVar.getClass();
        tqkVar.i(this);
    }

    @Override // defpackage.uqk
    public final void j() {
        this.g = true;
        this.b.j();
    }

    @Override // defpackage.uqk
    public final void k() throws ClippingMediaSource$IllegalClippingException {
        ClippingMediaSource$IllegalClippingException clippingMediaSource$IllegalClippingException = this.k;
        if (clippingMediaSource$IllegalClippingException != null) {
            throw clippingMediaSource$IllegalClippingException;
        }
        this.b.k();
    }

    @Override // defpackage.uqk
    public final void l(long j) {
        this.b.l(j);
    }

    @Override // defpackage.uqk
    public final void n(tqk tqkVar, long j) {
        this.c = tqkVar;
        this.b.n(this, j);
    }

    @Override // defpackage.uqk
    public final hbz o() {
        return this.b.o();
    }

    @Override // defpackage.rlv
    public final boolean q(m2j m2jVar) {
        return this.b.q(m2jVar);
    }

    @Override // defpackage.rlv
    public final long r() {
        long jR = this.b.r();
        if (jR != Long.MIN_VALUE) {
            long j = this.j;
            if (j == Long.MIN_VALUE || jR < j) {
                return jR;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // defpackage.rlv
    public final void t(long j) {
        this.b.t(j);
    }
}
