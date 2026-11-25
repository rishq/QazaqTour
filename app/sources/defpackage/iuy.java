package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class iuy implements uqk, tqk {
    public final uqk b;
    public final long c;
    public tqk d;

    public iuy(uqk uqkVar, long j) {
        this.b = uqkVar;
        this.c = j;
    }

    @Override // defpackage.uqk
    public final long a(x2b[] x2bVarArr, boolean[] zArr, rgu[] rguVarArr, boolean[] zArr2, long j) {
        rgu[] rguVarArr2 = new rgu[rguVarArr.length];
        int i = 0;
        while (true) {
            rgu rguVar = null;
            if (i >= rguVarArr.length) {
                break;
            }
            huy huyVar = (huy) rguVarArr[i];
            if (huyVar != null) {
                rguVar = huyVar.a;
            }
            rguVarArr2[i] = rguVar;
            i++;
        }
        uqk uqkVar = this.b;
        long j2 = this.c;
        long jA = uqkVar.a(x2bVarArr, zArr, rguVarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < rguVarArr.length; i2++) {
            rgu rguVar2 = rguVarArr2[i2];
            if (rguVar2 == null) {
                rguVarArr[i2] = null;
            } else {
                rgu rguVar3 = rguVarArr[i2];
                if (rguVar3 == null || ((huy) rguVar3).a != rguVar2) {
                    rguVarArr[i2] = new huy(rguVar2, j2);
                }
            }
        }
        return jA + j2;
    }

    @Override // defpackage.qlv
    public final void b(rlv rlvVar) {
        tqk tqkVar = this.d;
        tqkVar.getClass();
        tqkVar.b(this);
    }

    @Override // defpackage.rlv
    public final long c() {
        long jC = this.b.c();
        if (jC == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jC + this.c;
    }

    @Override // defpackage.uqk
    public final long d(long j, wav wavVar) {
        long j2 = this.c;
        return this.b.d(j - j2, wavVar) + j2;
    }

    @Override // defpackage.uqk
    public final long e(long j) {
        long j2 = this.c;
        return this.b.e(j - j2) + j2;
    }

    @Override // defpackage.rlv
    public final boolean f() {
        return this.b.f();
    }

    @Override // defpackage.uqk
    public final long h() {
        long jH = this.b.h();
        if (jH == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return jH + this.c;
    }

    @Override // defpackage.tqk
    public final void i(uqk uqkVar) {
        tqk tqkVar = this.d;
        tqkVar.getClass();
        tqkVar.i(this);
    }

    @Override // defpackage.uqk
    public final void j() {
        String str = va20.a;
        this.b.j();
    }

    @Override // defpackage.uqk
    public final void k() {
        this.b.k();
    }

    @Override // defpackage.uqk
    public final void l(long j) {
        this.b.l(j - this.c);
    }

    @Override // defpackage.uqk
    public final void n(tqk tqkVar, long j) {
        this.d = tqkVar;
        this.b.n(this, j - this.c);
    }

    @Override // defpackage.uqk
    public final hbz o() {
        return this.b.o();
    }

    @Override // defpackage.rlv
    public final boolean q(m2j m2jVar) {
        l2j l2jVar = new l2j();
        long j = m2jVar.a;
        l2jVar.b = m2jVar.b;
        l2jVar.c = m2jVar.c;
        l2jVar.a = j - this.c;
        return this.b.q(new m2j(l2jVar));
    }

    @Override // defpackage.rlv
    public final long r() {
        long jR = this.b.r();
        if (jR == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jR + this.c;
    }

    @Override // defpackage.rlv
    public final void t(long j) {
        this.b.t(j - this.c);
    }
}
