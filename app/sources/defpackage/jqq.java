package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\u0015¨\u0006\u001d"}, d2 = {"Ljqq;", "", "", "a", "Ljava/lang/Long;", "getId", "()Ljava/lang/Long;", "id", "b", "getMapId", "mapId", "", "c", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "name", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Double;", "getRating", "()Ljava/lang/Double;", "rating", "e", "getLength", "length", "f", "getDifficulty", "difficulty", "shared-poi-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class jqq {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("id")
    private final Long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("mapId")
    private final Long mapId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("name")
    private final String name;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("rating")
    private final Double rating;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("length")
    private final Double length;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @SerializedName("difficulty")
    private final Double difficulty;

    public static void a(Long l, String str) {
        y.h("PoiTrailNearbyResponse", "Missing required field for trail " + l + ": " + str);
    }

    public final iqq b() {
        if (this.id == null) {
            a(null, "id");
            return null;
        }
        if (this.mapId == null) {
            a(this.id, "mapId");
            return null;
        }
        if (this.name == null) {
            a(this.id, "name");
            return null;
        }
        if (this.rating == null) {
            a(this.id, "rating");
            return null;
        }
        if (this.length == null) {
            a(this.id, "length");
            return null;
        }
        Double d = this.difficulty;
        Long l = this.id;
        if (d != null) {
            return new iqq(l.longValue(), this.mapId.longValue(), this.name, this.rating.doubleValue(), this.length.doubleValue(), this.difficulty.doubleValue());
        }
        a(l, "difficulty");
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jqq)) {
            return false;
        }
        jqq jqqVar = (jqq) obj;
        return Intrinsics.f(this.id, jqqVar.id) && Intrinsics.f(this.mapId, jqqVar.mapId) && Intrinsics.f(this.name, jqqVar.name) && Intrinsics.f(this.rating, jqqVar.rating) && Intrinsics.f(this.length, jqqVar.length) && Intrinsics.f(this.difficulty, jqqVar.difficulty);
    }

    public final int hashCode() {
        return ((((((((((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.mapId == null ? 0 : this.mapId.hashCode())) * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.rating == null ? 0 : this.rating.hashCode())) * 31) + (this.length == null ? 0 : this.length.hashCode())) * 31) + (this.difficulty != null ? this.difficulty.hashCode() : 0);
    }

    public final String toString() {
        Long l = this.id;
        Long l2 = this.mapId;
        String str = this.name;
        Double d = this.rating;
        Double d2 = this.length;
        Double d3 = this.difficulty;
        StringBuilder sbD = phd.d("PoiTrailNearbyResponse(id=", l, ", mapId=", l2, ", name=");
        phd.o(sbD, str, ", rating=", d, ", length=");
        sbD.append(d2);
        sbD.append(", difficulty=");
        sbD.append(d3);
        sbD.append(")");
        return sbD.toString();
    }
}
