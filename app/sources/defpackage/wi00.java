package defpackage;

import androidx.compose.runtime.b;
import com.qazaqtour.feature.trip.assistant.ui.TripAssistantActivity;
import java.lang.annotation.Annotation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class wi00 implements Function0 {
    public final /* synthetic */ byte b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return vi00.e._init_$_anonymous_();
            case 1:
                return vi00.f._init_$_anonymous_();
            case 2:
                return vi00.g._childSerializers$_anonymous_();
            case 3:
                return Unit.a;
            case 4:
                return zm00.Companion.serializer();
            case 5:
                return nie.v("com.qazaqtour.trails.advanced.conditions.data.service.TrailsWeatherConditionsApiModel.TerrainCondition.SubtitleSource", zm00.values(), new String[]{"reviews", "weather"}, new Annotation[][]{null, null});
            case 6:
                return new a52(in00.a, (byte) 0);
            case 7:
                return nie.v("com.qazaqtour.trails.advanced.conditions.data.service.TrailsWeatherOverviewApiModel.Alert.AlertType", en00.values(), new String[]{"mosquitoModerate", "mosquitoHigh", "mosquitoVeryHigh", "airQualityPoor", "airQualityVeryPoor", "airQualityExtremelyPoor", "heatExcessiveWarning", "heatExcessiveWatch", "heatAdvisory", "rainSevere", "rainExtreme", "snowExtreme", "windHigh", "windSevere", "windExtreme", "thunderstormsSevere"}, new Annotation[][]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null});
            case 8:
                return nie.v("com.qazaqtour.trails.advanced.conditions.data.service.TrailsWeatherOverviewApiModel.DailySummary.DayOfTheWeek", kn00.values(), new String[]{"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"}, new Annotation[][]{null, null, null, null, null, null, null});
            case 9:
                return nie.v("com.qazaqtour.trails.advanced.conditions.data.service.TrailsWeatherOverviewApiModel.Overview.BackgroundTheme", nn00.values(), new String[]{"night-clear", "day-clear", "day-rainy", "night-rainy"}, new Annotation[][]{null, null, null, null});
            case 10:
                return new a52(tr00.a, (byte) 0);
            case 11:
                int i = TripAssistantActivity.k;
                return Unit.a;
            case 12:
                return ot00.Companion.serializer();
            case 13:
                ot00[] ot00VarArrValues = ot00.values();
                ot00VarArrValues.getClass();
                return new esa("com.qazaqtour.shared.trip.assistant.analytics.TripAssistantEntryPoint", ot00VarArrValues);
            case 14:
                return Unit.a;
            case 15:
                return Unit.a;
            case 16:
                return Unit.a;
            case 17:
                return Unit.a;
            case 18:
                return Unit.a;
            case 19:
                return Unit.a;
            case 20:
                return Unit.a;
            case 21:
                return Unit.a;
            case 22:
                return Unit.a;
            case 23:
                return Unit.a;
            case 24:
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return b.d("", vlf.t);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new a52(qx00.a, (byte) 0);
            default:
                return new a52(gdx.a, (byte) 0);
        }
    }

    public /* synthetic */ wi00(byte b) {
        this.b = b;
    }
}
