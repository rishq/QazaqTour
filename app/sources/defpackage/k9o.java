package defpackage;

import io.netty.util.internal.shaded.org.jctools.util.Pow2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k9o extends oao {
    public static final k9o d = new k9o(0, 2, 1);

    @Override // defpackage.oao
    public final void a(m13 m13Var, dr1 dr1Var, ekw ekwVar, i60 i60Var, pao paoVar) {
        int i;
        rug rugVar = (rug) m13Var.d(0);
        int iC = ekwVar.c((rce) m13Var.d(1));
        if (ekwVar.t >= iC) {
            wk5.a("Check failed");
        }
        t2j.W(ekwVar, dr1Var, iC);
        int i2 = ekwVar.t;
        int iL = ekwVar.v;
        while (iL >= 0 && !ekwVar.C(iL)) {
            iL = ekwVar.L(iL, ekwVar.b);
        }
        int iX = iL + 1;
        int iS = 0;
        while (iX < i2) {
            if (ekwVar.z(i2, iX)) {
                if (ekwVar.C(iX)) {
                    iS = 0;
                }
                iX++;
            } else {
                iS += ekwVar.C(iX) ? 1 : ekwVar.J(iX);
                iX += ekwVar.x(iX);
            }
        }
        while (true) {
            i = ekwVar.t;
            if (i >= iC) {
                break;
            }
            if (ekwVar.z(iC, i)) {
                int i3 = ekwVar.t;
                if (i3 < ekwVar.u && (ekwVar.b[(ekwVar.u(i3) * 5) + 1] & Pow2.MAX_POW2) != 0) {
                    dr1Var.l(ekwVar.I(ekwVar.t));
                    iS = 0;
                }
                ekwVar.X();
            } else {
                iS += ekwVar.S();
            }
        }
        if (i != iC) {
            wk5.a("Check failed");
        }
        rugVar.a = iS;
    }
}
