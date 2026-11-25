package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class mqd {
    public static final fzq a = fzq.O("fFamily", "fName", "fStyle", "ascent");

    public static aqd a(vah vahVar) {
        vahVar.b();
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        while (vahVar.g()) {
            int iR = vahVar.r(a);
            if (iR == 0) {
                strM = vahVar.m();
            } else if (iR == 1) {
                strM2 = vahVar.m();
            } else if (iR == 2) {
                strM3 = vahVar.m();
            } else if (iR != 3) {
                vahVar.w();
                vahVar.y();
            } else {
                vahVar.i();
            }
        }
        vahVar.e();
        return new aqd(strM, strM2, strM3);
    }
}
