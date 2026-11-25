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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0001!B'\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ4\u0010\u0011\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u000fR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001f\u0010\u000f¨\u0006\""}, d2 = {"Lodn;", "", "", "Lf9n;", "sections", "Lgjc;", "links", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "Lgct;", "Lndn;", "toDomain-d1pmJ48", "()Ljava/lang/Object;", "toDomain", "component1", "()Ljava/util/List;", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)Lodn;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getSections", "getLinks", "Companion", "a", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class odn {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final odn EMPTY;
    private static final String TAG = "NotificationsPageApiModelV1";

    @SerializedName("links")
    private final List<gjc> links;

    @SerializedName("sections")
    private final List<f9n> sections;

    static {
        y9a y9aVar = y9a.b;
        EMPTY = new odn(y9aVar, y9aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public odn(List<? extends f9n> list, List<gjc> list2) {
        this.sections = list;
        this.links = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ odn copy$default(odn odnVar, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = odnVar.sections;
        }
        if ((i & 2) != 0) {
            list2 = odnVar.links;
        }
        return odnVar.copy(list, list2);
    }

    public final List<f9n> component1() {
        return this.sections;
    }

    public final List<gjc> component2() {
        return this.links;
    }

    public final odn copy(List<? extends f9n> sections, List<gjc> links) {
        return new odn(sections, links);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof odn)) {
            return false;
        }
        odn odnVar = (odn) other;
        return Intrinsics.f(this.sections, odnVar.sections) && Intrinsics.f(this.links, odnVar.links);
    }

    public final List<gjc> getLinks() {
        return this.links;
    }

    public final List<f9n> getSections() {
        return this.sections;
    }

    public int hashCode() {
        return ((this.sections == null ? 0 : this.sections.hashCode()) * 31) + (this.links != null ? this.links.hashCode() : 0);
    }

    /* JADX INFO: renamed from: toDomain-d1pmJ48, reason: not valid java name */
    public final Object m587toDomaind1pmJ48() {
        try {
            ect ectVar = gct.c;
            List<f9n> list = this.sections;
            if (list == null) {
                throw new IllegalStateException("sections is a required field");
            }
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Object domain = h9n.toDomain((f9n) it.next());
                if (domain instanceof fct) {
                    y.i(TAG, "Unable to build notification in section", gct.b(domain));
                }
                if (domain instanceof fct) {
                    domain = null;
                }
                t7n t7nVar = (t7n) domain;
                if (t7nVar != null) {
                    arrayList.add(t7nVar);
                }
            }
            List<gjc> list2 = this.links;
            if (list2 == null) {
                throw new IllegalStateException("links is a required field");
            }
            List<gjc> list3 = list2;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, list3));
            for (gjc gjcVar : list3) {
                arrayList2.add(new mdn(gjcVar.getHref(), qdn.toDomainCursorLinkType(gjcVar.getRel())));
            }
            return new ndn(arrayList, arrayList2);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public String toString() {
        return coi.i("NotificationsPageApiModel(sections=", ", links=", ")", this.sections, this.links);
    }

    /* JADX INFO: renamed from: odn$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final odn getEMPTY() {
            return odn.EMPTY;
        }

        private Companion() {
        }
    }
}
