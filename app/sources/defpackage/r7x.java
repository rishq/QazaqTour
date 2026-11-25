package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0003\bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0016\u0010\u0005R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0005R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u001eR\u001c\u0010\"\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u000e\u001a\u0004\b!\u0010\u000f¨\u0006#"}, d2 = {"Lr7x;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", ggz.ACTIVITY, "", "b", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "hasPhotos", "", "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "id", "Lr7x$a;", DateTokenConverter.CONVERTER_KEY, "Lr7x$a;", "()Lr7x$a;", "metadata", "e", "name", "f", "getSlug", "slug", "Lr7x$b;", "g", "Lr7x$b;", "()Lr7x$b;", "summaryStats", "h", "getUserId", "userId", "stats-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class r7x {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName(ggz.ACTIVITY)
    private final String activity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("hasPhotos")
    private final Boolean hasPhotos;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("id")
    private final Integer id;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("metadata")
    private final a metadata;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("name")
    private final String name;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @SerializedName("slug")
    private final String slug;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @SerializedName("summaryStats")
    private final b summaryStats;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @SerializedName("user_id")
    private final Integer userId;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0005¨\u0006\n"}, d2 = {"Lr7x$a;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "createdAt", "b", "getTimezone", "timezone", "stats-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("createdAt")
        private final String createdAt;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("timezone")
        private final String timezone;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCreatedAt() {
            return this.createdAt;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.createdAt, aVar.createdAt) && Intrinsics.f(this.timezone, aVar.timezone);
        }

        public final int hashCode() {
            return ((this.createdAt == null ? 0 : this.createdAt.hashCode()) * 31) + (this.timezone != null ? this.timezone.hashCode() : 0);
        }

        public final String toString() {
            return u.k("Metadata(createdAt=", this.createdAt, ", timezone=", this.timezone, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\f\u0010\u0005R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000e\u0010\u0005R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0010\u0010\u0005R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0012\u0010\nR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\t\u001a\u0004\b\u0014\u0010\nR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0016\u0010\u0005R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0018\u0010\u0005R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001f"}, d2 = {"Lr7x$b;", "", "", "a", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "calories", "", "b", "Ljava/lang/Double;", "()Ljava/lang/Double;", "distanceTotal", "c", "duration", DateTokenConverter.CONVERTER_KEY, "elevationGain", "e", "elevationLoss", "f", "paceAverage", "g", "speedAverage", "h", "timeMoving", IntegerTokenConverter.CONVERTER_KEY, "timeTotal", "", "j", "Ljava/lang/String;", "()Ljava/lang/String;", "updatedAt", "stats-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("calories")
        private final Integer calories;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("distanceTotal")
        private final Double distanceTotal;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("duration")
        private final Integer duration;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("elevationGain")
        private final Integer elevationGain;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @SerializedName("elevationLoss")
        private final Integer elevationLoss;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @SerializedName("paceAverage")
        private final Double paceAverage;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @SerializedName("speedAverage")
        private final Double speedAverage;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @SerializedName("timeMoving")
        private final Integer timeMoving;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @SerializedName("timeTotal")
        private final Integer timeTotal;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @SerializedName("updatedAt")
        private final String updatedAt;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Integer getCalories() {
            return this.calories;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Double getDistanceTotal() {
            return this.distanceTotal;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Integer getDuration() {
            return this.duration;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Integer getElevationGain() {
            return this.elevationGain;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Integer getElevationLoss() {
            return this.elevationLoss;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.f(this.calories, bVar.calories) && Intrinsics.f(this.distanceTotal, bVar.distanceTotal) && Intrinsics.f(this.duration, bVar.duration) && Intrinsics.f(this.elevationGain, bVar.elevationGain) && Intrinsics.f(this.elevationLoss, bVar.elevationLoss) && Intrinsics.f(this.paceAverage, bVar.paceAverage) && Intrinsics.f(this.speedAverage, bVar.speedAverage) && Intrinsics.f(this.timeMoving, bVar.timeMoving) && Intrinsics.f(this.timeTotal, bVar.timeTotal) && Intrinsics.f(this.updatedAt, bVar.updatedAt);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final Double getPaceAverage() {
            return this.paceAverage;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final Double getSpeedAverage() {
            return this.speedAverage;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final Integer getTimeMoving() {
            return this.timeMoving;
        }

        public final int hashCode() {
            return ((((((((((((((((((this.calories == null ? 0 : this.calories.hashCode()) * 31) + (this.distanceTotal == null ? 0 : this.distanceTotal.hashCode())) * 31) + (this.duration == null ? 0 : this.duration.hashCode())) * 31) + (this.elevationGain == null ? 0 : this.elevationGain.hashCode())) * 31) + (this.elevationLoss == null ? 0 : this.elevationLoss.hashCode())) * 31) + (this.paceAverage == null ? 0 : this.paceAverage.hashCode())) * 31) + (this.speedAverage == null ? 0 : this.speedAverage.hashCode())) * 31) + (this.timeMoving == null ? 0 : this.timeMoving.hashCode())) * 31) + (this.timeTotal == null ? 0 : this.timeTotal.hashCode())) * 31) + (this.updatedAt != null ? this.updatedAt.hashCode() : 0);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final Integer getTimeTotal() {
            return this.timeTotal;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getUpdatedAt() {
            return this.updatedAt;
        }

        public final String toString() {
            Integer num = this.calories;
            Double d = this.distanceTotal;
            Integer num2 = this.duration;
            Integer num3 = this.elevationGain;
            Integer num4 = this.elevationLoss;
            Double d2 = this.paceAverage;
            Double d3 = this.speedAverage;
            Integer num5 = this.timeMoving;
            Integer num6 = this.timeTotal;
            String str = this.updatedAt;
            StringBuilder sb = new StringBuilder("SummaryStats(calories=");
            sb.append(num);
            sb.append(", distanceTotal=");
            sb.append(d);
            sb.append(", duration=");
            sh5.x(sb, num2, ", elevationGain=", num3, ", elevationLoss=");
            sb.append(num4);
            sb.append(", paceAverage=");
            sb.append(d2);
            sb.append(", speedAverage=");
            sb.append(d3);
            sb.append(", timeMoving=");
            sb.append(num5);
            sb.append(", timeTotal=");
            sb.append(num6);
            sb.append(", updatedAt=");
            sb.append(str);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getActivity() {
        return this.activity;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getHasPhotos() {
        return this.hasPhotos;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final a getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r7x)) {
            return false;
        }
        r7x r7xVar = (r7x) obj;
        return Intrinsics.f(this.activity, r7xVar.activity) && Intrinsics.f(this.hasPhotos, r7xVar.hasPhotos) && Intrinsics.f(this.id, r7xVar.id) && Intrinsics.f(this.metadata, r7xVar.metadata) && Intrinsics.f(this.name, r7xVar.name) && Intrinsics.f(this.slug, r7xVar.slug) && Intrinsics.f(this.summaryStats, r7xVar.summaryStats) && Intrinsics.f(this.userId, r7xVar.userId);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final b getSummaryStats() {
        return this.summaryStats;
    }

    public final int hashCode() {
        return ((((((((((((((this.activity == null ? 0 : this.activity.hashCode()) * 31) + (this.hasPhotos == null ? 0 : this.hasPhotos.hashCode())) * 31) + (this.id == null ? 0 : this.id.hashCode())) * 31) + (this.metadata == null ? 0 : this.metadata.hashCode())) * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.slug == null ? 0 : this.slug.hashCode())) * 31) + (this.summaryStats == null ? 0 : this.summaryStats.hashCode())) * 31) + (this.userId != null ? this.userId.hashCode() : 0);
    }

    public final String toString() {
        String str = this.activity;
        Boolean bool = this.hasPhotos;
        Integer num = this.id;
        a aVar = this.metadata;
        String str2 = this.name;
        String str3 = this.slug;
        b bVar = this.summaryStats;
        Integer num2 = this.userId;
        StringBuilder sb = new StringBuilder("StatsAtMap(activity=");
        sb.append(str);
        sb.append(", hasPhotos=");
        sb.append(bool);
        sb.append(", id=");
        sb.append(num);
        sb.append(", metadata=");
        sb.append(aVar);
        sb.append(", name=");
        rr4.B(sb, str2, ", slug=", str3, ", summaryStats=");
        sb.append(bVar);
        sb.append(", userId=");
        sb.append(num2);
        sb.append(")");
        return sb.toString();
    }
}
