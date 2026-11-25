package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v3f {
    public static final fzq a = fzq.O("nm", "g", "o", "t", "s", "e", "w", "lc", "lj", "ml", "hd", DateTokenConverter.CONVERTER_KEY);
    public static final fzq b = fzq.O("p", "k");
    public static final fzq c = fzq.O("n", "v");

    public static t3f a(vah vahVar, elj eljVar) {
        w3f w3fVar;
        ib1 ib1Var;
        String str;
        ArrayList arrayList = new ArrayList();
        w3f w3fVar2 = null;
        String strM = null;
        kb1 kb1Var = null;
        ib1 ib1VarQ0 = null;
        ib1 ib1VarQ1 = null;
        jb1 jb1VarO0 = null;
        oxv oxvVar = null;
        pxv pxvVar = null;
        jb1 jb1Var = null;
        float fI = 0.0f;
        boolean zH = false;
        ib1 ib1VarP0 = null;
        while (vahVar.g()) {
            switch (vahVar.r(a)) {
                case 0:
                    strM = vahVar.m();
                    w3fVar2 = w3fVar2;
                    break;
                case 1:
                    w3fVar = w3fVar2;
                    ib1Var = ib1VarP0;
                    str = strM;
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
                    w3fVar2 = w3fVar;
                    ib1VarP0 = ib1Var;
                    strM = str;
                    break;
                case 2:
                    ib1VarP0 = bb20.p0(vahVar, eljVar);
                    break;
                case 3:
                    ib1Var = ib1VarP0;
                    str = strM;
                    w3fVar2 = vahVar.j() == 1 ? w3f.LINEAR : w3f.RADIAL;
                    ib1VarP0 = ib1Var;
                    strM = str;
                    break;
                case 4:
                    ib1VarQ0 = bb20.q0(vahVar, eljVar);
                    break;
                case 5:
                    ib1VarQ1 = bb20.q0(vahVar, eljVar);
                    break;
                case 6:
                    str = strM;
                    jb1VarO0 = bb20.o0(vahVar, eljVar, true);
                    strM = str;
                    break;
                case 7:
                    w3fVar = w3fVar2;
                    ib1Var = ib1VarP0;
                    str = strM;
                    oxvVar = oxv.values()[vahVar.j() - 1];
                    w3fVar2 = w3fVar;
                    ib1VarP0 = ib1Var;
                    strM = str;
                    break;
                case 8:
                    w3fVar = w3fVar2;
                    ib1Var = ib1VarP0;
                    str = strM;
                    pxvVar = pxv.values()[vahVar.j() - 1];
                    w3fVar2 = w3fVar;
                    ib1VarP0 = ib1Var;
                    strM = str;
                    break;
                case 9:
                    fI = (float) vahVar.i();
                    w3fVar2 = w3fVar2;
                    ib1VarP0 = ib1VarP0;
                    break;
                case 10:
                    zH = vahVar.h();
                    break;
                case 11:
                    vahVar.a();
                    while (vahVar.g()) {
                        vahVar.b();
                        w3f w3fVar3 = w3fVar2;
                        jb1 jb1VarO1 = null;
                        String strM2 = null;
                        while (vahVar.g()) {
                            ib1VarP0 = ib1VarP0;
                            int iR2 = vahVar.r(c);
                            if (iR2 != 0) {
                                String str2 = strM;
                                if (iR2 != 1) {
                                    vahVar.w();
                                    vahVar.y();
                                } else {
                                    jb1VarO1 = bb20.o0(vahVar, eljVar, true);
                                }
                                strM = str2;
                            } else {
                                strM2 = vahVar.m();
                            }
                        }
                        ib1 ib1Var2 = ib1VarP0;
                        String str3 = strM;
                        vahVar.e();
                        if (strM2.equals("o")) {
                            jb1Var = jb1VarO1;
                        } else {
                            if (strM2.equals(DateTokenConverter.CONVERTER_KEY) || strM2.equals("g")) {
                                eljVar.o = true;
                                arrayList.add(jb1VarO1);
                            }
                            w3fVar2 = w3fVar3;
                            ib1VarP0 = ib1Var2;
                            strM = str3;
                        }
                        w3fVar2 = w3fVar3;
                        ib1VarP0 = ib1Var2;
                        strM = str3;
                    }
                    w3fVar = w3fVar2;
                    ib1Var = ib1VarP0;
                    str = strM;
                    vahVar.c();
                    if (arrayList.size() == 1) {
                        arrayList.add((jb1) arrayList.get(0));
                    }
                    w3fVar2 = w3fVar;
                    ib1VarP0 = ib1Var;
                    strM = str;
                    break;
                default:
                    vahVar.w();
                    vahVar.y();
                    break;
            }
        }
        ib1 ib1Var3 = ib1VarP0;
        return new t3f(strM, w3fVar2, kb1Var, ib1Var3 == null ? new ib1(Collections.singletonList(new iih(100)), (byte) 1) : ib1Var3, ib1VarQ0, ib1VarQ1, jb1VarO0, oxvVar, pxvVar, fI, arrayList, jb1Var, zH);
    }
}
