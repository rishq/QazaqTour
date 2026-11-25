package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class skk implements uqk, tqk {
    public final ark b;
    public final long c;
    public final mq50 d;
    public d53 e;
    public uqk f;
    public tqk g;
    public long h = -9223372036854775807L;
    public boolean i;

    public skk(ark arkVar, mq50 mq50Var, long j) {
        this.b = arkVar;
        this.d = mq50Var;
        this.c = j;
    }

    @Override // defpackage.uqk
    public final long a(x2b[] x2bVarArr, boolean[] zArr, rgu[] rguVarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.c) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        uqk uqkVar = this.f;
        String str = va20.a;
        return uqkVar.a(x2bVarArr, zArr, rguVarArr, zArr2, j);
    }

    @Override // defpackage.qlv
    public final void b(rlv rlvVar) {
        tqk tqkVar = this.g;
        String str = va20.a;
        tqkVar.b(this);
    }

    @Override // defpackage.rlv
    public final long c() {
        uqk uqkVar = this.f;
        String str = va20.a;
        return uqkVar.c();
    }

    @Override // defpackage.uqk
    public final long d(long j, wav wavVar) {
        uqk uqkVar = this.f;
        String str = va20.a;
        return uqkVar.d(j, wavVar);
    }

    @Override // defpackage.uqk
    public final long e(long j) {
        uqk uqkVar = this.f;
        String str = va20.a;
        return uqkVar.e(j);
    }

    @Override // defpackage.rlv
    public final boolean f() {
        uqk uqkVar = this.f;
        return uqkVar != null && uqkVar.f();
    }

    public final void g(ark arkVar) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.c;
        }
        d53 d53Var = this.e;
        d53Var.getClass();
        uqk uqkVarA = d53Var.a(arkVar, this.d, j);
        this.f = uqkVarA;
        if (this.i) {
            uqkVarA.j();
        }
        if (this.g != null) {
            this.f.n(this, j);
        }
    }

    @Override // defpackage.uqk
    public final long h() {
        uqk uqkVar = this.f;
        String str = va20.a;
        return uqkVar.h();
    }

    @Override // defpackage.tqk
    public final void i(uqk uqkVar) {
        tqk tqkVar = this.g;
        String str = va20.a;
        tqkVar.i(this);
    }

    @Override // defpackage.uqk
    public final void j() {
        this.i = true;
        uqk uqkVar = this.f;
        if (uqkVar != null) {
            uqkVar.j();
        }
    }

    @Override // defpackage.uqk
    public final void k() {
        uqk uqkVar = this.f;
        if (uqkVar != null) {
            uqkVar.k();
            return;
        }
        d53 d53Var = this.e;
        if (d53Var != null) {
            d53Var.i();
        }
    }

    @Override // defpackage.uqk
    public final void l(long j) {
        uqk uqkVar = this.f;
        String str = va20.a;
        uqkVar.l(j);
    }

    @Override // defpackage.uqk
    public final void n(tqk tqkVar, long j) {
        this.g = tqkVar;
        uqk uqkVar = this.f;
        if (uqkVar != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.c;
            }
            uqkVar.n(this, j2);
        }
    }

    @Override // defpackage.uqk
    public final hbz o() {
        uqk uqkVar = this.f;
        String str = va20.a;
        return uqkVar.o();
    }

    @Override // defpackage.rlv
    public final boolean q(m2j m2jVar) {
        uqk uqkVar = this.f;
        return uqkVar != null && uqkVar.q(m2jVar);
    }

    @Override // defpackage.rlv
    public final long r() {
        uqk uqkVar = this.f;
        String str = va20.a;
        return uqkVar.r();
    }

    @Override // defpackage.rlv
    public final void t(long j) {
        uqk uqkVar = this.f;
        String str = va20.a;
        uqkVar.t(j);
    }
}
