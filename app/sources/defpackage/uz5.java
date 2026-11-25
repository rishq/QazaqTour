package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u0000 82\u00020\u0001:\u00019B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JF\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000eR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010\u0010R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b$\u0010\u0010R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010\u0013R\u0013\u0010)\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0013\u0010+\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b*\u0010(R\u0013\u0010-\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b,\u0010(R\u0013\u0010/\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b.\u0010(R\u0013\u00101\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b0\u0010(R\u0013\u00103\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b2\u0010(R\u0013\u00105\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b4\u0010(R\u0013\u00107\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b6\u0010(¨\u0006:"}, d2 = {"Luz5;", "", "Lwq10;", "user", "", "Lu26;", "connectionStatuses", "Lsdi;", "links", "Ljpx;", "suggestionContext", "<init>", "(Lwq10;Ljava/util/List;Ljava/util/List;Ljpx;)V", "component1", "()Lwq10;", "component2", "()Ljava/util/List;", "component3", "component4", "()Ljpx;", "copy", "(Lwq10;Ljava/util/List;Ljava/util/List;Ljpx;)Luz5;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lwq10;", "getUser", "Ljava/util/List;", "getConnectionStatuses", "getLinks", "Ljpx;", "getSuggestionContext", "getActionLink", "()Lsdi;", "actionLink", "getDismissLink", "dismissLink", "getBlockLink", "blockLink", "getUnblockLink", "unblockLink", "getRemoveFollowerLink", "removeFollowerLink", "getRequestFollowLink", "requestFollowLink", "getAcceptLink", "acceptLink", "getDenyLink", "denyLink", "Companion", "a", "QazaqTour.cmty:cmty-connections-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
@v39
public final /* data */ class uz5 {
    private static final List<wdi> AllowedActionTypes;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final HashSet<wdi> UnfollowActionTypes;

    @SerializedName("status")
    private final List<u26> connectionStatuses;

    @SerializedName("links")
    private final List<sdi> links;

    @SerializedName("suggestionContext")
    private final jpx suggestionContext;

    @SerializedName("user")
    private final wq10 user;

    static {
        wdi wdiVar = wdi.RequestFollow;
        wdi wdiVar2 = wdi.RequestFollowBack;
        wdi wdiVar3 = wdi.Retract;
        wdi wdiVar4 = wdi.Unfollow;
        AllowedActionTypes = iz4.j(wdiVar, wdiVar2, wdiVar3, wdiVar4, wdi.Unblock, wdi.Block);
        UnfollowActionTypes = CollectionsKt.K0(iz4.j(wdiVar3, wdiVar4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public uz5(wq10 wq10Var, List<? extends u26> list, List<sdi> list2, jpx jpxVar) {
        wq10Var.getClass();
        list.getClass();
        list2.getClass();
        this.user = wq10Var;
        this.connectionStatuses = list;
        this.links = list2;
        this.suggestionContext = jpxVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ uz5 copy$default(uz5 uz5Var, wq10 wq10Var, List list, List list2, jpx jpxVar, int i, Object obj) {
        if ((i & 1) != 0) {
            wq10Var = uz5Var.user;
        }
        if ((i & 2) != 0) {
            list = uz5Var.connectionStatuses;
        }
        if ((i & 4) != 0) {
            list2 = uz5Var.links;
        }
        if ((i & 8) != 0) {
            jpxVar = uz5Var.suggestionContext;
        }
        return uz5Var.copy(wq10Var, list, list2, jpxVar);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final wq10 getUser() {
        return this.user;
    }

    public final List<u26> component2() {
        return this.connectionStatuses;
    }

    public final List<sdi> component3() {
        return this.links;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final jpx getSuggestionContext() {
        return this.suggestionContext;
    }

    public final uz5 copy(wq10 user, List<? extends u26> connectionStatuses, List<sdi> links, jpx suggestionContext) {
        user.getClass();
        connectionStatuses.getClass();
        links.getClass();
        return new uz5(user, connectionStatuses, links, suggestionContext);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof uz5)) {
            return false;
        }
        uz5 uz5Var = (uz5) other;
        return Intrinsics.f(this.user, uz5Var.user) && Intrinsics.f(this.connectionStatuses, uz5Var.connectionStatuses) && Intrinsics.f(this.links, uz5Var.links) && Intrinsics.f(this.suggestionContext, uz5Var.suggestionContext);
    }

    public final sdi getAcceptLink() {
        Object next;
        Iterator<T> it = this.links.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((sdi) next).getRel() == wdi.Accept) {
                return (sdi) next;
            }
        }
        next = null;
        return (sdi) next;
    }

    public final sdi getActionLink() {
        Object obj;
        List<sdi> list = this.links;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (AllowedActionTypes.contains(((sdi) obj2).getRel())) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int iIndexOf = AllowedActionTypes.indexOf(((sdi) next).getRel());
                do {
                    Object next2 = it.next();
                    int iIndexOf2 = AllowedActionTypes.indexOf(((sdi) next2).getRel());
                    if (iIndexOf > iIndexOf2) {
                        next = next2;
                        iIndexOf = iIndexOf2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (sdi) obj;
    }

    public final sdi getBlockLink() {
        Object next;
        Iterator<T> it = this.links.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((sdi) next).getRel() == wdi.Block) {
                return (sdi) next;
            }
        }
        next = null;
        return (sdi) next;
    }

    public final List<u26> getConnectionStatuses() {
        return this.connectionStatuses;
    }

    public final sdi getDenyLink() {
        Object next;
        Iterator<T> it = this.links.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((sdi) next).getRel() == wdi.Deny) {
                return (sdi) next;
            }
        }
        next = null;
        return (sdi) next;
    }

    public final sdi getDismissLink() {
        Object next;
        Iterator<T> it = this.links.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((sdi) next).getRel() == wdi.Dismiss) {
                return (sdi) next;
            }
        }
        next = null;
        return (sdi) next;
    }

    public final List<sdi> getLinks() {
        return this.links;
    }

    public final sdi getRemoveFollowerLink() {
        Object next;
        Iterator<T> it = this.links.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((sdi) next).getRel() == wdi.RemoveFollower) {
                return (sdi) next;
            }
        }
        next = null;
        return (sdi) next;
    }

    public final sdi getRequestFollowLink() {
        Object next;
        Iterator<T> it = this.links.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((sdi) next).getRel() == wdi.RequestFollow) {
                return (sdi) next;
            }
        }
        next = null;
        return (sdi) next;
    }

    public final jpx getSuggestionContext() {
        return this.suggestionContext;
    }

    public final sdi getUnblockLink() {
        Object next;
        Iterator<T> it = this.links.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((sdi) next).getRel() == wdi.Unblock) {
                return (sdi) next;
            }
        }
        next = null;
        return (sdi) next;
    }

    public final wq10 getUser() {
        return this.user;
    }

    public int hashCode() {
        return fbu.b(fbu.b(this.user.hashCode() * 31, 31, this.connectionStatuses), 31, this.links) + (this.suggestionContext == null ? 0 : this.suggestionContext.hashCode());
    }

    public String toString() {
        return "Connection(user=" + this.user + ", connectionStatuses=" + this.connectionStatuses + ", links=" + this.links + ", suggestionContext=" + this.suggestionContext + ")";
    }

    /* JADX INFO: renamed from: uz5$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<wdi> getAllowedActionTypes() {
            return uz5.AllowedActionTypes;
        }

        public final HashSet<wdi> getUnfollowActionTypes() {
            return uz5.UnfollowActionTypes;
        }

        private Companion() {
        }
    }
}
