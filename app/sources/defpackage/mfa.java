package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0006J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lmfa;", "", "", "areaId", "Llbt;", "Lmfa$a;", "a", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface mfa {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0006\u0004R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0005\u001a\u0004\b\u0004\u0010\u0007¨\u0006\u000b"}, d2 = {"Lmfa$a;", "", "", "Lmfa$a$b;", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "sections", "Lmfa$a$a;", "links", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("sections")
        private final List<b> sections;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("links")
        private final List<C0070a> links;

        /* JADX INFO: renamed from: mfa$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006¨\u0006\t"}, d2 = {"Lmfa$a$a;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", LinkHeader.Parameters.Rel, "href", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class C0070a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName(LinkHeader.Parameters.Rel)
            private final String rel;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("href")
            private final String href;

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
                if (!(obj instanceof C0070a)) {
                    return false;
                }
                C0070a c0070a = (C0070a) obj;
                return Intrinsics.f(this.rel, c0070a.rel) && Intrinsics.f(this.href, c0070a.href);
            }

            public final int hashCode() {
                return ((this.rel == null ? 0 : this.rel.hashCode()) * 31) + (this.href != null ? this.href.hashCode() : 0);
            }

            public final String toString() {
                return u.k("Link(rel=", this.rel, ", href=", this.href, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0003\u0005R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0003\u0010\u0010¨\u0006\u0012"}, d2 = {"Lmfa$a$b;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", LinkHeader.Parameters.Title, "Lmfa$a$b$b;", "Lmfa$a$b$b;", "c", "()Lmfa$a$b$b;", LinkHeader.Parameters.Type, "", "Lmfa$a$b$a;", "Ljava/util/List;", "()Ljava/util/List;", "alerts", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("sectionTitle")
            private final String title;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("sectionType")
            private final EnumC0072b type;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("alerts")
            private final List<C0071a> alerts;

            /* JADX INFO: renamed from: mfa$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b\u0003\u0010\u000bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0010"}, d2 = {"Lmfa$a$b$a;", "", "", "a", "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "id", "", "Ljava/lang/String;", "c", "()Ljava/lang/String;", LinkHeader.Parameters.Title, "description", DateTokenConverter.CONVERTER_KEY, "updatedAt", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class C0071a {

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
                    if (!(obj instanceof C0071a)) {
                        return false;
                    }
                    C0071a c0071a = (C0071a) obj;
                    return Intrinsics.f(this.id, c0071a.id) && Intrinsics.f(this.title, c0071a.title) && Intrinsics.f(this.description, c0071a.description) && Intrinsics.f(this.updatedAt, c0071a.updatedAt);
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
            /* JADX INFO: renamed from: mfa$a$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lmfa$a$b$b;", "", "Caution", "Information", "Closure", "Danger", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final class EnumC0072b {

                @SerializedName("caution")
                public static final EnumC0072b Caution;

                @SerializedName("closure")
                public static final EnumC0072b Closure;

                @SerializedName("danger")
                public static final EnumC0072b Danger;

                @SerializedName("information")
                public static final EnumC0072b Information;
                public static final /* synthetic */ EnumC0072b[] b;
                public static final /* synthetic */ yra c;

                static {
                    EnumC0072b enumC0072b = new EnumC0072b("Caution", 0);
                    Caution = enumC0072b;
                    EnumC0072b enumC0072b2 = new EnumC0072b("Information", 1);
                    Information = enumC0072b2;
                    EnumC0072b enumC0072b3 = new EnumC0072b("Closure", 2);
                    Closure = enumC0072b3;
                    EnumC0072b enumC0072b4 = new EnumC0072b("Danger", 3);
                    Danger = enumC0072b4;
                    EnumC0072b[] enumC0072bArr = {enumC0072b, enumC0072b2, enumC0072b3, enumC0072b4};
                    b = enumC0072bArr;
                    c = new yra(enumC0072bArr);
                }

                public static wra getEntries() {
                    return c;
                }

                public static EnumC0072b valueOf(String str) {
                    return (EnumC0072b) Enum.valueOf(EnumC0072b.class, str);
                }

                public static EnumC0072b[] values() {
                    return (EnumC0072b[]) b.clone();
                }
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
            public final EnumC0072b getType() {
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
                EnumC0072b enumC0072b = this.type;
                List<C0071a> list = this.alerts;
                StringBuilder sb = new StringBuilder("Section(title=");
                sb.append(str);
                sb.append(", type=");
                sb.append(enumC0072b);
                sb.append(", alerts=");
                return u.l(")", sb, list);
            }
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final List getLinks() {
            return this.links;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final List getSections() {
            return this.sections;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.sections, aVar.sections) && Intrinsics.f(this.links, aVar.links);
        }

        public final int hashCode() {
            return ((this.sections == null ? 0 : this.sections.hashCode()) * 31) + (this.links != null ? this.links.hashCode() : 0);
        }

        public final String toString() {
            return coi.i("ParkAlertsApiModel(sections=", ", links=", ")", this.sections, this.links);
        }
    }

    @c6e("parks/{areaId}/alerts")
    Object a(@pqp("areaId") long j, Continuation<? super lbt<a>> continuation);
}
