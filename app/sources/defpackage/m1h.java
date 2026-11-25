package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0007\u0003R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\b"}, d2 = {"Lm1h;", "", "Lm1h$b;", "a", "Lm1h$b;", "()Lm1h$b;", "result", "b", "AllTrails:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class m1h {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("result")
    private final b result;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005¨\u0006\t"}, d2 = {"Lm1h$a;", "", "", "a", "Ljava/lang/Double;", "()Ljava/lang/Double;", "latitude", "b", "longitude", "AllTrails:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("latitude")
        private final Double latitude;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("longitude")
        private final Double longitude;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Double getLatitude() {
            return this.latitude;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Double getLongitude() {
            return this.longitude;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.latitude, aVar.latitude) && Intrinsics.f(this.longitude, aVar.longitude);
        }

        public final int hashCode() {
            return ((this.latitude == null ? 0 : this.latitude.hashCode()) * 31) + (this.longitude != null ? this.longitude.hashCode() : 0);
        }

        public final String toString() {
            return "IpLocationResponse(latitude=" + this.latitude + ", longitude=" + this.longitude + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"Lm1h$b;", "", "Lm1h$a;", "a", "Lm1h$a;", "()Lm1h$a;", "location", "AllTrails:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("location")
        private final a location;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getLocation() {
            return this.location;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.f(this.location, ((b) obj).location);
        }

        public final int hashCode() {
            if (this.location == null) {
                return 0;
            }
            return this.location.hashCode();
        }

        public final String toString() {
            return "IpLocationResultResponse(location=" + this.location + ")";
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getResult() {
        return this.result;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m1h) && Intrinsics.f(this.result, ((m1h) obj).result);
    }

    public final int hashCode() {
        if (this.result == null) {
            return 0;
        }
        return this.result.hashCode();
    }

    public final String toString() {
        return "IpLocationResponseApiModel(result=" + this.result + ")";
    }
}
