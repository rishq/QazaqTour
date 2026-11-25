package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n01 extends bl20 {
    public final sg8 c;
    public final g1s d;

    public n01(uy0 uy0Var, sg8 sg8Var, io6 io6Var) {
        uy0Var.getClass();
        sg8Var.getClass();
        io6Var.getClass();
        this.c = sg8Var;
        ycd ycdVarG = p45.G(new qz(uy0Var.c, (byte) 1), io6Var);
        g1s g1sVar = sg8Var.b;
        ycd ycdVarV = j740.v(new nfd(ycdVarG, new qz(g1sVar, (byte) 2), new m01(3, null, (byte) 0)));
        mr4 mr4VarG = a930.G(this);
        t4x t4xVar = new t4x(5000L, Long.MAX_VALUE);
        p01 p01Var = p01.c;
        boolean z = g1sVar.b.getValue() == qg8.AnalyticsEvents;
        tfg tfgVar = p01Var.a;
        tfgVar.getClass();
        this.d = oo3.U(ycdVarV, mr4VarG, t4xVar, new p01(tfgVar, z));
    }
}
