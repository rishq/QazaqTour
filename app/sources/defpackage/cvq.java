package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class cvq {
    public static final fzq a = fzq.O("nm", "sy", "pt", "p", "r", "or", "os", "ir", "is", "hd", DateTokenConverter.CONVERTER_KEY);

    public static bvq a(vah vahVar, elj eljVar, int i) {
        boolean zH = false;
        boolean z = i == 3;
        String strM = null;
        avq avqVarForValue = null;
        jb1 jb1VarO0 = null;
        rb1 rb1VarB = null;
        jb1 jb1VarO1 = null;
        jb1 jb1VarO2 = null;
        jb1 jb1VarO3 = null;
        jb1 jb1VarO4 = null;
        jb1 jb1VarO5 = null;
        while (vahVar.g()) {
            switch (vahVar.r(a)) {
                case 0:
                    strM = vahVar.m();
                    break;
                case 1:
                    avqVarForValue = avq.forValue(vahVar.j());
                    break;
                case 2:
                    jb1VarO0 = bb20.o0(vahVar, eljVar, false);
                    break;
                case 3:
                    rb1VarB = mb1.b(vahVar, eljVar);
                    break;
                case 4:
                    jb1VarO1 = bb20.o0(vahVar, eljVar, false);
                    break;
                case 5:
                    jb1VarO3 = bb20.o0(vahVar, eljVar, true);
                    break;
                case 6:
                    jb1VarO5 = bb20.o0(vahVar, eljVar, false);
                    break;
                case 7:
                    jb1VarO2 = bb20.o0(vahVar, eljVar, true);
                    break;
                case 8:
                    jb1VarO4 = bb20.o0(vahVar, eljVar, false);
                    break;
                case 9:
                    zH = vahVar.h();
                    break;
                case 10:
                    z = vahVar.j() == 3;
                    break;
                default:
                    vahVar.w();
                    vahVar.y();
                    break;
            }
        }
        return new bvq(strM, avqVarForValue, jb1VarO0, rb1VarB, jb1VarO1, jb1VarO2, jb1VarO3, jb1VarO4, jb1VarO5, zH, z);
    }
}
