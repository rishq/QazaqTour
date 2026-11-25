package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\n"}, d2 = {"La0a;", "", "", "a", "J", "c", "()J", "totalAccumulatedMs", "b", "segmentStartMs", "AllTrails.base:base-trackrecorder"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class a0a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("accumulatedMs")
    private final long totalAccumulatedMs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("segmentStartMs")
    private final long segmentStartMs;

    public a0a(long j, long j2) {
        this.totalAccumulatedMs = j;
        this.segmentStartMs = j2;
    }

    public final long a() {
        long j = this.segmentStartMs;
        long j2 = this.totalAccumulatedMs;
        if (j <= 0) {
            return j2;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.segmentStartMs;
        return j2 + (jCurrentTimeMillis >= 0 ? jCurrentTimeMillis : 0L);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getSegmentStartMs() {
        return this.segmentStartMs;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getTotalAccumulatedMs() {
        return this.totalAccumulatedMs;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0a)) {
            return false;
        }
        a0a a0aVar = (a0a) obj;
        return this.totalAccumulatedMs == a0aVar.totalAccumulatedMs && this.segmentStartMs == a0aVar.segmentStartMs;
    }

    public final int hashCode() {
        return Long.hashCode(this.segmentStartMs) + (Long.hashCode(this.totalAccumulatedMs) * 31);
    }

    public final String toString() {
        long j = this.totalAccumulatedMs;
        return d6e.r(fbu.p(j, "ElapsedTimeInfo(totalAccumulatedMs=", ", segmentStartMs="), ")", this.segmentStartMs);
    }

    public /* synthetic */ a0a(int i) {
        this(0L, 0L);
    }

    public a0a() {
        this(0);
    }
}
