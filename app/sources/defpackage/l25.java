package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class l25 {
    private final List<q15> comments;
    private final List<a> links;

    public l25(List<a> list, List<q15> list2) {
        list.getClass();
        list2.getClass();
        this.links = list;
        this.comments = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ l25 copy$default(l25 l25Var, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = l25Var.links;
        }
        if ((i & 2) != 0) {
            list2 = l25Var.comments;
        }
        return l25Var.copy(list, list2);
    }

    public final List<a> component1() {
        return this.links;
    }

    public final List<q15> component2() {
        return this.comments;
    }

    public final l25 copy(List<a> list, List<q15> list2) {
        list.getClass();
        list2.getClass();
        return new l25(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l25)) {
            return false;
        }
        l25 l25Var = (l25) obj;
        return Intrinsics.f(this.links, l25Var.links) && Intrinsics.f(this.comments, l25Var.comments);
    }

    public final List<q15> getComments() {
        return this.comments;
    }

    public final boolean getHasNextPage() {
        return getNextPageLink() != null;
    }

    public final boolean getHasPreviousPage() {
        return getPreviousPageLink() != null;
    }

    public final List<a> getLinks() {
        return this.links;
    }

    public final a getNewestCommentsPageLink() {
        Object next;
        Iterator<T> it = this.links.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((a) next).getType() == a.EnumC0068a.NewestComments) {
                return (a) next;
            }
        }
        next = null;
        return (a) next;
    }

    public final a getNextPageLink() {
        Object next;
        Iterator<T> it = this.links.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((a) next).getType() == a.EnumC0068a.NextPage) {
                return (a) next;
            }
        }
        next = null;
        return (a) next;
    }

    public final a getOldestCommentsPageLink() {
        Object next;
        Iterator<T> it = this.links.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((a) next).getType() == a.EnumC0068a.OldestComments) {
                return (a) next;
            }
        }
        next = null;
        return (a) next;
    }

    public final a getPreviousPageLink() {
        Object next;
        Iterator<T> it = this.links.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((a) next).getType() == a.EnumC0068a.PreviousPage) {
                return (a) next;
            }
        }
        next = null;
        return (a) next;
    }

    public int hashCode() {
        return this.comments.hashCode() + (this.links.hashCode() * 31);
    }

    public String toString() {
        return coi.i("CommentPage(links=", ", comments=", ")", this.links, this.comments);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a {
        private final EnumC0068a type;
        private final String urlSuffix;

        /* JADX INFO: renamed from: l25$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public enum EnumC0068a {
            CreateComment,
            PreviousPage,
            NextPage,
            OldestComments,
            NewestComments;

            private static final /* synthetic */ wra $ENTRIES = ln1.O(values());

            public static wra getEntries() {
                return $ENTRIES;
            }
        }

        private a(String str, EnumC0068a enumC0068a) {
            str.getClass();
            enumC0068a.getClass();
            this.urlSuffix = str;
            this.type = enumC0068a;
        }

        /* JADX INFO: renamed from: copy-s_uiT9s$default, reason: not valid java name */
        public static /* synthetic */ a m561copys_uiT9s$default(a aVar, String str, EnumC0068a enumC0068a, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.urlSuffix;
            }
            if ((i & 2) != 0) {
                enumC0068a = aVar.type;
            }
            return aVar.m563copys_uiT9s(str, enumC0068a);
        }

        /* JADX INFO: renamed from: component1-tX02TgY, reason: not valid java name */
        public final String m562component1tX02TgY() {
            return this.urlSuffix;
        }

        public final EnumC0068a component2() {
            return this.type;
        }

        /* JADX INFO: renamed from: copy-s_uiT9s, reason: not valid java name */
        public final a m563copys_uiT9s(String str, EnumC0068a enumC0068a) {
            str.getClass();
            enumC0068a.getClass();
            return new a(str, enumC0068a, null);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return cq10.m392equalsimpl0(this.urlSuffix, aVar.urlSuffix) && this.type == aVar.type;
        }

        public final EnumC0068a getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: getUrlSuffix-tX02TgY, reason: not valid java name */
        public final String m564getUrlSuffixtX02TgY() {
            return this.urlSuffix;
        }

        public int hashCode() {
            return this.type.hashCode() + (cq10.m393hashCodeimpl(this.urlSuffix) * 31);
        }

        public String toString() {
            return "Link(urlSuffix=" + cq10.m394toStringimpl(this.urlSuffix) + ", type=" + this.type + ")";
        }

        public /* synthetic */ a(String str, EnumC0068a enumC0068a, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, enumC0068a);
        }
    }
}
