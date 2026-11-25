package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JH\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000eR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010\u0010R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b$\u0010\u0010R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010\u0013¨\u0006'"}, d2 = {"Le56;", "", "Lg26;", "pageInfo", "", "Luz5;", "connections", "Lgjc;", "links", "Ld56;", "metadata", "<init>", "(Lg26;Ljava/util/List;Ljava/util/List;Ld56;)V", "component1", "()Lg26;", "component2", "()Ljava/util/List;", "component3", "component4", "()Ld56;", "copy", "(Lg26;Ljava/util/List;Ljava/util/List;Ld56;)Le56;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lg26;", "getPageInfo", "Ljava/util/List;", "getConnections", "getLinks", "Ld56;", "getMetadata", "AllTrails.cmty:cmty-connections-service"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class e56 {

    @SerializedName("connections")
    private final List<uz5> connections;

    @SerializedName("links")
    private final List<gjc> links;

    @SerializedName("meta")
    private final d56 metadata;

    @SerializedName("pageInfo")
    private final g26 pageInfo;

    public e56(g26 g26Var, List<uz5> list, List<gjc> list2, d56 d56Var) {
        list.getClass();
        list2.getClass();
        this.pageInfo = g26Var;
        this.connections = list;
        this.links = list2;
        this.metadata = d56Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ e56 copy$default(e56 e56Var, g26 g26Var, List list, List list2, d56 d56Var, int i, Object obj) {
        if ((i & 1) != 0) {
            g26Var = e56Var.pageInfo;
        }
        if ((i & 2) != 0) {
            list = e56Var.connections;
        }
        if ((i & 4) != 0) {
            list2 = e56Var.links;
        }
        if ((i & 8) != 0) {
            d56Var = e56Var.metadata;
        }
        return e56Var.copy(g26Var, list, list2, d56Var);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final g26 getPageInfo() {
        return this.pageInfo;
    }

    public final List<uz5> component2() {
        return this.connections;
    }

    public final List<gjc> component3() {
        return this.links;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final d56 getMetadata() {
        return this.metadata;
    }

    public final e56 copy(g26 pageInfo, List<uz5> connections, List<gjc> links, d56 metadata) {
        connections.getClass();
        links.getClass();
        return new e56(pageInfo, connections, links, metadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof e56)) {
            return false;
        }
        e56 e56Var = (e56) other;
        return Intrinsics.f(this.pageInfo, e56Var.pageInfo) && Intrinsics.f(this.connections, e56Var.connections) && Intrinsics.f(this.links, e56Var.links) && Intrinsics.f(this.metadata, e56Var.metadata);
    }

    public final List<uz5> getConnections() {
        return this.connections;
    }

    public final List<gjc> getLinks() {
        return this.links;
    }

    public final d56 getMetadata() {
        return this.metadata;
    }

    public final g26 getPageInfo() {
        return this.pageInfo;
    }

    public int hashCode() {
        return fbu.b(fbu.b((this.pageInfo == null ? 0 : this.pageInfo.hashCode()) * 31, 31, this.connections), 31, this.links) + (this.metadata != null ? this.metadata.hashCode() : 0);
    }

    public String toString() {
        return "ConnectionsPageResponse(pageInfo=" + this.pageInfo + ", connections=" + this.connections + ", links=" + this.links + ", metadata=" + this.metadata + ")";
    }

    public /* synthetic */ e56(g26 g26Var, List list, List list2, d56 d56Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(g26Var, list, list2, (i & 8) != 0 ? null : d56Var);
    }
}
