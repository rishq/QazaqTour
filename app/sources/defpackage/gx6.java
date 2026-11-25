package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"Lgx6;", "", "Lb40;", "a", "Lb40;", "()Lb40;", b40.PRESENTATION_TYPE_MAP, "crop-recording-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class gx6 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName(b40.PRESENTATION_TYPE_MAP)
    private final b40 map;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final b40 getMap() {
        return this.map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gx6) && Intrinsics.f(this.map, ((gx6) obj).map);
    }

    public final int hashCode() {
        return this.map.hashCode();
    }

    public final String toString() {
        return "CropMapPolylinesResponse(map=" + this.map + ")";
    }
}
