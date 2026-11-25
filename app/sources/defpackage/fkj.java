package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fkj implements guh {
    public final ekj b;

    public fkj(ekj ekjVar) {
        this.b = ekjVar;
    }

    @Override // defpackage.guh
    public final zis A(guh guhVar, boolean z) {
        return this.b.p.A(guhVar, z);
    }

    @Override // defpackage.guh
    public final long C(long j) {
        return this.b.p.C(z1o.i(j, a()));
    }

    @Override // defpackage.guh
    public final void F(float[] fArr) {
        this.b.p.F(fArr);
    }

    @Override // defpackage.guh
    public final long O(long j) {
        return this.b.p.O(z1o.i(0L, a()));
    }

    @Override // defpackage.guh
    public final guh T() {
        ekj ekjVarG1;
        if (!h()) {
            gmg.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        w4n w4nVar = ((w4n) this.b.p.p.G.e).r;
        if (w4nVar == null || (ekjVarG1 = w4nVar.g1()) == null) {
            return null;
        }
        return ekjVarG1.s;
    }

    @Override // defpackage.guh
    public final long V(long j) {
        return this.b.p.V(z1o.i(j, a()));
    }

    public final long a() {
        ekj ekjVar = this.b;
        ekj ekjVarY = swi.y(ekjVar);
        return z1o.h(y(ekjVarY.s, 0L), ekjVar.p.y(ekjVarY.p, 0L));
    }

    @Override // defpackage.guh
    public final void f(guh guhVar, float[] fArr) {
        this.b.p.f(guhVar, fArr);
    }

    @Override // defpackage.guh
    public final long g() {
        ekj ekjVar = this.b;
        return (((long) ekjVar.b) << 32) | (((long) ekjVar.c) & 4294967295L);
    }

    @Override // defpackage.guh
    public final boolean h() {
        return this.b.p.i1().o;
    }

    @Override // defpackage.guh
    public final long n(long j) {
        return z1o.i(this.b.p.n(j), a());
    }

    @Override // defpackage.guh
    public final long w(guh guhVar, long j) {
        return y(guhVar, j);
    }

    @Override // defpackage.guh
    public final long x(long j) {
        return z1o.i(this.b.p.x(j), a());
    }

    @Override // defpackage.guh
    public final long y(guh guhVar, long j) {
        boolean z = guhVar instanceof fkj;
        ekj ekjVar = this.b;
        if (!z) {
            ekj ekjVarY = swi.y(ekjVar);
            w4n w4nVar = ekjVarY.p;
            long jY = y(ekjVarY.s, j);
            long j2 = ekjVarY.q;
            long jH = z1o.h(jY, (4294967295L & ((long) Float.floatToRawIntBits((int) (j2 & 4294967295L)))) | (Float.floatToRawIntBits((int) (j2 >> 32)) << 32));
            if (!w4nVar.i1().o) {
                gmg.b("LayoutCoordinate operations are only valid when isAttached is true");
            }
            w4nVar.r1();
            w4n w4nVar2 = w4nVar.r;
            if (w4nVar2 != null) {
                w4nVar = w4nVar2;
            }
            return z1o.i(jH, w4nVar.y(guhVar, 0L));
        }
        ekj ekjVar2 = ((fkj) guhVar).b;
        w4n w4nVar3 = ekjVar2.p;
        w4nVar3.r1();
        ekj ekjVarG1 = ekjVar.p.e1(w4nVar3).g1();
        if (ekjVarG1 != null) {
            long jC = mug.c(mug.d(ekjVar2.Z0(ekjVarG1, false), szr.P(j)), ekjVar.Z0(ekjVarG1, false));
            return (((long) Float.floatToRawIntBits((int) (jC >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jC & 4294967295L))) & 4294967295L);
        }
        ekj ekjVarY2 = swi.y(ekjVar2);
        long jD = mug.d(mug.d(ekjVar2.Z0(ekjVarY2, false), ekjVarY2.q), szr.P(j));
        ekj ekjVarY3 = swi.y(ekjVar);
        long jC2 = mug.c(jD, mug.d(ekjVar.Z0(ekjVarY3, false), ekjVarY3.q));
        long jFloatToRawIntBits = Float.floatToRawIntBits((int) (jC2 >> 32));
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits((int) (jC2 & 4294967295L))) & 4294967295L;
        w4n w4nVar4 = ekjVarY3.p.r;
        w4nVar4.getClass();
        w4n w4nVar5 = ekjVarY2.p.r;
        w4nVar5.getClass();
        return w4nVar4.y(w4nVar5, jFloatToRawIntBits2 | (jFloatToRawIntBits << 32));
    }
}
