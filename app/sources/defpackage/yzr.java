package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ<\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b \u0010\u000e¨\u0006!"}, d2 = {"Lyzr;", "", "Lg26;", "pageInfo", "", "Lf0s;", "connections", "Lgjc;", "links", "<init>", "(Lg26;Ljava/util/List;Ljava/util/List;)V", "component1", "()Lg26;", "component2", "()Ljava/util/List;", "component3", "copy", "(Lg26;Ljava/util/List;Ljava/util/List;)Lyzr;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lg26;", "getPageInfo", "Ljava/util/List;", "getConnections", "getLinks", "AllTrails.cmty:cmty-connections-service"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class yzr {

    @SerializedName("reactors")
    private final List<f0s> connections;

    @SerializedName("links")
    private final List<gjc> links;

    @SerializedName("pageInfo")
    private final g26 pageInfo;

    public yzr(g26 g26Var, List<f0s> list, List<gjc> list2) {
        list.getClass();
        list2.getClass();
        this.pageInfo = g26Var;
        this.connections = list;
        this.links = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ yzr copy$default(yzr yzrVar, g26 g26Var, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            g26Var = yzrVar.pageInfo;
        }
        if ((i & 2) != 0) {
            list = yzrVar.connections;
        }
        if ((i & 4) != 0) {
            list2 = yzrVar.links;
        }
        return yzrVar.copy(g26Var, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final g26 getPageInfo() {
        return this.pageInfo;
    }

    public final List<f0s> component2() {
        return this.connections;
    }

    public final List<gjc> component3() {
        return this.links;
    }

    public final yzr copy(g26 pageInfo, List<f0s> connections, List<gjc> links) {
        connections.getClass();
        links.getClass();
        return new yzr(pageInfo, connections, links);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof yzr)) {
            return false;
        }
        yzr yzrVar = (yzr) other;
        return Intrinsics.f(this.pageInfo, yzrVar.pageInfo) && Intrinsics.f(this.connections, yzrVar.connections) && Intrinsics.f(this.links, yzrVar.links);
    }

    public final List<f0s> getConnections() {
        return this.connections;
    }

    public final List<gjc> getLinks() {
        return this.links;
    }

    public final g26 getPageInfo() {
        return this.pageInfo;
    }

    public int hashCode() {
        return this.links.hashCode() + fbu.b((this.pageInfo == null ? 0 : this.pageInfo.hashCode()) * 31, 31, this.connections);
    }

    public String toString() {
        g26 g26Var = this.pageInfo;
        List<f0s> list = this.connections;
        List<gjc> list2 = this.links;
        StringBuilder sb = new StringBuilder("ReactionsPageResponse(pageInfo=");
        sb.append(g26Var);
        sb.append(", connections=");
        sb.append(list);
        sb.append(", links=");
        return u.l(")", sb, list2);
    }
}
