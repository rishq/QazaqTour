package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001:\u0002\u0006\u0004R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0005\u001a\u0004\b\u0004\u0010\u0007R$\u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"La5p;", "", "", "La5p$b;", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "sections", "La5p$a;", "links", "", "c", "Ljava/lang/Long;", "()Ljava/lang/Long;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Long;)V", "updatedTime", "parks-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class a5p {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("sections")
    private final List<b> sections;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("links")
    private final List<a> links;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("updatedTime")
    private Long updatedTime = null;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006¨\u0006\t"}, d2 = {"La5p$a;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", LinkHeader.Parameters.Rel, "href", "parks-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName(LinkHeader.Parameters.Rel)
        private final String rel;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("href")
        private final String href;

        public a(String str, String str2) {
            this.rel = str;
            this.href = str2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getHref() {
            return this.href;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getRel() {
            return this.rel;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.rel, aVar.rel) && Intrinsics.f(this.href, aVar.href);
        }

        public final int hashCode() {
            return ((this.rel == null ? 0 : this.rel.hashCode()) * 31) + (this.href != null ? this.href.hashCode() : 0);
        }

        public final String toString() {
            return u.k("Link(rel=", this.rel, ", href=", this.href, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0003\u0005R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0003\u0010\u0010¨\u0006\u0012"}, d2 = {"La5p$b;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", LinkHeader.Parameters.Title, "La5p$b$b;", "La5p$b$b;", "c", "()La5p$b$b;", LinkHeader.Parameters.Type, "", "La5p$b$a;", "Ljava/util/List;", "()Ljava/util/List;", "alerts", "parks-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("sectionTitle")
        private final String title;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("sectionType")
        private final EnumC0000b type;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("alerts")
        private final List<a> alerts;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b\u0003\u0010\u000bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0010"}, d2 = {"La5p$b$a;", "", "", "a", "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "id", "", "Ljava/lang/String;", "c", "()Ljava/lang/String;", LinkHeader.Parameters.Title, "description", DateTokenConverter.CONVERTER_KEY, "updatedAt", "parks-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("id")
            private final Integer id;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName(LinkHeader.Parameters.Title)
            private final String title;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("description")
            private final String description;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @SerializedName("updatedAt")
            private final String updatedAt;

            public a(String str, String str2, Integer num, String str3) {
                this.id = num;
                this.title = str;
                this.description = str2;
                this.updatedAt = str3;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final Integer getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getUpdatedAt() {
                return this.updatedAt;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return Intrinsics.f(this.id, aVar.id) && Intrinsics.f(this.title, aVar.title) && Intrinsics.f(this.description, aVar.description) && Intrinsics.f(this.updatedAt, aVar.updatedAt);
            }

            public final int hashCode() {
                return ((((((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + (this.description == null ? 0 : this.description.hashCode())) * 31) + (this.updatedAt != null ? this.updatedAt.hashCode() : 0);
            }

            public final String toString() {
                Integer num = this.id;
                String str = this.title;
                String str2 = this.description;
                String str3 = this.updatedAt;
                StringBuilder sb = new StringBuilder("Alert(id=");
                sb.append(num);
                sb.append(", title=");
                sb.append(str);
                sb.append(", description=");
                return rr4.r(sb, str2, ", updatedAt=", str3, ")");
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: a5p$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"La5p$b$b;", "", "Caution", "Information", "Closure", "Danger", "parks-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class EnumC0000b {

            @SerializedName("caution")
            public static final EnumC0000b Caution;

            @SerializedName("closure")
            public static final EnumC0000b Closure;

            @SerializedName("danger")
            public static final EnumC0000b Danger;

            @SerializedName("information")
            public static final EnumC0000b Information;
            public static final /* synthetic */ EnumC0000b[] b;
            public static final /* synthetic */ yra c;

            static {
                EnumC0000b enumC0000b = new EnumC0000b("Caution", 0);
                Caution = enumC0000b;
                EnumC0000b enumC0000b2 = new EnumC0000b("Information", 1);
                Information = enumC0000b2;
                EnumC0000b enumC0000b3 = new EnumC0000b("Closure", 2);
                Closure = enumC0000b3;
                EnumC0000b enumC0000b4 = new EnumC0000b("Danger", 3);
                Danger = enumC0000b4;
                EnumC0000b[] enumC0000bArr = {enumC0000b, enumC0000b2, enumC0000b3, enumC0000b4};
                b = enumC0000bArr;
                c = new yra(enumC0000bArr);
            }

            public static wra getEntries() {
                return c;
            }

            public static EnumC0000b valueOf(String str) {
                return (EnumC0000b) Enum.valueOf(EnumC0000b.class, str);
            }

            public static EnumC0000b[] values() {
                return (EnumC0000b[]) b.clone();
            }
        }

        public b(String str, EnumC0000b enumC0000b, ArrayList arrayList) {
            this.title = str;
            this.type = enumC0000b;
            this.alerts = arrayList;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final List getAlerts() {
            return this.alerts;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final EnumC0000b getType() {
            return this.type;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.f(this.title, bVar.title) && this.type == bVar.type && Intrinsics.f(this.alerts, bVar.alerts);
        }

        public final int hashCode() {
            return ((((this.title == null ? 0 : this.title.hashCode()) * 31) + (this.type == null ? 0 : this.type.hashCode())) * 31) + (this.alerts != null ? this.alerts.hashCode() : 0);
        }

        public final String toString() {
            String str = this.title;
            EnumC0000b enumC0000b = this.type;
            List<a> list = this.alerts;
            StringBuilder sb = new StringBuilder("Section(title=");
            sb.append(str);
            sb.append(", type=");
            sb.append(enumC0000b);
            sb.append(", alerts=");
            return u.l(")", sb, list);
        }
    }

    public a5p(ArrayList arrayList, ArrayList arrayList2) {
        this.sections = arrayList;
        this.links = arrayList2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getLinks() {
        return this.links;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getSections() {
        return this.sections;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Long getUpdatedTime() {
        return this.updatedTime;
    }

    public final void d(Long l) {
        this.updatedTime = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a5p)) {
            return false;
        }
        a5p a5pVar = (a5p) obj;
        return Intrinsics.f(this.sections, a5pVar.sections) && Intrinsics.f(this.links, a5pVar.links) && Intrinsics.f(this.updatedTime, a5pVar.updatedTime);
    }

    public final int hashCode() {
        return ((((this.sections == null ? 0 : this.sections.hashCode()) * 31) + (this.links == null ? 0 : this.links.hashCode())) * 31) + (this.updatedTime != null ? this.updatedTime.hashCode() : 0);
    }

    public final String toString() {
        List<b> list = this.sections;
        List<a> list2 = this.links;
        return h18.m(rr4.x("ParkAlertsContentDatabaseModel(sections=", ", links=", ", updatedTime=", list, list2), this.updatedTime, ")");
    }
}
