package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Luy9;", "", "", "a", "J", "()J", "remoteId", "b", "Ljava/lang/Long;", "getTargetObjectId", "()Ljava/lang/Long;", "targetObjectId", "c", "getTargetVersionId", "targetVersionId", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "getType", "()Ljava/lang/String;", LinkHeader.Parameters.Type, "QazaqTour:explore-report-issue-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class uy9 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("id")
    private final long remoteId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("targetObjectId")
    private final Long targetObjectId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("targetVersionId")
    private final Long targetVersionId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName(LinkHeader.Parameters.Type)
    private final String type;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getRemoteId() {
        return this.remoteId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uy9)) {
            return false;
        }
        uy9 uy9Var = (uy9) obj;
        return this.remoteId == uy9Var.remoteId && Intrinsics.f(this.targetObjectId, uy9Var.targetObjectId) && Intrinsics.f(this.targetVersionId, uy9Var.targetVersionId) && Intrinsics.f(this.type, uy9Var.type);
    }

    public final int hashCode() {
        return (((((Long.hashCode(this.remoteId) * 31) + (this.targetObjectId == null ? 0 : this.targetObjectId.hashCode())) * 31) + (this.targetVersionId == null ? 0 : this.targetVersionId.hashCode())) * 31) + (this.type != null ? this.type.hashCode() : 0);
    }

    public final String toString() {
        long j = this.remoteId;
        Long l = this.targetObjectId;
        Long l2 = this.targetVersionId;
        String str = this.type;
        StringBuilder sbU = d6e.u("EditGroup(remoteId=", j, ", targetObjectId=", l);
        sbU.append(", targetVersionId=");
        sbU.append(l2);
        sbU.append(", type=");
        sbU.append(str);
        sbU.append(")");
        return sbU.toString();
    }
}
