package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0001\fJ \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lnfa;", "", "", "areaId", "Llbt;", "Lnfa$a;", DateTokenConverter.CONVERTER_KEY, "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "slug", "e", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface nfa {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u0003\t\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\u000e"}, d2 = {"Lnfa$a;", "", "Lnfa$a$a;", "a", "Lnfa$a$a;", "()Lnfa$a$a;", "metadata", "", "Lnfa$a$c;", "b", "Ljava/util/List;", "()Ljava/util/List;", "sections", "c", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("meta")
        private final C0074a metadata;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("sections")
        private final List<c> sections;

        /* JADX INFO: renamed from: nfa$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\b\u0010\u0010R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0013"}, d2 = {"Lnfa$a$a;", "", "", "a", "Ljava/lang/Long;", "()Ljava/lang/Long;", "id", "", "b", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "slug", "Lnfa$a$b;", "c", "Lnfa$a$b;", "()Lnfa$a$b;", "parkDownloadInfo", "shortName", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class C0074a {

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
                if (!(obj instanceof C0074a)) {
                    return false;
                }
                C0074a c0074a = (C0074a) obj;
                return Intrinsics.f(this.id, c0074a.id) && Intrinsics.f(this.slug, c0074a.slug) && Intrinsics.f(this.parkDownloadInfo, c0074a.parkDownloadInfo) && Intrinsics.f(this.shortName, c0074a.shortName);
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
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u001a\u0010\u0012\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0017"}, d2 = {"Lnfa$a$b;", "", "", "a", "Ljava/lang/Long;", "b", "()Ljava/lang/Long;", "downloadKilobytesEstimatedByServer", "boundaryLastUpdatedTimestamp", "", "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "downloadTrailsCount", "", DateTokenConverter.CONVERTER_KEY, "Z", "()Z", "shouldReportDownloadSize", "e", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "isInteractive", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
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

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @SerializedName("isInteractive")
            private final Boolean isInteractive;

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

            /* JADX INFO: renamed from: e, reason: from getter */
            public final Boolean getIsInteractive() {
                return this.isInteractive;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.f(this.downloadKilobytesEstimatedByServer, bVar.downloadKilobytesEstimatedByServer) && Intrinsics.f(this.boundaryLastUpdatedTimestamp, bVar.boundaryLastUpdatedTimestamp) && Intrinsics.f(this.downloadTrailsCount, bVar.downloadTrailsCount) && this.shouldReportDownloadSize == bVar.shouldReportDownloadSize && Intrinsics.f(this.isInteractive, bVar.isInteractive);
            }

            public final int hashCode() {
                return jg3.b((((((this.downloadKilobytesEstimatedByServer == null ? 0 : this.downloadKilobytesEstimatedByServer.hashCode()) * 31) + (this.boundaryLastUpdatedTimestamp == null ? 0 : this.boundaryLastUpdatedTimestamp.hashCode())) * 31) + (this.downloadTrailsCount == null ? 0 : this.downloadTrailsCount.hashCode())) * 31, 31, this.shouldReportDownloadSize) + (this.isInteractive != null ? this.isInteractive.hashCode() : 0);
            }

            public final String toString() {
                Long l = this.downloadKilobytesEstimatedByServer;
                Long l2 = this.boundaryLastUpdatedTimestamp;
                Integer num = this.downloadTrailsCount;
                boolean z = this.shouldReportDownloadSize;
                Boolean bool = this.isInteractive;
                StringBuilder sbD = phd.d("ParkDownloadInfo(downloadKilobytesEstimatedByServer=", l, ", boundaryLastUpdatedTimestamp=", l2, ", downloadTrailsCount=");
                sbD.append(num);
                sbD.append(", shouldReportDownloadSize=");
                sbD.append(z);
                sbD.append(", isInteractive=");
                sbD.append(bool);
                sbD.append(")");
                return sbD.toString();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\t\u000e\u0017'\u0012\u0003\"\u001d$\tR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0003\u0010\u0014R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\t\u0010\u0019R\"\u0010!\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010#\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\n\u001a\u0004\b\u000e\u0010\fR\u001c\u0010&\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\n\u001a\u0004\b%\u0010\fR\u001c\u0010(\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010\n\u001a\u0004\b\u001d\u0010\fR\u001c\u0010*\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b)\u0010\fR\u001c\u0010.\u001a\u0004\u0018\u00010+8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010,\u001a\u0004\b\"\u0010-R\u001c\u00100\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010\n\u001a\u0004\b$\u0010\fR\"\u00103\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010\u001e\u001a\u0004\b'\u0010 R\u001c\u00107\u001a\u0004\u0018\u0001048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u00105\u001a\u0004\b2\u00106R\"\u00109\u001a\n\u0012\u0004\u0012\u000208\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\u001e\u001a\u0004\b\u0017\u0010 R\"\u0010<\u001a\n\u0012\u0004\u0012\u00020:\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\u001e\u001a\u0004\b;\u0010 R\u001a\u0010@\u001a\u00020=8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b;\u0010>\u001a\u0004\b/\u0010?R\"\u0010B\u001a\n\u0012\u0004\u0012\u00020A\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u0012\u0010 ¨\u0006C"}, d2 = {"Lnfa$a$c;", "", "Lnfa$a$c$i;", "a", "Lnfa$a$c$i;", "r", "()Lnfa$a$c$i;", LinkHeader.Parameters.Type, "", "b", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "name", "c", "j", "location", "Lnfa$a$c$a;", DateTokenConverter.CONVERTER_KEY, "Lnfa$a$c$a;", "()Lnfa$a$c$a;", "alertBanner", "", "e", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "alertCount", "", "Lnfa$a$c$g;", "f", "Ljava/util/List;", "n", "()Ljava/util/List;", "stats", "g", "description", "h", "p", LinkHeader.Parameters.Title, IntegerTokenConverter.CONVERTER_KEY, "highlightTitle", "o", "subtitle", "Lnfa$a$c$d;", "Lnfa$a$c$d;", "()Lnfa$a$c$d;", "highlightType", "l", "href", "Lnfa$a$c$e;", "m", "links", "Lnfa$a$c$f;", "Lnfa$a$c$f;", "()Lnfa$a$c$f;", a8k.MAP_MARKER_TYPE, "Lnfa$a$c$c;", "guides", "Lnfa$a$c$h;", "q", "trails", "", "Z", "()Z", "padding", "Lnfa$a$c$b;", "gallerySections", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("sectionType")
            private final i type;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("name")
            private final String name;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("location")
            private final String location;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @SerializedName("alertBanner")
            private final C0075a alertBanner;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @SerializedName("alertCount")
            private final Integer alertCount;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            @SerializedName("stats")
            private final List<g> stats;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            @SerializedName("description")
            private final String description;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            @SerializedName("sectionTitle")
            private final String title;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata */
            @SerializedName(LinkHeader.Parameters.Title)
            private final String highlightTitle;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata */
            @SerializedName("subtitle")
            private final String subtitle;

            /* JADX INFO: renamed from: k, reason: from kotlin metadata */
            @SerializedName(LinkHeader.Parameters.Type)
            private final d highlightType;

            /* JADX INFO: renamed from: l, reason: from kotlin metadata */
            @SerializedName("href")
            private final String href;

            /* JADX INFO: renamed from: m, reason: from kotlin metadata */
            @SerializedName("links")
            private final List<e> links;

            /* JADX INFO: renamed from: n, reason: from kotlin metadata */
            @SerializedName(a8k.MAP_MARKER_TYPE)
            private final f photo;

            /* JADX INFO: renamed from: o, reason: from kotlin metadata */
            @SerializedName("guides")
            private final List<C0077c> guides;

            /* JADX INFO: renamed from: p, reason: from kotlin metadata */
            @SerializedName("trails")
            private final List<h> trails;

            /* JADX INFO: renamed from: q, reason: from kotlin metadata */
            @SerializedName("padding")
            private final boolean padding;

            /* JADX INFO: renamed from: r, reason: from kotlin metadata */
            @SerializedName("gallerySections")
            private final List<b> gallerySections;

            /* JADX INFO: renamed from: nfa$a$c$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0003\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\u000e"}, d2 = {"Lnfa$a$c$a;", "", "Lnfa$a$c$a$a;", "a", "Lnfa$a$c$a$a;", "c", "()Lnfa$a$c$a$a;", LinkHeader.Parameters.Type, "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "heading", "subHeading", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class C0075a {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                @SerializedName("bannerType")
                private final EnumC0076a type;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                @SerializedName("heading")
                private final String heading;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                @SerializedName("subHeading")
                private final String subHeading;

                /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
                /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
                /* JADX INFO: renamed from: nfa$a$c$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lnfa$a$c$a$a;", "", "Closure", "Danger", "Info", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
                public static final class EnumC0076a {

                    @SerializedName("park-closure")
                    public static final EnumC0076a Closure;

                    @SerializedName("danger")
                    public static final EnumC0076a Danger;

                    @SerializedName("information")
                    public static final EnumC0076a Info;
                    public static final /* synthetic */ EnumC0076a[] b;
                    public static final /* synthetic */ yra c;

                    static {
                        EnumC0076a enumC0076a = new EnumC0076a("Closure", 0);
                        Closure = enumC0076a;
                        EnumC0076a enumC0076a2 = new EnumC0076a("Danger", 1);
                        Danger = enumC0076a2;
                        EnumC0076a enumC0076a3 = new EnumC0076a("Info", 2);
                        Info = enumC0076a3;
                        EnumC0076a[] enumC0076aArr = {enumC0076a, enumC0076a2, enumC0076a3};
                        b = enumC0076aArr;
                        c = new yra(enumC0076aArr);
                    }

                    public static wra getEntries() {
                        return c;
                    }

                    public static EnumC0076a valueOf(String str) {
                        return (EnumC0076a) Enum.valueOf(EnumC0076a.class, str);
                    }

                    public static EnumC0076a[] values() {
                        return (EnumC0076a[]) b.clone();
                    }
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
                public final EnumC0076a getType() {
                    return this.type;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0075a)) {
                        return false;
                    }
                    C0075a c0075a = (C0075a) obj;
                    return this.type == c0075a.type && Intrinsics.f(this.heading, c0075a.heading) && Intrinsics.f(this.subHeading, c0075a.subHeading);
                }

                public final int hashCode() {
                    return ((((this.type == null ? 0 : this.type.hashCode()) * 31) + (this.heading == null ? 0 : this.heading.hashCode())) * 31) + (this.subHeading != null ? this.subHeading.hashCode() : 0);
                }

                public final String toString() {
                    EnumC0076a enumC0076a = this.type;
                    String str = this.heading;
                    String str2 = this.subHeading;
                    StringBuilder sb = new StringBuilder("AlertBanner(type=");
                    sb.append(enumC0076a);
                    sb.append(", heading=");
                    sb.append(str);
                    sb.append(", subHeading=");
                    return u.p(sb, str2, ")");
                }
            }

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnfa$a$c$b;", "", "Top", "Latest", "Seasons", "Trails", "Sights", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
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

            /* JADX INFO: renamed from: nfa$a$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0018\u0010\u0006¨\u0006\u001a"}, d2 = {"Lnfa$a$c$c;", "", "", "a", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "objectId", "", "b", "Ljava/lang/Long;", "()Ljava/lang/Long;", "id", "c", "g", "slug", DateTokenConverter.CONVERTER_KEY, "h", "topic", "name", "f", "nameWithFormatting", "backgroundColor", "photoUrl", IntegerTokenConverter.CONVERTER_KEY, LinkHeader.Parameters.Type, "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class C0077c {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                @SerializedName("objectID")
                private final String objectId;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                @SerializedName("ID")
                private final Long id;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                @SerializedName("slug")
                private final String slug;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                @SerializedName("topic")
                private final String topic;

                /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                @SerializedName("name")
                private final String name;

                /* JADX INFO: renamed from: f, reason: from kotlin metadata */
                @SerializedName("name_with_formatting")
                private final String nameWithFormatting;

                /* JADX INFO: renamed from: g, reason: from kotlin metadata */
                @SerializedName("background_color")
                private final String backgroundColor;

                /* JADX INFO: renamed from: h, reason: from kotlin metadata */
                @SerializedName("photo_url")
                private final String photoUrl;

                /* JADX INFO: renamed from: i, reason: from kotlin metadata */
                @SerializedName(LinkHeader.Parameters.Type)
                private final String type;

                /* JADX INFO: renamed from: a, reason: from getter */
                public final String getBackgroundColor() {
                    return this.backgroundColor;
                }

                /* JADX INFO: renamed from: b, reason: from getter */
                public final Long getId() {
                    return this.id;
                }

                /* JADX INFO: renamed from: c, reason: from getter */
                public final String getName() {
                    return this.name;
                }

                /* JADX INFO: renamed from: d, reason: from getter */
                public final String getNameWithFormatting() {
                    return this.nameWithFormatting;
                }

                /* JADX INFO: renamed from: e, reason: from getter */
                public final String getObjectId() {
                    return this.objectId;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0077c)) {
                        return false;
                    }
                    C0077c c0077c = (C0077c) obj;
                    return Intrinsics.f(this.objectId, c0077c.objectId) && Intrinsics.f(this.id, c0077c.id) && Intrinsics.f(this.slug, c0077c.slug) && Intrinsics.f(this.topic, c0077c.topic) && Intrinsics.f(this.name, c0077c.name) && Intrinsics.f(this.nameWithFormatting, c0077c.nameWithFormatting) && Intrinsics.f(this.backgroundColor, c0077c.backgroundColor) && Intrinsics.f(this.photoUrl, c0077c.photoUrl) && Intrinsics.f(this.type, c0077c.type);
                }

                /* JADX INFO: renamed from: f, reason: from getter */
                public final String getPhotoUrl() {
                    return this.photoUrl;
                }

                /* JADX INFO: renamed from: g, reason: from getter */
                public final String getSlug() {
                    return this.slug;
                }

                /* JADX INFO: renamed from: h, reason: from getter */
                public final String getTopic() {
                    return this.topic;
                }

                public final int hashCode() {
                    return ((((((((((((((((this.objectId == null ? 0 : this.objectId.hashCode()) * 31) + (this.id == null ? 0 : this.id.hashCode())) * 31) + (this.slug == null ? 0 : this.slug.hashCode())) * 31) + (this.topic == null ? 0 : this.topic.hashCode())) * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.nameWithFormatting == null ? 0 : this.nameWithFormatting.hashCode())) * 31) + (this.backgroundColor == null ? 0 : this.backgroundColor.hashCode())) * 31) + (this.photoUrl == null ? 0 : this.photoUrl.hashCode())) * 31) + (this.type != null ? this.type.hashCode() : 0);
                }

                /* JADX INFO: renamed from: i, reason: from getter */
                public final String getType() {
                    return this.type;
                }

                public final String toString() {
                    String str = this.objectId;
                    Long l = this.id;
                    String str2 = this.slug;
                    String str3 = this.topic;
                    String str4 = this.name;
                    String str5 = this.nameWithFormatting;
                    String str6 = this.backgroundColor;
                    String str7 = this.photoUrl;
                    String str8 = this.type;
                    StringBuilder sbH = hza.h("GuideSearchResultApiModel(objectId=", str, ", id=", l, ", slug=");
                    rr4.B(sbH, str2, ", topic=", str3, ", name=");
                    rr4.B(sbH, str4, ", nameWithFormatting=", str5, ", backgroundColor=");
                    rr4.B(sbH, str6, ", photoUrl=", str7, ", type=");
                    return u.p(sbH, str8, ")");
                }
            }

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lnfa$a$c$d;", "", "LowCellService", "ParkPass", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final class d {

                @SerializedName("low-cell-service")
                public static final d LowCellService;

                @SerializedName("park-pass")
                public static final d ParkPass;
                public static final /* synthetic */ d[] b;
                public static final /* synthetic */ yra c;

                static {
                    d dVar = new d("LowCellService", 0);
                    LowCellService = dVar;
                    d dVar2 = new d("ParkPass", 1);
                    ParkPass = dVar2;
                    d[] dVarArr = {dVar, dVar2};
                    b = dVarArr;
                    c = new yra(dVarArr);
                }

                public static wra getEntries() {
                    return c;
                }

                public static d valueOf(String str) {
                    return (d) Enum.valueOf(d.class, str);
                }

                public static d[] values() {
                    return (d[]) b.clone();
                }
            }

            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u0003\u0010\fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\t\u0010\f¨\u0006\u0010"}, d2 = {"Lnfa$a$c$e;", "", "Lnfa$a$c$e$a;", "a", "Lnfa$a$c$e$a;", "c", "()Lnfa$a$c$e$a;", LinkHeader.Parameters.Rel, "", "b", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", LinkHeader.Parameters.Title, "description", "href", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class e {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                @SerializedName(LinkHeader.Parameters.Rel)
                private final EnumC0078a rel;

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
                /* JADX INFO: renamed from: nfa$a$c$e$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lnfa$a$c$e$a;", "", "ContactPhone", "External", "ParkAccessibility", "ParkAlerts", "ParkHoursContact", "ParkPassesFees", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
                public static final class EnumC0078a {

                    @SerializedName("contact-phone")
                    public static final EnumC0078a ContactPhone;

                    @SerializedName("external")
                    public static final EnumC0078a External;

                    @SerializedName("park-accessibility")
                    public static final EnumC0078a ParkAccessibility;

                    @SerializedName("alerts")
                    public static final EnumC0078a ParkAlerts;

                    @SerializedName("park-hours-contact")
                    public static final EnumC0078a ParkHoursContact;

                    @SerializedName("park-passes-fees")
                    public static final EnumC0078a ParkPassesFees;
                    public static final /* synthetic */ EnumC0078a[] b;
                    public static final /* synthetic */ yra c;

                    static {
                        EnumC0078a enumC0078a = new EnumC0078a("ContactPhone", 0);
                        ContactPhone = enumC0078a;
                        EnumC0078a enumC0078a2 = new EnumC0078a("External", 1);
                        External = enumC0078a2;
                        EnumC0078a enumC0078a3 = new EnumC0078a("ParkAccessibility", 2);
                        ParkAccessibility = enumC0078a3;
                        EnumC0078a enumC0078a4 = new EnumC0078a("ParkAlerts", 3);
                        ParkAlerts = enumC0078a4;
                        EnumC0078a enumC0078a5 = new EnumC0078a("ParkHoursContact", 4);
                        ParkHoursContact = enumC0078a5;
                        EnumC0078a enumC0078a6 = new EnumC0078a("ParkPassesFees", 5);
                        ParkPassesFees = enumC0078a6;
                        EnumC0078a[] enumC0078aArr = {enumC0078a, enumC0078a2, enumC0078a3, enumC0078a4, enumC0078a5, enumC0078a6};
                        b = enumC0078aArr;
                        c = new yra(enumC0078aArr);
                    }

                    public static wra getEntries() {
                        return c;
                    }

                    public static EnumC0078a valueOf(String str) {
                        return (EnumC0078a) Enum.valueOf(EnumC0078a.class, str);
                    }

                    public static EnumC0078a[] values() {
                        return (EnumC0078a[]) b.clone();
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
                public final EnumC0078a getRel() {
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
                    if (!(obj instanceof e)) {
                        return false;
                    }
                    e eVar = (e) obj;
                    return this.rel == eVar.rel && Intrinsics.f(this.title, eVar.title) && Intrinsics.f(this.description, eVar.description) && Intrinsics.f(this.href, eVar.href);
                }

                public final int hashCode() {
                    return ((((((this.rel == null ? 0 : this.rel.hashCode()) * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + (this.description == null ? 0 : this.description.hashCode())) * 31) + (this.href != null ? this.href.hashCode() : 0);
                }

                public final String toString() {
                    EnumC0078a enumC0078a = this.rel;
                    String str = this.title;
                    String str2 = this.description;
                    String str3 = this.href;
                    StringBuilder sb = new StringBuilder("ParkLinkApiModel(rel=");
                    sb.append(enumC0078a);
                    sb.append(", title=");
                    sb.append(str);
                    sb.append(", description=");
                    return rr4.r(sb, str2, ", href=", str3, ")");
                }
            }

            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\n\u0010\u000e¨\u0006\u0010"}, d2 = {"Lnfa$a$c$f;", "", "", "a", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", LinkHeader.Parameters.Title, "b", "description", "c", "hash", "", "Ljava/lang/Long;", "()Ljava/lang/Long;", "id", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class f {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                @SerializedName(LinkHeader.Parameters.Title)
                private final String title;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                @SerializedName("description")
                private final String description;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                @SerializedName("photoHash")
                private final String hash;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                @SerializedName("id")
                private final Long id;

                /* JADX INFO: renamed from: a, reason: from getter */
                public final String getDescription() {
                    return this.description;
                }

                /* JADX INFO: renamed from: b, reason: from getter */
                public final String getHash() {
                    return this.hash;
                }

                /* JADX INFO: renamed from: c, reason: from getter */
                public final Long getId() {
                    return this.id;
                }

                /* JADX INFO: renamed from: d, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof f)) {
                        return false;
                    }
                    f fVar = (f) obj;
                    return Intrinsics.f(this.title, fVar.title) && Intrinsics.f(this.description, fVar.description) && Intrinsics.f(this.hash, fVar.hash) && Intrinsics.f(this.id, fVar.id);
                }

                public final int hashCode() {
                    return ((((((this.title == null ? 0 : this.title.hashCode()) * 31) + (this.description == null ? 0 : this.description.hashCode())) * 31) + (this.hash == null ? 0 : this.hash.hashCode())) * 31) + (this.id != null ? this.id.hashCode() : 0);
                }

                public final String toString() {
                    String str = this.title;
                    String str2 = this.description;
                    String str3 = this.hash;
                    Long l = this.id;
                    StringBuilder sbW = rr4.w("Photo(title=", str, ", description=", str2, ", hash=");
                    sbW.append(str3);
                    sbW.append(", id=");
                    sbW.append(l);
                    sbW.append(")");
                    return sbW.toString();
                }
            }

            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005¨\u0006\t"}, d2 = {"Lnfa$a$c$g;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", onh.MAP_MARKER_TYPE, "b", "value", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class g {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                @SerializedName(onh.MAP_MARKER_TYPE)
                private final String label;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                @SerializedName("value")
                private final String value;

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
                    if (!(obj instanceof g)) {
                        return false;
                    }
                    g gVar = (g) obj;
                    return Intrinsics.f(this.label, gVar.label) && Intrinsics.f(this.value, gVar.value);
                }

                public final int hashCode() {
                    return ((this.label == null ? 0 : this.label.hashCode()) * 31) + (this.value != null ? this.value.hashCode() : 0);
                }

                public final String toString() {
                    return u.k("Stat(label=", this.label, ", value=", this.value, ")");
                }
            }

            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0003\u0010\u0010R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\n\u001a\u0004\b\t\u0010\fR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\n\u001a\u0004\b\u0016\u0010\fR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0004\u001a\u0004\b\u001c\u0010\u0006¨\u0006\u001e"}, d2 = {"Lnfa$a$c$h;", "", "", "a", "Ljava/lang/Long;", "c", "()Ljava/lang/Long;", "id", "", "b", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "name", "", "Ljava/lang/Double;", "()Ljava/lang/Double;", "avgRating", DateTokenConverter.CONVERTER_KEY, "difficulty", "length", "f", "g", "slug", "Lnfa$a$c$h$a;", "Lnfa$a$c$h$a;", "()Lnfa$a$c$h$a;", "profilePhoto", "h", "verifiedMapId", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class h {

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
                private final C0079a profilePhoto;

                /* JADX INFO: renamed from: h, reason: from kotlin metadata */
                @SerializedName("verifiedMapId")
                private final Long verifiedMapId;

                /* JADX INFO: renamed from: nfa$a$c$h$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\nR\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\f\u0010\n¨\u0006\u000e"}, d2 = {"Lnfa$a$c$h$a;", "", "", "a", "Ljava/lang/Long;", "b", "()Ljava/lang/Long;", "id", "", "Ljava/lang/String;", "()Ljava/lang/String;", "createdAt", "c", "imgUrl", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
                public static final /* data */ class C0079a {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @SerializedName("id")
                    private final Long id;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    @SerializedName("createdAt")
                    private final String createdAt;

                    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                    @SerializedName(RtspHeaders.Values.URL)
                    private final String imgUrl;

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
                        if (!(obj instanceof C0079a)) {
                            return false;
                        }
                        C0079a c0079a = (C0079a) obj;
                        return Intrinsics.f(this.id, c0079a.id) && Intrinsics.f(this.createdAt, c0079a.createdAt) && Intrinsics.f(this.imgUrl, c0079a.imgUrl);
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
                    if (!(obj instanceof h)) {
                        return false;
                    }
                    h hVar = (h) obj;
                    return Intrinsics.f(this.id, hVar.id) && Intrinsics.f(this.name, hVar.name) && Intrinsics.f(this.avgRating, hVar.avgRating) && Intrinsics.f(this.difficulty, hVar.difficulty) && Intrinsics.f(this.length, hVar.length) && Intrinsics.f(this.slug, hVar.slug) && Intrinsics.f(this.profilePhoto, hVar.profilePhoto) && Intrinsics.f(this.verifiedMapId, hVar.verifiedMapId);
                }

                /* JADX INFO: renamed from: f, reason: from getter */
                public final C0079a getProfilePhoto() {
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
                    C0079a c0079a = this.profilePhoto;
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
                    sbG.append(c0079a);
                    sbG.append(", verifiedMapId=");
                    sbG.append(l2);
                    sbG.append(")");
                    return sbG.toString();
                }
            }

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lnfa$a$c$i;", "", "Gallery", "Title", "AlertBanner", "Info", "PlanYourVisit", "Guides", "PopularTrails", "TopSights", "Highlight", "Divider", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final class i {

                @SerializedName("alert-banner")
                public static final i AlertBanner;

                @SerializedName("divider")
                public static final i Divider;

                @SerializedName("gallery")
                public static final i Gallery;

                @SerializedName("guides")
                public static final i Guides;

                @SerializedName("highlight")
                public static final i Highlight;

                @SerializedName("info")
                public static final i Info;

                @SerializedName("plan-your-visit")
                public static final i PlanYourVisit;

                @SerializedName("popular-trails")
                public static final i PopularTrails;

                @SerializedName("park-title")
                public static final i Title;

                @SerializedName("top-sights")
                public static final i TopSights;
                public static final /* synthetic */ i[] b;
                public static final /* synthetic */ yra c;

                static {
                    i iVar = new i("Gallery", 0);
                    Gallery = iVar;
                    i iVar2 = new i("Title", 1);
                    Title = iVar2;
                    i iVar3 = new i("AlertBanner", 2);
                    AlertBanner = iVar3;
                    i iVar4 = new i("Info", 3);
                    Info = iVar4;
                    i iVar5 = new i("PlanYourVisit", 4);
                    PlanYourVisit = iVar5;
                    i iVar6 = new i("Guides", 5);
                    Guides = iVar6;
                    i iVar7 = new i("PopularTrails", 6);
                    PopularTrails = iVar7;
                    i iVar8 = new i("TopSights", 7);
                    TopSights = iVar8;
                    i iVar9 = new i("Highlight", 8);
                    Highlight = iVar9;
                    i iVar10 = new i("Divider", 9);
                    Divider = iVar10;
                    i[] iVarArr = {iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7, iVar8, iVar9, iVar10};
                    b = iVarArr;
                    c = new yra(iVarArr);
                }

                public static wra getEntries() {
                    return c;
                }

                public static i valueOf(String str) {
                    return (i) Enum.valueOf(i.class, str);
                }

                public static i[] values() {
                    return (i[]) b.clone();
                }
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final C0075a getAlertBanner() {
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
            public final List getGuides() {
                return this.guides;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return this.type == cVar.type && Intrinsics.f(this.name, cVar.name) && Intrinsics.f(this.location, cVar.location) && Intrinsics.f(this.alertBanner, cVar.alertBanner) && Intrinsics.f(this.alertCount, cVar.alertCount) && Intrinsics.f(this.stats, cVar.stats) && Intrinsics.f(this.description, cVar.description) && Intrinsics.f(this.title, cVar.title) && Intrinsics.f(this.highlightTitle, cVar.highlightTitle) && Intrinsics.f(this.subtitle, cVar.subtitle) && this.highlightType == cVar.highlightType && Intrinsics.f(this.href, cVar.href) && Intrinsics.f(this.links, cVar.links) && Intrinsics.f(this.photo, cVar.photo) && Intrinsics.f(this.guides, cVar.guides) && Intrinsics.f(this.trails, cVar.trails) && this.padding == cVar.padding && Intrinsics.f(this.gallerySections, cVar.gallerySections);
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final String getHighlightTitle() {
                return this.highlightTitle;
            }

            /* JADX INFO: renamed from: g, reason: from getter */
            public final d getHighlightType() {
                return this.highlightType;
            }

            /* JADX INFO: renamed from: h, reason: from getter */
            public final String getHref() {
                return this.href;
            }

            public final int hashCode() {
                return jg3.b((((((((((((((((((((((((((((((((this.type == null ? 0 : this.type.hashCode()) * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.location == null ? 0 : this.location.hashCode())) * 31) + (this.alertBanner == null ? 0 : this.alertBanner.hashCode())) * 31) + (this.alertCount == null ? 0 : this.alertCount.hashCode())) * 31) + (this.stats == null ? 0 : this.stats.hashCode())) * 31) + (this.description == null ? 0 : this.description.hashCode())) * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + (this.highlightTitle == null ? 0 : this.highlightTitle.hashCode())) * 31) + (this.subtitle == null ? 0 : this.subtitle.hashCode())) * 31) + (this.highlightType == null ? 0 : this.highlightType.hashCode())) * 31) + (this.href == null ? 0 : this.href.hashCode())) * 31) + (this.links == null ? 0 : this.links.hashCode())) * 31) + (this.photo == null ? 0 : this.photo.hashCode())) * 31) + (this.guides == null ? 0 : this.guides.hashCode())) * 31) + (this.trails == null ? 0 : this.trails.hashCode())) * 31, 31, this.padding) + (this.gallerySections != null ? this.gallerySections.hashCode() : 0);
            }

            /* JADX INFO: renamed from: i, reason: from getter */
            public final List getLinks() {
                return this.links;
            }

            /* JADX INFO: renamed from: j, reason: from getter */
            public final String getLocation() {
                return this.location;
            }

            /* JADX INFO: renamed from: k, reason: from getter */
            public final String getName() {
                return this.name;
            }

            /* JADX INFO: renamed from: l, reason: from getter */
            public final boolean getPadding() {
                return this.padding;
            }

            /* JADX INFO: renamed from: m, reason: from getter */
            public final f getPhoto() {
                return this.photo;
            }

            /* JADX INFO: renamed from: n, reason: from getter */
            public final List getStats() {
                return this.stats;
            }

            /* JADX INFO: renamed from: o, reason: from getter */
            public final String getSubtitle() {
                return this.subtitle;
            }

            /* JADX INFO: renamed from: p, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* JADX INFO: renamed from: q, reason: from getter */
            public final List getTrails() {
                return this.trails;
            }

            /* JADX INFO: renamed from: r, reason: from getter */
            public final i getType() {
                return this.type;
            }

            public final String toString() {
                i iVar = this.type;
                String str = this.name;
                String str2 = this.location;
                C0075a c0075a = this.alertBanner;
                Integer num = this.alertCount;
                List<g> list = this.stats;
                String str3 = this.description;
                String str4 = this.title;
                String str5 = this.highlightTitle;
                String str6 = this.subtitle;
                d dVar = this.highlightType;
                String str7 = this.href;
                List<e> list2 = this.links;
                f fVar = this.photo;
                List<C0077c> list3 = this.guides;
                List<h> list4 = this.trails;
                boolean z = this.padding;
                List<b> list5 = this.gallerySections;
                StringBuilder sb = new StringBuilder("Section(type=");
                sb.append(iVar);
                sb.append(", name=");
                sb.append(str);
                sb.append(", location=");
                sb.append(str2);
                sb.append(", alertBanner=");
                sb.append(c0075a);
                sb.append(", alertCount=");
                sb.append(num);
                sb.append(", stats=");
                sb.append(list);
                sb.append(", description=");
                rr4.B(sb, str3, ", title=", str4, ", highlightTitle=");
                rr4.B(sb, str5, ", subtitle=", str6, ", highlightType=");
                sb.append(dVar);
                sb.append(", href=");
                sb.append(str7);
                sb.append(", links=");
                sb.append(list2);
                sb.append(", photo=");
                sb.append(fVar);
                sb.append(", guides=");
                rr4.C(sb, list3, ", trails=", list4, ", padding=");
                sb.append(z);
                sb.append(", gallerySections=");
                sb.append(list5);
                sb.append(")");
                return sb.toString();
            }
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final C0074a getMetadata() {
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
            return "ParkPageApiModel(metadata=" + this.metadata + ", sections=" + this.sections + ")";
        }
    }

    @c6e("parks-ui/{areaId}")
    Object d(@pqp("areaId") long j, Continuation<? super lbt<a>> continuation);

    @c6e("parks-ui/{slug}")
    Object e(@pqp(encoded = true, value = "slug") String str, Continuation<? super lbt<a>> continuation);
}
