package defpackage;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cmc {
    public static final int $stable = 8;
    private final boolean hasNextPage;
    private final List<b> links;
    private final vlc metadata;
    private final List<com.alltrails.invalid.localmunity.service.feed.models.a> sections;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public enum a {
        START,
        NEXT,
        PREVIOUS;

        private static final /* synthetic */ wra $ENTRIES = ln1.O(values());

        public static wra getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cmc(List<? extends com.alltrails.invalid.localmunity.service.feed.models.a> list, List<b> list2, vlc vlcVar, boolean z) {
        list.getClass();
        list2.getClass();
        vlcVar.getClass();
        this.sections = list;
        this.links = list2;
        this.metadata = vlcVar;
        this.hasNextPage = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ cmc copy$default(cmc cmcVar, List list, List list2, vlc vlcVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = cmcVar.sections;
        }
        if ((i & 2) != 0) {
            list2 = cmcVar.links;
        }
        if ((i & 4) != 0) {
            vlcVar = cmcVar.metadata;
        }
        if ((i & 8) != 0) {
            z = cmcVar.hasNextPage;
        }
        return cmcVar.copy(list, list2, vlcVar, z);
    }

    public final List<com.alltrails.invalid.localmunity.service.feed.models.a> component1() {
        return this.sections;
    }

    public final List<b> component2() {
        return this.links;
    }

    public final vlc component3() {
        return this.metadata;
    }

    public final boolean component4() {
        return this.hasNextPage;
    }

    public final cmc copy(List<? extends com.alltrails.invalid.localmunity.service.feed.models.a> list, List<b> list2, vlc vlcVar, boolean z) {
        list.getClass();
        list2.getClass();
        vlcVar.getClass();
        return new cmc(list, list2, vlcVar, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cmc)) {
            return false;
        }
        cmc cmcVar = (cmc) obj;
        return Intrinsics.f(this.sections, cmcVar.sections) && Intrinsics.f(this.links, cmcVar.links) && Intrinsics.f(this.metadata, cmcVar.metadata) && this.hasNextPage == cmcVar.hasNextPage;
    }

    public final boolean getHasNextPage() {
        return this.hasNextPage;
    }

    public final List<b> getLinks() {
        return this.links;
    }

    public final vlc getMetadata() {
        return this.metadata;
    }

    public final List<com.alltrails.invalid.localmunity.service.feed.models.a> getSections() {
        return this.sections;
    }

    public int hashCode() {
        return Boolean.hashCode(this.hasNextPage) + ((this.metadata.hashCode() + fbu.b(this.sections.hashCode() * 31, 31, this.links)) * 31);
    }

    public String toString() {
        List<com.alltrails.invalid.localmunity.service.feed.models.a> list = this.sections;
        List<b> list2 = this.links;
        vlc vlcVar = this.metadata;
        boolean z = this.hasNextPage;
        StringBuilder sbX = rr4.x("FeedPage(sections=", ", links=", ", metadata=", list, list2);
        sbX.append(vlcVar);
        sbX.append(", hasNextPage=");
        sbX.append(z);
        sbX.append(")");
        return sbX.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class b {
        public static final int $stable = 0;
        private final String href;
        private final a linkType;

        private b(String str, a aVar) {
            str.getClass();
            aVar.getClass();
            this.href = str;
            this.linkType = aVar;
        }

        /* JADX INFO: renamed from: copy-s_uiT9s$default, reason: not valid java name */
        public static /* synthetic */ b m45copys_uiT9s$default(b bVar, String str, a aVar, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bVar.href;
            }
            if ((i & 2) != 0) {
                aVar = bVar.linkType;
            }
            return bVar.m47copys_uiT9s(str, aVar);
        }

        /* JADX INFO: renamed from: component1-tX02TgY, reason: not valid java name */
        public final String m46component1tX02TgY() {
            return this.href;
        }

        public final a component2() {
            return this.linkType;
        }

        /* JADX INFO: renamed from: copy-s_uiT9s, reason: not valid java name */
        public final b m47copys_uiT9s(String str, a aVar) {
            str.getClass();
            aVar.getClass();
            return new b(str, aVar, null);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return cq10.m392equalsimpl0(this.href, bVar.href) && this.linkType == bVar.linkType;
        }

        /* JADX INFO: renamed from: getHref-tX02TgY, reason: not valid java name */
        public final String m48getHreftX02TgY() {
            return this.href;
        }

        public final a getLinkType() {
            return this.linkType;
        }

        public int hashCode() {
            return this.linkType.hashCode() + (cq10.m393hashCodeimpl(this.href) * 31);
        }

        public String toString() {
            return "Link(href=" + cq10.m394toStringimpl(this.href) + ", linkType=" + this.linkType + ")";
        }

        public /* synthetic */ b(String str, a aVar, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, aVar);
        }
    }
}
