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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001:\u0002\u0003\tR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\r"}, d2 = {"Lpmp;", "", "Lpmp$a;", "a", "Lpmp$a;", "()Lpmp$a;", "metadata", "", "Lpmp$b;", "b", "Ljava/util/List;", "()Ljava/util/List;", "sections", "parks-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class pmp {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("meta")
    private final a metadata;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("sections")
    private final List<b> sections;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"Lpmp$a;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", LinkHeader.Parameters.Title, "parks-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName(LinkHeader.Parameters.Title)
        private final String title;

        public a(String str) {
            this.title = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.f(this.title, ((a) obj).title);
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
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\t\u000f\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0013\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u000f\u0010\fR\"\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u001a\u0010\u001c\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\"\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\t\u0010\u001aR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u0003\u0010\f¨\u0006 "}, d2 = {"Lpmp$b;", "", "Lpmp$b$c;", "a", "Lpmp$b$c;", "h", "()Lpmp$b$c;", LinkHeader.Parameters.Type, "", "b", "Ljava/lang/String;", "g", "()Ljava/lang/String;", LinkHeader.Parameters.Title, "", "c", "Z", "f", "()Z", "padding", DateTokenConverter.CONVERTER_KEY, "description", "", "Lpmp$b$b;", "e", "Ljava/util/List;", "()Ljava/util/List;", "links", "expanded", "Lpmp$b$a;", "dailyHours", "cost", "parks-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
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
        private final List<C0092b> links;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @SerializedName("expanded")
        private final boolean expanded;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @SerializedName("dayHours")
        private final List<a> dailyHours;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @SerializedName("cost")
        private final String cost;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005¨\u0006\t"}, d2 = {"Lpmp$b$a;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "day", "b", "schedule", "parks-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("day")
            private final String day;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("schedule")
            private final String schedule;

            public a(String str, String str2) {
                this.day = str;
                this.schedule = str2;
            }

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
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return Intrinsics.f(this.day, aVar.day) && Intrinsics.f(this.schedule, aVar.schedule);
            }

            public final int hashCode() {
                return ((this.day == null ? 0 : this.day.hashCode()) * 31) + (this.schedule != null ? this.schedule.hashCode() : 0);
            }

            public final String toString() {
                return u.k("DailyHours(day=", this.day, ", schedule=", this.schedule, ")");
            }
        }

        /* JADX INFO: renamed from: pmp$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u0003\u0010\fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\t\u0010\f¨\u0006\u0010"}, d2 = {"Lpmp$b$b;", "", "Lpmp$b$b$a;", "a", "Lpmp$b$b$a;", "c", "()Lpmp$b$b$a;", LinkHeader.Parameters.Rel, "", "b", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", LinkHeader.Parameters.Title, "description", "href", "parks-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class C0092b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName(LinkHeader.Parameters.Rel)
            private final a rel;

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
            /* JADX INFO: renamed from: pmp$b$b$a */
            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lpmp$b$b$a;", "", "ContactPhone", "External", "ParkAccessibility", "ParkAlerts", "ParkHoursContact", "ParkPassesFees", "parks-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final class a {

                @SerializedName("contact-phone")
                public static final a ContactPhone;

                @SerializedName("external")
                public static final a External;

                @SerializedName("park-accessibility")
                public static final a ParkAccessibility;

                @SerializedName("alerts")
                public static final a ParkAlerts;

                @SerializedName("park-hours-contact")
                public static final a ParkHoursContact;

                @SerializedName("park-passes-fees")
                public static final a ParkPassesFees;
                public static final /* synthetic */ a[] b;
                public static final /* synthetic */ yra c;

                static {
                    a aVar = new a("ContactPhone", 0);
                    ContactPhone = aVar;
                    a aVar2 = new a("External", 1);
                    External = aVar2;
                    a aVar3 = new a("ParkAccessibility", 2);
                    ParkAccessibility = aVar3;
                    a aVar4 = new a("ParkAlerts", 3);
                    ParkAlerts = aVar4;
                    a aVar5 = new a("ParkHoursContact", 4);
                    ParkHoursContact = aVar5;
                    a aVar6 = new a("ParkPassesFees", 5);
                    ParkPassesFees = aVar6;
                    a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6};
                    b = aVarArr;
                    c = new yra(aVarArr);
                }

                public static wra getEntries() {
                    return c;
                }

                public static a valueOf(String str) {
                    return (a) Enum.valueOf(a.class, str);
                }

                public static a[] values() {
                    return (a[]) b.clone();
                }
            }

            public C0092b(a aVar, String str, String str2, String str3) {
                this.rel = aVar;
                this.title = str;
                this.description = str2;
                this.href = str3;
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
            public final a getRel() {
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
                if (!(obj instanceof C0092b)) {
                    return false;
                }
                C0092b c0092b = (C0092b) obj;
                return this.rel == c0092b.rel && Intrinsics.f(this.title, c0092b.title) && Intrinsics.f(this.description, c0092b.description) && Intrinsics.f(this.href, c0092b.href);
            }

            public final int hashCode() {
                return ((((((this.rel == null ? 0 : this.rel.hashCode()) * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + (this.description == null ? 0 : this.description.hashCode())) * 31) + (this.href != null ? this.href.hashCode() : 0);
            }

            public final String toString() {
                a aVar = this.rel;
                String str = this.title;
                String str2 = this.description;
                String str3 = this.href;
                StringBuilder sb = new StringBuilder("ParkVisitorInfoLinkDatabaseModel(rel=");
                sb.append(aVar);
                sb.append(", title=");
                sb.append(str);
                sb.append(", description=");
                return rr4.r(sb, str2, ", href=", str3, ")");
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lpmp$b$c;", "", "Header", "Divider", "TextBlock", "TextBlockExpandable", "HoursSummary", "HoursWeekly", "Contact", "PassFee", "parks-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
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

        public b(c cVar, String str, boolean z, String str2, ArrayList arrayList, boolean z2, ArrayList arrayList2, String str3) {
            this.type = cVar;
            this.title = str;
            this.padding = z;
            this.description = str2;
            this.links = arrayList;
            this.expanded = z2;
            this.dailyHours = arrayList2;
            this.cost = str3;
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
            List<C0092b> list = this.links;
            boolean z2 = this.expanded;
            List<a> list2 = this.dailyHours;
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

    public pmp(a aVar, ArrayList arrayList) {
        this.metadata = aVar;
        this.sections = arrayList;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getMetadata() {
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
        if (!(obj instanceof pmp)) {
            return false;
        }
        pmp pmpVar = (pmp) obj;
        return Intrinsics.f(this.metadata, pmpVar.metadata) && Intrinsics.f(this.sections, pmpVar.sections);
    }

    public final int hashCode() {
        return ((this.metadata == null ? 0 : this.metadata.hashCode()) * 31) + (this.sections != null ? this.sections.hashCode() : 0);
    }

    public final String toString() {
        return "ParkVisitorInfoContentDatabaseModel(metadata=" + this.metadata + ", sections=" + this.sections + ")";
    }
}
