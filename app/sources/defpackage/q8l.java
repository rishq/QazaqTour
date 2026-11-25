package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q8l {
    public final UpsellTrigger a;
    public final hz0 b;
    public final aqr c;

    public q8l(UpsellTrigger upsellTrigger, hz0 hz0Var, aqr aqrVar) {
        upsellTrigger.getClass();
        hz0Var.getClass();
        aqrVar.getClass();
        this.a = upsellTrigger;
        this.b = hz0Var;
        this.c = aqrVar;
    }

    public final Boolean a() {
        Boolean bool;
        UpsellTrigger upsellTrigger = this.a;
        UpsellTrigger.Feature.PaywallWithParams.RouteDirectionsEndOfActivityCta routeDirectionsEndOfActivityCta = upsellTrigger instanceof UpsellTrigger.Feature.PaywallWithParams.RouteDirectionsEndOfActivityCta ? (UpsellTrigger.Feature.PaywallWithParams.RouteDirectionsEndOfActivityCta) upsellTrigger : null;
        if (routeDirectionsEndOfActivityCta != null && (bool = routeDirectionsEndOfActivityCta.c) != null) {
            return bool;
        }
        UpsellTrigger.BehavioralWithParams.PostNavCachedOfflineMap postNavCachedOfflineMap = upsellTrigger instanceof UpsellTrigger.BehavioralWithParams.PostNavCachedOfflineMap ? (UpsellTrigger.BehavioralWithParams.PostNavCachedOfflineMap) upsellTrigger : null;
        if (postNavCachedOfflineMap != null) {
            return Boolean.valueOf(postNavCachedOfflineMap.b);
        }
        return null;
    }

    public final void b(ztp ztpVar) {
        ap0 ap0Var;
        if (ztpVar.equals(xtp.a)) {
            ap0Var = ap0.ContinueWithAppStore;
        } else {
            if (!ztpVar.equals(ytp.a)) {
                k530.a();
                return;
            }
            ap0Var = ap0.ChoosePaymentMethod;
        }
        this.b.b(new aup(ap0Var));
    }
}
