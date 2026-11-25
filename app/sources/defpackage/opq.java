package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\f¨\u0006\u0011"}, d2 = {"Lopq;", "", "Loqq;", "a", "Loqq;", "getUser", "()Loqq;", "user", "", "b", "Ljava/lang/String;", "getCreatedAt", "()Ljava/lang/String;", "createdAt", "c", "getAttribution", "attribution", "shared-poi-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class opq {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("user")
    private final oqq user;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("created_at")
    private final String createdAt;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("attribution")
    private final String attribution;

    public final mpq a() {
        oqq oqqVar = this.user;
        return new mpq(oqqVar != null ? oqqVar.a() : null, this.createdAt, this.attribution);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof opq)) {
            return false;
        }
        opq opqVar = (opq) obj;
        return Intrinsics.f(this.user, opqVar.user) && Intrinsics.f(this.createdAt, opqVar.createdAt) && Intrinsics.f(this.attribution, opqVar.attribution);
    }

    public final int hashCode() {
        return ((((this.user == null ? 0 : this.user.hashCode()) * 31) + (this.createdAt == null ? 0 : this.createdAt.hashCode())) * 31) + (this.attribution != null ? this.attribution.hashCode() : 0);
    }

    public final String toString() {
        oqq oqqVar = this.user;
        String str = this.createdAt;
        String str2 = this.attribution;
        StringBuilder sb = new StringBuilder("PoiProfilePhotoResponse(user=");
        sb.append(oqqVar);
        sb.append(", createdAt=");
        sb.append(str);
        sb.append(", attribution=");
        return u.p(sb, str2, ")");
    }
}
