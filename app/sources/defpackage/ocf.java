package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\f\u0010\u0005R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000e\u0010\nR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0005R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u0013\u0010\nR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010!\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0004\u001a\u0004\b \u0010\u0005R\u001c\u0010#\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u0004\u001a\u0004\b\"\u0010\u0005R\u001a\u0010&\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\u0004\u001a\u0004\b%\u0010\u0005R\u001c\u0010+\u001a\u0004\u0018\u00010'8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b$\u0010*R\u001c\u0010-\u001a\u0004\u0018\u00010'8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010)\u001a\u0004\b\u0010\u0010*¨\u0006."}, d2 = {"Locf;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "difficulty", "", "b", "Ljava/lang/Double;", "()Ljava/lang/Double;", "elevationGain", "c", "guideTrailOverview", DateTokenConverter.CONVERTER_KEY, "length", "e", "f", "name", "g", "order", "", "Ljava/lang/Integer;", "h", "()Ljava/lang/Integer;", "photoCount", "", "Lfbf;", "Ljava/util/List;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "photos", "j", "slug", "getStaticMapUrl", "staticMapUrl", "k", "getWebpStaticMapUrl", "webpStaticMapUrl", "", "l", "Ljava/lang/Long;", "()Ljava/lang/Long;", "trailId", "m", "mapId", "QazaqTour:guides-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class ocf {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("difficulty")
    private final String difficulty;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("elevationGain")
    private final Double elevationGain;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("guideTrailOverview")
    private final String guideTrailOverview;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("length")
    private final Double length;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("name")
    private final String name;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @SerializedName("order")
    private final Double order;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @SerializedName("photoCount")
    private final Integer photoCount;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @SerializedName("photos")
    private final List<fbf> photos;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @SerializedName("slug")
    private final String slug;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @SerializedName("staticMapUrl")
    private final String staticMapUrl;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @SerializedName("webpStaticMapUrl")
    private final String webpStaticMapUrl;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @SerializedName("trailId")
    private final Long trailId;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @SerializedName("verifiedMapId")
    private final Long mapId;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDifficulty() {
        return this.difficulty;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Double getElevationGain() {
        return this.elevationGain;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getGuideTrailOverview() {
        return this.guideTrailOverview;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Double getLength() {
        return this.length;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Long getMapId() {
        return this.mapId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ocf)) {
            return false;
        }
        ocf ocfVar = (ocf) obj;
        return Intrinsics.f(this.difficulty, ocfVar.difficulty) && Intrinsics.f(this.elevationGain, ocfVar.elevationGain) && Intrinsics.f(this.guideTrailOverview, ocfVar.guideTrailOverview) && Intrinsics.f(this.length, ocfVar.length) && Intrinsics.f(this.name, ocfVar.name) && Intrinsics.f(this.order, ocfVar.order) && Intrinsics.f(this.photoCount, ocfVar.photoCount) && Intrinsics.f(this.photos, ocfVar.photos) && Intrinsics.f(this.slug, ocfVar.slug) && Intrinsics.f(this.staticMapUrl, ocfVar.staticMapUrl) && Intrinsics.f(this.webpStaticMapUrl, ocfVar.webpStaticMapUrl) && Intrinsics.f(this.trailId, ocfVar.trailId) && Intrinsics.f(this.mapId, ocfVar.mapId);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Double getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Integer getPhotoCount() {
        return this.photoCount;
    }

    public final int hashCode() {
        return ((fbu.a((((((((((((((((((((this.difficulty == null ? 0 : this.difficulty.hashCode()) * 31) + (this.elevationGain == null ? 0 : this.elevationGain.hashCode())) * 31) + (this.guideTrailOverview == null ? 0 : this.guideTrailOverview.hashCode())) * 31) + (this.length == null ? 0 : this.length.hashCode())) * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.order == null ? 0 : this.order.hashCode())) * 31) + (this.photoCount == null ? 0 : this.photoCount.hashCode())) * 31) + (this.photos == null ? 0 : this.photos.hashCode())) * 31) + (this.slug == null ? 0 : this.slug.hashCode())) * 31) + (this.staticMapUrl == null ? 0 : this.staticMapUrl.hashCode())) * 31, 31, this.webpStaticMapUrl) + (this.trailId == null ? 0 : this.trailId.hashCode())) * 31) + (this.mapId != null ? this.mapId.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final List getPhotos() {
        return this.photos;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getSlug() {
        return this.slug;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Long getTrailId() {
        return this.trailId;
    }

    public final String toString() {
        String str = this.difficulty;
        Double d = this.elevationGain;
        String str2 = this.guideTrailOverview;
        Double d2 = this.length;
        String str3 = this.name;
        Double d3 = this.order;
        Integer num = this.photoCount;
        List<fbf> list = this.photos;
        String str4 = this.slug;
        String str5 = this.staticMapUrl;
        String str6 = this.webpStaticMapUrl;
        Long l = this.trailId;
        Long l2 = this.mapId;
        StringBuilder sb = new StringBuilder("GuideTrailApiModel(difficulty=");
        sb.append(str);
        sb.append(", elevationGain=");
        sb.append(d);
        sb.append(", guideTrailOverview=");
        phd.o(sb, str2, ", length=", d2, ", name=");
        phd.o(sb, str3, ", order=", d3, ", photoCount=");
        sb.append(num);
        sb.append(", photos=");
        sb.append(list);
        sb.append(", slug=");
        rr4.B(sb, str4, ", staticMapUrl=", str5, ", webpStaticMapUrl=");
        sb.append(str6);
        sb.append(", trailId=");
        sb.append(l);
        sb.append(", mapId=");
        return h18.m(sb, l2, ")");
    }
}
