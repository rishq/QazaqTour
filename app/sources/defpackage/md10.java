package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class md10 extends n7l implements suh {
    public float p;
    public float q;

    @Override // defpackage.suh
    public final int A0(ckj ckjVar, znk znkVar, int i) {
        int iB = znkVar.B(i);
        int iN = !Float.isNaN(this.q) ? ckjVar.N(this.q) : 0;
        return iB < iN ? iN : iB;
    }

    @Override // defpackage.suh
    public final int G(ckj ckjVar, znk znkVar, int i) {
        int iC = znkVar.c(i);
        int iN = !Float.isNaN(this.q) ? ckjVar.N(this.q) : 0;
        return iC < iN ? iN : iC;
    }

    @Override // defpackage.suh
    public final int O(ckj ckjVar, znk znkVar, int i) {
        int iG = znkVar.G(i);
        int iN = !Float.isNaN(this.p) ? ckjVar.N(this.p) : 0;
        return iG < iN ? iN : iG;
    }

    @Override // defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        int iJ;
        int i;
        if (Float.isNaN(this.p) || b96.j(j) != 0) {
            iJ = b96.j(j);
        } else {
            int iN = ookVar.N(this.p);
            iJ = b96.h(j);
            if (iN < 0) {
                iN = 0;
            }
            if (iN <= iJ) {
                iJ = iN;
            }
        }
        int iH = b96.h(j);
        if (Float.isNaN(this.q) || b96.i(j) != 0) {
            i = b96.i(j);
        } else {
            int iN2 = ookVar.N(this.q);
            i = b96.g(j);
            int i2 = iN2 >= 0 ? iN2 : 0;
            if (i2 <= i) {
                i = i2;
            }
        }
        jdq jdqVarS = znkVar.S(e96.a(iJ, iH, i, b96.g(j)));
        return ook.w0(ookVar, jdqVarS.b, jdqVarS.c, new n62(jdqVarS, (byte) 6));
    }

    @Override // defpackage.suh
    public final int g(ckj ckjVar, znk znkVar, int i) {
        int iM = znkVar.M(i);
        int iN = !Float.isNaN(this.p) ? ckjVar.N(this.p) : 0;
        return iM < iN ? iN : iM;
    }
}
