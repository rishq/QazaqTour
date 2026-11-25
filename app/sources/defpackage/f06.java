package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0005\u001a\u0004\b\t\u0010\u0006¨\u0006\u000b"}, d2 = {"Lf06;", "", "", "Ly16;", "a", "Ljava/util/List;", "()Ljava/util/List;", "links", "Lw26;", "b", "statuses", "AllTrails.cmty:cmty-connections-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class f06 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("links")
    private final List<y16> links;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("status")
    private final List<w26> statuses;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getLinks() {
        return this.links;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getStatuses() {
        return this.statuses;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f06)) {
            return false;
        }
        f06 f06Var = (f06) obj;
        return Intrinsics.f(this.links, f06Var.links) && Intrinsics.f(this.statuses, f06Var.statuses);
    }

    public final int hashCode() {
        return ((this.links == null ? 0 : this.links.hashCode()) * 31) + (this.statuses != null ? this.statuses.hashCode() : 0);
    }

    public final String toString() {
        return coi.i("ConnectionApiModel(links=", ", statuses=", ")", this.links, this.statuses);
    }
}
