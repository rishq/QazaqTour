package defpackage;

import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class prl implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ prl(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return vib.Companion.serializer();
            case 1:
                return new mgn("com.qazaqtour.infra.deeplink.NavigationEntry.ForYou", wrl.INSTANCE, new Annotation[0]);
            case 2:
                return new mgn("com.qazaqtour.infra.deeplink.NavigationEntry.GuideLanding", asl.INSTANCE, new Annotation[0]);
            case 3:
                bi6[] bi6VarArrValues = bi6.values();
                bi6VarArrValues.getClass();
                return new esa("com.qazaqtour.infra.page.ui.navigation.ContentSource", bi6VarArrValues);
            case 4:
                bpg[] bpgVarArrValues = bpg.values();
                bpgVarArrValues.getClass();
                return new esa("com.qazaqtour.infra.page.ui.navigation.InspirationalContentLocation", bpgVarArrValues);
            case 5:
                jsl[] jslVarArrValues = jsl.values();
                jslVarArrValues.getClass();
                return new esa("com.qazaqtour.infra.deeplink.NavigationEntry.Navigator.NavigatorActionType", jslVarArrValues);
            case 6:
                mm0[] mm0VarArrValues = mm0.values();
                mm0VarArrValues.getClass();
                return new esa("com.qazaqtour.qazaqtour.util.analytics.AnalyticsEnumerations.NavigatorEntryPointValues", mm0VarArrValues);
            case 7:
                return ywn.Companion.serializer();
            case 8:
                return mep.Companion.serializer();
            case 9:
                return UpsellTrigger.Companion.serializer();
            case 10:
                jer[] jerVarArrValues = jer.values();
                jerVarArrValues.getClass();
                return new esa("com.qazaqtour.infra.deeplink.navtypes.ProfileTab", jerVarArrValues);
            case 11:
                return zsl.Companion.serializer();
            case 12:
                uos uosVar = tos.a;
                return new v1v("com.qazaqtour.infra.deeplink.NavigationEntry.Profile.ChildNavigationEntry", uosVar.b(zsl.class), new ceh[]{uosVar.b(ysl.class)}, new egh[]{wsl.a}, new Annotation[0]);
            case 13:
                return tcs.Companion.serializer();
            case 14:
                return new mgn("com.qazaqtour.infra.deeplink.NavigationEntry.Referral", ftl.INSTANCE, new Annotation[0]);
            case 15:
                return qnl.Companion.serializer();
            case 16:
                return qzi.Companion.serializer();
            case 17:
                ier[] ierVarArrValues = ier.values();
                ierVarArrValues.getClass();
                return new esa("com.qazaqtour.infra.deeplink.navtypes.ProfileSettingsOption", ierVarArrValues);
            case 18:
                return dew.Companion.serializer();
            case 19:
                return new mgn("com.qazaqtour.infra.deeplink.NavigationEntry.StampBook", ptl.INSTANCE, new Annotation[0]);
            case 20:
                return ulx.Companion.serializer();
            case 21:
                return cul.Companion.serializer();
            case 22:
                xuq xuqVar = new xuq(tos.a.b(plz.class));
                List listAsList = Arrays.asList(new Annotation[0]);
                listAsList.getClass();
                xuqVar.b = listAsList;
                return xuqVar;
            case 23:
                uos uosVar2 = tos.a;
                return new v1v("com.qazaqtour.infra.deeplink.NavigationEntry.TrailDetails.TrailIdentifier", uosVar2.b(cul.class), new ceh[]{uosVar2.b(ytl.class), uosVar2.b(bul.class)}, new egh[]{wtl.a, ztl.a}, new Annotation[0]);
            case 24:
                return ss10.Companion.serializer();
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new mgn("com.qazaqtour.infra.deeplink.NavigationEntry.YearInReview", nul.INSTANCE, new Annotation[0]);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return Unit.a;
            default:
                return Unit.a;
        }
    }
}
