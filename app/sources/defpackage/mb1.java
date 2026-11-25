package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class mb1 {
    public static final fzq a = fzq.O("k", "x", "y");

    public static lb1 a(vah vahVar, elj eljVar) {
        ArrayList arrayList = new ArrayList();
        if (vahVar.o() == lah.BEGIN_ARRAY) {
            vahVar.a();
            while (vahVar.g()) {
                vah vahVar2 = vahVar;
                elj eljVar2 = eljVar;
                arrayList.add(new wqp(eljVar2, kih.b(vahVar2, eljVar2, ib20.c(), hct.o, vahVar.o() == lah.BEGIN_OBJECT, false)));
                vahVar = vahVar2;
                eljVar = eljVar2;
            }
            vahVar.c();
            lih.b(arrayList);
        } else {
            arrayList.add(new iih(xah.b(vahVar, ib20.c())));
        }
        return new lb1(arrayList);
    }

    public static rb1 b(vah vahVar, elj eljVar) {
        vahVar.b();
        lb1 lb1VarA = null;
        jb1 jb1VarO0 = null;
        boolean z = false;
        jb1 jb1VarO1 = null;
        while (vahVar.o() != lah.END_OBJECT) {
            int iR = vahVar.r(a);
            if (iR == 0) {
                lb1VarA = a(vahVar, eljVar);
            } else if (iR != 1) {
                if (iR != 2) {
                    vahVar.w();
                    vahVar.y();
                } else if (vahVar.o() == lah.STRING) {
                    vahVar.y();
                    z = true;
                } else {
                    jb1VarO0 = bb20.o0(vahVar, eljVar, true);
                }
            } else if (vahVar.o() == lah.STRING) {
                vahVar.y();
                z = true;
            } else {
                jb1VarO1 = bb20.o0(vahVar, eljVar, true);
            }
        }
        vahVar.e();
        if (z) {
            eljVar.a("Lottie doesn't support expressions.");
        }
        return lb1VarA != null ? lb1VarA : new nb1(jb1VarO1, jb1VarO0);
    }
}
