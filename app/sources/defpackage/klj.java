package defpackage;

import android.graphics.Rect;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class klj {
    public static final fzq a = fzq.O("w", "h", "ip", "op", "fr", "v", RtspHeaders.Values.LAYERS, "assets", "fonts", "chars", "markers");
    public static final fzq b = fzq.O("id", RtspHeaders.Values.LAYERS, "w", "h", "p", "u");
    public static final fzq c = fzq.O("list");
    public static final fzq d = fzq.O("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0047. Please report as an issue. */
    public static elj a(vah vahVar) {
        float f;
        int i;
        float f2;
        HashMap map;
        HashMap map2;
        ArrayList arrayList;
        float f3;
        float fC = ib20.c();
        qjj qjjVar = new qjj((Object) null);
        ArrayList arrayList2 = new ArrayList();
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        HashMap map5 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        yvw yvwVar = new yvw(0);
        elj eljVar = new elj();
        vahVar.b();
        int i3 = 0;
        int i4 = 0;
        float fI = 0.0f;
        float fI2 = 0.0f;
        float fI3 = 0.0f;
        while (vahVar.g()) {
            i2 = i2;
            switch (vahVar.r(a)) {
                case 0:
                    i3 = (int) vahVar.i();
                    i4 = i4;
                    arrayList3 = arrayList3;
                    break;
                case 1:
                    arrayList3 = arrayList3;
                    i4 = (int) vahVar.i();
                    fI2 = fI2;
                    arrayList3 = arrayList3;
                    break;
                case 2:
                    fI2 = (float) vahVar.i();
                    i4 = i4;
                    arrayList3 = arrayList3;
                    break;
                case 3:
                    f = fC;
                    arrayList3 = arrayList3;
                    i = i4;
                    f2 = fI2;
                    map = map5;
                    fI = ((float) vahVar.i()) - 0.01f;
                    fI2 = f2;
                    map5 = map;
                    i2 = i2;
                    i4 = i;
                    arrayList3 = arrayList3;
                    fC = f;
                    break;
                case 4:
                    f = fC;
                    arrayList3 = arrayList3;
                    i = i4;
                    fI3 = (float) vahVar.i();
                    fI2 = fI2;
                    i2 = i2;
                    i4 = i;
                    arrayList3 = arrayList3;
                    fC = f;
                    break;
                case 5:
                    f = fC;
                    arrayList3 = arrayList3;
                    i = i4;
                    f2 = fI2;
                    map = map5;
                    String[] strArrSplit = vahVar.m().split("\\.");
                    int i5 = Integer.parseInt(strArrSplit[i2]);
                    int i6 = Integer.parseInt(strArrSplit[1]);
                    int i7 = Integer.parseInt(strArrSplit[2]);
                    if (i5 < 4 || (i5 <= 4 && (i6 < 4 || (i6 <= 4 && i7 < 0)))) {
                        eljVar.a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    fI2 = f2;
                    map5 = map;
                    i2 = i2;
                    i4 = i;
                    arrayList3 = arrayList3;
                    fC = f;
                    break;
                case 6:
                    f = fC;
                    arrayList3 = arrayList3;
                    i = i4;
                    f2 = fI2;
                    HashMap map6 = map5;
                    vahVar.a();
                    int i8 = i2;
                    while (vahVar.g()) {
                        rrh rrhVarA = qth.a(vahVar, eljVar);
                        if (rrhVarA.e == orh.IMAGE) {
                            i8++;
                        }
                        arrayList2.add(rrhVarA);
                        HashMap map7 = map6;
                        qjjVar.g(rrhVarA.d, rrhVarA);
                        if (i8 > 4) {
                            ygj.b("You have " + i8 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                        }
                        map6 = map7;
                    }
                    map = map6;
                    vahVar.c();
                    fI2 = f2;
                    map5 = map;
                    i2 = i2;
                    i4 = i;
                    arrayList3 = arrayList3;
                    fC = f;
                    break;
                case 7:
                    f = fC;
                    i = i4;
                    f2 = fI2;
                    vahVar.a();
                    while (vahVar.g()) {
                        ArrayList arrayList4 = new ArrayList();
                        qjj qjjVar2 = new qjj((Object) null);
                        vahVar.b();
                        String strM = null;
                        String strM2 = null;
                        String strM3 = null;
                        int iJ = i2;
                        int iJ2 = iJ;
                        while (vahVar.g()) {
                            int iR = vahVar.r(b);
                            if (iR != 0) {
                                if (iR == 1) {
                                    vahVar.a();
                                    while (vahVar.g()) {
                                        rrh rrhVarA2 = qth.a(vahVar, eljVar);
                                        qjjVar2.g(rrhVarA2.d, rrhVarA2);
                                        arrayList4.add(rrhVarA2);
                                        map5 = map5;
                                        arrayList3 = arrayList3;
                                    }
                                    map2 = map5;
                                    arrayList = arrayList3;
                                    vahVar.c();
                                } else if (iR == 2) {
                                    iJ = vahVar.j();
                                } else if (iR == 3) {
                                    iJ2 = vahVar.j();
                                } else if (iR == 4) {
                                    strM2 = vahVar.m();
                                } else if (iR != 5) {
                                    vahVar.w();
                                    vahVar.y();
                                    map2 = map5;
                                    arrayList = arrayList3;
                                } else {
                                    strM3 = vahVar.m();
                                }
                                map5 = map2;
                                arrayList3 = arrayList;
                            } else {
                                strM = vahVar.m();
                            }
                        }
                        HashMap map8 = map5;
                        ArrayList arrayList5 = arrayList3;
                        vahVar.e();
                        if (strM2 != null) {
                            emj emjVar = new emj(iJ, iJ2, strM, strM2, strM3);
                            map4.put(emjVar.d(), emjVar);
                        } else {
                            map3.put(strM, arrayList4);
                        }
                        map5 = map8;
                        arrayList3 = arrayList5;
                    }
                    arrayList3 = arrayList3;
                    vahVar.c();
                    map = map5;
                    fI2 = f2;
                    map5 = map;
                    i2 = i2;
                    i4 = i;
                    arrayList3 = arrayList3;
                    fC = f;
                    break;
                case 8:
                    f = fC;
                    i = i4;
                    f2 = fI2;
                    vahVar.b();
                    while (vahVar.g()) {
                        if (vahVar.r(c) != 0) {
                            vahVar.w();
                            vahVar.y();
                        } else {
                            vahVar.a();
                            while (vahVar.g()) {
                                aqd aqdVarA = mqd.a(vahVar);
                                map5.put(aqdVarA.b(), aqdVarA);
                            }
                            vahVar.c();
                        }
                    }
                    vahVar.e();
                    map = map5;
                    fI2 = f2;
                    map5 = map;
                    i2 = i2;
                    i4 = i;
                    arrayList3 = arrayList3;
                    fC = f;
                    break;
                case 9:
                    f = fC;
                    i = i4;
                    f2 = fI2;
                    vahVar.a();
                    while (vahVar.g()) {
                        dqd dqdVarA = eqd.a(vahVar, eljVar);
                        yvwVar.c(dqdVarA.hashCode(), dqdVarA);
                    }
                    vahVar.c();
                    map = map5;
                    fI2 = f2;
                    map5 = map;
                    i2 = i2;
                    i4 = i;
                    arrayList3 = arrayList3;
                    fC = f;
                    break;
                case 10:
                    vahVar.a();
                    while (vahVar.g()) {
                        vahVar.b();
                        String strM4 = null;
                        float fI4 = 0.0f;
                        float fI5 = 0.0f;
                        while (vahVar.g()) {
                            int iR2 = vahVar.r(d);
                            if (iR2 != 0) {
                                f3 = fC;
                                if (iR2 == 1) {
                                    fI2 = fI2;
                                    fI4 = (float) vahVar.i();
                                } else if (iR2 != 2) {
                                    vahVar.w();
                                    vahVar.y();
                                } else {
                                    fI2 = fI2;
                                    fI5 = (float) vahVar.i();
                                }
                                i4 = i4;
                            } else {
                                f3 = fC;
                                strM4 = vahVar.m();
                            }
                            fC = f3;
                        }
                        vahVar.e();
                        arrayList3.add(new nkk(strM4, fI4, fI5));
                        fI2 = fI2;
                        i4 = i4;
                        fC = fC;
                    }
                    f = fC;
                    i = i4;
                    f2 = fI2;
                    vahVar.c();
                    map = map5;
                    fI2 = f2;
                    map5 = map;
                    i2 = i2;
                    i4 = i;
                    arrayList3 = arrayList3;
                    fC = f;
                    break;
                default:
                    vahVar.w();
                    vahVar.y();
                    f = fC;
                    i = i4;
                    f2 = fI2;
                    map = map5;
                    fI2 = f2;
                    map5 = map;
                    i2 = i2;
                    i4 = i;
                    arrayList3 = arrayList3;
                    fC = f;
                    break;
            }
        }
        float f4 = fC;
        ArrayList arrayList6 = arrayList3;
        HashMap map9 = map5;
        Rect rect = new Rect(i2, i2, (int) (i3 * f4), (int) (i4 * f4));
        float fC2 = ib20.c();
        eljVar.k = rect;
        eljVar.l = fI2;
        eljVar.m = fI;
        eljVar.n = fI3;
        eljVar.j = arrayList2;
        eljVar.i = qjjVar;
        eljVar.c = map3;
        eljVar.d = map4;
        eljVar.e = fC2;
        eljVar.h = yvwVar;
        eljVar.f = map9;
        eljVar.g = arrayList6;
        return eljVar;
    }
}
