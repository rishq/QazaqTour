package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q15 {
    private final wq10 author;
    private final String id;
    private final boolean isFocused;
    private final List<a> links;
    private final String text;
    private final String timestamp;
    private final String timestampMessage;

    private q15(String str, String str2, wq10 wq10Var, List<a> list, boolean z, String str3, String str4) {
        str.getClass();
        str2.getClass();
        wq10Var.getClass();
        list.getClass();
        str3.getClass();
        this.id = str;
        this.text = str2;
        this.author = wq10Var;
        this.links = list;
        this.isFocused = z;
        this.timestamp = str3;
        this.timestampMessage = str4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: copy-4XMZz9o$default, reason: not valid java name */
    public static /* synthetic */ q15 m623copy4XMZz9o$default(q15 q15Var, String str, String str2, wq10 wq10Var, List list, boolean z, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = q15Var.id;
        }
        if ((i & 2) != 0) {
            str2 = q15Var.text;
        }
        if ((i & 4) != 0) {
            wq10Var = q15Var.author;
        }
        if ((i & 8) != 0) {
            list = q15Var.links;
        }
        if ((i & 16) != 0) {
            z = q15Var.isFocused;
        }
        if ((i & 32) != 0) {
            str3 = q15Var.timestamp;
        }
        if ((i & 64) != 0) {
            str4 = q15Var.timestampMessage;
        }
        String str5 = str3;
        String str6 = str4;
        boolean z2 = z;
        wq10 wq10Var2 = wq10Var;
        return q15Var.m625copy4XMZz9o(str, str2, wq10Var2, list, z2, str5, str6);
    }

    /* JADX INFO: renamed from: component1-DKY8Xjw, reason: not valid java name */
    public final String m624component1DKY8Xjw() {
        return this.id;
    }

    public final String component2() {
        return this.text;
    }

    public final wq10 component3() {
        return this.author;
    }

    public final List<a> component4() {
        return this.links;
    }

    public final boolean component5() {
        return this.isFocused;
    }

    public final String component6() {
        return this.timestamp;
    }

    public final String component7() {
        return this.timestampMessage;
    }

    /* JADX INFO: renamed from: copy-4XMZz9o, reason: not valid java name */
    public final q15 m625copy4XMZz9o(String str, String str2, wq10 wq10Var, List<a> list, boolean z, String str3, String str4) {
        str.getClass();
        str2.getClass();
        wq10Var.getClass();
        list.getClass();
        str3.getClass();
        return new q15(str, str2, wq10Var, list, z, str3, str4, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q15)) {
            return false;
        }
        q15 q15Var = (q15) obj;
        return jys.m554equalsimpl0(this.id, q15Var.id) && Intrinsics.f(this.text, q15Var.text) && Intrinsics.f(this.author, q15Var.author) && Intrinsics.f(this.links, q15Var.links) && this.isFocused == q15Var.isFocused && Intrinsics.f(this.timestamp, q15Var.timestamp) && Intrinsics.f(this.timestampMessage, q15Var.timestampMessage);
    }

    public final wq10 getAuthor() {
        return this.author;
    }

    public final boolean getCanDelete() {
        return getDeleteLink() != null;
    }

    public final a getDeleteLink() {
        Object next;
        Iterator<T> it = this.links.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((a) next).getType() == a.EnumC0093a.Delete) {
                return (a) next;
            }
        }
        next = null;
        return (a) next;
    }

    /* JADX INFO: renamed from: getId-DKY8Xjw, reason: not valid java name */
    public final String m626getIdDKY8Xjw() {
        return this.id;
    }

    public final List<a> getLinks() {
        return this.links;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public final String getTimestampMessage() {
        return this.timestampMessage;
    }

    public int hashCode() {
        int iA = fbu.a(jg3.b(fbu.b((this.author.hashCode() + fbu.a(jys.m555hashCodeimpl(this.id) * 31, 31, this.text)) * 31, 31, this.links), 31, this.isFocused), 31, this.timestamp);
        String str = this.timestampMessage;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final boolean isFocused() {
        return this.isFocused;
    }

    public String toString() {
        String strM556toStringimpl = jys.m556toStringimpl(this.id);
        String str = this.text;
        wq10 wq10Var = this.author;
        List<a> list = this.links;
        boolean z = this.isFocused;
        String str2 = this.timestamp;
        String str3 = this.timestampMessage;
        StringBuilder sbW = rr4.w("Comment(id=", strM556toStringimpl, ", text=", str, ", author=");
        sbW.append(wq10Var);
        sbW.append(", links=");
        sbW.append(list);
        sbW.append(", isFocused=");
        jg3.n(", timestamp=", str2, ", timestampMessage=", sbW, z);
        return u.p(sbW, str3, ")");
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a {
        private final EnumC0093a type;
        private final String urlSuffix;

        /* JADX INFO: renamed from: q15$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public enum EnumC0093a {
            Delete;

            private static final /* synthetic */ wra $ENTRIES = ln1.O(values());

            public static wra getEntries() {
                return $ENTRIES;
            }
        }

        private a(String str, EnumC0093a enumC0093a) {
            str.getClass();
            enumC0093a.getClass();
            this.urlSuffix = str;
            this.type = enumC0093a;
        }

        /* JADX INFO: renamed from: copy-s_uiT9s$default, reason: not valid java name */
        public static /* synthetic */ a m627copys_uiT9s$default(a aVar, String str, EnumC0093a enumC0093a, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.urlSuffix;
            }
            if ((i & 2) != 0) {
                enumC0093a = aVar.type;
            }
            return aVar.m629copys_uiT9s(str, enumC0093a);
        }

        /* JADX INFO: renamed from: component1-tX02TgY, reason: not valid java name */
        public final String m628component1tX02TgY() {
            return this.urlSuffix;
        }

        public final EnumC0093a component2() {
            return this.type;
        }

        /* JADX INFO: renamed from: copy-s_uiT9s, reason: not valid java name */
        public final a m629copys_uiT9s(String str, EnumC0093a enumC0093a) {
            str.getClass();
            enumC0093a.getClass();
            return new a(str, enumC0093a, null);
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

        public final EnumC0093a getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: getUrlSuffix-tX02TgY, reason: not valid java name */
        public final String m630getUrlSuffixtX02TgY() {
            return this.urlSuffix;
        }

        public int hashCode() {
            return this.type.hashCode() + (cq10.m393hashCodeimpl(this.urlSuffix) * 31);
        }

        public String toString() {
            return "Link(urlSuffix=" + cq10.m394toStringimpl(this.urlSuffix) + ", type=" + this.type + ")";
        }

        public /* synthetic */ a(String str, EnumC0093a enumC0093a, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, enumC0093a);
        }
    }

    public /* synthetic */ q15(String str, String str2, wq10 wq10Var, List list, boolean z, String str3, String str4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, wq10Var, list, z, str3, str4);
    }
}
