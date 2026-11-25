package defpackage;

import com.alltrails.alltrails.ui.user.detail.UserDetailsFragment;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import com.alltrails.infra.plus.upsell.domain.c0;
import com.alltrails.infra.plus.upsell.domain.d;
import com.alltrails.infra.plus.upsell.domain.j;
import com.alltrails.infra.plus.upsell.domain.l;
import com.alltrails.infra.plus.upsell.domain.n;
import com.alltrails.infra.plus.upsell.domain.p;
import com.alltrails.infra.plus.upsell.domain.r;
import com.alltrails.infra.plus.upsell.domain.v;
import com.alltrails.infra.plus.upsell.domain.x;
import com.alltrails.infra.plus.upsell.domain.z;
import java.lang.annotation.Annotation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ll10 implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ ll10(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return Unit.a;
            case 1:
                return Unit.a;
            case 2:
                return UpsellTrigger.Companion.serializer();
            case 3:
                return new mgn("com.alltrails.shared.premium.upsell.ui.UpsellResult.Error", mn10.INSTANCE, new Annotation[0]);
            case 4:
                return UpsellTrigger.Companion.serializer();
            case 5:
                return nnx.Companion.serializer();
            case 6:
                return Unit.a;
            case 7:
                UpsellTrigger.Behavioral[] behavioralArrValues = UpsellTrigger.Behavioral.values();
                behavioralArrValues.getClass();
                return new esa("com.alltrails.infra.plus.upsell.domain.UpsellTrigger.Behavioral", behavioralArrValues);
            case 8:
                d dVar = UpsellTrigger.BehavioralWithParams.PostNavCachedOfflineMap.Companion;
                return UpsellTrigger.Behavioral.Companion.serializer();
            case 9:
                UpsellTrigger.Feature.Paywall[] paywallArrValues = UpsellTrigger.Feature.Paywall.values();
                paywallArrValues.getClass();
                return new esa("com.alltrails.infra.plus.upsell.domain.UpsellTrigger.Feature.Paywall", paywallArrValues);
            case 10:
                j jVar = UpsellTrigger.Feature.PaywallWithParams.MapViewDownloadCta.Companion;
                mx0[] mx0VarArrValues = mx0.values();
                mx0VarArrValues.getClass();
                return new esa("com.alltrails.alltrails.util.analytics.AnalyticsEnumerations.UpsellTriggerValues", mx0VarArrValues);
            case 11:
                l lVar = UpsellTrigger.Feature.PaywallWithParams.RouteDirectionsEndOfActivityCta.Companion;
                mx0[] mx0VarArrValues2 = mx0.values();
                mx0VarArrValues2.getClass();
                return new esa("com.alltrails.alltrails.util.analytics.AnalyticsEnumerations.UpsellTriggerValues", mx0VarArrValues2);
            case 12:
                n nVar = UpsellTrigger.Feature.PaywallWithParams.TrailCardLowCellServiceCta.Companion;
                mx0[] mx0VarArrValues3 = mx0.values();
                mx0VarArrValues3.getClass();
                return new esa("com.alltrails.alltrails.util.analytics.AnalyticsEnumerations.UpsellTriggerValues", mx0VarArrValues3);
            case 13:
                p pVar = UpsellTrigger.Feature.PaywallWithParams.TrailPageDownloadCta.Companion;
                mx0[] mx0VarArrValues4 = mx0.values();
                mx0VarArrValues4.getClass();
                return new esa("com.alltrails.alltrails.util.analytics.AnalyticsEnumerations.UpsellTriggerValues", mx0VarArrValues4);
            case 14:
                r rVar = UpsellTrigger.Feature.PaywallWithParams.UpsellDeeplink.Companion;
                mx0[] mx0VarArrValues5 = mx0.values();
                mx0VarArrValues5.getClass();
                return new esa("com.alltrails.alltrails.util.analytics.AnalyticsEnumerations.UpsellTriggerValues", mx0VarArrValues5);
            case 15:
                UpsellTrigger.Generic[] genericArrValues = UpsellTrigger.Generic.values();
                genericArrValues.getClass();
                return new esa("com.alltrails.infra.plus.upsell.domain.UpsellTrigger.Generic", genericArrValues);
            case 16:
                v vVar = UpsellTrigger.GenericWithParams.MembershipBenefitsCard.Companion;
                return nnx.Companion.serializer();
            case 17:
                v vVar2 = UpsellTrigger.GenericWithParams.MembershipBenefitsCard.Companion;
                mx0[] mx0VarArrValues6 = mx0.values();
                mx0VarArrValues6.getClass();
                return new esa("com.alltrails.alltrails.util.analytics.AnalyticsEnumerations.UpsellTriggerValues", mx0VarArrValues6);
            case 18:
                x xVar = UpsellTrigger.GenericWithParams.ReiDiscountClaim.Companion;
                return new a52(y2r.Companion.serializer(), (byte) 0);
            case 19:
                x xVar2 = UpsellTrigger.GenericWithParams.ReiDiscountClaim.Companion;
                mx0[] mx0VarArrValues7 = mx0.values();
                mx0VarArrValues7.getClass();
                return new esa("com.alltrails.alltrails.util.analytics.AnalyticsEnumerations.UpsellTriggerValues", mx0VarArrValues7);
            case 20:
                z zVar = UpsellTrigger.GenericWithParams.SubscriptionManagement.Companion;
                return nnx.Companion.serializer();
            case 21:
                z zVar2 = UpsellTrigger.GenericWithParams.SubscriptionManagement.Companion;
                mx0[] mx0VarArrValues8 = mx0.values();
                mx0VarArrValues8.getClass();
                return new esa("com.alltrails.alltrails.util.analytics.AnalyticsEnumerations.UpsellTriggerValues", mx0VarArrValues8);
            case 22:
                c0 c0Var = UpsellTrigger.GenericWithParams.UpsellDeeplink.Companion;
                return nnx.Companion.serializer();
            case 23:
                c0 c0Var2 = UpsellTrigger.GenericWithParams.UpsellDeeplink.Companion;
                mx0[] mx0VarArrValues9 = mx0.values();
                mx0VarArrValues9.getClass();
                return new esa("com.alltrails.alltrails.util.analytics.AnalyticsEnumerations.UpsellTriggerValues", mx0VarArrValues9);
            case 24:
                return new mgn("com.alltrails.infra.plus.upsell.domain.UpsellTrigger.Unknown", UpsellTrigger.Unknown.INSTANCE, new Annotation[0]);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                uos uosVar = tos.a;
                return new v1v("com.alltrails.infra.deeplink.navtypes.UserContentListNavType", uosVar.b(ss10.class), new ceh[]{uosVar.b(ns10.class), uosVar.b(qs10.class)}, new egh[]{ls10.a, os10.a}, new Annotation[0]);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return qzi.Companion.serializer();
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                kmu kmuVar = UserDetailsFragment.z;
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                kmu kmuVar2 = UserDetailsFragment.z;
                return Unit.a;
            default:
                return new a52(pwa.a, (byte) 0);
        }
    }
}
