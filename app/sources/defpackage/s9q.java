package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\t\u0010\u0005R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u0010"}, d2 = {"Ls9q;", "", "", "a", "Ljava/lang/Double;", "()Ljava/lang/Double;", "distanceTo", "b", "latitude", "c", "longitude", "Lx9q;", DateTokenConverter.CONVERTER_KEY, "Lx9q;", "()Lx9q;", a8k.MAP_MARKER_TYPE, "gallery-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class s9q {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("distanceTo")
    private final Double distanceTo;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("latitude")
    private final Double latitude;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("longitude")
    private final Double longitude;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName(a8k.MAP_MARKER_TYPE)
    private final x9q photo;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Double getDistanceTo() {
        return this.distanceTo;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final x9q getPhoto() {
        return this.photo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s9q)) {
            return false;
        }
        s9q s9qVar = (s9q) obj;
        return Intrinsics.f(this.distanceTo, s9qVar.distanceTo) && Intrinsics.f(this.latitude, s9qVar.latitude) && Intrinsics.f(this.longitude, s9qVar.longitude) && Intrinsics.f(this.photo, s9qVar.photo);
    }

    public final int hashCode() {
        return ((((((this.distanceTo == null ? 0 : this.distanceTo.hashCode()) * 31) + (this.latitude == null ? 0 : this.latitude.hashCode())) * 31) + (this.longitude == null ? 0 : this.longitude.hashCode())) * 31) + (this.photo != null ? this.photo.hashCode() : 0);
    }

    public final String toString() {
        return "PhotoPointResponse(distanceTo=" + this.distanceTo + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", photo=" + this.photo + ")";
    }
}
