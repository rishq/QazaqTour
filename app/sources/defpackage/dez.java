package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u00019R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u001c\u0010#\u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\t\u0010\"R\"\u0010(\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010&\u001a\u0004\b\u0015\u0010'R\u001c\u0010-\u001a\u0004\u0018\u00010)8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010,R\u001a\u00101\u001a\u00020.8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010/\u001a\u0004\b \u00100R\u001a\u00106\u001a\u0002028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b\u000f\u00105R\u001a\u00108\u001a\u00020.8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b7\u0010/\u001a\u0004\b3\u00100¨\u0006:"}, d2 = {"Ldez;", "", "Leez;", "a", "Leez;", IntegerTokenConverter.CONVERTER_KEY, "()Leez;", "trackRecorderStatus", "Lh40;", "b", "Lh40;", "f", "()Lh40;", b40.PRESENTATION_TYPE_MAP, "Lfez;", "c", "Lfez;", "j", "()Lfez;", "trail", "Lsdz;", DateTokenConverter.CONVERTER_KEY, "Lsdz;", "h", "()Lsdz;", "stats", "Ludz;", "e", "Ludz;", "()Ludz;", "location", "Lggz;", "g", "Lggz;", "()Lggz;", "activityType", "", "", "Ljava/util/List;", "()Ljava/util/List;", "encodedPolylines", "", "Ljava/lang/Double;", "k", "()Ljava/lang/Double;", "userProgress", "", "Z", "()Z", "offRoute", "La0a;", "l", "La0a;", "()La0a;", "elapsedTimeInfo", "m", "isAutoPaused", "e9j", "QazaqTour.base:base-trackrecorder"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class dez {
    public static final dez n = new dez(eez.OFF, null, null, null, null, null, null, null, null, false, null, new a0a(0), false);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("trackRecorderStatus")
    private final eez trackRecorderStatus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName(b40.PRESENTATION_TYPE_MAP)
    private final h40 map;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("trail")
    private final fez trail;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("stats")
    private final sdz stats;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("location")
    private final udz location;
    public final Double f;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @SerializedName("activityType")
    private final ggz activityType;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @SerializedName("polylines")
    private final List<String> encodedPolylines;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @SerializedName("userProgress")
    private final Double userProgress;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @SerializedName("offRoute")
    private final boolean offRoute;
    public final vie k;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @SerializedName("elapsedTimeInfo")
    private final a0a elapsedTimeInfo;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @SerializedName("isAutoPaused")
    private final boolean isAutoPaused;

    public dez(eez eezVar, h40 h40Var, fez fezVar, sdz sdzVar, udz udzVar, Double d, ggz ggzVar, List list, Double d2, boolean z, vie vieVar, a0a a0aVar, boolean z2) {
        eezVar.getClass();
        this.trackRecorderStatus = eezVar;
        this.map = h40Var;
        this.trail = fezVar;
        this.stats = sdzVar;
        this.location = udzVar;
        this.f = d;
        this.activityType = ggzVar;
        this.encodedPolylines = list;
        this.userProgress = d2;
        this.offRoute = z;
        this.k = vieVar;
        this.elapsedTimeInfo = a0aVar;
        this.isAutoPaused = z2;
    }

    public static dez a(eez eezVar, h40 h40Var, fez fezVar, sdz sdzVar, udz udzVar, Double d, ggz ggzVar, ArrayList arrayList, Double d2, boolean z, vie vieVar, a0a a0aVar, boolean z2) {
        eezVar.getClass();
        return new dez(eezVar, h40Var, fezVar, sdzVar, udzVar, d, ggzVar, arrayList, d2, z, vieVar, a0aVar, z2);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ggz getActivityType() {
        return this.activityType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final a0a getElapsedTimeInfo() {
        return this.elapsedTimeInfo;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final List getEncodedPolylines() {
        return this.encodedPolylines;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final udz getLocation() {
        return this.location;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dez)) {
            return false;
        }
        dez dezVar = (dez) obj;
        return this.trackRecorderStatus == dezVar.trackRecorderStatus && Intrinsics.f(this.map, dezVar.map) && Intrinsics.f(this.trail, dezVar.trail) && Intrinsics.f(this.stats, dezVar.stats) && Intrinsics.f(this.location, dezVar.location) && Intrinsics.f(this.f, dezVar.f) && Intrinsics.f(this.activityType, dezVar.activityType) && Intrinsics.f(this.encodedPolylines, dezVar.encodedPolylines) && Intrinsics.f(this.userProgress, dezVar.userProgress) && this.offRoute == dezVar.offRoute && Intrinsics.f(this.k, dezVar.k) && Intrinsics.f(this.elapsedTimeInfo, dezVar.elapsedTimeInfo) && this.isAutoPaused == dezVar.isAutoPaused;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final h40 getMap() {
        return this.map;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getOffRoute() {
        return this.offRoute;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final sdz getStats() {
        return this.stats;
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.trackRecorderStatus.hashCode() * 31) + (this.map == null ? 0 : this.map.hashCode())) * 31) + (this.trail == null ? 0 : this.trail.hashCode())) * 31) + (this.stats == null ? 0 : this.stats.hashCode())) * 31) + (this.location == null ? 0 : this.location.hashCode())) * 31;
        Double d = this.f;
        int iB = jg3.b((((((((iHashCode + (d == null ? 0 : d.hashCode())) * 31) + (this.activityType == null ? 0 : this.activityType.hashCode())) * 31) + (this.encodedPolylines == null ? 0 : this.encodedPolylines.hashCode())) * 31) + (this.userProgress == null ? 0 : this.userProgress.hashCode())) * 31, 31, this.offRoute);
        vie vieVar = this.k;
        int iHashCode2 = vieVar != null ? vieVar.hashCode() : 0;
        return Boolean.hashCode(this.isAutoPaused) + ((this.elapsedTimeInfo.hashCode() + ((iB + iHashCode2) * 31)) * 31);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final eez getTrackRecorderStatus() {
        return this.trackRecorderStatus;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final fez getTrail() {
        return this.trail;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Double getUserProgress() {
        return this.userProgress;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getIsAutoPaused() {
        return this.isAutoPaused;
    }

    public final String toString() {
        eez eezVar = this.trackRecorderStatus;
        h40 h40Var = this.map;
        fez fezVar = this.trail;
        sdz sdzVar = this.stats;
        udz udzVar = this.location;
        ggz ggzVar = this.activityType;
        List<String> list = this.encodedPolylines;
        Double d = this.userProgress;
        boolean z = this.offRoute;
        a0a a0aVar = this.elapsedTimeInfo;
        boolean z2 = this.isAutoPaused;
        StringBuilder sb = new StringBuilder("TrackRecorderState(trackRecorderStatus=");
        sb.append(eezVar);
        sb.append(", map=");
        sb.append(h40Var);
        sb.append(", trail=");
        sb.append(fezVar);
        sb.append(", stats=");
        sb.append(sdzVar);
        sb.append(", location=");
        sb.append(udzVar);
        sb.append(", estimatedDistanceRemaining=");
        sb.append(this.f);
        sb.append(", activityType=");
        sb.append(ggzVar);
        sb.append(", encodedPolylines=");
        sb.append(list);
        sb.append(", userProgress=");
        sb.append(d);
        sb.append(", offRoute=");
        sb.append(z);
        sb.append(", currentGpsLocation=");
        sb.append(this.k);
        sb.append(", elapsedTimeInfo=");
        sb.append(a0aVar);
        sb.append(", isAutoPaused=");
        return u.m(")", sb, z2);
    }
}
