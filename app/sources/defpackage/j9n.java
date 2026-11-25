package defpackage;

import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, d2 = {"Lj9n;", "", "Lk9n;", LinkHeader.Parameters.Rel, "", "href", "payload", "<init>", "(Lk9n;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lk9n;", "component2", "()Ljava/lang/String;", "component3", "copy", "(Lk9n;Ljava/lang/String;Ljava/lang/String;)Lj9n;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lk9n;", "getRel", "Ljava/lang/String;", "getHref", "getPayload", "QazaqTour.cmty:cmty-notifications-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class j9n {

    @SerializedName("href")
    private final String href;

    @SerializedName("payload")
    private final String payload;

    @SerializedName(LinkHeader.Parameters.Rel)
    private final k9n rel;

    public j9n(k9n k9nVar, String str, String str2) {
        k9nVar.getClass();
        str.getClass();
        this.rel = k9nVar;
        this.href = str;
        this.payload = str2;
    }

    public static /* synthetic */ j9n copy$default(j9n j9nVar, k9n k9nVar, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            k9nVar = j9nVar.rel;
        }
        if ((i & 2) != 0) {
            str = j9nVar.href;
        }
        if ((i & 4) != 0) {
            str2 = j9nVar.payload;
        }
        return j9nVar.copy(k9nVar, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final k9n getRel() {
        return this.rel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHref() {
        return this.href;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPayload() {
        return this.payload;
    }

    public final j9n copy(k9n rel, String href, String payload) {
        rel.getClass();
        href.getClass();
        return new j9n(rel, href, payload);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof j9n)) {
            return false;
        }
        j9n j9nVar = (j9n) other;
        return this.rel == j9nVar.rel && Intrinsics.f(this.href, j9nVar.href) && Intrinsics.f(this.payload, j9nVar.payload);
    }

    public final String getHref() {
        return this.href;
    }

    public final String getPayload() {
        return this.payload;
    }

    public final k9n getRel() {
        return this.rel;
    }

    public int hashCode() {
        return fbu.a(this.rel.hashCode() * 31, 31, this.href) + (this.payload == null ? 0 : this.payload.hashCode());
    }

    public String toString() {
        k9n k9nVar = this.rel;
        String str = this.href;
        String str2 = this.payload;
        StringBuilder sb = new StringBuilder("NotificationLinkApiModel(rel=");
        sb.append(k9nVar);
        sb.append(", href=");
        sb.append(str);
        sb.append(", payload=");
        return u.p(sb, str2, ")");
    }
}
