package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\nR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\n¨\u0006\u000f"}, d2 = {"Leqc;", "", "", "a", "Ljava/lang/String;", "id", "b", "listId", "c", "getName", "()Ljava/lang/String;", "name", DateTokenConverter.CONVERTER_KEY, "getSlug", "slug", "AllTrails.cmty:cmty-feed-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class eqc {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("id")
    private final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("listId")
    private final String listId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("name")
    private final String name;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("slug")
    private final String slug;

    public final long a() {
        String str = this.listId;
        if (str != null) {
            return Long.parseLong(str);
        }
        String str2 = this.id;
        if (str2 != null) {
            return Long.parseLong(str2);
        }
        return 0L;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eqc)) {
            return false;
        }
        eqc eqcVar = (eqc) obj;
        return Intrinsics.f(this.id, eqcVar.id) && Intrinsics.f(this.listId, eqcVar.listId) && Intrinsics.f(this.name, eqcVar.name) && Intrinsics.f(this.slug, eqcVar.slug);
    }

    public final int hashCode() {
        return ((((((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.listId == null ? 0 : this.listId.hashCode())) * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.slug != null ? this.slug.hashCode() : 0);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.listId;
        return rr4.r(rr4.w("FeedUserListResponse(id=", str, ", listId=", str2, ", name="), this.name, ", slug=", this.slug, ")");
    }
}
