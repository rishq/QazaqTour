package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0019\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lnu6;", "", "", "a", "Ljava/lang/String;", "getDetail", "()Ljava/lang/String;", "detail", "Lb40;", "b", "Lb40;", "getMap", "()Lb40;", b40.PRESENTATION_TYPE_MAP, "", "c", "Ljava/lang/Long;", "getLiveShareSessionId", "()Ljava/lang/Long;", "liveShareSessionId", "", DateTokenConverter.CONVERTER_KEY, "Z", "getCombineSegments", "()Z", "combineSegments", "review-flow-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class nu6 {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName(b40.PRESENTATION_TYPE_MAP)
    @iuj
    private final b40 map;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("lifeline_session_id")
    @iuj
    private final Long liveShareSessionId;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("detail")
    @iuj
    private final String detail = "deep";

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("combine_segments")
    @iuj
    private final boolean combineSegments = false;

    public nu6(b40 b40Var, Long l) {
        this.map = b40Var;
        this.liveShareSessionId = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nu6)) {
            return false;
        }
        nu6 nu6Var = (nu6) obj;
        return Intrinsics.f(this.detail, nu6Var.detail) && Intrinsics.f(this.map, nu6Var.map) && Intrinsics.f(this.liveShareSessionId, nu6Var.liveShareSessionId) && this.combineSegments == nu6Var.combineSegments;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.combineSegments) + ((((this.map.hashCode() + (this.detail.hashCode() * 31)) * 31) + (this.liveShareSessionId == null ? 0 : this.liveShareSessionId.hashCode())) * 31);
    }

    public final String toString() {
        return "CreateMapRequest(detail=" + this.detail + ", map=" + this.map + ", liveShareSessionId=" + this.liveShareSessionId + ", combineSegments=" + this.combineSegments + ")";
    }
}
