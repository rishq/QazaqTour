package defpackage;

import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0005¨\u0006\u0010"}, d2 = {"Lyy9;", "", "", "a", "J", "()J", "remoteId", "", "b", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", LinkHeader.Parameters.Type, "c", "getEditGroupId", "editGroupId", "AllTrails:explore-report-issue-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class yy9 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("id")
    private final long remoteId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName(LinkHeader.Parameters.Type)
    private final String type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("editGroupId")
    private final long editGroupId;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getRemoteId() {
        return this.remoteId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yy9)) {
            return false;
        }
        yy9 yy9Var = (yy9) obj;
        return this.remoteId == yy9Var.remoteId && Intrinsics.f(this.type, yy9Var.type) && this.editGroupId == yy9Var.editGroupId;
    }

    public final int hashCode() {
        return Long.hashCode(this.editGroupId) + fbu.a(Long.hashCode(this.remoteId) * 31, 31, this.type);
    }

    public final String toString() {
        return hza.c(this.editGroupId, ", editGroupId=", ")", rr4.s(this.remoteId, "EditItem(remoteId=", ", type=", this.type));
    }
}
