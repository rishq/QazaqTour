package com.qazaqtour.infra.plus.upsell.domain;

import defpackage.ceh;
import defpackage.egh;
import defpackage.esa;
import defpackage.mgn;
import defpackage.tos;
import defpackage.uos;
import defpackage.v1v;
import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static final /* synthetic */ e a = new e();

    public final egh serializer() {
        uos uosVar = tos.a;
        ceh cehVarB = uosVar.b(UpsellTrigger.class);
        ceh[] cehVarArr = {uosVar.b(UpsellTrigger.Behavioral.class), uosVar.b(UpsellTrigger.BehavioralWithParams.PostNavCachedOfflineMap.class), uosVar.b(UpsellTrigger.Feature.Paywall.class), uosVar.b(UpsellTrigger.Feature.PaywallWithParams.MapViewDownloadCta.class), uosVar.b(UpsellTrigger.Feature.PaywallWithParams.RouteDirectionsEndOfActivityCta.class), uosVar.b(UpsellTrigger.Feature.PaywallWithParams.TrailCardLowCellServiceCta.class), uosVar.b(UpsellTrigger.Feature.PaywallWithParams.TrailPageDownloadCta.class), uosVar.b(UpsellTrigger.Feature.PaywallWithParams.UpsellDeeplink.class), uosVar.b(UpsellTrigger.Generic.class), uosVar.b(UpsellTrigger.GenericWithParams.MembershipBenefitsCard.class), uosVar.b(UpsellTrigger.GenericWithParams.SubscriptionManagement.class), uosVar.b(UpsellTrigger.GenericWithParams.UpsellDeeplink.class), uosVar.b(UpsellTrigger.GenericWithParams.ReiDiscountClaim.class), uosVar.b(UpsellTrigger.Unknown.class)};
        UpsellTrigger.Behavioral[] behavioralArrValues = UpsellTrigger.Behavioral.values();
        behavioralArrValues.getClass();
        esa esaVar = new esa("com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger.Behavioral", behavioralArrValues);
        UpsellTrigger.Feature.Paywall[] paywallArrValues = UpsellTrigger.Feature.Paywall.values();
        paywallArrValues.getClass();
        esa esaVar2 = new esa("com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger.Feature.Paywall", paywallArrValues);
        UpsellTrigger.Generic[] genericArrValues = UpsellTrigger.Generic.values();
        genericArrValues.getClass();
        return new v1v("com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger", cehVarB, cehVarArr, new egh[]{esaVar, c.a, esaVar2, i.a, k.a, m.a, o.a, q.a, new esa("com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger.Generic", genericArrValues), u.a, y.a, b0.a, w.a, new mgn("com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger.Unknown", UpsellTrigger.Unknown.INSTANCE, new Annotation[0])}, new Annotation[0]);
    }
}
