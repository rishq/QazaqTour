package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y3p extends n7l implements suh {
    public float p;
    public w5x q;

    @Override // defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        w5x w5xVar = this.q;
        int iRound = (w5xVar == null || ((Number) w5xVar.getValue()).intValue() == Integer.MAX_VALUE) ? Integer.MAX_VALUE : Math.round(((Number) w5xVar.getValue()).floatValue() * this.p);
        int iJ = iRound != Integer.MAX_VALUE ? iRound : b96.j(j);
        int i = b96.i(j);
        if (iRound == Integer.MAX_VALUE) {
            iRound = b96.h(j);
        }
        jdq jdqVarS = znkVar.S(e96.a(iJ, iRound, i, b96.g(j)));
        return ook.w0(ookVar, jdqVarS.b, jdqVarS.c, new c53(jdqVarS, (byte) 19));
    }
}
