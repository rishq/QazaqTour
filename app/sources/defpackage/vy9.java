package defpackage;

import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u000b"}, d2 = {"Lvy9;", "", "", "a", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", LinkHeader.Parameters.Type, "b", "getTargetObjectId", "targetObjectId", "AllTrails:explore-report-issue-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class vy9 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName(LinkHeader.Parameters.Type)
    private final String type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("target_object_id")
    private final String targetObjectId;

    public vy9(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.type = str;
        this.targetObjectId = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vy9)) {
            return false;
        }
        vy9 vy9Var = (vy9) obj;
        return Intrinsics.f(this.type, vy9Var.type) && Intrinsics.f(this.targetObjectId, vy9Var.targetObjectId);
    }

    public final int hashCode() {
        return this.targetObjectId.hashCode() + (this.type.hashCode() * 31);
    }

    public final String toString() {
        return u.k("EditGroupRequest(type=", this.type, ", targetObjectId=", this.targetObjectId, ")");
    }
}
