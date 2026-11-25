package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jyc extends n7l implements suh {
    public tg9 p;
    public float q;

    @Override // defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        int iJ;
        int iH;
        int iG;
        int i;
        if (!b96.d(j) || this.p == tg9.Vertical) {
            iJ = b96.j(j);
            iH = b96.h(j);
        } else {
            int iRound = Math.round(b96.h(j) * this.q);
            int iJ2 = b96.j(j);
            iJ = b96.h(j);
            if (iRound < iJ2) {
                iRound = iJ2;
            }
            if (iRound <= iJ) {
                iJ = iRound;
            }
            iH = iJ;
        }
        if (!b96.c(j) || this.p == tg9.Horizontal) {
            int i2 = b96.i(j);
            int iG2 = b96.g(j);
            iG = i2;
            i = iG2;
        } else {
            int iRound2 = Math.round(b96.g(j) * this.q);
            int i3 = b96.i(j);
            iG = b96.g(j);
            if (iRound2 < i3) {
                iRound2 = i3;
            }
            if (iRound2 <= iG) {
                iG = iRound2;
            }
            i = iG;
        }
        jdq jdqVarS = znkVar.S(e96.a(iJ, iH, iG, i));
        return ook.w0(ookVar, jdqVarS.b, jdqVarS.c, new n62(jdqVarS, (byte) 2));
    }
}
