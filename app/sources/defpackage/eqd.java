package defpackage;

import io.ktor.http.ContentDisposition;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class eqd {
    public static final fzq a = fzq.O("ch", ContentDisposition.Parameters.Size, "w", "style", "fFamily", "data");
    public static final fzq b = fzq.O("shapes");

    public static dqd a(vah vahVar, elj eljVar) {
        ArrayList arrayList = new ArrayList();
        vahVar.b();
        String strM = null;
        String strM2 = null;
        double dI = 0.0d;
        char cCharAt = 0;
        while (vahVar.g()) {
            int iR = vahVar.r(a);
            if (iR == 0) {
                cCharAt = vahVar.m().charAt(0);
            } else if (iR == 1) {
                vahVar.i();
            } else if (iR == 2) {
                dI = vahVar.i();
            } else if (iR == 3) {
                strM = vahVar.m();
            } else if (iR == 4) {
                strM2 = vahVar.m();
            } else if (iR != 5) {
                vahVar.w();
                vahVar.y();
            } else {
                vahVar.b();
                while (vahVar.g()) {
                    if (vahVar.r(b) != 0) {
                        vahVar.w();
                        vahVar.y();
                    } else {
                        vahVar.a();
                        while (vahVar.g()) {
                            arrayList.add((zwv) yg6.a(vahVar, eljVar));
                        }
                        vahVar.c();
                    }
                }
                vahVar.e();
            }
        }
        vahVar.e();
        return new dqd(arrayList, cCharAt, dI, strM, strM2);
    }
}
