package defpackage;

import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\f"}, d2 = {"Lxw4;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", LinkHeader.Parameters.Rel, "href", "c", "getMethod", "method", "QazaqTour.cmty:cmty-collab-lists-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class xw4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName(LinkHeader.Parameters.Rel)
    private final String rel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("href")
    private final String href;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("method")
    private final String method;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getHref() {
        return this.href;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getRel() {
        return this.rel;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xw4)) {
            return false;
        }
        xw4 xw4Var = (xw4) obj;
        return Intrinsics.f(this.rel, xw4Var.rel) && Intrinsics.f(this.href, xw4Var.href) && Intrinsics.f(this.method, xw4Var.method);
    }

    public final int hashCode() {
        return ((((this.rel == null ? 0 : this.rel.hashCode()) * 31) + (this.href == null ? 0 : this.href.hashCode())) * 31) + (this.method != null ? this.method.hashCode() : 0);
    }

    public final String toString() {
        String str = this.rel;
        String str2 = this.href;
        return u.p(rr4.w("CollaboratorLinkApiModel(rel=", str, ", href=", str2, ", method="), this.method, ")");
    }
}
