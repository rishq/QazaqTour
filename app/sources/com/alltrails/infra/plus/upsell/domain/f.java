package com.alltrails.infra.plus.upsell.domain;

import defpackage.ceh;
import defpackage.egh;
import defpackage.esa;
import defpackage.tos;
import defpackage.uos;
import defpackage.v1v;
import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f {
    public static final /* synthetic */ f a = new f();

    public final egh serializer() {
        uos uosVar = tos.a;
        ceh cehVarB = uosVar.b(UpsellTrigger.Feature.class);
        ceh[] cehVarArr = {uosVar.b(UpsellTrigger.Feature.Paywall.class), uosVar.b(UpsellTrigger.Feature.PaywallWithParams.MapViewDownloadCta.class), uosVar.b(UpsellTrigger.Feature.PaywallWithParams.RouteDirectionsEndOfActivityCta.class), uosVar.b(UpsellTrigger.Feature.PaywallWithParams.TrailCardLowCellServiceCta.class), uosVar.b(UpsellTrigger.Feature.PaywallWithParams.TrailPageDownloadCta.class), uosVar.b(UpsellTrigger.Feature.PaywallWithParams.UpsellDeeplink.class)};
        UpsellTrigger.Feature.Paywall[] paywallArrValues = UpsellTrigger.Feature.Paywall.values();
        paywallArrValues.getClass();
        return new v1v("com.alltrails.infra.plus.upsell.domain.UpsellTrigger.Feature", cehVarB, cehVarArr, new egh[]{new esa("com.alltrails.infra.plus.upsell.domain.UpsellTrigger.Feature.Paywall", paywallArrValues), i.a, k.a, m.a, o.a, q.a}, new Annotation[0]);
    }
}
