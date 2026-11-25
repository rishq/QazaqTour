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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0002\u0004\nJ*\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\b\u0010\t¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lpfa;", "", "", "areaId", "Lrfa;", "parkVisitorInfoResource", "Llbt;", "Lpfa$a;", "b", "(JLrfa;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface pfa {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0003\tR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\r"}, d2 = {"Lpfa$a;", "", "Lpfa$a$a;", "a", "Lpfa$a$a;", "()Lpfa$a$a;", "metadata", "", "Lpfa$a$b;", "b", "Ljava/util/List;", "()Ljava/util/List;", "sections", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("meta")
        private final C0088a metadata;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("sections")
        private final List<b> sections;

        /* JADX INFO: renamed from: pfa$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"Lpfa$a$a;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", LinkHeader.Parameters.Title, "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class C0088a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName(LinkHeader.Parameters.Title)
            private final String title;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0088a) && Intrinsics.f(this.title, ((C0088a) obj).title);
            }

            public final int hashCode() {
                if (this.title == null) {
                    return 0;
                }
                return this.title.hashCode();
            }

            public final String toString() {
                return d6e.B("Metadata(title=", this.title, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\t\u000f\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0013\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u000f\u0010\fR\"\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u001a\u0010\u001c\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\"\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\t\u0010\u001aR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u0003\u0010\f¨\u0006 "}, d2 = {"Lpfa$a$b;", "", "Lpfa$a$b$c;", "a", "Lpfa$a$b$c;", "h", "()Lpfa$a$b$c;", LinkHeader.Parameters.Type, "", "b", "Ljava/lang/String;", "g", "()Ljava/lang/String;", LinkHeader.Parameters.Title, "", "c", "Z", "f", "()Z", "padding", DateTokenConverter.CONVERTER_KEY, "description", "", "Lpfa$a$b$b;", "e", "Ljava/util/List;", "()Ljava/util/List;", "links", "expanded", "Lpfa$a$b$a;", "dailyHours", "cost", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("sectionType")
            private final c type;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName(LinkHeader.Parameters.Title)
            private final String title;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("padding")
            private final boolean padding;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @SerializedName("description")
            private final String description;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @SerializedName("links")
            private final List<C0090b> links;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            @SerializedName("expanded")
            private final boolean expanded;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            @SerializedName("dayHours")
            private final List<C0089a> dailyHours;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            @SerializedName("cost")
            private final String cost;

            /* JADX INFO: renamed from: pfa$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005¨\u0006\t"}, d2 = {"Lpfa$a$b$a;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "day", "b", "schedule", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class C0089a {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                @SerializedName("day")
                private final String day;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                @SerializedName("schedule")
                private final String schedule;

                /* JADX INFO: renamed from: a, reason: from getter */
                public final String getDay() {
                    return this.day;
                }

                /* JADX INFO: renamed from: b, reason: from getter */
                public final String getSchedule() {
                    return this.schedule;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0089a)) {
                        return false;
                    }
                    C0089a c0089a = (C0089a) obj;
                    return Intrinsics.f(this.day, c0089a.day) && Intrinsics.f(this.schedule, c0089a.schedule);
                }

                public final int hashCode() {
                    return ((this.day == null ? 0 : this.day.hashCode()) * 31) + (this.schedule != null ? this.schedule.hashCode() : 0);
                }

                public final String toString() {
                    return u.k("DailyHours(day=", this.day, ", schedule=", this.schedule, ")");
                }
            }

            /* JADX INFO: renamed from: pfa$a$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u0003\u0010\fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\t\u0010\f¨\u0006\u0010"}, d2 = {"Lpfa$a$b$b;", "", "Lpfa$a$b$b$a;", "a", "Lpfa$a$b$b$a;", "c", "()Lpfa$a$b$b$a;", LinkHeader.Parameters.Rel, "", "b", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", LinkHeader.Parameters.Title, "description", "href", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class C0090b {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                @SerializedName(LinkHeader.Parameters.Rel)
                private final EnumC0091a rel;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                @SerializedName(LinkHeader.Parameters.Title)
                private final String title;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                @SerializedName("description")
                private final String description;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                @SerializedName("href")
                private final String href;

                /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
                /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
                /* JADX INFO: renamed from: pfa$a$b$b$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lpfa$a$b$b$a;", "", "ContactPhone", "External", "ParkAccessibility", "ParkAlerts", "ParkHoursContact", "ParkPassesFees", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
                public static final class EnumC0091a {

                    @SerializedName("contact-phone")
                    public static final EnumC0091a ContactPhone;

                    @SerializedName("external")
                    public static final EnumC0091a External;

                    @SerializedName("park-accessibility")
                    public static final EnumC0091a ParkAccessibility;

                    @SerializedName("alerts")
                    public static final EnumC0091a ParkAlerts;

                    @SerializedName("park-hours-contact")
                    public static final EnumC0091a ParkHoursContact;

                    @SerializedName("park-passes-fees")
                    public static final EnumC0091a ParkPassesFees;
                    public static final /* synthetic */ EnumC0091a[] b;
                    public static final /* synthetic */ yra c;

                    static {
                        EnumC0091a enumC0091a = new EnumC0091a("ContactPhone", 0);
                        ContactPhone = enumC0091a;
                        EnumC0091a enumC0091a2 = new EnumC0091a("External", 1);
                        External = enumC0091a2;
                        EnumC0091a enumC0091a3 = new EnumC0091a("ParkAccessibility", 2);
                        ParkAccessibility = enumC0091a3;
                        EnumC0091a enumC0091a4 = new EnumC0091a("ParkAlerts", 3);
                        ParkAlerts = enumC0091a4;
                        EnumC0091a enumC0091a5 = new EnumC0091a("ParkHoursContact", 4);
                        ParkHoursContact = enumC0091a5;
                        EnumC0091a enumC0091a6 = new EnumC0091a("ParkPassesFees", 5);
                        ParkPassesFees = enumC0091a6;
                        EnumC0091a[] enumC0091aArr = {enumC0091a, enumC0091a2, enumC0091a3, enumC0091a4, enumC0091a5, enumC0091a6};
                        b = enumC0091aArr;
                        c = new yra(enumC0091aArr);
                    }

                    public static wra getEntries() {
                        return c;
                    }

                    public static EnumC0091a valueOf(String str) {
                        return (EnumC0091a) Enum.valueOf(EnumC0091a.class, str);
                    }

                    public static EnumC0091a[] values() {
                        return (EnumC0091a[]) b.clone();
                    }
                }

                /* JADX INFO: renamed from: a, reason: from getter */
                public final String getDescription() {
                    return this.description;
                }

                /* JADX INFO: renamed from: b, reason: from getter */
                public final String getHref() {
                    return this.href;
                }

                /* JADX INFO: renamed from: c, reason: from getter */
                public final EnumC0091a getRel() {
                    return this.rel;
                }

                /* JADX INFO: renamed from: d, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0090b)) {
                        return false;
                    }
                    C0090b c0090b = (C0090b) obj;
                    return this.rel == c0090b.rel && Intrinsics.f(this.title, c0090b.title) && Intrinsics.f(this.description, c0090b.description) && Intrinsics.f(this.href, c0090b.href);
                }

                public final int hashCode() {
                    return ((((((this.rel == null ? 0 : this.rel.hashCode()) * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + (this.description == null ? 0 : this.description.hashCode())) * 31) + (this.href != null ? this.href.hashCode() : 0);
                }

                public final String toString() {
                    EnumC0091a enumC0091a = this.rel;
                    String str = this.title;
                    String str2 = this.description;
                    String str3 = this.href;
                    StringBuilder sb = new StringBuilder("ParkLinkApiModel(rel=");
                    sb.append(enumC0091a);
                    sb.append(", title=");
                    sb.append(str);
                    sb.append(", description=");
                    return rr4.r(sb, str2, ", href=", str3, ")");
                }
            }

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lpfa$a$b$c;", "", "Header", "Divider", "TextBlock", "TextBlockExpandable", "HoursSummary", "HoursWeekly", "Contact", "PassFee", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final class c {

                @SerializedName("contact")
                public static final c Contact;

                @SerializedName("divider")
                public static final c Divider;

                @SerializedName("section-header")
                public static final c Header;

                @SerializedName("hours-summary")
                public static final c HoursSummary;

                @SerializedName("hours-weekly")
                public static final c HoursWeekly;

                @SerializedName("pass-fee")
                public static final c PassFee;

                @SerializedName("text-block")
                public static final c TextBlock;

                @SerializedName("text-block-expandable")
                public static final c TextBlockExpandable;
                public static final /* synthetic */ c[] b;
                public static final /* synthetic */ yra c;

                static {
                    c cVar = new c("Header", 0);
                    Header = cVar;
                    c cVar2 = new c("Divider", 1);
                    Divider = cVar2;
                    c cVar3 = new c("TextBlock", 2);
                    TextBlock = cVar3;
                    c cVar4 = new c("TextBlockExpandable", 3);
                    TextBlockExpandable = cVar4;
                    c cVar5 = new c("HoursSummary", 4);
                    HoursSummary = cVar5;
                    c cVar6 = new c("HoursWeekly", 5);
                    HoursWeekly = cVar6;
                    c cVar7 = new c("Contact", 6);
                    Contact = cVar7;
                    c cVar8 = new c("PassFee", 7);
                    PassFee = cVar8;
                    c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8};
                    b = cVarArr;
                    c = new yra(cVarArr);
                }

                public static wra getEntries() {
                    return c;
                }

                public static c valueOf(String str) {
                    return (c) Enum.valueOf(c.class, str);
                }

                public static c[] values() {
                    return (c[]) b.clone();
                }
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getCost() {
                return this.cost;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final List getDailyHours() {
                return this.dailyHours;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final boolean getExpanded() {
                return this.expanded;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final List getLinks() {
                return this.links;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return this.type == bVar.type && Intrinsics.f(this.title, bVar.title) && this.padding == bVar.padding && Intrinsics.f(this.description, bVar.description) && Intrinsics.f(this.links, bVar.links) && this.expanded == bVar.expanded && Intrinsics.f(this.dailyHours, bVar.dailyHours) && Intrinsics.f(this.cost, bVar.cost);
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final boolean getPadding() {
                return this.padding;
            }

            /* JADX INFO: renamed from: g, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* JADX INFO: renamed from: h, reason: from getter */
            public final c getType() {
                return this.type;
            }

            public final int hashCode() {
                return ((jg3.b((((jg3.b((((this.type == null ? 0 : this.type.hashCode()) * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31, 31, this.padding) + (this.description == null ? 0 : this.description.hashCode())) * 31) + (this.links == null ? 0 : this.links.hashCode())) * 31, 31, this.expanded) + (this.dailyHours == null ? 0 : this.dailyHours.hashCode())) * 31) + (this.cost != null ? this.cost.hashCode() : 0);
            }

            public final String toString() {
                c cVar = this.type;
                String str = this.title;
                boolean z = this.padding;
                String str2 = this.description;
                List<C0090b> list = this.links;
                boolean z2 = this.expanded;
                List<C0089a> list2 = this.dailyHours;
                String str3 = this.cost;
                StringBuilder sb = new StringBuilder("Section(type=");
                sb.append(cVar);
                sb.append(", title=");
                sb.append(str);
                sb.append(", padding=");
                jg3.n(", description=", str2, ", links=", sb, z);
                sb.append(list);
                sb.append(", expanded=");
                sb.append(z2);
                sb.append(", dailyHours=");
                sb.append(list2);
                sb.append(", cost=");
                sb.append(str3);
                sb.append(")");
                return sb.toString();
            }
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final C0088a getMetadata() {
            return this.metadata;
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
            return Intrinsics.f(this.metadata, aVar.metadata) && Intrinsics.f(this.sections, aVar.sections);
        }

        public final int hashCode() {
            return ((this.metadata == null ? 0 : this.metadata.hashCode()) * 31) + (this.sections != null ? this.sections.hashCode() : 0);
        }

        public final String toString() {
            return "ParkVisitorInfoApiModel(metadata=" + this.metadata + ", sections=" + this.sections + ")";
        }
    }

    @c6e("parks-ui/{areaId}/{parkVisitorInfoResource}")
    Object b(@pqp("areaId") long j, @pqp("parkVisitorInfoResource") rfa rfaVar, Continuation<? super lbt<a>> continuation);
}
