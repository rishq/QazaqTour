package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001cB\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001d"}, d2 = {"Lm06;", "", "Lwq10;", "user", "Lm06$a;", "contacts", "<init>", "(Lwq10;Lm06$a;)V", "component1", "()Lwq10;", "component2", "()Lm06$a;", "copy", "(Lwq10;Lm06$a;)Lm06;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lwq10;", "getUser", "Lm06$a;", "getContacts", "a", "AllTrails.cmty:cmty-connections-service"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class m06 {

    @SerializedName("contacts")
    private final a contacts;

    @SerializedName("user")
    private final wq10 user;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0001!B1\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ@\u0010\u0010\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010\u000f¨\u0006\""}, d2 = {"Lm06$a;", "", "", "Luz5;", "connections", "Lgjc;", "links", "Lm06$a$a;", "pageInfo", "<init>", "(Ljava/util/List;Ljava/util/List;Lm06$a$a;)V", "component1", "()Ljava/util/List;", "component2", "component3", "()Lm06$a$a;", "copy", "(Ljava/util/List;Ljava/util/List;Lm06$a$a;)Lm06$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getConnections", "getLinks", "Lm06$a$a;", "getPageInfo", "a", "AllTrails.cmty:cmty-connections-service"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        @SerializedName("connections")
        private final List<uz5> connections;

        @SerializedName("links")
        private final List<gjc> links;

        @SerializedName("pageInfo")
        private final C0069a pageInfo;

        /* JADX INFO: renamed from: m06$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ4\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, d2 = {"Lm06$a$a;", "", "", "hasNextPage", "", "itemCount", "totalItemCount", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/lang/Integer;", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)Lm06$a$a;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getHasNextPage", "Ljava/lang/Integer;", "getItemCount", "getTotalItemCount", "AllTrails.cmty:cmty-connections-service"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class C0069a {

            @SerializedName("hasNextPage")
            private final Boolean hasNextPage;

            @SerializedName("itemCount")
            private final Integer itemCount;

            @SerializedName("totalItemCount")
            private final Integer totalItemCount;

            public C0069a(Boolean bool, Integer num, Integer num2) {
                this.hasNextPage = bool;
                this.itemCount = num;
                this.totalItemCount = num2;
            }

            public static /* synthetic */ C0069a copy$default(C0069a c0069a, Boolean bool, Integer num, Integer num2, int i, Object obj) {
                if ((i & 1) != 0) {
                    bool = c0069a.hasNextPage;
                }
                if ((i & 2) != 0) {
                    num = c0069a.itemCount;
                }
                if ((i & 4) != 0) {
                    num2 = c0069a.totalItemCount;
                }
                return c0069a.copy(bool, num, num2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Boolean getHasNextPage() {
                return this.hasNextPage;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Integer getItemCount() {
                return this.itemCount;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final Integer getTotalItemCount() {
                return this.totalItemCount;
            }

            public final C0069a copy(Boolean hasNextPage, Integer itemCount, Integer totalItemCount) {
                return new C0069a(hasNextPage, itemCount, totalItemCount);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof C0069a)) {
                    return false;
                }
                C0069a c0069a = (C0069a) other;
                return Intrinsics.f(this.hasNextPage, c0069a.hasNextPage) && Intrinsics.f(this.itemCount, c0069a.itemCount) && Intrinsics.f(this.totalItemCount, c0069a.totalItemCount);
            }

            public final Boolean getHasNextPage() {
                return this.hasNextPage;
            }

            public final Integer getItemCount() {
                return this.itemCount;
            }

            public final Integer getTotalItemCount() {
                return this.totalItemCount;
            }

            public int hashCode() {
                return ((((this.hasNextPage == null ? 0 : this.hasNextPage.hashCode()) * 31) + (this.itemCount == null ? 0 : this.itemCount.hashCode())) * 31) + (this.totalItemCount != null ? this.totalItemCount.hashCode() : 0);
            }

            public String toString() {
                Boolean bool = this.hasNextPage;
                Integer num = this.itemCount;
                Integer num2 = this.totalItemCount;
                StringBuilder sb = new StringBuilder("ConnectionPageInfo(hasNextPage=");
                sb.append(bool);
                sb.append(", itemCount=");
                sb.append(num);
                sb.append(", totalItemCount=");
                return jwo.l(sb, num2, ")");
            }
        }

        public a(List<uz5> list, List<gjc> list2, C0069a c0069a) {
            this.connections = list;
            this.links = list2;
            this.pageInfo = c0069a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ a copy$default(a aVar, List list, List list2, C0069a c0069a, int i, Object obj) {
            if ((i & 1) != 0) {
                list = aVar.connections;
            }
            if ((i & 2) != 0) {
                list2 = aVar.links;
            }
            if ((i & 4) != 0) {
                c0069a = aVar.pageInfo;
            }
            return aVar.copy(list, list2, c0069a);
        }

        public final List<uz5> component1() {
            return this.connections;
        }

        public final List<gjc> component2() {
            return this.links;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final C0069a getPageInfo() {
            return this.pageInfo;
        }

        public final a copy(List<uz5> connections, List<gjc> links, C0069a pageInfo) {
            return new a(connections, links, pageInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof a)) {
                return false;
            }
            a aVar = (a) other;
            return Intrinsics.f(this.connections, aVar.connections) && Intrinsics.f(this.links, aVar.links) && Intrinsics.f(this.pageInfo, aVar.pageInfo);
        }

        public final List<uz5> getConnections() {
            return this.connections;
        }

        public final List<gjc> getLinks() {
            return this.links;
        }

        public final C0069a getPageInfo() {
            return this.pageInfo;
        }

        public int hashCode() {
            return ((((this.connections == null ? 0 : this.connections.hashCode()) * 31) + (this.links == null ? 0 : this.links.hashCode())) * 31) + (this.pageInfo != null ? this.pageInfo.hashCode() : 0);
        }

        public String toString() {
            List<uz5> list = this.connections;
            List<gjc> list2 = this.links;
            C0069a c0069a = this.pageInfo;
            StringBuilder sbX = rr4.x("ConnectionContactSuggestions(connections=", ", links=", ", pageInfo=", list, list2);
            sbX.append(c0069a);
            sbX.append(")");
            return sbX.toString();
        }
    }

    public m06(wq10 wq10Var, a aVar) {
        this.user = wq10Var;
        this.contacts = aVar;
    }

    public static /* synthetic */ m06 copy$default(m06 m06Var, wq10 wq10Var, a aVar, int i, Object obj) {
        if ((i & 1) != 0) {
            wq10Var = m06Var.user;
        }
        if ((i & 2) != 0) {
            aVar = m06Var.contacts;
        }
        return m06Var.copy(wq10Var, aVar);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final wq10 getUser() {
        return this.user;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final a getContacts() {
        return this.contacts;
    }

    public final m06 copy(wq10 user, a contacts) {
        return new m06(user, contacts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof m06)) {
            return false;
        }
        m06 m06Var = (m06) other;
        return Intrinsics.f(this.user, m06Var.user) && Intrinsics.f(this.contacts, m06Var.contacts);
    }

    public final a getContacts() {
        return this.contacts;
    }

    public final wq10 getUser() {
        return this.user;
    }

    public int hashCode() {
        return ((this.user == null ? 0 : this.user.hashCode()) * 31) + (this.contacts != null ? this.contacts.hashCode() : 0);
    }

    public String toString() {
        return "ConnectionContactSuggestionsApiModel(user=" + this.user + ", contacts=" + this.contacts + ")";
    }
}
