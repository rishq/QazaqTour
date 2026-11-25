package defpackage;

import io.ktor.util.date.DateJvmKt;
import java.lang.annotation.Annotation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class wx10 implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ wx10(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return new a52(gdx.a, (byte) 1);
            case 1:
                return new a52(utc.a, (byte) 0);
            case 2:
                return new a52(gdx.a, (byte) 0);
            case 3:
                return new mgn("com.alltrails.infra.purchases.domain.subscription.UserSubscriptionData.FreeUser", e920.INSTANCE, new Annotation[0]);
            case 4:
                return new mgn("com.alltrails.infra.purchases.domain.subscription.UserSubscriptionData.NonRenewable", f920.INSTANCE, new Annotation[0]);
            case 5:
                return smx.Companion.serializer();
            case 6:
                return Long.valueOf(DateJvmKt.getTimeMillis());
            case 7:
                return Unit.a;
            case 8:
                return Unit.a;
            case 9:
                return Unit.a;
            case 10:
                return Unit.a;
            case 11:
                g50[] g50VarArrValues = g50.values();
                g50VarArrValues.getClass();
                return new esa("com.alltrails.infra.map.domain.AlltrailsMapDomain.Waypoint.WaypointCategory", g50VarArrValues);
            case 12:
                return Unit.a;
            case 13:
                return new a52(gdx.a, (byte) 0);
            case 14:
                return new mgn("com.alltrails.infra.wear.schema.WearSchemaNoRouteLoaded", mw20.INSTANCE, new Annotation[0]);
            case 15:
                return new a52(gdx.a, (byte) 0);
            case 16:
                return new a52(ox20.a, (byte) 0);
            case 17:
                return sx20.Companion.serializer();
            case 18:
                return nie.v("com.alltrails.infra.wear.schema.WearSchemaTurnByTurnBannerType", sx20.values(), new String[]{"cue", "proceedToStart", "routeCompleted", "segmentCompleted", "loading"}, new Annotation[][]{null, null, null, null, null});
            case 19:
                return new a52(d330.a, (byte) 0);
            case 20:
                return new a52(x230.a, (byte) 0);
            case 21:
                return nie.v("com.alltrails.overlays.data.model.WidgetsApiModel.MoonPhase", w230.values(), new String[]{"new_moon", "waxing_crescent", "first_quarter", "waxing_gibbous", "full_moon", "waning_gibbous", "last_quarter", "waning_crescent"}, new Annotation[][]{null, null, null, null, null, null, null, null});
            case 22:
                return new mgn("com.alltrails.feature.yearinreview.ui.model.YearInReviewNavKey.StoryCarousel", yc30.INSTANCE, new Annotation[0]);
            case 23:
                return new mgn("com.alltrails.feature.yearinreview.ui.model.YearInReviewNavKey.StoryGrid", zc30.INSTANCE, new Annotation[0]);
            default:
                return Unit.a;
        }
    }
}
