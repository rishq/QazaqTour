package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bu60 extends x0 {
    public final fq60 d;
    public final eig e;

    public bu60(vl40 vl40Var) {
        super((byte) 21);
        eig eigVar = new eig((byte) 15, false);
        this.e = eigVar;
        try {
            this.d = new fq60(vl40Var, this);
            eigVar.i();
        } catch (Throwable th) {
            this.e.i();
            throw th;
        }
    }

    @Override // defpackage.x0
    public final void C1(int i, long j) {
        this.e.h();
        this.d.C1(i, j);
    }

    @Override // defpackage.x0
    public final void D() {
        this.e.h();
        this.d.i2();
    }

    @Override // defpackage.x0
    public final int D1() {
        this.e.h();
        return this.d.D1();
    }

    @Override // defpackage.x0
    public final int F1() {
        this.e.h();
        return this.d.F1();
    }

    @Override // defpackage.x0
    public final int G1() {
        this.e.h();
        return this.d.G1();
    }

    @Override // defpackage.x0
    public final void I1() {
        this.e.h();
        this.d.i2();
    }

    @Override // defpackage.x0
    public final long J1() {
        this.e.h();
        return this.d.J1();
    }

    @Override // defpackage.x0
    public final long L1() {
        this.e.h();
        return this.d.L1();
    }

    @Override // defpackage.x0
    public final long M1() {
        this.e.h();
        return this.d.M1();
    }

    @Override // defpackage.x0
    public final ci40 N1() {
        this.e.h();
        return this.d.N1();
    }

    @Override // defpackage.x0
    public final zm40 P1() {
        this.e.h();
        return this.d.P1();
    }

    @Override // defpackage.x0
    public final boolean T1() {
        this.e.h();
        return this.d.T1();
    }

    @Override // defpackage.x0
    public final boolean U1() {
        this.e.h();
        return this.d.U1();
    }

    public final long V1() {
        this.e.h();
        fq60 fq60Var = this.d;
        fq60Var.i2();
        if (fq60Var.U1()) {
            at60 at60Var = fq60Var.U;
            return at60Var.k.equals(at60Var.b) ? vi50.w(fq60Var.U.p) : fq60Var.j2();
        }
        fq60Var.i2();
        if (fq60Var.U.a.o()) {
            return fq60Var.W;
        }
        at60 at60Var2 = fq60Var.U;
        long j = 0;
        if (at60Var2.k.d != at60Var2.b.d) {
            return vi50.w(at60Var2.a.e(fq60Var.G1(), (nh40) fq60Var.c, 0L).j);
        }
        long j2 = at60Var2.p;
        if (fq60Var.U.k.b()) {
            at60 at60Var3 = fq60Var.U;
            tg40 tg40VarN = at60Var3.a.n(at60Var3.k.a, fq60Var.p);
            int i = fq60Var.U.k.b;
            tg40VarN.getClass();
            k740.b.a(i).getClass();
        } else {
            j = j2;
        }
        at60 at60Var4 = fq60Var.U;
        at60Var4.a.n(at60Var4.k.a, fq60Var.p);
        return vi50.w(j);
    }

    public final long W1() {
        this.e.h();
        return this.d.j2();
    }

    @Override // defpackage.x0
    public final int d() {
        this.e.h();
        return this.d.d();
    }

    @Override // defpackage.x0
    public final int f() {
        this.e.h();
        return this.d.f();
    }

    @Override // defpackage.x0
    public final int h() {
        this.e.h();
        return this.d.h();
    }
}
