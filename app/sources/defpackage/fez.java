package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000e\u001a\u0004\b\b\u0010\u000f¨\u0006\u0011"}, d2 = {"Lfez;", "", "Lg40;", "a", "J", "()J", "trailId", "", "b", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "trailName", "Ln3l;", "D", "()D", "trailLength", "QazaqTour.base:base-trackrecorder"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class fez {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("trailId")
    private final long trailId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("trailName")
    private final String trailName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("trailLength")
    private final double trailLength;

    public fez(double d, long j, String str) {
        this.trailId = j;
        this.trailName = str;
        this.trailLength = d;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getTrailId() {
        return this.trailId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final double getTrailLength() {
        return this.trailLength;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTrailName() {
        return this.trailName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fez)) {
            return false;
        }
        fez fezVar = (fez) obj;
        return this.trailId == fezVar.trailId && Intrinsics.f(this.trailName, fezVar.trailName) && n3l.g(this.trailLength, fezVar.trailLength);
    }

    public final int hashCode() {
        return Double.hashCode(this.trailLength) + fbu.a(Long.hashCode(this.trailId) * 31, 31, this.trailName);
    }

    public final String toString() {
        String strJ = d6e.j(this.trailId, "TrailRemoteId(id=", ")");
        String str = this.trailName;
        return u.p(rr4.w("TrackRecorderTrail(trailId=", strJ, ", trailName=", str, ", trailLength="), n3l.k(this.trailLength), ")");
    }
}
