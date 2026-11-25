package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005¨\u0006\t"}, d2 = {"Lfnb;", "", "", "a", "Ljava/lang/Double;", "()Ljava/lang/Double;", "lat", "b", "lng", "AllTrails:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class fnb {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("lat")
    private final Double lat;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("lng")
    private final Double lng;

    public fnb(Double d, Double d2) {
        this.lat = d;
        this.lng = d2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Double getLat() {
        return this.lat;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Double getLng() {
        return this.lng;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fnb)) {
            return false;
        }
        fnb fnbVar = (fnb) obj;
        return Intrinsics.f(this.lat, fnbVar.lat) && Intrinsics.f(this.lng, fnbVar.lng);
    }

    public final int hashCode() {
        return ((this.lat == null ? 0 : this.lat.hashCode()) * 31) + (this.lng != null ? this.lng.hashCode() : 0);
    }

    public final String toString() {
        return "Point(lat=" + this.lat + ", lng=" + this.lng + ")";
    }
}
