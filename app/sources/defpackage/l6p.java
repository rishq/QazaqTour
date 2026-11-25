package defpackage;

import com.appsflyer.AdRevenueScheme;
import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0014\u0010\u0015B7\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0016B\u0019\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001dJ\u0010\u0010 \u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0019J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0019J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u0019J\u0012\u0010%\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b'\u0010\u001dJ\u0012\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b(\u0010\u001dJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b)\u0010\u001dJ\u0012\u0010*\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b*\u0010\u001dJ¶\u0001\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b-\u0010\u0019J\u0010\u0010/\u001a\u00020.HÖ\u0001¢\u0006\u0004\b/\u00100J\u001a\u00103\u001a\u0002022\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b3\u00104R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00105\u001a\u0004\b6\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00107\u001a\u0004\b8\u0010\u001bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00109\u001a\u0004\b:\u0010\u001dR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00109\u001a\u0004\b;\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u00109\u001a\u0004\b<\u0010\u001dR\u001a\u0010\n\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010=\u001a\u0004\b>\u0010!R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u00105\u001a\u0004\b?\u0010\u0019R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u00105\u001a\u0004\b@\u0010\u0019R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00105\u001a\u0004\bA\u0010\u0019R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010B\u001a\u0004\bC\u0010&R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00109\u001a\u0004\bD\u0010\u001dR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00109\u001a\u0004\bE\u0010\u001dR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00109\u001a\u0004\bF\u0010\u001dR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00109\u001a\u0004\bG\u0010\u001dR\u0017\u0010H\u001a\u0002028\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bH\u0010J¨\u0006K"}, d2 = {"Ll6p;", "", "", LinkHeader.Parameters.Type, "Lm6p;", "location", "", "countryId", "stateId", "cityId", "areaId", "areaName", "slug", "mapUrl", "", "popularity", "trailCount", "reviewCount", "photoCount", "trackCount", "<init>", "(Ljava/lang/String;Lm6p;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;JLjava/lang/String;)V", "(JLjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lm6p;", "component3", "()Ljava/lang/Long;", "component4", "component5", "component6", "()J", "component7", "component8", "component9", "component10", "()Ljava/lang/Double;", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/String;Lm6p;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Ll6p;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getType", "Lm6p;", "getLocation", "Ljava/lang/Long;", "getCountryId", "getStateId", "getCityId", "J", "getAreaId", "getAreaName", "getSlug", "getMapUrl", "Ljava/lang/Double;", "getPopularity", "getTrailCount", "getReviewCount", "getPhotoCount", "getTrackCount", "isNationalPark", "Z", "()Z", "QazaqTour.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class l6p {

    @SerializedName("id")
    private final long areaId;
    private final String areaName;
    private final Long cityId;

    @SerializedName(AdRevenueScheme.COUNTRY)
    private final Long countryId;
    private final boolean isNationalPark;
    private final m6p location;

    @SerializedName("map_url")
    private final String mapUrl;

    @SerializedName("photos_count")
    private final Long photoCount;
    private final Double popularity;

    @SerializedName("reviews_count")
    private final Long reviewCount;
    private final String slug;

    @SerializedName("state")
    private final Long stateId;

    @SerializedName("tracks_count")
    private final Long trackCount;

    @SerializedName("trails_count")
    private final Long trailCount;
    private final String type;

    public l6p(String str, m6p m6pVar, Long l, Long l2, Long l3, long j, String str2, String str3, String str4, Double d, Long l4, Long l5, Long l6, Long l7) {
        this.type = str;
        this.location = m6pVar;
        this.countryId = l;
        this.stateId = l2;
        this.cityId = l3;
        this.areaId = j;
        this.areaName = str2;
        this.slug = str3;
        this.mapUrl = str4;
        this.popularity = d;
        this.trailCount = l4;
        this.reviewCount = l5;
        this.photoCount = l6;
        this.trackCount = l7;
        this.isNationalPark = Intrinsics.f(str, "N");
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Double getPopularity() {
        return this.popularity;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Long getTrailCount() {
        return this.trailCount;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Long getReviewCount() {
        return this.reviewCount;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Long getPhotoCount() {
        return this.photoCount;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Long getTrackCount() {
        return this.trackCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final m6p getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getCountryId() {
        return this.countryId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getStateId() {
        return this.stateId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getCityId() {
        return this.cityId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getAreaId() {
        return this.areaId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAreaName() {
        return this.areaName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSlug() {
        return this.slug;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMapUrl() {
        return this.mapUrl;
    }

    public final l6p copy(String type, m6p location, Long countryId, Long stateId, Long cityId, long areaId, String areaName, String slug, String mapUrl, Double popularity, Long trailCount, Long reviewCount, Long photoCount, Long trackCount) {
        return new l6p(type, location, countryId, stateId, cityId, areaId, areaName, slug, mapUrl, popularity, trailCount, reviewCount, photoCount, trackCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof l6p)) {
            return false;
        }
        l6p l6pVar = (l6p) other;
        return Intrinsics.f(this.type, l6pVar.type) && Intrinsics.f(this.location, l6pVar.location) && Intrinsics.f(this.countryId, l6pVar.countryId) && Intrinsics.f(this.stateId, l6pVar.stateId) && Intrinsics.f(this.cityId, l6pVar.cityId) && this.areaId == l6pVar.areaId && Intrinsics.f(this.areaName, l6pVar.areaName) && Intrinsics.f(this.slug, l6pVar.slug) && Intrinsics.f(this.mapUrl, l6pVar.mapUrl) && Intrinsics.f(this.popularity, l6pVar.popularity) && Intrinsics.f(this.trailCount, l6pVar.trailCount) && Intrinsics.f(this.reviewCount, l6pVar.reviewCount) && Intrinsics.f(this.photoCount, l6pVar.photoCount) && Intrinsics.f(this.trackCount, l6pVar.trackCount);
    }

    public final long getAreaId() {
        return this.areaId;
    }

    public final String getAreaName() {
        return this.areaName;
    }

    public final Long getCityId() {
        return this.cityId;
    }

    public final Long getCountryId() {
        return this.countryId;
    }

    public final m6p getLocation() {
        return this.location;
    }

    public final String getMapUrl() {
        return this.mapUrl;
    }

    public final Long getPhotoCount() {
        return this.photoCount;
    }

    public final Double getPopularity() {
        return this.popularity;
    }

    public final Long getReviewCount() {
        return this.reviewCount;
    }

    public final String getSlug() {
        return this.slug;
    }

    public final Long getStateId() {
        return this.stateId;
    }

    public final Long getTrackCount() {
        return this.trackCount;
    }

    public final Long getTrailCount() {
        return this.trailCount;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        m6p m6pVar = this.location;
        int iHashCode2 = (((((iHashCode + (m6pVar == null ? 0 : m6pVar.hashCode())) * 31) + (this.countryId == null ? 0 : this.countryId.hashCode())) * 31) + (this.stateId == null ? 0 : this.stateId.hashCode())) * 31;
        Long l = this.cityId;
        int iB = u.b((iHashCode2 + (l == null ? 0 : l.hashCode())) * 31, 31, this.areaId);
        String str2 = this.areaName;
        int iHashCode3 = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.slug;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.mapUrl == null ? 0 : this.mapUrl.hashCode())) * 31;
        Double d = this.popularity;
        return ((((((((iHashCode4 + (d == null ? 0 : d.hashCode())) * 31) + (this.trailCount == null ? 0 : this.trailCount.hashCode())) * 31) + (this.reviewCount == null ? 0 : this.reviewCount.hashCode())) * 31) + (this.photoCount == null ? 0 : this.photoCount.hashCode())) * 31) + (this.trackCount != null ? this.trackCount.hashCode() : 0);
    }

    /* JADX INFO: renamed from: isNationalPark, reason: from getter */
    public final boolean getIsNationalPark() {
        return this.isNationalPark;
    }

    public String toString() {
        String str = this.type;
        m6p m6pVar = this.location;
        Long l = this.countryId;
        Long l2 = this.stateId;
        Long l3 = this.cityId;
        long j = this.areaId;
        String str2 = this.areaName;
        String str3 = this.slug;
        String str4 = this.mapUrl;
        Double d = this.popularity;
        Long l4 = this.trailCount;
        Long l5 = this.reviewCount;
        Long l6 = this.photoCount;
        Long l7 = this.trackCount;
        StringBuilder sb = new StringBuilder("ParkArea(type=");
        sb.append(str);
        sb.append(", location=");
        sb.append(m6pVar);
        sb.append(", countryId=");
        coi.t(sb, l, ", stateId=", l2, ", cityId=");
        sb.append(l3);
        sb.append(", areaId=");
        sb.append(j);
        rr4.B(sb, ", areaName=", str2, ", slug=", str3);
        sb.append(", mapUrl=");
        sb.append(str4);
        sb.append(", popularity=");
        sb.append(d);
        sb.append(", trailCount=");
        sb.append(l4);
        sb.append(", reviewCount=");
        sb.append(l5);
        sb.append(", photoCount=");
        sb.append(l6);
        sb.append(", trackCount=");
        sb.append(l7);
        sb.append(")");
        return sb.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l6p(Long l, Long l2, Long l3, long j, String str) {
        this(null, null, l, l2, l3, j, str, null, null, null, null, null, null, null);
        str.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l6p(long j, String str) {
        this(null, null, null, null, null, j, str, null, null, null, null, null, null, null);
        str.getClass();
    }
}
