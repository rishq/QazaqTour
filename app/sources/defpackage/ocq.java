package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R$\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u0003\u0010\u000b¨\u0006\r"}, d2 = {"Locq;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "smoothedElevationPolyline", "", "Ls9q;", "Ljava/util/List;", "()Ljava/util/List;", "locations", "gallery-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class ocq {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("smoothedElevationPolyline")
    private final String smoothedElevationPolyline;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("locations")
    private final List<s9q> locations;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getLocations() {
        return this.locations;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getSmoothedElevationPolyline() {
        return this.smoothedElevationPolyline;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ocq)) {
            return false;
        }
        ocq ocqVar = (ocq) obj;
        return Intrinsics.f(this.smoothedElevationPolyline, ocqVar.smoothedElevationPolyline) && Intrinsics.f(this.locations, ocqVar.locations);
    }

    public final int hashCode() {
        return ((this.smoothedElevationPolyline == null ? 0 : this.smoothedElevationPolyline.hashCode()) * 31) + (this.locations != null ? this.locations.hashCode() : 0);
    }

    public final String toString() {
        return coi.h("PhotosTourResponse(smoothedElevationPolyline=", this.smoothedElevationPolyline, ", locations=", this.locations, ")");
    }
}
