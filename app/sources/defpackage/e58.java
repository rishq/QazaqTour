package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0004R$\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006¨\u0006\b"}, d2 = {"Le58;", "", "", "Le58$a;", "a", "Ljava/util/List;", "()Ljava/util/List;", "dailyWeather", "AllTrails:trails-rttc-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class e58 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("dailyWeather")
    private final List<a> dailyWeather;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\b\u0010\u0010R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0018\u0010\u0006R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u000e\u001a\u0004\b\u001b\u0010\u0010R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u000e\u001a\u0004\b\u0017\u0010\u0010R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006R\u001c\u0010 \u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006R\u001c\u0010!\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006¨\u0006\""}, d2 = {"Le58$a;", "", "", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "dateTime", "b", DateTokenConverter.CONVERTER_KEY, "dayOfTheWeek", "e", "iconCode", "", "Ljava/lang/Integer;", "f", "()Ljava/lang/Integer;", "maxTemperature", "g", "minTemperature", "currentTemperature", "k", "sunriseTime", "h", "l", "sunsetTime", IntegerTokenConverter.CONVERTER_KEY, "j", "secondsFromUtc", "precipChance", "precipType", "m", "weatherText", "backgroundTheme", "AllTrails:trails-rttc-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("dateTime")
        private final String dateTime;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("dayOfTheWeek")
        private final String dayOfTheWeek;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("iconCode")
        private final String iconCode;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("maxTemperature")
        private final Integer maxTemperature;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @SerializedName("minTemperature")
        private final Integer minTemperature;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @SerializedName("currentTemperature")
        private final Integer currentTemperature;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @SerializedName("sunriseTime")
        private final String sunriseTime;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @SerializedName("sunsetTime")
        private final String sunsetTime;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @SerializedName("secondsFromUtc")
        private final Integer secondsFromUtc;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @SerializedName("precipChance")
        private final Integer precipChance;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @SerializedName("precipType")
        private final String precipType;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        @SerializedName("weatherText")
        private final String weatherText;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        @SerializedName("backgroundTheme")
        private final String backgroundTheme;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getBackgroundTheme() {
            return this.backgroundTheme;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Integer getCurrentTemperature() {
            return this.currentTemperature;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getDateTime() {
            return this.dateTime;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getDayOfTheWeek() {
            return this.dayOfTheWeek;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getIconCode() {
            return this.iconCode;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.dateTime, aVar.dateTime) && Intrinsics.f(this.dayOfTheWeek, aVar.dayOfTheWeek) && Intrinsics.f(this.iconCode, aVar.iconCode) && Intrinsics.f(this.maxTemperature, aVar.maxTemperature) && Intrinsics.f(this.minTemperature, aVar.minTemperature) && Intrinsics.f(this.currentTemperature, aVar.currentTemperature) && Intrinsics.f(this.sunriseTime, aVar.sunriseTime) && Intrinsics.f(this.sunsetTime, aVar.sunsetTime) && Intrinsics.f(this.secondsFromUtc, aVar.secondsFromUtc) && Intrinsics.f(this.precipChance, aVar.precipChance) && Intrinsics.f(this.precipType, aVar.precipType) && Intrinsics.f(this.weatherText, aVar.weatherText) && Intrinsics.f(this.backgroundTheme, aVar.backgroundTheme);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final Integer getMaxTemperature() {
            return this.maxTemperature;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final Integer getMinTemperature() {
            return this.minTemperature;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final Integer getPrecipChance() {
            return this.precipChance;
        }

        public final int hashCode() {
            return ((((((((((((((((((((((((this.dateTime == null ? 0 : this.dateTime.hashCode()) * 31) + (this.dayOfTheWeek == null ? 0 : this.dayOfTheWeek.hashCode())) * 31) + (this.iconCode == null ? 0 : this.iconCode.hashCode())) * 31) + (this.maxTemperature == null ? 0 : this.maxTemperature.hashCode())) * 31) + (this.minTemperature == null ? 0 : this.minTemperature.hashCode())) * 31) + (this.currentTemperature == null ? 0 : this.currentTemperature.hashCode())) * 31) + (this.sunriseTime == null ? 0 : this.sunriseTime.hashCode())) * 31) + (this.sunsetTime == null ? 0 : this.sunsetTime.hashCode())) * 31) + (this.secondsFromUtc == null ? 0 : this.secondsFromUtc.hashCode())) * 31) + (this.precipChance == null ? 0 : this.precipChance.hashCode())) * 31) + (this.precipType == null ? 0 : this.precipType.hashCode())) * 31) + (this.weatherText == null ? 0 : this.weatherText.hashCode())) * 31) + (this.backgroundTheme != null ? this.backgroundTheme.hashCode() : 0);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getPrecipType() {
            return this.precipType;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final Integer getSecondsFromUtc() {
            return this.secondsFromUtc;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getSunriseTime() {
            return this.sunriseTime;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final String getSunsetTime() {
            return this.sunsetTime;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final String getWeatherText() {
            return this.weatherText;
        }

        public final String toString() {
            String str = this.dateTime;
            String str2 = this.dayOfTheWeek;
            String str3 = this.iconCode;
            Integer num = this.maxTemperature;
            Integer num2 = this.minTemperature;
            Integer num3 = this.currentTemperature;
            String str4 = this.sunriseTime;
            String str5 = this.sunsetTime;
            Integer num4 = this.secondsFromUtc;
            Integer num5 = this.precipChance;
            String str6 = this.precipType;
            String str7 = this.weatherText;
            String str8 = this.backgroundTheme;
            StringBuilder sbW = rr4.w("DailyWeatherItem(dateTime=", str, ", dayOfTheWeek=", str2, ", iconCode=");
            h18.u(sbW, str3, ", maxTemperature=", num, ", minTemperature=");
            sh5.x(sbW, num2, ", currentTemperature=", num3, ", sunriseTime=");
            rr4.B(sbW, str4, ", sunsetTime=", str5, ", secondsFromUtc=");
            sh5.x(sbW, num4, ", precipChance=", num5, ", precipType=");
            rr4.B(sbW, str6, ", weatherText=", str7, ", backgroundTheme=");
            return u.p(sbW, str8, ")");
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getDailyWeather() {
        return this.dailyWeather;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e58) && Intrinsics.f(this.dailyWeather, ((e58) obj).dailyWeather);
    }

    public final int hashCode() {
        if (this.dailyWeather == null) {
            return 0;
        }
        return this.dailyWeather.hashCode();
    }

    public final String toString() {
        return yjx.j("DailyWeatherOverviewResponse(dailyWeather=", ")", this.dailyWeather);
    }
}
