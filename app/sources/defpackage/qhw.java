package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qhw extends n7l implements suh {
    public float p;
    public float q;
    public float r;
    public float s;
    public boolean t;

    @Override // defpackage.suh
    public final int A0(ckj ckjVar, znk znkVar, int i) {
        long jC1 = c1(ckjVar);
        if (b96.e(jC1)) {
            return b96.g(jC1);
        }
        if (!this.t) {
            i = e96.g(i, jC1);
        }
        return e96.f(znkVar.B(i), jC1);
    }

    @Override // defpackage.suh
    public final int G(ckj ckjVar, znk znkVar, int i) {
        long jC1 = c1(ckjVar);
        if (b96.e(jC1)) {
            return b96.g(jC1);
        }
        if (!this.t) {
            i = e96.g(i, jC1);
        }
        return e96.f(znkVar.c(i), jC1);
    }

    @Override // defpackage.suh
    public final int O(ckj ckjVar, znk znkVar, int i) {
        long jC1 = c1(ckjVar);
        if (b96.f(jC1)) {
            return b96.h(jC1);
        }
        if (!this.t) {
            i = e96.f(i, jC1);
        }
        return e96.g(znkVar.G(i), jC1);
    }

    @Override // defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        int iJ;
        int iH;
        int i;
        int iG;
        long jA;
        long jC1 = c1(ookVar);
        if (this.t) {
            jA = e96.e(j, jC1);
        } else {
            if (Float.isNaN(this.p)) {
                iJ = b96.j(j);
                int iH2 = b96.h(jC1);
                if (iJ > iH2) {
                    iJ = iH2;
                }
            } else {
                iJ = b96.j(jC1);
            }
            if (Float.isNaN(this.r)) {
                iH = b96.h(j);
                int iJ2 = b96.j(jC1);
                if (iH < iJ2) {
                    iH = iJ2;
                }
            } else {
                iH = b96.h(jC1);
            }
            if (Float.isNaN(this.q)) {
                i = b96.i(j);
                int iG2 = b96.g(jC1);
                if (i > iG2) {
                    i = iG2;
                }
            } else {
                i = b96.i(jC1);
            }
            if (Float.isNaN(this.s)) {
                iG = b96.g(j);
                int i2 = b96.i(jC1);
                if (iG < i2) {
                    iG = i2;
                }
            } else {
                iG = b96.g(jC1);
            }
            jA = e96.a(iJ, iH, i, iG);
        }
        jdq jdqVarS = znkVar.S(jA);
        return ook.w0(ookVar, jdqVarS.b, jdqVarS.c, new n62(jdqVarS, (byte) 4));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    public final long c1(ook ookVar) {
        int iN;
        int iN2;
        int iN3;
        int i = 0;
        if (Float.isNaN(this.r)) {
            iN = Integer.MAX_VALUE;
        } else {
            iN = ookVar.N(this.r);
            if (iN < 0) {
                iN = 0;
            }
        }
        if (Float.isNaN(this.s)) {
            iN2 = Integer.MAX_VALUE;
        } else {
            iN2 = ookVar.N(this.s);
            if (iN2 < 0) {
                iN2 = 0;
            }
        }
        if (Float.isNaN(this.p)) {
            iN3 = 0;
        } else {
            iN3 = ookVar.N(this.p);
            if (iN3 < 0) {
                iN3 = 0;
            }
            if (iN3 > iN) {
                iN3 = iN;
            }
            if (iN3 == Integer.MAX_VALUE) {
                iN3 = 0;
            }
        }
        if (!Float.isNaN(this.q)) {
            int iN4 = ookVar.N(this.q);
            if (iN4 < 0) {
                iN4 = 0;
            }
            if (iN4 > iN2) {
                iN4 = iN2;
            }
            if (iN4 != Integer.MAX_VALUE) {
                i = iN4;
            }
        }
        return e96.a(iN3, iN, i, iN2);
    }

    @Override // defpackage.suh
    public final int g(ckj ckjVar, znk znkVar, int i) {
        long jC1 = c1(ckjVar);
        if (b96.f(jC1)) {
            return b96.h(jC1);
        }
        if (!this.t) {
            i = e96.f(i, jC1);
        }
        return e96.g(znkVar.M(i), jC1);
    }
}
