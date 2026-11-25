package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u000b"}, d2 = {"Lfx6;", "", "", "a", "Ljava/lang/Integer;", "getPointIndexStart", "()Ljava/lang/Integer;", "pointIndexStart", "b", "getPointIndexEnd", "pointIndexEnd", "crop-recording-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class fx6 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("point_index_start")
    private final Integer pointIndexStart;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("point_index_end")
    private final Integer pointIndexEnd;

    public fx6(Integer num, Integer num2) {
        this.pointIndexStart = num;
        this.pointIndexEnd = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fx6)) {
            return false;
        }
        fx6 fx6Var = (fx6) obj;
        return Intrinsics.f(this.pointIndexStart, fx6Var.pointIndexStart) && Intrinsics.f(this.pointIndexEnd, fx6Var.pointIndexEnd);
    }

    public final int hashCode() {
        return ((this.pointIndexStart == null ? 0 : this.pointIndexStart.hashCode()) * 31) + (this.pointIndexEnd != null ? this.pointIndexEnd.hashCode() : 0);
    }

    public final String toString() {
        return "CropMapPolylinesRequest(pointIndexStart=" + this.pointIndexStart + ", pointIndexEnd=" + this.pointIndexEnd + ")";
    }
}
