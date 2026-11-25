package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0004R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006¨\u0006\b"}, d2 = {"Lbb;", "", "", "Lbb$a;", "a", "Ljava/util/List;", "()Ljava/util/List;", "achievements", "stats-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class bb {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("achievements")
    private final List<a> achievements;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0003\u0010\u000bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000f\u0010\u0014R\"\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0012\u0010\u001aR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0004\u001a\u0004\b\u0018\u0010\u0006R\u001c\u0010\"\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010!R\u001c\u0010$\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006R\u001c\u0010*\u001a\u0004\u0018\u00010%8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lbb$a;", "", "", "a", "Ljava/lang/String;", "getAchievementAltText", "()Ljava/lang/String;", "achievementAltText", "Lwa;", "b", "Lwa;", "()Lwa;", "achievementType", "c", "backgroundColor", DateTokenConverter.CONVERTER_KEY, "imageUri", "", "e", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "inverseText", "", "Lr7x;", "f", "Ljava/util/List;", "()Ljava/util/List;", "statsAtMaps", "g", LinkHeader.Parameters.Title, "", "h", "Ljava/lang/Double;", "()Ljava/lang/Double;", "value", IntegerTokenConverter.CONVERTER_KEY, "valueString", "Lxa;", "j", "Lxa;", "getValueType", "()Lxa;", "valueType", "stats-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("achievement_alt_text")
        private final String achievementAltText;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("achievement_type")
        private final wa achievementType;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("background_color")
        private final String backgroundColor;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("image_uri")
        private final String imageUri;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @SerializedName("inverse_text")
        private final Boolean inverseText;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @SerializedName("stats_at_maps")
        private final List<r7x> statsAtMaps;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @SerializedName(LinkHeader.Parameters.Title)
        private final String title;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @SerializedName("value")
        private final Double value;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @SerializedName("value_string")
        private final String valueString;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @SerializedName("value_type")
        private final xa valueType;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final wa getAchievementType() {
            return this.achievementType;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getBackgroundColor() {
            return this.backgroundColor;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getImageUri() {
            return this.imageUri;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Boolean getInverseText() {
            return this.inverseText;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final List getStatsAtMaps() {
            return this.statsAtMaps;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.achievementAltText, aVar.achievementAltText) && this.achievementType == aVar.achievementType && Intrinsics.f(this.backgroundColor, aVar.backgroundColor) && Intrinsics.f(this.imageUri, aVar.imageUri) && Intrinsics.f(this.inverseText, aVar.inverseText) && Intrinsics.f(this.statsAtMaps, aVar.statsAtMaps) && Intrinsics.f(this.title, aVar.title) && Intrinsics.f(this.value, aVar.value) && Intrinsics.f(this.valueString, aVar.valueString) && this.valueType == aVar.valueType;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final Double getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getValueString() {
            return this.valueString;
        }

        public final int hashCode() {
            return ((((((((((((((((((this.achievementAltText == null ? 0 : this.achievementAltText.hashCode()) * 31) + (this.achievementType == null ? 0 : this.achievementType.hashCode())) * 31) + (this.backgroundColor == null ? 0 : this.backgroundColor.hashCode())) * 31) + (this.imageUri == null ? 0 : this.imageUri.hashCode())) * 31) + (this.inverseText == null ? 0 : this.inverseText.hashCode())) * 31) + (this.statsAtMaps == null ? 0 : this.statsAtMaps.hashCode())) * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + (this.value == null ? 0 : this.value.hashCode())) * 31) + (this.valueString == null ? 0 : this.valueString.hashCode())) * 31) + (this.valueType != null ? this.valueType.hashCode() : 0);
        }

        public final String toString() {
            String str = this.achievementAltText;
            wa waVar = this.achievementType;
            String str2 = this.backgroundColor;
            String str3 = this.imageUri;
            Boolean bool = this.inverseText;
            List<r7x> list = this.statsAtMaps;
            String str4 = this.title;
            Double d = this.value;
            String str5 = this.valueString;
            xa xaVar = this.valueType;
            StringBuilder sb = new StringBuilder("Achievement(achievementAltText=");
            sb.append(str);
            sb.append(", achievementType=");
            sb.append(waVar);
            sb.append(", backgroundColor=");
            rr4.B(sb, str2, ", imageUri=", str3, ", inverseText=");
            sb.append(bool);
            sb.append(", statsAtMaps=");
            sb.append(list);
            sb.append(", title=");
            phd.o(sb, str4, ", value=", d, ", valueString=");
            sb.append(str5);
            sb.append(", valueType=");
            sb.append(xaVar);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getAchievements() {
        return this.achievements;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bb) && Intrinsics.f(this.achievements, ((bb) obj).achievements);
    }

    public final int hashCode() {
        if (this.achievements == null) {
            return 0;
        }
        return this.achievements.hashCode();
    }

    public final String toString() {
        return yjx.j("AchievementsApiModel(achievements=", ")", this.achievements);
    }
}
