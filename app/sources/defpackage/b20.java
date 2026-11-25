package defpackage;

import java.lang.annotation.Annotation;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b20 {
    public static final /* synthetic */ b20 a = new b20();

    public static nnx a(y20 y20Var) {
        y20Var.getClass();
        return c(y20Var.a());
    }

    public static r20 b(y20 y20Var) {
        y20Var.getClass();
        if (y20Var instanceof u20) {
            return r20.Standard;
        }
        if (y20Var instanceof e20) {
            return r20.Discount;
        }
        if (y20Var instanceof x20) {
            return r20.FreeTrial;
        }
        k530.a();
        return null;
    }

    public static nnx c(String str) {
        str.getClass();
        nnx nnxVarD = d(str);
        return nnxVarD == null ? mnx.INSTANCE : nnxVarD;
    }

    public static nnx d(String str) {
        str.getClass();
        if (str.equals("com.qazaqtour.peak.int") || StringsKt.L(str, "peak", false)) {
            return lnx.INSTANCE;
        }
        if (str.equals("com.qazaqtour.plus.int") || StringsKt.L(str, "plus", false) || StringsKt.L(str, "pro", false)) {
            return mnx.INSTANCE;
        }
        return null;
    }

    public final egh serializer() {
        uos uosVar = tos.a;
        return new v1v("com.qazaqtour.infra.purchases.domain.subscription.QazaqTourSubscription", uosVar.b(y20.class), new ceh[]{uosVar.b(e20.class), uosVar.b(u20.class), uosVar.b(x20.class)}, new egh[]{c20.a, s20.a, v20.a}, new Annotation[0]);
    }
}
