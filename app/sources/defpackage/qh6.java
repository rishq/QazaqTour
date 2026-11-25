package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qh6 extends n7l implements xr9, suh {
    public b2p p;
    public zy q;
    public zh6 r;
    public float s;

    @Override // defpackage.suh
    public final int A0(ckj ckjVar, znk znkVar, int i) {
        if (this.p.g() == 9205357640488583168L) {
            return znkVar.B(i);
        }
        int iB = znkVar.B(b96.h(d1(e96.b(0, i, 0, 0, 13))));
        return Math.max(gmk.b(bhw.c(c1(o41.b(i, iB)))), iB);
    }

    @Override // defpackage.suh
    public final int G(ckj ckjVar, znk znkVar, int i) {
        if (this.p.g() == 9205357640488583168L) {
            return znkVar.c(i);
        }
        int iC = znkVar.c(b96.h(d1(e96.b(0, i, 0, 0, 13))));
        return Math.max(gmk.b(bhw.c(c1(o41.b(i, iC)))), iC);
    }

    @Override // defpackage.suh
    public final int O(ckj ckjVar, znk znkVar, int i) {
        if (this.p.g() == 9205357640488583168L) {
            return znkVar.G(i);
        }
        int iG = znkVar.G(b96.g(d1(e96.b(0, 0, 0, i, 7))));
        return Math.max(gmk.b(bhw.e(c1(o41.b(iG, i)))), iG);
    }

    @Override // defpackage.n7l
    public final boolean R0() {
        return false;
    }

    @Override // defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        jdq jdqVarS = znkVar.S(d1(j));
        return ook.w0(ookVar, jdqVarS.b, jdqVarS.c, new c53(jdqVarS, (byte) 3));
    }

    public final long c1(long j) {
        if (bhw.f(j)) {
            return 0L;
        }
        long jG = this.p.g();
        if (jG != 9205357640488583168L) {
            float fE = bhw.e(jG);
            if (Float.isInfinite(fE) || Float.isNaN(fE)) {
                fE = bhw.e(j);
            }
            float fC = bhw.c(jG);
            if (Float.isInfinite(fC) || Float.isNaN(fC)) {
                fC = bhw.c(j);
            }
            long jB = o41.b(fE, fC);
            long jA = this.r.a(jB, j);
            float fA = fuu.a(jA);
            if (!Float.isInfinite(fA) && !Float.isNaN(fA)) {
                float fB = fuu.b(jA);
                if (!Float.isInfinite(fB) && !Float.isNaN(fB)) {
                    return yg8.c0(jB, jA);
                }
            }
        }
        return j;
    }

    public final long d1(long j) {
        float fJ;
        int i;
        float fC;
        boolean zF = b96.f(j);
        boolean zE = b96.e(j);
        if (!zF || !zE) {
            boolean z = b96.d(j) && b96.c(j);
            long jG = this.p.g();
            if (jG != 9205357640488583168L) {
                if (!z || (!zF && !zE)) {
                    float fE = bhw.e(jG);
                    float fC2 = bhw.c(jG);
                    if (Float.isInfinite(fE) || Float.isNaN(fE)) {
                        fJ = b96.j(j);
                    } else {
                        b2s b2sVar = kb20.b;
                        fJ = ixr.c(fE, b96.j(j), b96.h(j));
                    }
                    if (Float.isInfinite(fC2) || Float.isNaN(fC2)) {
                        i = b96.i(j);
                    } else {
                        b2s b2sVar2 = kb20.b;
                        fC = ixr.c(fC2, b96.i(j), b96.g(j));
                    }
                    long jC1 = c1(o41.b(fJ, fC));
                    return b96.a(j, e96.g(gmk.b(bhw.e(jC1)), j), 0, e96.f(gmk.b(bhw.c(jC1)), j), 0, 10);
                }
                fJ = b96.h(j);
                i = b96.g(j);
                fC = i;
                long jC2 = c1(o41.b(fJ, fC));
                return b96.a(j, e96.g(gmk.b(bhw.e(jC2)), j), 0, e96.f(gmk.b(bhw.c(jC2)), j), 0, 10);
            }
            if (z) {
                return b96.a(j, b96.h(j), 0, b96.g(j), 0, 10);
            }
        }
        return j;
    }

    @Override // defpackage.xr9
    public final void f(dvh dvhVar) {
        m74 m74Var = dvhVar.b;
        long jC1 = c1(m74Var.e());
        zy zyVar = this.q;
        b2s b2sVar = kb20.b;
        long jC = bb20.c(gmk.b(bhw.e(jC1)), gmk.b(bhw.c(jC1)));
        long jE = m74Var.e();
        long jA = zyVar.a(jC, bb20.c(gmk.b(bhw.e(jE)), gmk.b(bhw.c(jE))), dvhVar.getLayoutDirection());
        float f = (int) (jA >> 32);
        float f2 = (int) (jA & 4294967295L);
        ((s0f) m74Var.c.b).C(f, f2);
        this.p.e(dvhVar, jC1, this.s, null);
        ((s0f) m74Var.c.b).C(-f, -f2);
        dvhVar.a();
    }

    @Override // defpackage.suh
    public final int g(ckj ckjVar, znk znkVar, int i) {
        if (this.p.g() == 9205357640488583168L) {
            return znkVar.M(i);
        }
        int iM = znkVar.M(b96.g(d1(e96.b(0, 0, 0, i, 7))));
        return Math.max(gmk.b(bhw.e(c1(o41.b(iM, i)))), iM);
    }
}
