package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i9o extends oao {
    public static final i9o d = new i9o(0, 4, 1);

    @Override // defpackage.oao
    public final void a(m13 m13Var, dr1 dr1Var, ekw ekwVar, i60 i60Var, pao paoVar) {
        ecl eclVar = (ecl) m13Var.d(2);
        ecl eclVar2 = (ecl) m13Var.d(3);
        wl5 wl5Var = (wl5) m13Var.d(1);
        dcl dclVarP = (dcl) m13Var.d(0);
        if (dclVarP == null && (dclVarP = wl5Var.p(eclVar)) == null) {
            wk5.b("Could not resolve state for movable content");
            lr6.f();
            return;
        }
        bkw bkwVarA = dkw.a(dclVarP.a);
        if (ekwVar.n > 0 || ekwVar.x(ekwVar.t + 1) != 1) {
            wk5.a("Check failed");
        }
        int i = ekwVar.t;
        int i2 = ekwVar.i;
        int i3 = ekwVar.j;
        ekwVar.a(1);
        ekwVar.X();
        ekwVar.d();
        ekw ekwVarX = bkwVarA.x();
        try {
            List listL = syi.L(ekwVarX, 2, ekwVar, false, true, true);
            ekwVarX.e(true);
            ekwVar.j();
            ekwVar.i();
            ekwVar.t = i;
            ekwVar.i = i2;
            ekwVar.j = i3;
            cm5 cm5Var = eclVar2.c;
            List list = listL;
            if (list.isEmpty()) {
                return;
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                Object objU = ekwVar.U((rce) listL.get(i4));
                f6s f6sVar = objU instanceof f6s ? (f6s) objU : null;
                if (f6sVar != null) {
                    f6sVar.a = cm5Var;
                }
            }
        } catch (Throwable th) {
            ekwVarX.e(false);
            throw th;
        }
    }
}
