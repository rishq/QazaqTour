package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001:\u0003\u0003\t\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\u000e"}, d2 = {"Lnfp;", "", "Lnfp$a;", "a", "Lnfp$a;", "()Lnfp$a;", "metadata", "", "Lnfp$c;", "b", "Ljava/util/List;", "()Ljava/util/List;", "sections", "c", "parks-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class nfp {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("meta")
    private final a metadata;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("sections")
    private final List<c> sections;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\b\u0010\u0010R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0013"}, d2 = {"Lnfp$a;", "", "", "a", "Ljava/lang/Long;", "()Ljava/lang/Long;", "id", "", "b", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "slug", "Lnfp$b;", "c", "Lnfp$b;", "()Lnfp$b;", "parkDownloadInfo", "shortName", "parks-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("id")
        private final Long id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("slug")
        private final String slug;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("parkDownload")
        private final b parkDownloadInfo;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("shortName")
        private final String shortName;

        public a(Long l, String str, b bVar, String str2) {
            this.id = l;
            this.slug = str;
            this.parkDownloadInfo = bVar;
            this.shortName = str2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Long getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final b getParkDownloadInfo() {
            return this.parkDownloadInfo;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getShortName() {
            return this.shortName;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getSlug() {
            return this.slug;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.id, aVar.id) && Intrinsics.f(this.slug, aVar.slug) && Intrinsics.f(this.parkDownloadInfo, aVar.parkDownloadInfo) && Intrinsics.f(this.shortName, aVar.shortName);
        }

        public final int hashCode() {
            return ((((((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.slug == null ? 0 : this.slug.hashCode())) * 31) + (this.parkDownloadInfo == null ? 0 : this.parkDownloadInfo.hashCode())) * 31) + (this.shortName != null ? this.shortName.hashCode() : 0);
        }

        public final String toString() {
            Long l = this.id;
            String str = this.slug;
            b bVar = this.parkDownloadInfo;
            String str2 = this.shortName;
            StringBuilder sbG = hza.g("Metadata(id=", l, ", slug=", str, ", parkDownloadInfo=");
            sbG.append(bVar);
            sbG.append(", shortName=");
            sbG.append(str2);
            sbG.append(")");
            return sbG.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u001a\u0010\u0012\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0013"}, d2 = {"Lnfp$b;", "", "", "a", "Ljava/lang/Long;", "b", "()Ljava/lang/Long;", "downloadKilobytesEstimatedByServer", "boundaryLastUpdatedTimestamp", "", "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "downloadTrailsCount", "", DateTokenConverter.CONVERTER_KEY, "Z", "()Z", "shouldReportDownloadSize", "parks-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("serverDownloadEstimate")
        private final Long downloadKilobytesEstimatedByServer;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("downloadUpdatedAt")
        private final Long boundaryLastUpdatedTimestamp;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("downloadTrailsCount")
        private final Integer downloadTrailsCount;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("shouldReportDownloadSize")
        private final boolean shouldReportDownloadSize;

        public b(Long l, Long l2, Integer num, boolean z) {
            this.downloadKilobytesEstimatedByServer = l;
            this.boundaryLastUpdatedTimestamp = l2;
            this.downloadTrailsCount = num;
            this.shouldReportDownloadSize = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Long getBoundaryLastUpdatedTimestamp() {
            return this.boundaryLastUpdatedTimestamp;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Long getDownloadKilobytesEstimatedByServer() {
            return this.downloadKilobytesEstimatedByServer;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Integer getDownloadTrailsCount() {
            return this.downloadTrailsCount;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getShouldReportDownloadSize() {
            return this.shouldReportDownloadSize;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.f(this.downloadKilobytesEstimatedByServer, bVar.downloadKilobytesEstimatedByServer) && Intrinsics.f(this.boundaryLastUpdatedTimestamp, bVar.boundaryLastUpdatedTimestamp) && Intrinsics.f(this.downloadTrailsCount, bVar.downloadTrailsCount) && this.shouldReportDownloadSize == bVar.shouldReportDownloadSize;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.shouldReportDownloadSize) + ((((((this.downloadKilobytesEstimatedByServer == null ? 0 : this.downloadKilobytesEstimatedByServer.hashCode()) * 31) + (this.boundaryLastUpdatedTimestamp == null ? 0 : this.boundaryLastUpdatedTimestamp.hashCode())) * 31) + (this.downloadTrailsCount != null ? this.downloadTrailsCount.hashCode() : 0)) * 31);
        }

        public final String toString() {
            Long l = this.downloadKilobytesEstimatedByServer;
            Long l2 = this.boundaryLastUpdatedTimestamp;
            Integer num = this.downloadTrailsCount;
            boolean z = this.shouldReportDownloadSize;
            StringBuilder sbD = phd.d("ParkDownloadInfo(downloadKilobytesEstimatedByServer=", l, ", boundaryLastUpdatedTimestamp=", l2, ", downloadTrailsCount=");
            sbD.append(num);
            sbD.append(", shouldReportDownloadSize=");
            sbD.append(z);
            sbD.append(")");
            return sbD.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0006\u000e\u000f\u0003\u0012\u0017\tR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0003\u0010\u0014R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\t\u0010\u0019R\"\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010!\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\u000e\u0010\fR\u001c\u0010$\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\n\u001a\u0004\b#\u0010\fR\"\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u0017\u0010\u001fR\"\u0010)\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b(\u0010\u001fR\u001a\u0010-\u001a\u00020*8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010+\u001a\u0004\b\"\u0010,R\"\u0010/\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u0012\u0010\u001f¨\u00060"}, d2 = {"Lnfp$c;", "", "Lnfp$c$f;", "a", "Lnfp$c$f;", "l", "()Lnfp$c$f;", LinkHeader.Parameters.Type, "", "b", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "name", "c", "f", "location", "Lnfp$c$a;", DateTokenConverter.CONVERTER_KEY, "Lnfp$c$a;", "()Lnfp$c$a;", "alertBanner", "", "e", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "alertCount", "", "Lnfp$c$d;", "Ljava/util/List;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "stats", "description", "h", "j", LinkHeader.Parameters.Title, "Lnfp$c$c;", "links", "Lnfp$c$e;", "k", "trails", "", "Z", "()Z", "padding", "Lnfp$c$b;", "gallerySections", "parks-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("sectionType")
        private final f type;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("name")
        private final String name;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("location")
        private final String location;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("alertBanner")
        private final a alertBanner;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @SerializedName("alertCount")
        private final Integer alertCount;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @SerializedName("stats")
        private final List<d> stats;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @SerializedName("description")
        private final String description;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @SerializedName("sectionTitle")
        private final String title;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @SerializedName("links")
        private final List<C0081c> links;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @SerializedName("trails")
        private final List<e> trails;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @SerializedName("padding")
        private final boolean padding;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        @SerializedName("gallerySections")
        private final List<b> gallerySections;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0003\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\u000e"}, d2 = {"Lnfp$c$a;", "", "Lnfp$c$a$a;", "a", "Lnfp$c$a$a;", "c", "()Lnfp$c$a$a;", LinkHeader.Parameters.Type, "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "heading", "subHeading", "parks-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("bannerType")
            private final EnumC0080a type;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("heading")
            private final String heading;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("subHeading")
            private final String subHeading;

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* JADX INFO: renamed from: nfp$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lnfp$c$a$a;", "", "Closure", "Danger", "Info", "parks-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final class EnumC0080a {

                @SerializedName("park-closure")
                public static final EnumC0080a Closure;

                @SerializedName("danger")
                public static final EnumC0080a Danger;

                @SerializedName("information")
                public static final EnumC0080a Info;
                public static final /* synthetic */ EnumC0080a[] b;
                public static final /* synthetic */ yra c;

                static {
                    EnumC0080a enumC0080a = new EnumC0080a("Closure", 0);
                    Closure = enumC0080a;
                    EnumC0080a enumC0080a2 = new EnumC0080a("Danger", 1);
                    Danger = enumC0080a2;
                    EnumC0080a enumC0080a3 = new EnumC0080a("Info", 2);
                    Info = enumC0080a3;
                    EnumC0080a[] enumC0080aArr = {enumC0080a, enumC0080a2, enumC0080a3};
                    b = enumC0080aArr;
                    c = new yra(enumC0080aArr);
                }

                public static wra getEntries() {
                    return c;
                }

                public static EnumC0080a valueOf(String str) {
                    return (EnumC0080a) Enum.valueOf(EnumC0080a.class, str);
                }

                public static EnumC0080a[] values() {
                    return (EnumC0080a[]) b.clone();
                }
            }

            public a(EnumC0080a enumC0080a, String str, String str2) {
                this.type = enumC0080a;
                this.heading = str;
                this.subHeading = str2;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getHeading() {
                return this.heading;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getSubHeading() {
                return this.subHeading;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final EnumC0080a getType() {
                return this.type;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.type == aVar.type && Intrinsics.f(this.heading, aVar.heading) && Intrinsics.f(this.subHeading, aVar.subHeading);
            }

            public final int hashCode() {
                return ((((this.type == null ? 0 : this.type.hashCode()) * 31) + (this.heading == null ? 0 : this.heading.hashCode())) * 31) + (this.subHeading != null ? this.subHeading.hashCode() : 0);
            }

            public final String toString() {
                EnumC0080a enumC0080a = this.type;
                String str = this.heading;
                String str2 = this.subHeading;
                StringBuilder sb = new StringBuilder("AlertBanner(type=");
                sb.append(enumC0080a);
                sb.append(", heading=");
                sb.append(str);
                sb.append(", subHeading=");
                return u.p(sb, str2, ")");
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnfp$c$b;", "", "Top", "Latest", "Seasons", "Trails", "Sights", "parks-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class b {

            @SerializedName("latest")
            public static final b Latest;

            @SerializedName("seasons")
            public static final b Seasons;

            @SerializedName("sights")
            public static final b Sights;

            @SerializedName("top")
            public static final b Top;

            @SerializedName("trails")
            public static final b Trails;
            public static final /* synthetic */ b[] b;
            public static final /* synthetic */ yra c;

            static {
                b bVar = new b("Top", 0);
                Top = bVar;
                b bVar2 = new b("Latest", 1);
                Latest = bVar2;
                b bVar3 = new b("Seasons", 2);
                Seasons = bVar3;
                b bVar4 = new b("Trails", 3);
                Trails = bVar4;
                b bVar5 = new b("Sights", 4);
                Sights = bVar5;
                b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5};
                b = bVarArr;
                c = new yra(bVarArr);
            }

            public static wra getEntries() {
                return c;
            }

            public static b valueOf(String str) {
                return (b) Enum.valueOf(b.class, str);
            }

            public static b[] values() {
                return (b[]) b.clone();
            }
        }

        /* JADX INFO: renamed from: nfp$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u0003\u0010\fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\t\u0010\f¨\u0006\u0010"}, d2 = {"Lnfp$c$c;", "", "Lnfp$c$c$a;", "a", "Lnfp$c$c$a;", "c", "()Lnfp$c$c$a;", LinkHeader.Parameters.Rel, "", "b", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", LinkHeader.Parameters.Title, "description", "href", "parks-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class C0081c {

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
            /* JADX INFO: renamed from: nfp$c$c$a */
            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lnfp$c$c$a;", "", "ContactPhone", "External", "ParkAccessibility", "ParkAlerts", "ParkHoursContact", "ParkPassesFees", "parks-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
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

            public C0081c(a aVar, String str, String str2, String str3) {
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
                if (!(obj instanceof C0081c)) {
                    return false;
                }
                C0081c c0081c = (C0081c) obj;
                return this.rel == c0081c.rel && Intrinsics.f(this.title, c0081c.title) && Intrinsics.f(this.description, c0081c.description) && Intrinsics.f(this.href, c0081c.href);
            }

            public final int hashCode() {
                return ((((((this.rel == null ? 0 : this.rel.hashCode()) * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + (this.description == null ? 0 : this.description.hashCode())) * 31) + (this.href != null ? this.href.hashCode() : 0);
            }

            public final String toString() {
                a aVar = this.rel;
                String str = this.title;
                String str2 = this.description;
                String str3 = this.href;
                StringBuilder sb = new StringBuilder("ParkLinkDatabaseModel(rel=");
                sb.append(aVar);
                sb.append(", title=");
                sb.append(str);
                sb.append(", description=");
                return rr4.r(sb, str2, ", href=", str3, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005¨\u0006\t"}, d2 = {"Lnfp$c$d;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", onh.MAP_MARKER_TYPE, "b", "value", "parks-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName(onh.MAP_MARKER_TYPE)
            private final String label;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("value")
            private final String value;

            public d(String str, String str2) {
                this.label = str;
                this.value = str2;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getValue() {
                return this.value;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                return Intrinsics.f(this.label, dVar.label) && Intrinsics.f(this.value, dVar.value);
            }

            public final int hashCode() {
                return ((this.label == null ? 0 : this.label.hashCode()) * 31) + (this.value != null ? this.value.hashCode() : 0);
            }

            public final String toString() {
                return u.k("Stat(label=", this.label, ", value=", this.value, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0003\u0010\u0010R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\n\u001a\u0004\b\t\u0010\fR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\n\u001a\u0004\b\u0016\u0010\fR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0004\u001a\u0004\b\u001c\u0010\u0006¨\u0006\u001e"}, d2 = {"Lnfp$c$e;", "", "", "a", "Ljava/lang/Long;", "c", "()Ljava/lang/Long;", "id", "", "b", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "name", "", "Ljava/lang/Double;", "()Ljava/lang/Double;", "avgRating", DateTokenConverter.CONVERTER_KEY, "difficulty", "length", "f", "g", "slug", "Lnfp$c$e$a;", "Lnfp$c$e$a;", "()Lnfp$c$e$a;", "profilePhoto", "h", "verifiedMapId", "parks-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class e {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("trailId")
            private final Long id;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("name")
            private final String name;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("avgRating")
            private final Double avgRating;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @SerializedName("difficulty")
            private final String difficulty;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @SerializedName("length")
            private final Double length;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            @SerializedName("slug")
            private final String slug;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            @SerializedName("profilePhoto")
            private final a profilePhoto;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            @SerializedName("verifiedMapId")
            private final Long verifiedMapId;

            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\nR\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\f\u0010\n¨\u0006\u000e"}, d2 = {"Lnfp$c$e$a;", "", "", "a", "Ljava/lang/Long;", "b", "()Ljava/lang/Long;", "id", "", "Ljava/lang/String;", "()Ljava/lang/String;", "createdAt", "c", "imgUrl", "parks-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class a {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                @SerializedName("id")
                private final Long id;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                @SerializedName("createdAt")
                private final String createdAt;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                @SerializedName(RtspHeaders.Values.URL)
                private final String imgUrl;

                public a(Long l, String str, String str2) {
                    this.id = l;
                    this.createdAt = str;
                    this.imgUrl = str2;
                }

                /* JADX INFO: renamed from: a, reason: from getter */
                public final String getCreatedAt() {
                    return this.createdAt;
                }

                /* JADX INFO: renamed from: b, reason: from getter */
                public final Long getId() {
                    return this.id;
                }

                /* JADX INFO: renamed from: c, reason: from getter */
                public final String getImgUrl() {
                    return this.imgUrl;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof a)) {
                        return false;
                    }
                    a aVar = (a) obj;
                    return Intrinsics.f(this.id, aVar.id) && Intrinsics.f(this.createdAt, aVar.createdAt) && Intrinsics.f(this.imgUrl, aVar.imgUrl);
                }

                public final int hashCode() {
                    return ((((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.createdAt == null ? 0 : this.createdAt.hashCode())) * 31) + (this.imgUrl != null ? this.imgUrl.hashCode() : 0);
                }

                public final String toString() {
                    Long l = this.id;
                    String str = this.createdAt;
                    return u.p(hza.g("ProfilePhoto(id=", l, ", createdAt=", str, ", imgUrl="), this.imgUrl, ")");
                }
            }

            public e(Long l, String str, Double d, String str2, Double d2, String str3, a aVar, Long l2) {
                this.id = l;
                this.name = str;
                this.avgRating = d;
                this.difficulty = str2;
                this.length = d2;
                this.slug = str3;
                this.profilePhoto = aVar;
                this.verifiedMapId = l2;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Double getAvgRating() {
                return this.avgRating;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getDifficulty() {
                return this.difficulty;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final Long getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final Double getLength() {
                return this.length;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final String getName() {
                return this.name;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof e)) {
                    return false;
                }
                e eVar = (e) obj;
                return Intrinsics.f(this.id, eVar.id) && Intrinsics.f(this.name, eVar.name) && Intrinsics.f(this.avgRating, eVar.avgRating) && Intrinsics.f(this.difficulty, eVar.difficulty) && Intrinsics.f(this.length, eVar.length) && Intrinsics.f(this.slug, eVar.slug) && Intrinsics.f(this.profilePhoto, eVar.profilePhoto) && Intrinsics.f(this.verifiedMapId, eVar.verifiedMapId);
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final a getProfilePhoto() {
                return this.profilePhoto;
            }

            /* JADX INFO: renamed from: g, reason: from getter */
            public final String getSlug() {
                return this.slug;
            }

            /* JADX INFO: renamed from: h, reason: from getter */
            public final Long getVerifiedMapId() {
                return this.verifiedMapId;
            }

            public final int hashCode() {
                return ((((((((((((((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.avgRating == null ? 0 : this.avgRating.hashCode())) * 31) + (this.difficulty == null ? 0 : this.difficulty.hashCode())) * 31) + (this.length == null ? 0 : this.length.hashCode())) * 31) + (this.slug == null ? 0 : this.slug.hashCode())) * 31) + (this.profilePhoto == null ? 0 : this.profilePhoto.hashCode())) * 31) + (this.verifiedMapId != null ? this.verifiedMapId.hashCode() : 0);
            }

            public final String toString() {
                Long l = this.id;
                String str = this.name;
                Double d = this.avgRating;
                String str2 = this.difficulty;
                Double d2 = this.length;
                String str3 = this.slug;
                a aVar = this.profilePhoto;
                Long l2 = this.verifiedMapId;
                StringBuilder sbG = hza.g("Trail(id=", l, ", name=", str, ", avgRating=");
                sbG.append(d);
                sbG.append(", difficulty=");
                sbG.append(str2);
                sbG.append(", length=");
                sbG.append(d2);
                sbG.append(", slug=");
                sbG.append(str3);
                sbG.append(", profilePhoto=");
                sbG.append(aVar);
                sbG.append(", verifiedMapId=");
                sbG.append(l2);
                sbG.append(")");
                return sbG.toString();
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lnfp$c$f;", "", "Gallery", "Title", "AlertBanner", "Info", "PlanYourVisit", "PopularTrails", "TopSights", "Divider", "parks-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class f {

            @SerializedName("alert-banner")
            public static final f AlertBanner;

            @SerializedName("divider")
            public static final f Divider;

            @SerializedName("gallery")
            public static final f Gallery;

            @SerializedName("info")
            public static final f Info;

            @SerializedName("plan-your-visit")
            public static final f PlanYourVisit;

            @SerializedName("popular-trails")
            public static final f PopularTrails;

            @SerializedName("park-title")
            public static final f Title;

            @SerializedName("top-sights")
            public static final f TopSights;
            public static final /* synthetic */ f[] b;
            public static final /* synthetic */ yra c;

            static {
                f fVar = new f("Gallery", 0);
                Gallery = fVar;
                f fVar2 = new f("Title", 1);
                Title = fVar2;
                f fVar3 = new f("AlertBanner", 2);
                AlertBanner = fVar3;
                f fVar4 = new f("Info", 3);
                Info = fVar4;
                f fVar5 = new f("PlanYourVisit", 4);
                PlanYourVisit = fVar5;
                f fVar6 = new f("PopularTrails", 5);
                PopularTrails = fVar6;
                f fVar7 = new f("TopSights", 6);
                TopSights = fVar7;
                f fVar8 = new f("Divider", 7);
                Divider = fVar8;
                f[] fVarArr = {fVar, fVar2, fVar3, fVar4, fVar5, fVar6, fVar7, fVar8};
                b = fVarArr;
                c = new yra(fVarArr);
            }

            public static wra getEntries() {
                return c;
            }

            public static f valueOf(String str) {
                return (f) Enum.valueOf(f.class, str);
            }

            public static f[] values() {
                return (f[]) b.clone();
            }
        }

        public c(f fVar, String str, String str2, a aVar, Integer num, ArrayList arrayList, String str3, String str4, ArrayList arrayList2, ArrayList arrayList3, boolean z, ArrayList arrayList4) {
            this.type = fVar;
            this.name = str;
            this.location = str2;
            this.alertBanner = aVar;
            this.alertCount = num;
            this.stats = arrayList;
            this.description = str3;
            this.title = str4;
            this.links = arrayList2;
            this.trails = arrayList3;
            this.padding = z;
            this.gallerySections = arrayList4;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getAlertBanner() {
            return this.alertBanner;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Integer getAlertCount() {
            return this.alertCount;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final List getGallerySections() {
            return this.gallerySections;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final List getLinks() {
            return this.links;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.type == cVar.type && Intrinsics.f(this.name, cVar.name) && Intrinsics.f(this.location, cVar.location) && Intrinsics.f(this.alertBanner, cVar.alertBanner) && Intrinsics.f(this.alertCount, cVar.alertCount) && Intrinsics.f(this.stats, cVar.stats) && Intrinsics.f(this.description, cVar.description) && Intrinsics.f(this.title, cVar.title) && Intrinsics.f(this.links, cVar.links) && Intrinsics.f(this.trails, cVar.trails) && this.padding == cVar.padding && Intrinsics.f(this.gallerySections, cVar.gallerySections);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getLocation() {
            return this.location;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getPadding() {
            return this.padding;
        }

        public final int hashCode() {
            return jg3.b((((((((((((((((((((this.type == null ? 0 : this.type.hashCode()) * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.location == null ? 0 : this.location.hashCode())) * 31) + (this.alertBanner == null ? 0 : this.alertBanner.hashCode())) * 31) + (this.alertCount == null ? 0 : this.alertCount.hashCode())) * 31) + (this.stats == null ? 0 : this.stats.hashCode())) * 31) + (this.description == null ? 0 : this.description.hashCode())) * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + (this.links == null ? 0 : this.links.hashCode())) * 31) + (this.trails == null ? 0 : this.trails.hashCode())) * 31, 31, this.padding) + (this.gallerySections != null ? this.gallerySections.hashCode() : 0);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final List getStats() {
            return this.stats;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final List getTrails() {
            return this.trails;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final f getType() {
            return this.type;
        }

        public final String toString() {
            f fVar = this.type;
            String str = this.name;
            String str2 = this.location;
            a aVar = this.alertBanner;
            Integer num = this.alertCount;
            List<d> list = this.stats;
            String str3 = this.description;
            String str4 = this.title;
            List<C0081c> list2 = this.links;
            List<e> list3 = this.trails;
            boolean z = this.padding;
            List<b> list4 = this.gallerySections;
            StringBuilder sb = new StringBuilder("Section(type=");
            sb.append(fVar);
            sb.append(", name=");
            sb.append(str);
            sb.append(", location=");
            sb.append(str2);
            sb.append(", alertBanner=");
            sb.append(aVar);
            sb.append(", alertCount=");
            sb.append(num);
            sb.append(", stats=");
            sb.append(list);
            sb.append(", description=");
            rr4.B(sb, str3, ", title=", str4, ", links=");
            rr4.C(sb, list2, ", trails=", list3, ", padding=");
            sb.append(z);
            sb.append(", gallerySections=");
            sb.append(list4);
            sb.append(")");
            return sb.toString();
        }
    }

    public nfp(a aVar, ArrayList arrayList) {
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
        if (!(obj instanceof nfp)) {
            return false;
        }
        nfp nfpVar = (nfp) obj;
        return Intrinsics.f(this.metadata, nfpVar.metadata) && Intrinsics.f(this.sections, nfpVar.sections);
    }

    public final int hashCode() {
        return ((this.metadata == null ? 0 : this.metadata.hashCode()) * 31) + (this.sections != null ? this.sections.hashCode() : 0);
    }

    public final String toString() {
        return "ParkPageContentDatabaseModel(metadata=" + this.metadata + ", sections=" + this.sections + ")";
    }
}
