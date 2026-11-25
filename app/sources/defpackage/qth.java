package defpackage;

import android.graphics.Color;
import android.view.animation.Interpolator;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class qth {
    public static final fzq a = fzq.O("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd", "ao", "bm");
    public static final fzq b = fzq.O(DateTokenConverter.CONVERTER_KEY, "a");
    public static final fzq c = fzq.O("ty", "nm");

    public static rrh a(vah vahVar, elj eljVar) {
        float f;
        boolean z;
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        prh prhVar = prh.NONE;
        hnh hnhVar = hnh.NORMAL;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        vahVar.b();
        boolean z2 = false;
        prh prhVar2 = prhVar;
        hnh hnhVar2 = hnhVar;
        float fI = 0.0f;
        float fI2 = 0.0f;
        float fI3 = 0.0f;
        float fI4 = 0.0f;
        float fI5 = 0.0f;
        String strM = null;
        kb1 kb1Var = null;
        zk60 zk60VarA = null;
        jb1 jb1VarO0 = null;
        xp30 xp30VarA = null;
        zt9 zt9VarA = null;
        long j = 0;
        int iC = 0;
        int iC2 = 0;
        int color = 0;
        boolean zH = false;
        long j2 = -1;
        float fI6 = 1.0f;
        String strM2 = "UNSET";
        String strM3 = null;
        pb1 pb1Var = null;
        orh orhVar = null;
        boolean z3 = false;
        while (vahVar.g()) {
            switch (vahVar.r(a)) {
                case 0:
                    f = fI6;
                    strM2 = vahVar.m();
                    fI6 = f;
                    break;
                case 1:
                    f = fI6;
                    j = vahVar.j();
                    fI6 = f;
                    break;
                case 2:
                    f = fI6;
                    strM = vahVar.m();
                    fI6 = f;
                    break;
                case 3:
                    f = fI6;
                    z = z2;
                    int iJ = vahVar.j();
                    orhVar = orh.UNKNOWN;
                    if (iJ < orhVar.ordinal()) {
                        orhVar = orh.values()[iJ];
                    }
                    z2 = z;
                    fI6 = f;
                    break;
                case 4:
                    f = fI6;
                    j2 = vahVar.j();
                    fI6 = f;
                    break;
                case 5:
                    f = fI6;
                    iC = (int) (ib20.c() * vahVar.j());
                    fI6 = f;
                    break;
                case 6:
                    f = fI6;
                    iC2 = (int) (ib20.c() * vahVar.j());
                    fI6 = f;
                    break;
                case 7:
                    f = fI6;
                    color = Color.parseColor(vahVar.m());
                    fI6 = f;
                    break;
                case 8:
                    f = fI6;
                    pb1Var = qb1.c(vahVar, eljVar);
                    fI6 = f;
                    break;
                case 9:
                    f = fI6;
                    z = z2;
                    int iJ2 = vahVar.j();
                    if (iJ2 >= prh.values().length) {
                        eljVar.a("Unsupported matte type: " + iJ2);
                    } else {
                        prhVar2 = prh.values()[iJ2];
                        int i = pth.a[prhVar2.ordinal()];
                        if (i == 1) {
                            eljVar.a("Unsupported matte type: Luma");
                        } else if (i == 2) {
                            eljVar.a("Unsupported matte type: Luma Inverted");
                        }
                        eljVar.p++;
                    }
                    z2 = z;
                    fI6 = f;
                    break;
                case 10:
                    f = fI6;
                    z = z2;
                    vahVar.a();
                    while (vahVar.g()) {
                        arrayList.add(szi.T(vahVar, eljVar));
                    }
                    eljVar.p += arrayList.size();
                    vahVar.c();
                    z2 = z;
                    fI6 = f;
                    break;
                case 11:
                    f = fI6;
                    z = z2;
                    vahVar.a();
                    while (vahVar.g()) {
                        xg6 xg6VarA = yg6.a(vahVar, eljVar);
                        if (xg6VarA != null) {
                            arrayList2.add(xg6VarA);
                        }
                    }
                    vahVar.c();
                    z2 = z;
                    fI6 = f;
                    break;
                case 12:
                    f = fI6;
                    vahVar.b();
                    while (vahVar.g()) {
                        int iR = vahVar.r(b);
                        if (iR == 0) {
                            kb1Var = new kb1(lih.a(vahVar, eljVar, ib20.c(), vk9.b, false), (byte) 1);
                        } else if (iR != 1) {
                            vahVar.w();
                            vahVar.y();
                        } else {
                            vahVar.a();
                            if (vahVar.g()) {
                                zk60VarA = ob1.a(vahVar, eljVar);
                            }
                            while (vahVar.g()) {
                                vahVar.y();
                            }
                            vahVar.c();
                        }
                    }
                    z = false;
                    vahVar.e();
                    z2 = z;
                    fI6 = f;
                    break;
                case 13:
                    vahVar.a();
                    ArrayList arrayList3 = new ArrayList();
                    while (vahVar.g()) {
                        vahVar.b();
                        while (vahVar.g()) {
                            int iR2 = vahVar.r(c);
                            if (iR2 == 0) {
                                int iJ3 = vahVar.j();
                                if (iJ3 == 29) {
                                    xp30VarA = mf3.a(vahVar, eljVar);
                                } else if (iJ3 == 25) {
                                    zt9VarA = new au9().a(vahVar, eljVar);
                                }
                            } else if (iR2 != 1) {
                                vahVar.w();
                                vahVar.y();
                            } else {
                                arrayList3.add(vahVar.m());
                            }
                        }
                        vahVar.e();
                    }
                    vahVar.c();
                    eljVar.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    fI6 = fI6;
                    z2 = false;
                    break;
                case 14:
                    fI6 = (float) vahVar.i();
                    z2 = false;
                    break;
                case 15:
                    fI5 = (float) vahVar.i();
                    z2 = false;
                    break;
                case 16:
                    fI3 = (float) (vahVar.i() * ((double) ib20.c()));
                    fI6 = fI6;
                    z2 = false;
                    break;
                case 17:
                    fI4 = (float) (vahVar.i() * ((double) ib20.c()));
                    fI6 = fI6;
                    z2 = false;
                    break;
                case 18:
                    fI = (float) vahVar.i();
                    break;
                case 19:
                    fI2 = (float) vahVar.i();
                    break;
                case 20:
                    jb1VarO0 = bb20.o0(vahVar, eljVar, z2);
                    break;
                case 21:
                    strM3 = vahVar.m();
                    break;
                case 22:
                    zH = vahVar.h();
                    break;
                case 23:
                    z3 = vahVar.j() != 1 ? z2 : true;
                    break;
                case 24:
                    int iJ4 = vahVar.j();
                    if (iJ4 < hnh.values().length) {
                        hnhVar2 = hnh.values()[iJ4];
                    } else {
                        eljVar.a("Unsupported Blend Mode: " + iJ4);
                        hnhVar2 = hnh.NORMAL;
                    }
                    break;
                default:
                    vahVar.w();
                    vahVar.y();
                    f = fI6;
                    z = z2;
                    z2 = z;
                    fI6 = f;
                    break;
            }
        }
        float f2 = fI6;
        vahVar.e();
        ArrayList arrayList4 = new ArrayList();
        if (fI > 0.0f) {
            arrayList4.add(new iih(eljVar, fValueOf, fValueOf, (Interpolator) null, 0.0f, Float.valueOf(fI)));
        }
        if (fI2 <= 0.0f) {
            fI2 = eljVar.m;
        }
        arrayList4.add(new iih(eljVar, fValueOf2, fValueOf2, (Interpolator) null, fI, Float.valueOf(fI2)));
        arrayList4.add(new iih(eljVar, fValueOf, fValueOf, (Interpolator) null, fI2, Float.valueOf(Float.MAX_VALUE)));
        if (strM2.endsWith(".ai") || "ai".equals(strM3)) {
            eljVar.a("Convert your Illustrator layers to shape layers.");
        }
        if (z3 != 0) {
            if (pb1Var == null) {
                pb1Var = new pb1();
            }
            pb1Var.m = z3;
        }
        return new rrh(arrayList2, eljVar, strM2, j, orhVar, j2, strM, arrayList, pb1Var, iC, iC2, color, f2, fI5, fI3, fI4, kb1Var, zk60VarA, arrayList4, prhVar2, jb1VarO0, zH, xp30VarA, zt9VarA, hnhVar2);
    }
}
