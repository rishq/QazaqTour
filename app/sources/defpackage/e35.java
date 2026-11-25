package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e35 {
    private final String description;
    private final List<a> links;
    private final l25 page;
    private final int totalCount;

    public e35(int i, String str, List<a> list, l25 l25Var) {
        str.getClass();
        list.getClass();
        l25Var.getClass();
        this.totalCount = i;
        this.description = str;
        this.links = list;
        this.page = l25Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ e35 copy$default(e35 e35Var, int i, String str, List list, l25 l25Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = e35Var.totalCount;
        }
        if ((i2 & 2) != 0) {
            str = e35Var.description;
        }
        if ((i2 & 4) != 0) {
            list = e35Var.links;
        }
        if ((i2 & 8) != 0) {
            l25Var = e35Var.page;
        }
        return e35Var.copy(i, str, list, l25Var);
    }

    public final int component1() {
        return this.totalCount;
    }

    public final String component2() {
        return this.description;
    }

    public final List<a> component3() {
        return this.links;
    }

    public final l25 component4() {
        return this.page;
    }

    public final e35 copy(int i, String str, List<a> list, l25 l25Var) {
        str.getClass();
        list.getClass();
        l25Var.getClass();
        return new e35(i, str, list, l25Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e35)) {
            return false;
        }
        e35 e35Var = (e35) obj;
        return this.totalCount == e35Var.totalCount && Intrinsics.f(this.description, e35Var.description) && Intrinsics.f(this.links, e35Var.links) && Intrinsics.f(this.page, e35Var.page);
    }

    public final String getDescription() {
        return this.description;
    }

    public final List<a> getLinks() {
        return this.links;
    }

    public final a getNewestCommentsFeedPostLink() {
        Object next;
        Iterator<T> it = this.links.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.f(((a) next).getType(), b35.INSTANCE)) {
                return (a) next;
            }
        }
        next = null;
        return (a) next;
    }

    public final a getOldestCommentsFeedPostLink() {
        Object next;
        Iterator<T> it = this.links.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.f(((a) next).getType(), c35.INSTANCE)) {
                return (a) next;
            }
        }
        next = null;
        return (a) next;
    }

    public final l25 getPage() {
        return this.page;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public int hashCode() {
        return this.page.hashCode() + fbu.b(fbu.a(Integer.hashCode(this.totalCount) * 31, 31, this.description), 31, this.links);
    }

    public String toString() {
        int i = this.totalCount;
        String str = this.description;
        List<a> list = this.links;
        l25 l25Var = this.page;
        StringBuilder sbM = yjx.m(i, "CommentSummary(totalCount=", ", description=", str, ", links=");
        sbM.append(list);
        sbM.append(", page=");
        sbM.append(l25Var);
        sbM.append(")");
        return sbM.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a {
        private final d35 type;
        private final String urlSuffix;

        private a(String str, d35 d35Var) {
            str.getClass();
            d35Var.getClass();
            this.urlSuffix = str;
            this.type = d35Var;
        }

        /* JADX INFO: renamed from: copy-s_uiT9s$default, reason: not valid java name */
        public static /* synthetic */ a m396copys_uiT9s$default(a aVar, String str, d35 d35Var, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.urlSuffix;
            }
            if ((i & 2) != 0) {
                d35Var = aVar.type;
            }
            return aVar.m398copys_uiT9s(str, d35Var);
        }

        /* JADX INFO: renamed from: component1-tX02TgY, reason: not valid java name */
        public final String m397component1tX02TgY() {
            return this.urlSuffix;
        }

        public final d35 component2() {
            return this.type;
        }

        /* JADX INFO: renamed from: copy-s_uiT9s, reason: not valid java name */
        public final a m398copys_uiT9s(String str, d35 d35Var) {
            str.getClass();
            d35Var.getClass();
            return new a(str, d35Var, null);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return cq10.m392equalsimpl0(this.urlSuffix, aVar.urlSuffix) && Intrinsics.f(this.type, aVar.type);
        }

        public final d35 getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: getUrlSuffix-tX02TgY, reason: not valid java name */
        public final String m399getUrlSuffixtX02TgY() {
            return this.urlSuffix;
        }

        public int hashCode() {
            return this.type.hashCode() + (cq10.m393hashCodeimpl(this.urlSuffix) * 31);
        }

        public String toString() {
            return "Link(urlSuffix=" + cq10.m394toStringimpl(this.urlSuffix) + ", type=" + this.type + ")";
        }

        public /* synthetic */ a(String str, d35 d35Var, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, d35Var);
        }
    }
}
