package defpackage;

import android.graphics.Path;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k3f {
    public static final fzq a = fzq.O("nm", "g", "o", "t", "s", "e", "r", "hd");
    public static final fzq b = fzq.O("p", "k");

    public static i3f a(vah vahVar, elj eljVar) {
        ib1 ib1Var = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strM = null;
        w3f w3fVar = null;
        kb1 kb1Var = null;
        ib1 ib1VarQ0 = null;
        ib1 ib1VarQ1 = null;
        boolean zH = false;
        while (vahVar.g()) {
            switch (vahVar.r(a)) {
                case 0:
                    strM = vahVar.m();
                    break;
                case 1:
                    vahVar.b();
                    int iJ = -1;
                    while (vahVar.g()) {
                        int iR = vahVar.r(b);
                        if (iR == 0) {
                            iJ = vahVar.j();
                        } else if (iR != 1) {
                            vahVar.w();
                            vahVar.y();
                        } else {
                            kb1Var = new kb1(lih.a(vahVar, eljVar, 1.0f, new ad2(iJ, (byte) 3), false), (byte) 0);
                        }
                    }
                    vahVar.e();
                    break;
                case 2:
                    ib1Var = bb20.p0(vahVar, eljVar);
                    break;
                case 3:
                    w3fVar = vahVar.j() == 1 ? w3f.LINEAR : w3f.RADIAL;
                    break;
                case 4:
                    ib1VarQ0 = bb20.q0(vahVar, eljVar);
                    break;
                case 5:
                    ib1VarQ1 = bb20.q0(vahVar, eljVar);
                    break;
                case 6:
                    fillType = vahVar.j() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    zH = vahVar.h();
                    break;
                default:
                    vahVar.w();
                    vahVar.y();
                    break;
            }
        }
        if (ib1Var == null) {
            ib1Var = new ib1(Collections.singletonList(new iih(100)), (byte) 1);
        }
        return new i3f(strM, w3fVar, fillType, kb1Var, ib1Var, ib1VarQ0, ib1VarQ1, zH);
    }
}
