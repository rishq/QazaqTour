package defpackage;

import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o2r {
    public static final /* synthetic */ o2r a = new o2r();

    public static r2r a(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        if (str3 == null) {
            str3 = "";
        }
        return new r2r(str, str2, str3);
    }

    public static r2r b(o2r o2rVar, String str, String str2) {
        o2rVar.getClass();
        str.getClass();
        str2.getClass();
        return new r2r(str, str2, "");
    }

    public static u2r c(String str, String str2) {
        str.getClass();
        str2.getClass();
        return new u2r(str, str2);
    }

    public static x2r d(String str) {
        str.getClass();
        return new x2r(str);
    }

    public static x2r e(nnx nnxVar) {
        nnxVar.getClass();
        if (nnxVar.equals(mnx.INSTANCE)) {
            return new x2r("com.alltrails.plus.int");
        }
        if (nnxVar.equals(lnx.INSTANCE)) {
            return new x2r("com.alltrails.peak.int");
        }
        k530.a();
        return null;
    }

    public static nnx f(y2r y2rVar) {
        y2rVar.getClass();
        b20 b20Var = y20.Companion;
        String strA = y2rVar.a();
        b20Var.getClass();
        return b20.c(strA);
    }

    public final egh serializer() {
        uos uosVar = tos.a;
        return new v1v("com.alltrails.infra.purchases.domain.subscription.PremiumOffer", uosVar.b(y2r.class), new ceh[]{uosVar.b(r2r.class), uosVar.b(u2r.class), uosVar.b(x2r.class)}, new egh[]{p2r.a, s2r.a, v2r.a}, new Annotation[0]);
    }
}
