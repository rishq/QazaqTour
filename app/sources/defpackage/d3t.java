package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d3t {
    public static final fzq a = fzq.O("nm", "c", "o", "tr", "hd");

    public static b3t a(vah vahVar, elj eljVar) {
        String strM = null;
        jb1 jb1VarO0 = null;
        jb1 jb1VarO1 = null;
        pb1 pb1VarC = null;
        boolean zH = false;
        while (vahVar.g()) {
            int iR = vahVar.r(a);
            if (iR == 0) {
                strM = vahVar.m();
            } else if (iR == 1) {
                jb1VarO0 = bb20.o0(vahVar, eljVar, false);
            } else if (iR == 2) {
                jb1VarO1 = bb20.o0(vahVar, eljVar, false);
            } else if (iR == 3) {
                pb1VarC = qb1.c(vahVar, eljVar);
            } else if (iR != 4) {
                vahVar.y();
            } else {
                zH = vahVar.h();
            }
        }
        return new b3t(strM, jb1VarO0, jb1VarO1, pb1VarC, zH);
    }
}
