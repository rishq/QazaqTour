package defpackage;

import java.lang.annotation.Annotation;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class inx {
    public static final /* synthetic */ inx a = new inx();

    public static onx a(String str, boolean z) {
        str.getClass();
        jnx jnxVar = jnx.INSTANCE;
        jnxVar.getClass();
        if (!str.equals("base")) {
            mnx mnxVar = mnx.INSTANCE;
            mnxVar.getClass();
            if (!str.equals("plus")) {
                lnx lnxVar = lnx.INSTANCE;
                lnxVar.getClass();
                if (str.equals("peak")) {
                    return lnxVar;
                }
                if (!StringsKt.T(str) || !z) {
                }
            }
            return mnxVar;
        }
        return jnxVar;
    }

    public static /* synthetic */ onx b(inx inxVar, String str) {
        inxVar.getClass();
        return a(str, false);
    }

    public static boolean c(onx onxVar) {
        if ((onxVar instanceof jnx) || (onxVar instanceof mnx)) {
            return false;
        }
        if (onxVar instanceof lnx) {
            return true;
        }
        k530.a();
        return false;
    }

    public static boolean d(onx onxVar) {
        onxVar.getClass();
        if (!(onxVar instanceof jnx)) {
            if (onxVar instanceof mnx) {
                return true;
            }
            if (!(onxVar instanceof lnx)) {
                k530.a();
                return false;
            }
        }
        return false;
    }

    public static boolean e(onx onxVar) {
        onxVar.getClass();
        return onxVar.equals(lnx.INSTANCE);
    }

    public static boolean f(onx onxVar) {
        onxVar.getClass();
        return onxVar.equals(mnx.INSTANCE);
    }

    public final egh serializer() {
        uos uosVar = tos.a;
        return new v1v("com.qazaqtour.infra.premium.subscription.domain.SubscriptionTier", uosVar.b(onx.class), new ceh[]{uosVar.b(jnx.class), uosVar.b(lnx.class), uosVar.b(mnx.class)}, new egh[]{new mgn("com.qazaqtour.infra.premium.subscription.domain.SubscriptionTier.Free", jnx.INSTANCE, new Annotation[0]), new mgn("com.qazaqtour.infra.premium.subscription.domain.SubscriptionTier.Premium.Peak", lnx.INSTANCE, new Annotation[0]), new mgn("com.qazaqtour.infra.premium.subscription.domain.SubscriptionTier.Premium.Plus", mnx.INSTANCE, new Annotation[0])}, new Annotation[0]);
    }
}
