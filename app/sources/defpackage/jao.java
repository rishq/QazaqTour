package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jao extends oao {
    public static final jao d = new jao(1, 0, 2);

    @Override // defpackage.oao
    public final void a(m13 m13Var, dr1 dr1Var, ekw ekwVar, i60 i60Var, pao paoVar) {
        int iC = m13Var.c(0);
        int i = ekwVar.v;
        int iV = ekwVar.V(ekwVar.u(i), ekwVar.b);
        int iF = ekwVar.f(ekwVar.u(i + 1), ekwVar.b);
        for (int iMax = Math.max(iV, iF - iC); iMax < iF; iMax++) {
            Object obj = ekwVar.c[ekwVar.g(iMax)];
            if (obj instanceof uxs) {
                i60Var.g((uxs) obj);
            } else if (obj instanceof f6s) {
                ((f6s) obj).c();
            }
        }
        if (iC <= 0) {
            wk5.a("Check failed");
        }
        int i2 = ekwVar.v;
        int iV2 = ekwVar.V(ekwVar.u(i2), ekwVar.b);
        int iF2 = ekwVar.f(ekwVar.u(i2 + 1), ekwVar.b) - iC;
        if (iF2 < iV2) {
            wk5.a("Check failed");
        }
        ekwVar.Q(iF2, iC, i2);
        int i3 = ekwVar.i;
        if (i3 >= iV2) {
            ekwVar.i = i3 - iC;
        }
    }
}
