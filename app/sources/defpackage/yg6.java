package defpackage;

import android.graphics.Path;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class yg6 {
    public static final fzq a = fzq.O("ty", DateTokenConverter.CONVERTER_KEY);

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static xg6 a(vah vahVar, elj eljVar) {
        ib1 ib1Var;
        String strM;
        byte b;
        xg6 pm4Var;
        xg6 xwvVar;
        String strM2;
        xg6 zwvVar;
        String strM3;
        String strM4;
        vahVar.b();
        int iJ = 2;
        while (true) {
            ib1Var = null;
            xwvVar = null;
            strM4 = null;
            xwvVar = null;
            strM3 = null;
            strM2 = null;
            if (!vahVar.g()) {
                strM = null;
                break;
            }
            int iR = vahVar.r(a);
            if (iR == 0) {
                strM = vahVar.m();
                break;
            }
            if (iR != 1) {
                vahVar.w();
                vahVar.y();
            } else {
                iJ = vahVar.j();
            }
        }
        if (strM == null) {
            return null;
        }
        boolean zH = false;
        switch (strM.hashCode()) {
            case 3239:
                b = !strM.equals("el") ? (byte) -1 : (byte) 0;
                break;
            case 3270:
                b = !strM.equals("fl") ? (byte) -1 : (byte) 1;
                break;
            case 3295:
                b = !strM.equals("gf") ? (byte) -1 : (byte) 2;
                break;
            case 3307:
                b = !strM.equals("gr") ? (byte) -1 : (byte) 3;
                break;
            case 3308:
                b = !strM.equals("gs") ? (byte) -1 : (byte) 4;
                break;
            case 3488:
                b = !strM.equals("mm") ? (byte) -1 : (byte) 5;
                break;
            case 3633:
                b = !strM.equals("rc") ? (byte) -1 : (byte) 6;
                break;
            case 3634:
                b = !strM.equals("rd") ? (byte) -1 : (byte) 7;
                break;
            case 3646:
                b = !strM.equals("rp") ? (byte) -1 : (byte) 8;
                break;
            case 3669:
                b = !strM.equals("sh") ? (byte) -1 : (byte) 9;
                break;
            case 3679:
                b = !strM.equals("sr") ? (byte) -1 : (byte) 10;
                break;
            case 3681:
                b = !strM.equals("st") ? (byte) -1 : (byte) 11;
                break;
            case 3705:
                b = !strM.equals("tm") ? (byte) -1 : (byte) 12;
                break;
            case 3710:
                b = !strM.equals("tr") ? (byte) -1 : HttpConstants.CR;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                fzq fzqVar = qm4.a;
                boolean z = iJ == 3;
                String strM5 = null;
                rb1 rb1VarB = null;
                ib1 ib1VarQ0 = null;
                boolean zH2 = false;
                while (vahVar.g()) {
                    int iR2 = vahVar.r(qm4.a);
                    if (iR2 == 0) {
                        strM5 = vahVar.m();
                    } else if (iR2 == 1) {
                        rb1VarB = mb1.b(vahVar, eljVar);
                    } else if (iR2 == 2) {
                        ib1VarQ0 = bb20.q0(vahVar, eljVar);
                    } else if (iR2 == 3) {
                        zH2 = vahVar.h();
                    } else if (iR2 != 4) {
                        vahVar.w();
                        vahVar.y();
                    } else {
                        z = vahVar.j() == 3;
                    }
                }
                pm4Var = new pm4(strM5, rb1VarB, ib1VarQ0, z, zH2);
                xwvVar = pm4Var;
                break;
            case 1:
                fzq fzqVar2 = ywv.a;
                int iJ2 = 1;
                String strM6 = null;
                ib1 ib1VarM0 = null;
                boolean zH3 = false;
                boolean zH4 = false;
                while (vahVar.g()) {
                    int iR3 = vahVar.r(ywv.a);
                    if (iR3 == 0) {
                        strM6 = vahVar.m();
                    } else if (iR3 == 1) {
                        ib1VarM0 = bb20.m0(vahVar, eljVar);
                    } else if (iR3 == 2) {
                        ib1Var = bb20.p0(vahVar, eljVar);
                    } else if (iR3 == 3) {
                        zH3 = vahVar.h();
                    } else if (iR3 == 4) {
                        iJ2 = vahVar.j();
                    } else if (iR3 != 5) {
                        vahVar.w();
                        vahVar.y();
                    } else {
                        zH4 = vahVar.h();
                    }
                }
                if (ib1Var == null) {
                    ib1Var = new ib1(Collections.singletonList(new iih(100)), (byte) 1);
                }
                xwvVar = new xwv(strM6, zH3, iJ2 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, ib1VarM0, ib1Var, zH4);
                break;
            case 2:
                xwvVar = k3f.a(vahVar, eljVar);
                break;
            case 3:
                fzq fzqVar3 = axv.a;
                ArrayList arrayList = new ArrayList();
                while (vahVar.g()) {
                    int iR4 = vahVar.r(axv.a);
                    if (iR4 == 0) {
                        strM2 = vahVar.m();
                    } else if (iR4 == 1) {
                        zH = vahVar.h();
                    } else if (iR4 != 2) {
                        vahVar.y();
                    } else {
                        vahVar.a();
                        while (vahVar.g()) {
                            xg6 xg6VarA = a(vahVar, eljVar);
                            if (xg6VarA != null) {
                                arrayList.add(xg6VarA);
                            }
                        }
                        vahVar.c();
                    }
                }
                zwvVar = new zwv(strM2, arrayList, zH);
                xwvVar = zwvVar;
                break;
            case 4:
                xwvVar = v3f.a(vahVar, eljVar);
                break;
            case 5:
                fzq fzqVar4 = v0l.a;
                r0l r0lVarForId = null;
                while (vahVar.g()) {
                    int iR5 = vahVar.r(v0l.a);
                    if (iR5 == 0) {
                        strM3 = vahVar.m();
                    } else if (iR5 == 1) {
                        r0lVarForId = r0l.forId(vahVar.j());
                    } else if (iR5 != 2) {
                        vahVar.w();
                        vahVar.y();
                    } else {
                        zH = vahVar.h();
                    }
                }
                s0l s0lVar = new s0l(strM3, r0lVarForId, zH);
                eljVar.a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                xwvVar = s0lVar;
                break;
            case 6:
                fzq fzqVar5 = fjs.a;
                String strM7 = null;
                rb1 rb1VarB2 = null;
                ib1 ib1VarQ1 = null;
                jb1 jb1VarO0 = null;
                boolean zH5 = false;
                while (vahVar.g()) {
                    int iR6 = vahVar.r(fjs.a);
                    if (iR6 == 0) {
                        strM7 = vahVar.m();
                    } else if (iR6 == 1) {
                        rb1VarB2 = mb1.b(vahVar, eljVar);
                    } else if (iR6 == 2) {
                        ib1VarQ1 = bb20.q0(vahVar, eljVar);
                    } else if (iR6 == 3) {
                        jb1VarO0 = bb20.o0(vahVar, eljVar, true);
                    } else if (iR6 != 4) {
                        vahVar.y();
                    } else {
                        zH5 = vahVar.h();
                    }
                }
                pm4Var = new djs(strM7, rb1VarB2, ib1VarQ1, jb1VarO0, zH5);
                xwvVar = pm4Var;
                break;
            case 7:
                fzq fzqVar6 = vwt.a;
                String strM8 = null;
                jb1 jb1VarO1 = null;
                while (vahVar.g()) {
                    int iR7 = vahVar.r(vwt.a);
                    if (iR7 == 0) {
                        strM8 = vahVar.m();
                    } else if (iR7 == 1) {
                        jb1VarO1 = bb20.o0(vahVar, eljVar, true);
                    } else if (iR7 != 2) {
                        vahVar.y();
                    } else {
                        zH = vahVar.h();
                    }
                }
                if (!zH) {
                    xwvVar = new swt(strM8, jb1VarO1);
                }
                break;
            case 8:
                xwvVar = d3t.a(vahVar, eljVar);
                break;
            case 9:
                fzq fzqVar7 = mxv.a;
                ib1 ib1Var2 = null;
                int iJ3 = 0;
                boolean zH6 = false;
                while (vahVar.g()) {
                    int iR8 = vahVar.r(mxv.a);
                    if (iR8 == 0) {
                        strM4 = vahVar.m();
                    } else if (iR8 == 1) {
                        iJ3 = vahVar.j();
                    } else if (iR8 == 2) {
                        ib1Var2 = new ib1(lih.a(vahVar, eljVar, ib20.c(), wwv.b, false), (byte) 4);
                    } else if (iR8 != 3) {
                        vahVar.y();
                    } else {
                        zH6 = vahVar.h();
                    }
                }
                zwvVar = new lxv(strM4, iJ3, ib1Var2, zH6);
                xwvVar = zwvVar;
                break;
            case 10:
                xwvVar = cvq.a(vahVar, eljVar, iJ);
                break;
            case 11:
                fzq fzqVar8 = rxv.a;
                ArrayList arrayList2 = new ArrayList();
                float fI = 0.0f;
                ib1 ib1Var3 = null;
                oxv oxvVar = null;
                pxv pxvVar = null;
                String strM9 = null;
                jb1 jb1Var = null;
                ib1 ib1VarM1 = null;
                jb1 jb1VarO2 = null;
                boolean zH7 = false;
                while (vahVar.g()) {
                    switch (vahVar.r(rxv.a)) {
                        case 0:
                            strM9 = vahVar.m();
                            break;
                        case 1:
                            ib1VarM1 = bb20.m0(vahVar, eljVar);
                            break;
                        case 2:
                            jb1VarO2 = bb20.o0(vahVar, eljVar, true);
                            break;
                        case 3:
                            ib1Var3 = bb20.p0(vahVar, eljVar);
                            break;
                        case 4:
                            oxvVar = oxv.values()[vahVar.j() - 1];
                            break;
                        case 5:
                            pxvVar = pxv.values()[vahVar.j() - 1];
                            break;
                        case 6:
                            fI = (float) vahVar.i();
                            break;
                        case 7:
                            zH7 = vahVar.h();
                            break;
                        case 8:
                            vahVar.a();
                            while (vahVar.g()) {
                                vahVar.b();
                                String strM10 = null;
                                jb1 jb1VarO3 = null;
                                while (vahVar.g()) {
                                    int iR9 = vahVar.r(rxv.b);
                                    if (iR9 == 0) {
                                        strM10 = vahVar.m();
                                    } else if (iR9 != 1) {
                                        vahVar.w();
                                        vahVar.y();
                                    } else {
                                        jb1VarO3 = bb20.o0(vahVar, eljVar, true);
                                    }
                                }
                                vahVar.e();
                                strM10.getClass();
                                switch (strM10) {
                                    case "d":
                                    case "g":
                                        eljVar.o = true;
                                        arrayList2.add(jb1VarO3);
                                        break;
                                    case "o":
                                        jb1Var = jb1VarO3;
                                        break;
                                }
                            }
                            vahVar.c();
                            if (arrayList2.size() == 1) {
                                arrayList2.add((jb1) arrayList2.get(0));
                            }
                            break;
                        default:
                            vahVar.y();
                            break;
                    }
                }
                if (ib1Var3 == null) {
                    ib1Var3 = new ib1(Collections.singletonList(new iih(100)), (byte) 1);
                }
                ib1 ib1Var4 = ib1Var3;
                if (oxvVar == null) {
                    oxvVar = oxv.BUTT;
                }
                oxv oxvVar2 = oxvVar;
                if (pxvVar == null) {
                    pxvVar = pxv.MITER;
                }
                pm4Var = new qxv(strM9, jb1Var, arrayList2, ib1VarM1, ib1Var4, jb1VarO2, oxvVar2, pxvVar, fI, zH7);
                xwvVar = pm4Var;
                break;
            case 12:
                fzq fzqVar9 = txv.a;
                String strM11 = null;
                sxv sxvVarForId = null;
                jb1 jb1VarO4 = null;
                jb1 jb1VarO5 = null;
                jb1 jb1VarO6 = null;
                boolean zH8 = false;
                while (vahVar.g()) {
                    int iR10 = vahVar.r(txv.a);
                    if (iR10 == 0) {
                        jb1VarO4 = bb20.o0(vahVar, eljVar, false);
                    } else if (iR10 == 1) {
                        jb1VarO5 = bb20.o0(vahVar, eljVar, false);
                    } else if (iR10 == 2) {
                        jb1VarO6 = bb20.o0(vahVar, eljVar, false);
                    } else if (iR10 == 3) {
                        strM11 = vahVar.m();
                    } else if (iR10 == 4) {
                        sxvVarForId = sxv.forId(vahVar.j());
                    } else if (iR10 != 5) {
                        vahVar.y();
                    } else {
                        zH8 = vahVar.h();
                    }
                }
                pm4Var = new djs(strM11, sxvVarForId, jb1VarO4, jb1VarO5, jb1VarO6, zH8);
                xwvVar = pm4Var;
                break;
            case 13:
                xwvVar = qb1.c(vahVar, eljVar);
                break;
            default:
                ygj.b("Unknown shape type ".concat(strM));
                break;
        }
        while (vahVar.g()) {
            vahVar.y();
        }
        vahVar.e();
        return xwvVar;
    }
}
