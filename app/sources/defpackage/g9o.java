package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class g9o extends oao {
    public static final g9o d = new g9o(0, 2, 1);

    @Override // defpackage.oao
    public final void a(m13 m13Var, dr1 dr1Var, ekw ekwVar, i60 i60Var, pao paoVar) {
        rug rugVar = (rug) m13Var.d(1);
        int i = rugVar != null ? rugVar.a : 0;
        eg4 eg4Var = (eg4) m13Var.d(0);
        if (i > 0) {
            dr1Var = new ak3(dr1Var, i);
        }
        eg4Var.I(dr1Var, ekwVar, i60Var, paoVar != null ? new zxm(paoVar, ekwVar, (byte) 3) : null);
    }
}
