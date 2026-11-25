package defpackage;

import androidx.compose.runtime.b;
import io.ktor.http.MimesKt;
import java.lang.annotation.Annotation;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class guk implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ guk(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return Long.valueOf(UUID.randomUUID().getLeastSignificantBits());
            case 1:
                return new mgn("com.alltrails.shared.page.ui.domain.membership.nav.MembershipRootKey", yvk.INSTANCE, new Annotation[0]);
            case 2:
                return b.b(0);
            case 3:
                return Unit.a;
            case 4:
                return Unit.a;
            case 5:
                return Unit.a;
            case 6:
                return MimesKt.loadMimes();
            case 7:
                return new mgn("com.alltrails.growth.plus.upsell.ui.modular.ModularUpsellFragment.NavDestination.NativeUpsell", t8l.INSTANCE, new Annotation[0]);
            case 8:
                return new mgn("com.alltrails.growth.plus.upsell.ui.modular.ModularUpsellFragment.NavDestination.WebCheckoutScreen", u8l.INSTANCE, new Annotation[0]);
            case 9:
                return new a52(ojj.a, (byte) 0);
            case 10:
                return new a52(rbt.a, (byte) 0);
            case 11:
                return b.d(0, vlf.t);
            case 12:
                return new hh10();
            case 13:
                gdx gdxVar = gdx.a;
                return new ydi(gdxVar, gdxVar);
            case 14:
                gdx gdxVar2 = gdx.a;
                return new ydi(gdxVar2, new ydi(gdxVar2, gdxVar2));
            case 15:
                return new kqu();
            case 16:
                swf swfVar = new swf((byte) 1);
                swfVar.w(tos.a.b(oml.class), new t9l((byte) 7));
                return swfVar.x();
            case 17:
                qnl[] qnlVarArrValues = qnl.values();
                qnlVarArrValues.getClass();
                return new esa("com.alltrails.infra.deeplink.navtypes.NavEntrySavedTab", qnlVarArrValues);
            case 18:
                return new a52(oul.Companion.serializer(), (byte) 0);
            case 19:
                uos uosVar = tos.a;
                return new v1v("com.alltrails.infra.deeplink.NavigationEntry", uosVar.b(oul.class), new ceh[]{uosVar.b(xql.class), uosVar.b(arl.class), uosVar.b(drl.class), uosVar.b(hrl.class), uosVar.b(krl.class), uosVar.b(nrl.class), uosVar.b(orl.class), uosVar.b(srl.class), uosVar.b(vrl.class), uosVar.b(wrl.class), uosVar.b(zrl.class), uosVar.b(asl.class), uosVar.b(dsl.class), uosVar.b(gsl.class), uosVar.b(ksl.class), uosVar.b(nsl.class), uosVar.b(qsl.class), uosVar.b(tsl.class), uosVar.b(btl.class), uosVar.b(etl.class), uosVar.b(ftl.class), uosVar.b(itl.class), uosVar.b(ltl.class), uosVar.b(otl.class), uosVar.b(ptl.class), uosVar.b(stl.class), uosVar.b(dul.class), uosVar.b(gul.class), uosVar.b(jul.class), uosVar.b(mul.class), uosVar.b(nul.class)}, new egh[]{vql.a, yql.a, brl.a, frl.a, irl.a, lrl.a, new mgn("com.alltrails.infra.deeplink.NavigationEntry.EditProfile", orl.INSTANCE, new Annotation[0]), qrl.a, trl.a, new mgn("com.alltrails.infra.deeplink.NavigationEntry.ForYou", wrl.INSTANCE, new Annotation[0]), xrl.a, new mgn("com.alltrails.infra.deeplink.NavigationEntry.GuideLanding", asl.INSTANCE, new Annotation[0]), bsl.a, esl.a, hsl.a, lsl.a, osl.a, rsl.a, usl.a, ctl.a, new mgn("com.alltrails.infra.deeplink.NavigationEntry.Referral", ftl.INSTANCE, new Annotation[0]), gtl.a, jtl.a, mtl.a, new mgn("com.alltrails.infra.deeplink.NavigationEntry.StampBook", ptl.INSTANCE, new Annotation[0]), qtl.a, ttl.a, eul.a, hul.a, kul.a, new mgn("com.alltrails.infra.deeplink.NavigationEntry.YearInReview", nul.INSTANCE, new Annotation[0])}, new Annotation[0]);
            case 20:
                return tb5.Companion.serializer();
            case 21:
                n85[] n85VarArrValues = n85.values();
                n85VarArrValues.getClass();
                return new esa("com.alltrails.infra.deeplink.navtypes.CommunityFragmentEntry", n85VarArrValues);
            case 22:
                return tcs.Companion.serializer();
            case 23:
                v77[] v77VarArrValues = v77.values();
                v77VarArrValues.getClass();
                return new esa("com.alltrails.infra.deeplink.navtypes.CustomRouteDetailsLoadConfig", v77VarArrValues);
            case 24:
                qd0[] qd0VarArrValues = qd0.values();
                qd0VarArrValues.getClass();
                return new esa("com.alltrails.alltrails.util.analytics.AnalyticsEnumerations.BYOTEntryPointValues", qd0VarArrValues);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                mg0[] mg0VarArrValues = mg0.values();
                mg0VarArrValues.getClass();
                return new esa("com.alltrails.alltrails.util.analytics.AnalyticsEnumerations.CustomRouteEntryPointValues", mg0VarArrValues);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return cc7.Companion.serializer();
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new mgn("com.alltrails.infra.deeplink.NavigationEntry.EditProfile", orl.INSTANCE, new Annotation[0]);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                v4x[] v4xVarArrValues = v4x.values();
                v4xVarArrValues.getClass();
                return new esa("com.alltrails.infra.deeplink.navtypes.StartupDelayedUpsell", v4xVarArrValues);
            default:
                ezf[] ezfVarArrValues = ezf.values();
                ezfVarArrValues.getClass();
                return new esa("com.alltrails.infra.deeplink.navtypes.HomepageLauncherOrigin", ezfVarArrValues);
        }
    }
}
