package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000 &2\u00020\u0001:\u0001'B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J@\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0011R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\u0013R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b%\u0010\u0013¨\u0006("}, d2 = {"Lud3;", "", "Lvd3;", "pageInfo", "", "Lxd3;", "links", "Lqd3;", "comments", "<init>", "(Lvd3;Ljava/util/List;Ljava/util/List;)V", "Lgct;", "Ll25;", "toDomain-d1pmJ48", "()Ljava/lang/Object;", "toDomain", "component1", "()Lvd3;", "component2", "()Ljava/util/List;", "component3", "copy", "(Lvd3;Ljava/util/List;Ljava/util/List;)Lud3;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lvd3;", "getPageInfo", "Ljava/util/List;", "getLinks", "getComments", "Companion", "a", "QazaqTour.cmty:cmty-reactions-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class ud3 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("comments")
    private final List<qd3> comments;

    @SerializedName("links")
    private final List<xd3> links;

    @SerializedName("pageInfo")
    private final vd3 pageInfo;

    public ud3(vd3 vd3Var, List<xd3> list, List<qd3> list2) {
        this.pageInfo = vd3Var;
        this.links = list;
        this.comments = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ud3 copy$default(ud3 ud3Var, vd3 vd3Var, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            vd3Var = ud3Var.pageInfo;
        }
        if ((i & 2) != 0) {
            list = ud3Var.links;
        }
        if ((i & 4) != 0) {
            list2 = ud3Var.comments;
        }
        return ud3Var.copy(vd3Var, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final vd3 getPageInfo() {
        return this.pageInfo;
    }

    public final List<xd3> component2() {
        return this.links;
    }

    public final List<qd3> component3() {
        return this.comments;
    }

    public final ud3 copy(vd3 pageInfo, List<xd3> links, List<qd3> comments) {
        return new ud3(pageInfo, links, comments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ud3)) {
            return false;
        }
        ud3 ud3Var = (ud3) other;
        return Intrinsics.f(this.pageInfo, ud3Var.pageInfo) && Intrinsics.f(this.links, ud3Var.links) && Intrinsics.f(this.comments, ud3Var.comments);
    }

    public final List<qd3> getComments() {
        return this.comments;
    }

    public final List<xd3> getLinks() {
        return this.links;
    }

    public final vd3 getPageInfo() {
        return this.pageInfo;
    }

    public int hashCode() {
        return ((((this.pageInfo == null ? 0 : this.pageInfo.hashCode()) * 31) + (this.links == null ? 0 : this.links.hashCode())) * 31) + (this.comments != null ? this.comments.hashCode() : 0);
    }

    /* JADX INFO: renamed from: toDomain-d1pmJ48, reason: not valid java name */
    public final Object m649toDomaind1pmJ48() {
        List arrayList;
        List arrayList2;
        try {
            ect ectVar = gct.c;
            List<xd3> list = this.links;
            if (list != null) {
                List<xd3> list2 = list;
                arrayList = new ArrayList(jz4.q(10, list2));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    Object objM668toDomaind1pmJ48 = ((xd3) it.next()).m668toDomaind1pmJ48();
                    hzg.W(objM668toDomaind1pmJ48);
                    arrayList.add((l25.a) objM668toDomaind1pmJ48);
                }
            } else {
                arrayList = y9a.b;
            }
            List<qd3> list3 = this.comments;
            if (list3 != null) {
                List<qd3> list4 = list3;
                arrayList2 = new ArrayList(jz4.q(10, list4));
                Iterator<T> it2 = list4.iterator();
                while (it2.hasNext()) {
                    Object objM631toDomaind1pmJ48 = ((qd3) it2.next()).m631toDomaind1pmJ48();
                    hzg.W(objM631toDomaind1pmJ48);
                    arrayList2.add((q15) objM631toDomaind1pmJ48);
                }
            } else {
                arrayList2 = y9a.b;
            }
            return new l25(arrayList, arrayList2);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public String toString() {
        vd3 vd3Var = this.pageInfo;
        List<xd3> list = this.links;
        List<qd3> list2 = this.comments;
        StringBuilder sb = new StringBuilder("BlazesCommentPage(pageInfo=");
        sb.append(vd3Var);
        sb.append(", links=");
        sb.append(list);
        sb.append(", comments=");
        return u.l(")", sb, list2);
    }

    /* JADX INFO: renamed from: ud3$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ud3 toApi(l25 l25Var) {
            l25Var.getClass();
            return new ud3(null, xd3.INSTANCE.toApi(l25Var.getLinks()), qd3.INSTANCE.toApi(l25Var.getComments()));
        }

        private Companion() {
        }
    }
}
