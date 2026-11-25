package defpackage;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0018\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001b\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017¨\u0006\u001c"}, d2 = {"Lp1t;", "", "", "a", "J", "getBegin", "()J", "begin", "b", "Ljava/lang/Long;", "getEnd", "()Ljava/lang/Long;", "end", "Lr1t;", "c", "Lr1t;", "getRenderMode", "()Lr1t;", "renderMode", "", DateTokenConverter.CONVERTER_KEY, "Z", "getNeedsRepaint", "()Z", "needsRepaint", "e", "getPlacementChanged", "placementChanged", "sdk-base_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@v39
public final /* data */ class p1t {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("begin")
    private final long begin;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("end")
    private final Long end;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("render-mode")
    private final r1t renderMode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("needs-repaint")
    private final boolean needsRepaint;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("placement-changed")
    private final boolean placementChanged;

    public p1t(long j, Long l, r1t r1tVar, boolean z, boolean z2) {
        r1tVar.getClass();
        this.begin = j;
        this.end = l;
        this.renderMode = r1tVar;
        this.needsRepaint = z;
        this.placementChanged = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1t)) {
            return false;
        }
        p1t p1tVar = (p1t) obj;
        return this.begin == p1tVar.begin && Intrinsics.f(this.end, p1tVar.end) && this.renderMode == p1tVar.renderMode && this.needsRepaint == p1tVar.needsRepaint && this.placementChanged == p1tVar.placementChanged;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public final int hashCode() {
        int iHashCode = (this.renderMode.hashCode() + (((Long.hashCode(this.begin) * 31) + (this.end == null ? 0 : this.end.hashCode())) * 31)) * 31;
        boolean z = this.needsRepaint;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = (iHashCode + r0) * 31;
        boolean z2 = this.placementChanged;
        return i + (z2 ? 1 : z2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RenderFrameFinishedEventData(begin=");
        sb.append(this.begin);
        sb.append(", end=");
        sb.append(this.end);
        sb.append(", renderMode=");
        sb.append(this.renderMode);
        sb.append(", needsRepaint=");
        sb.append(this.needsRepaint);
        sb.append(", placementChanged=");
        return fbu.n(sb, this.placementChanged, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
