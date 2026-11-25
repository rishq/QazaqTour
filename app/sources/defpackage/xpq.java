package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0015\u0010\fR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u0018\u0010\fR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\"\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u001eR\u001c\u0010%\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010\u001eR\u001c\u0010(\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010\u001eR\u001c\u0010.\u001a\u0004\u0018\u00010)8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001c\u00101\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010\n\u001a\u0004\b0\u0010\fR\"\u00108\u001a\n\u0012\u0004\u0012\u000203\u0018\u0001028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\"\u0010<\u001a\n\u0012\u0004\u0012\u000209\u0018\u0001028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b:\u00105\u001a\u0004\b;\u00107¨\u0006="}, d2 = {"Lxpq;", "", "", "a", "Ljava/lang/Long;", "getId", "()Ljava/lang/Long;", "id", "", "b", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "name", "Lomq;", "c", "Lomq;", "getDescription", "()Lomq;", "description", DateTokenConverter.CONVERTER_KEY, "getPoiType", "poiType", "e", "getPoiTypeLabel", "poiTypeLabel", "", "f", "Ljava/lang/Double;", "getLatitude", "()Ljava/lang/Double;", "latitude", "g", "getLongitude", "longitude", "h", "getElevation", "elevation", IntegerTokenConverter.CONVERTER_KEY, "getPopularity", "popularity", "Lopq;", "j", "Lopq;", "getProfilePhoto", "()Lopq;", "profilePhoto", "k", "getCategory", "category", "", "Ljqq;", "l", "Ljava/util/List;", "getTrailsNearby", "()Ljava/util/List;", "trailsNearby", "Lbmt;", "m", "getRelatedReviews", "relatedReviews", "shared-poi-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class xpq {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("id")
    private final Long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("name")
    private final String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("description")
    private final omq description;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("poiType")
    private final String poiType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("poiTypeLabel")
    private final String poiTypeLabel;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @SerializedName("latitude")
    private final Double latitude;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @SerializedName("longitude")
    private final Double longitude;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @SerializedName("elevation")
    private final Double elevation;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @SerializedName("popularity")
    private final Double popularity;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @SerializedName("profilePhoto")
    private final opq profilePhoto;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @SerializedName("category")
    private final String category;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @SerializedName("trailsNearby")
    private final List<jqq> trailsNearby;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @SerializedName("relatedReviews")
    private final List<bmt> relatedReviews;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [mpq] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r16v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v19, types: [y9a] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v1, types: [y9a] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.ArrayList] */
    public final ilq a(jft jftVar) {
        lpq lpqVar;
        n3l n3lVar;
        ?? arrayList;
        ?? arrayList2;
        jftVar.getClass();
        if (this.id == null) {
            k530.f("id is a required field");
            return null;
        }
        if (this.name == null) {
            k530.f("name is a required field");
            return null;
        }
        if (this.poiType == null) {
            k530.f("poiType is a required field");
            return null;
        }
        if (this.latitude == null) {
            k530.f("latitude is a required field");
            return null;
        }
        if (this.longitude == null) {
            k530.f("longitude is a required field");
            return null;
        }
        long jLongValue = this.id.longValue();
        String str = this.name;
        str.getClass();
        omq omqVar = this.description;
        mmq mmqVarA = omqVar != null ? omqVar.a() : null;
        kqq kqqVar = lqq.Companion;
        String str2 = this.poiType;
        kqqVar.getClass();
        lqq lqqVarA = kqq.a(str2);
        String str3 = this.poiTypeLabel;
        String str4 = str3 != null ? str3 : null;
        double dDoubleValue = this.latitude.doubleValue();
        double dDoubleValue2 = this.longitude.doubleValue();
        if (this.elevation != null) {
            lpqVar = null;
            n3lVar = new n3l(this.elevation.doubleValue());
        } else {
            lpqVar = null;
            n3lVar = null;
        }
        vie vieVar = new vie(dDoubleValue, dDoubleValue2, n3lVar);
        lpq lpqVar2 = this.popularity != null ? new lpq(this.popularity.doubleValue()) : lpqVar;
        boolean z = this.profilePhoto != null;
        opq opqVar = this.profilePhoto;
        ?? A = opqVar != null ? opqVar.a() : lpqVar;
        xlq xlqVar = ylq.Companion;
        String str5 = this.category;
        xlqVar.getClass();
        ylq ylqVarA = xlq.a(str5);
        List<jqq> list = this.trailsNearby;
        if (list != null) {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                iqq iqqVarB = ((jqq) it.next()).b();
                if (iqqVarB != null) {
                    arrayList.add(iqqVarB);
                }
            }
        } else {
            arrayList = y9a.b;
        }
        ?? r16 = arrayList;
        List<bmt> list2 = this.relatedReviews;
        if (list2 != null) {
            List<bmt> list3 = list2;
            arrayList2 = new ArrayList(jz4.q(10, list3));
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList2.add(jft.b((bmt) it2.next()));
            }
        } else {
            arrayList2 = y9a.b;
        }
        return new ilq(jLongValue, str, mmqVarA, lqqVarA, str4, null, vieVar, lpqVar2, z, A, ylqVarA, r16, arrayList2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xpq)) {
            return false;
        }
        xpq xpqVar = (xpq) obj;
        return Intrinsics.f(this.id, xpqVar.id) && Intrinsics.f(this.name, xpqVar.name) && Intrinsics.f(this.description, xpqVar.description) && Intrinsics.f(this.poiType, xpqVar.poiType) && Intrinsics.f(this.poiTypeLabel, xpqVar.poiTypeLabel) && Intrinsics.f(this.latitude, xpqVar.latitude) && Intrinsics.f(this.longitude, xpqVar.longitude) && Intrinsics.f(this.elevation, xpqVar.elevation) && Intrinsics.f(this.popularity, xpqVar.popularity) && Intrinsics.f(this.profilePhoto, xpqVar.profilePhoto) && Intrinsics.f(this.category, xpqVar.category) && Intrinsics.f(this.trailsNearby, xpqVar.trailsNearby) && Intrinsics.f(this.relatedReviews, xpqVar.relatedReviews);
    }

    public final int hashCode() {
        return ((((((((((((((((((((((((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.description == null ? 0 : this.description.hashCode())) * 31) + (this.poiType == null ? 0 : this.poiType.hashCode())) * 31) + (this.poiTypeLabel == null ? 0 : this.poiTypeLabel.hashCode())) * 31) + (this.latitude == null ? 0 : this.latitude.hashCode())) * 31) + (this.longitude == null ? 0 : this.longitude.hashCode())) * 31) + (this.elevation == null ? 0 : this.elevation.hashCode())) * 31) + (this.popularity == null ? 0 : this.popularity.hashCode())) * 31) + (this.profilePhoto == null ? 0 : this.profilePhoto.hashCode())) * 31) + (this.category == null ? 0 : this.category.hashCode())) * 31) + (this.trailsNearby == null ? 0 : this.trailsNearby.hashCode())) * 31) + (this.relatedReviews != null ? this.relatedReviews.hashCode() : 0);
    }

    public final String toString() {
        Long l = this.id;
        String str = this.name;
        omq omqVar = this.description;
        String str2 = this.poiType;
        String str3 = this.poiTypeLabel;
        Double d = this.latitude;
        Double d2 = this.longitude;
        Double d3 = this.elevation;
        Double d4 = this.popularity;
        opq opqVar = this.profilePhoto;
        String str4 = this.category;
        List<jqq> list = this.trailsNearby;
        List<bmt> list2 = this.relatedReviews;
        StringBuilder sbG = hza.g("PoiResponse(id=", l, ", name=", str, ", description=");
        sbG.append(omqVar);
        sbG.append(", poiType=");
        sbG.append(str2);
        sbG.append(", poiTypeLabel=");
        phd.o(sbG, str3, ", latitude=", d, ", longitude=");
        phd.n(sbG, d2, ", elevation=", d3, ", popularity=");
        sbG.append(d4);
        sbG.append(", profilePhoto=");
        sbG.append(opqVar);
        sbG.append(", category=");
        yjx.w(sbG, str4, ", trailsNearby=", list, ", relatedReviews=");
        return u.l(")", sbG, list2);
    }
}
