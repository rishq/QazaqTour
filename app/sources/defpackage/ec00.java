package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.appsflyer.AdRevenueScheme;
import com.google.gson.annotations.SerializedName;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0018G\u0010'H\u0019Dl\u001fKP,\u0006W9\u000b%A!5;J?\u0004\u001bR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\r\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010#\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010)\u001a\u0004\u0018\u00010$8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001c\u0010.\u001a\u0004\u0018\u00010*8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010+\u001a\u0004\b,\u0010-R\u001c\u00102\u001a\u0004\u0018\u00010/8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u00100\u001a\u0004\b\u0019\u00101R\u001c\u00107\u001a\u0004\u0018\u0001038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u00104\u001a\u0004\b5\u00106R\u001c\u0010=\u001a\u0004\u0018\u0001088\u0006X\u0087\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001c\u0010C\u001a\u0004\u0018\u00010>8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001c\u0010F\u001a\u0004\u0018\u00010>8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bD\u0010@\u001a\u0004\bE\u0010BR\u001c\u0010I\u001a\u0004\u0018\u00010>8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bG\u0010@\u001a\u0004\bH\u0010BR\u001c\u0010L\u001a\u0004\u0018\u00010>8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bJ\u0010@\u001a\u0004\bK\u0010BR\u001c\u0010N\u001a\u0004\u0018\u00010>8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010@\u001a\u0004\bM\u0010BR\u001c\u0010T\u001a\u0004\u0018\u00010O8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u001c\u0010V\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010\u0014\u001a\u0004\bU\u0010\u0016R\"\u0010Y\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bW\u0010\u0005\u001a\u0004\bX\u0010\u0007R\u001c\u0010^\u001a\u0004\u0018\u00010Z8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b;\u0010[\u001a\u0004\b\\\u0010]R\u001c\u0010c\u001a\u0004\u0018\u00010_8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bA\u0010`\u001a\u0004\ba\u0010bR\u001c\u0010h\u001a\u0004\u0018\u00010d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bH\u0010e\u001a\u0004\bf\u0010gR\u001c\u0010j\u001a\u0004\u0018\u00010>8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bK\u0010@\u001a\u0004\bi\u0010BR\u001c\u0010p\u001a\u0004\u0018\u00010k8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR\u001c\u0010v\u001a\u0004\u0018\u00010q8\u0006X\u0087\u0004¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR\u001c\u0010x\u001a\u0004\u0018\u00010/8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bR\u00100\u001a\u0004\bw\u00101R\u001a\u0010|\u001a\u00020/8\u0006X\u0087\u0004¢\u0006\f\n\u0004\by\u0010z\u001a\u0004\bz\u0010{R\u001c\u0010}\u001a\u0004\u0018\u00010>8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bU\u0010@\u001a\u0004\b9\u0010BR\u001c\u0010~\u001a\u0004\u0018\u00010>8\u0006X\u0087\u0004¢\u0006\f\n\u0004\ba\u0010@\u001a\u0004\b?\u0010BR\u001e\u0010\u0081\u0001\u001a\u0004\u0018\u00010>8\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u007f\u0010@\u001a\u0005\b\u0080\u0001\u0010BR\u001d\u0010\u0082\u0001\u001a\u0004\u0018\u00010>8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bf\u0010@\u001a\u0004\bG\u0010BR\u001e\u0010\u0084\u0001\u001a\u0004\u0018\u00010>8\u0006X\u0087\u0004¢\u0006\r\n\u0004\bi\u0010@\u001a\u0005\b\u0083\u0001\u0010BR\u001e\u0010\u0086\u0001\u001a\u0004\u0018\u00010>8\u0006X\u0087\u0004¢\u0006\r\n\u0005\b\u0085\u0001\u0010@\u001a\u0004\br\u0010BR\u001e\u0010\u0088\u0001\u001a\u0004\u0018\u00010>8\u0006X\u0087\u0004¢\u0006\r\n\u0004\bt\u0010@\u001a\u0005\b\u0087\u0001\u0010BR\u001d\u0010\u0089\u0001\u001a\u0004\u0018\u00010>8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\\\u0010@\u001a\u0004\b%\u0010BR\u001e\u0010\u008b\u0001\u001a\u0004\u0018\u00010>8\u0006X\u0087\u0004¢\u0006\r\n\u0004\bz\u0010@\u001a\u0005\b\u008a\u0001\u0010BR\u001f\u0010\u008d\u0001\u001a\u0004\u0018\u00010>8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u008c\u0001\u0010@\u001a\u0005\b\u0085\u0001\u0010BR\u001e\u0010\u008f\u0001\u001a\u0004\u0018\u00010>8\u0006X\u0087\u0004¢\u0006\r\n\u0005\b\u008e\u0001\u0010@\u001a\u0004\b\u0004\u0010BR\u001f\u0010\u0092\u0001\u001a\u0004\u0018\u00010>8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0090\u0001\u0010@\u001a\u0005\b\u0091\u0001\u0010BR\u001e\u0010\u0094\u0001\u001a\u0004\u0018\u00010>8\u0006X\u0087\u0004¢\u0006\r\n\u0005\b\u0093\u0001\u0010@\u001a\u0004\bD\u0010BR\u001f\u0010\u0097\u0001\u001a\u0004\u0018\u00010>8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0095\u0001\u0010@\u001a\u0005\b\u0096\u0001\u0010BR\u001f\u0010\u009a\u0001\u001a\u0004\u0018\u00010>8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0098\u0001\u0010@\u001a\u0005\b\u0099\u0001\u0010BR%\u0010\u009d\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u009b\u0001\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0005\b\u009c\u0001\u0010\u0005\u001a\u0004\b\u007f\u0010\u0007R!\u0010¢\u0001\u001a\u0005\u0018\u00010\u009e\u00018\u0006X\u0087\u0004¢\u0006\u000f\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0005\by\u0010¡\u0001R\u001e\u0010¤\u0001\u001a\u0004\u0018\u00010*8\u0006X\u0087\u0004¢\u0006\r\n\u0005\b£\u0001\u0010+\u001a\u0004\bW\u0010-R\u001e\u0010¦\u0001\u001a\u0004\u0018\u00010*8\u0006X\u0087\u0004¢\u0006\r\n\u0005\b¥\u0001\u0010+\u001a\u0004\bJ\u0010-R\"\u0010«\u0001\u001a\u0005\u0018\u00010§\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\b\u008c\u0001\u0010ª\u0001R%\u0010®\u0001\u001a\u000b\u0012\u0005\u0012\u00030¬\u0001\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0005\b\u00ad\u0001\u0010\u0005\u001a\u0004\bl\u0010\u0007R%\u0010±\u0001\u001a\u000b\u0012\u0005\u0012\u00030¯\u0001\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0005\b°\u0001\u0010\u0005\u001a\u0004\b\u001f\u0010\u0007R%\u0010´\u0001\u001a\u000b\u0012\u0005\u0012\u00030²\u0001\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0005\b³\u0001\u0010\u0005\u001a\u0004\bP\u0010\u0007¨\u0006µ\u0001"}, d2 = {"Lec00;", "", "", "Lec00$a;", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "alerts", "Lec00$b;", "Lec00$b;", "c", "()Lec00$b;", "area", "Lec00$c;", "Lec00$c;", DateTokenConverter.CONVERTER_KEY, "()Lec00$c;", "attributes", "", "Ljava/lang/Double;", "getAvgRating", "()Ljava/lang/Double;", "avgRating", "Lec00$g;", "e", "Lec00$g;", "h", "()Lec00$g;", "defaultActivityStats", "Lec00$h;", "f", "Lec00$h;", IntegerTokenConverter.CONVERTER_KEY, "()Lec00$h;", "defaultMap", "Lec00$i;", "g", "Lec00$i;", "j", "()Lec00$i;", "defaultPhoto", "", "Ljava/lang/Boolean;", "p", "()Ljava/lang/Boolean;", "hideReviewSummary", "", "Ljava/lang/Long;", "()Ljava/lang/Long;", "canonicalId", "Lec00$k;", "Lec00$k;", "r", "()Lec00$k;", "location", "Lec00$l;", "k", "Lec00$l;", "t", "()Lec00$l;", "metadata", "", "l", "Ljava/lang/String;", "u", "()Ljava/lang/String;", "name", "m", "getNameSource", "nameSource", "n", "v", "nameWithoutTags", "o", "w", "overview", "getOverviewSource", "overviewSource", "Lec00$o;", "q", "Lec00$o;", "z", "()Lec00$o;", "photoGallerySectionPresence", "B", "popularity", "s", "getGroupedTags", "groupedTags", "Lec00$u;", "Lec00$u;", "I", "()Lec00$u;", "trailGeoStats", "Lec00$r;", "Lec00$r;", "C", "()Lec00$r;", "ratingsBreakdown", "Lec00$s;", "Lec00$s;", "E", "()Lec00$s;", "routeType", "F", "slug", "", "x", "Ljava/lang/Integer;", "getSource", "()Ljava/lang/Integer;", "source", "Lec00$t;", "y", "Lec00$t;", "H", "()Lec00$t;", "trailCounts", "getTrailVersionId", "trailVersionId", "A", "J", "()J", "verifiedMapId", "description", "descriptionHtml", "D", "getDescriptionLang", "descriptionLang", "gettingThere", "getGettingThereLang", "gettingThereLang", "G", "parkingFacilities", "getParkingFacilitiesLang", "parkingFacilitiesLang", "contactInfo", "getContactInfoLang", "contactInfoLang", "K", "tips", "L", "accessibilityPlainText", "M", "getKeyPoints", "keyPoints", "N", "descriptionWithoutAlerts", "O", "getDescriptionSource", "descriptionSource", "P", "getHelpfulReview", "helpfulReview", "Lbmt;", "Q", "reviews", "Lec00$q;", "R", "Lec00$q;", "()Lec00$q;", "pointsOfInterestResponse", "S", "lowCellService", "T", "hasVisitations", "Lec00$v;", "U", "Lec00$v;", "()Lec00$v;", "visitations", "Lec00$n;", "V", "parentTrails", "Lec00$d;", "W", "childTrails", "Lec00$j;", "X", "highlights", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class ec00 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @SerializedName("verifiedMapId")
    private final long verifiedMapId;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @SerializedName("description")
    private final String description;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @SerializedName("description_html")
    private final String descriptionHtml;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @SerializedName("description_lang")
    private final String descriptionLang;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @SerializedName("gettingThere")
    private final String gettingThere;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @SerializedName("gettingThere_lang")
    private final String gettingThereLang;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @SerializedName("parkingFacilities")
    private final String parkingFacilities;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @SerializedName("parkingFacilities_lang")
    private final String parkingFacilitiesLang;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @SerializedName("contactInfo")
    private final String contactInfo;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @SerializedName("contactInfo_lang")
    private final String contactInfoLang;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    @SerializedName("tips")
    private final String tips;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    @SerializedName("accessibility_plain_text")
    private final String accessibilityPlainText;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    @SerializedName("key_points")
    private final String keyPoints;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    @SerializedName("description_without_alerts")
    private final String descriptionWithoutAlerts;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    @SerializedName("description_source")
    private final String descriptionSource;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    @SerializedName("helpfulReview")
    private final String helpfulReview;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    @SerializedName("trailReviews")
    private final List<bmt> reviews;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    @SerializedName("pointsOfInterest")
    private final q pointsOfInterestResponse;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    @SerializedName("lowCellService")
    private final Boolean lowCellService;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    @SerializedName("hasVisitations")
    private final Boolean hasVisitations;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    @SerializedName("visitations")
    private final v visitations;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    @SerializedName("parentTrails")
    private final List<n> parentTrails;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    @SerializedName("childTrails")
    private final List<d> childTrails;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    @SerializedName("highlights")
    private final List<j> highlights;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("alerts")
    private final List<a> alerts;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("area")
    private final b area;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("attributes")
    private final c attributes;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("avgRating")
    private final Double avgRating;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("defaultActivityStats")
    private final g defaultActivityStats;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @SerializedName("defaultMap")
    private final h defaultMap;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @SerializedName("defaultPhoto")
    private final i defaultPhoto;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @SerializedName("hideReviewSummary")
    private final Boolean hideReviewSummary;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @SerializedName("id")
    private final Long canonicalId;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @SerializedName("location")
    private final k location;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @SerializedName("metadata")
    private final l metadata;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @SerializedName("name")
    private final String name;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @SerializedName("name_source")
    private final String nameSource;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @SerializedName("nameWithoutTags")
    private final String nameWithoutTags;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @SerializedName("overview")
    private final String overview;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @SerializedName("overview_source")
    private final String overviewSource;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @SerializedName("photoGallerySectionPresence")
    private final o photoGallerySectionPresence;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @SerializedName("popularity")
    private final Double popularity;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @SerializedName("groupedTags")
    private final List<Object> groupedTags;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @SerializedName("trailGeoStats")
    private final u trailGeoStats;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @SerializedName("ratingsBreakdown")
    private final r ratingsBreakdown;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @SerializedName("routeType")
    private final s routeType;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @SerializedName("slug")
    private final String slug;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @SerializedName("source")
    private final Integer source;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @SerializedName("trailCounts")
    private final t trailCounts;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @SerializedName("trailVersionId")
    private final Long trailVersionId;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\n\u001a\u0004\b\u0017\u0010\fR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u001a\u0010\fR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u001c\u0010\fR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\n\u001a\u0004\b\u0014\u0010\fR\u001c\u0010 \u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u0003\u0010\fR\u001c\u0010%\u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u000f\u0010$R\u001c\u0010&\u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010#\u001a\u0004\b\t\u0010$R\u001c\u0010)\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010\n\u001a\u0004\b(\u0010\fR\u001c\u0010*\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010\n\u001a\u0004\b\u0019\u0010\fR\u001c\u0010+\u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010#\u001a\u0004\b\"\u0010$R\u001c\u0010-\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\n\u001a\u0004\b,\u0010\fR\u001c\u0010.\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u001e\u0010\u0012R\"\u00103\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010/8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u00100\u001a\u0004\b1\u00102R\u001c\u00105\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u0010\u0010\u001a\u0004\b'\u0010\u0012¨\u00066"}, d2 = {"Lec00$a;", "", "", "a", "Ljava/lang/Integer;", "g", "()Ljava/lang/Integer;", "id", "", "b", "Ljava/lang/String;", "p", "()Ljava/lang/String;", LinkHeader.Parameters.Type, "", "c", "Ljava/lang/Long;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/lang/Long;", "objectId", DateTokenConverter.CONVERTER_KEY, "e", "creatorId", "n", "status", "f", "o", LinkHeader.Parameters.Title, "k", "shortName", "h", "content", "alertType", "", "j", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "applyToNewTrails", "applyToAreaPage", "l", "m", "startDate", "endDate", "recursAnnually", "q", "updatedAt", "lastUpdatedBy", "", "Ljava/util/List;", "getTrailIds", "()Ljava/util/List;", "trailIds", "r", "source", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("id")
        private final Integer id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName(LinkHeader.Parameters.Type)
        private final String type;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("objectId")
        private final Long objectId;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("creatorId")
        private final Long creatorId;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @SerializedName("status")
        private final String status;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @SerializedName(LinkHeader.Parameters.Title)
        private final String title;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @SerializedName("shortName")
        private final String shortName;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @SerializedName("contentHtml")
        private final String content;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @SerializedName("alertType")
        private final String alertType;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @SerializedName("applyToNewTrails")
        private final Boolean applyToNewTrails;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @SerializedName("applyToAreaPage")
        private final Boolean applyToAreaPage;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        @SerializedName("startDate")
        private final String startDate;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        @SerializedName("endDate")
        private final String endDate;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        @SerializedName("recursAnnually")
        private final Boolean recursAnnually;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        @SerializedName("updatedAt")
        private final String updatedAt;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        @SerializedName("lastUpdatedBy")
        private final Long lastUpdatedBy;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        @SerializedName("trailIds")
        private final List<Long> trailIds;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        @SerializedName("source")
        private final Long source;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAlertType() {
            return this.alertType;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Boolean getApplyToAreaPage() {
            return this.applyToAreaPage;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Boolean getApplyToNewTrails() {
            return this.applyToNewTrails;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Long getCreatorId() {
            return this.creatorId;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.id, aVar.id) && Intrinsics.f(this.type, aVar.type) && Intrinsics.f(this.objectId, aVar.objectId) && Intrinsics.f(this.creatorId, aVar.creatorId) && Intrinsics.f(this.status, aVar.status) && Intrinsics.f(this.title, aVar.title) && Intrinsics.f(this.shortName, aVar.shortName) && Intrinsics.f(this.content, aVar.content) && Intrinsics.f(this.alertType, aVar.alertType) && Intrinsics.f(this.applyToNewTrails, aVar.applyToNewTrails) && Intrinsics.f(this.applyToAreaPage, aVar.applyToAreaPage) && Intrinsics.f(this.startDate, aVar.startDate) && Intrinsics.f(this.endDate, aVar.endDate) && Intrinsics.f(this.recursAnnually, aVar.recursAnnually) && Intrinsics.f(this.updatedAt, aVar.updatedAt) && Intrinsics.f(this.lastUpdatedBy, aVar.lastUpdatedBy) && Intrinsics.f(this.trailIds, aVar.trailIds) && Intrinsics.f(this.source, aVar.source);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getEndDate() {
            return this.endDate;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final Integer getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final Long getLastUpdatedBy() {
            return this.lastUpdatedBy;
        }

        public final int hashCode() {
            return ((((((((((((((((((((((((((((((((((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.type == null ? 0 : this.type.hashCode())) * 31) + (this.objectId == null ? 0 : this.objectId.hashCode())) * 31) + (this.creatorId == null ? 0 : this.creatorId.hashCode())) * 31) + (this.status == null ? 0 : this.status.hashCode())) * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + (this.shortName == null ? 0 : this.shortName.hashCode())) * 31) + (this.content == null ? 0 : this.content.hashCode())) * 31) + (this.alertType == null ? 0 : this.alertType.hashCode())) * 31) + (this.applyToNewTrails == null ? 0 : this.applyToNewTrails.hashCode())) * 31) + (this.applyToAreaPage == null ? 0 : this.applyToAreaPage.hashCode())) * 31) + (this.startDate == null ? 0 : this.startDate.hashCode())) * 31) + (this.endDate == null ? 0 : this.endDate.hashCode())) * 31) + (this.recursAnnually == null ? 0 : this.recursAnnually.hashCode())) * 31) + (this.updatedAt == null ? 0 : this.updatedAt.hashCode())) * 31) + (this.lastUpdatedBy == null ? 0 : this.lastUpdatedBy.hashCode())) * 31) + (this.trailIds == null ? 0 : this.trailIds.hashCode())) * 31) + (this.source != null ? this.source.hashCode() : 0);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final Long getObjectId() {
            return this.objectId;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final Boolean getRecursAnnually() {
            return this.recursAnnually;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getShortName() {
            return this.shortName;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final Long getSource() {
            return this.source;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final String getStartDate() {
            return this.startDate;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final String getUpdatedAt() {
            return this.updatedAt;
        }

        public final String toString() {
            Integer num = this.id;
            String str = this.type;
            Long l = this.objectId;
            Long l2 = this.creatorId;
            String str2 = this.status;
            String str3 = this.title;
            String str4 = this.shortName;
            String str5 = this.content;
            String str6 = this.alertType;
            Boolean bool = this.applyToNewTrails;
            Boolean bool2 = this.applyToAreaPage;
            String str7 = this.startDate;
            String str8 = this.endDate;
            Boolean bool3 = this.recursAnnually;
            String str9 = this.updatedAt;
            Long l3 = this.lastUpdatedBy;
            List<Long> list = this.trailIds;
            Long l4 = this.source;
            StringBuilder sb = new StringBuilder("Alert(id=");
            sb.append(num);
            sb.append(", type=");
            sb.append(str);
            sb.append(", objectId=");
            coi.t(sb, l, ", creatorId=", l2, ", status=");
            rr4.B(sb, str2, ", title=", str3, ", shortName=");
            rr4.B(sb, str4, ", content=", str5, ", alertType=");
            sb.append(str6);
            sb.append(", applyToNewTrails=");
            sb.append(bool);
            sb.append(", applyToAreaPage=");
            phd.m(sb, bool2, ", startDate=", str7, ", endDate=");
            sb.append(str8);
            sb.append(", recursAnnually=");
            sb.append(bool3);
            sb.append(", updatedAt=");
            sb.append(str9);
            sb.append(", lastUpdatedBy=");
            sb.append(l3);
            sb.append(", trailIds=");
            sb.append(list);
            sb.append(", source=");
            sb.append(l4);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\t\u0010\fR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u000e\u0010\fR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u001a\u0010\fR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\u001c\u0010\fR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\n\u001a\u0004\b\u0003\u0010\fR\u001c\u0010!\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\n\u001a\u0004\b \u0010\fR\u001c\u0010\"\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\n\u001a\u0004\b\u0019\u0010\fR\u001c\u0010$\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\n\u001a\u0004\b\u001e\u0010\fR\u001c\u0010(\u001a\u0004\u0018\u00010%8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010&\u001a\u0004\b#\u0010'R\u001c\u0010.\u001a\u0004\u0018\u00010)8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001c\u00101\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010\n\u001a\u0004\b0\u0010\fR\u001c\u00103\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010\n\u001a\u0004\b\u0012\u0010\f¨\u00064"}, d2 = {"Lec00$b;", "", "", "a", "J", "e", "()J", "id", "", "b", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "name", "c", "m", LinkHeader.Parameters.Type, "Lec00$b$a;", DateTokenConverter.CONVERTER_KEY, "Lec00$b$a;", "f", "()Lec00$b$a;", "location", AdRevenueScheme.COUNTRY, "countryName", "g", "j", "state", "k", "stateName", IntegerTokenConverter.CONVERTER_KEY, "city", "getUrl", RtspHeaders.Values.URL, "mapUrl", "l", "popularity", "", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "trailsCount", "", "n", "Ljava/lang/Double;", "getAverageRating", "()Ljava/lang/Double;", "averageRating", "o", "getProfilePhotoUrl", "profilePhotoUrl", "p", "displayName", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("id")
        private final long id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("name")
        private final String name;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName(LinkHeader.Parameters.Type)
        private final String type;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("location")
        private final a location;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @SerializedName(AdRevenueScheme.COUNTRY)
        private final String country;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @SerializedName("country_name")
        private final String countryName;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @SerializedName("state")
        private final String state;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @SerializedName("state_name")
        private final String stateName;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @SerializedName("city")
        private final String city;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @SerializedName(RtspHeaders.Values.URL)
        private final String url;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @SerializedName("map_url")
        private final String mapUrl;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        @SerializedName("popularity")
        private final String popularity;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        @SerializedName("trails_count")
        private final Integer trailsCount;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        @SerializedName("avg_rating")
        private final Double averageRating;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        @SerializedName("profile_photo_url")
        private final String profilePhotoUrl;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        @SerializedName("displayName")
        private final String displayName;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005¨\u0006\t"}, d2 = {"Lec00$b$a;", "", "", "a", "Ljava/lang/Double;", "()Ljava/lang/Double;", "latitude", "b", "longitude", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("latitude")
            private final Double latitude;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("longitude")
            private final Double longitude;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Double getLatitude() {
                return this.latitude;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final Double getLongitude() {
                return this.longitude;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return Intrinsics.f(this.latitude, aVar.latitude) && Intrinsics.f(this.longitude, aVar.longitude);
            }

            public final int hashCode() {
                return ((this.latitude == null ? 0 : this.latitude.hashCode()) * 31) + (this.longitude != null ? this.longitude.hashCode() : 0);
            }

            public final String toString() {
                return "Location(latitude=" + this.latitude + ", longitude=" + this.longitude + ")";
            }
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCity() {
            return this.city;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getCountry() {
            return this.country;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getCountryName() {
            return this.countryName;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getDisplayName() {
            return this.displayName;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final long getId() {
            return this.id;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.id == bVar.id && Intrinsics.f(this.name, bVar.name) && Intrinsics.f(this.type, bVar.type) && Intrinsics.f(this.location, bVar.location) && Intrinsics.f(this.country, bVar.country) && Intrinsics.f(this.countryName, bVar.countryName) && Intrinsics.f(this.state, bVar.state) && Intrinsics.f(this.stateName, bVar.stateName) && Intrinsics.f(this.city, bVar.city) && Intrinsics.f(this.url, bVar.url) && Intrinsics.f(this.mapUrl, bVar.mapUrl) && Intrinsics.f(this.popularity, bVar.popularity) && Intrinsics.f(this.trailsCount, bVar.trailsCount) && Intrinsics.f(this.averageRating, bVar.averageRating) && Intrinsics.f(this.profilePhotoUrl, bVar.profilePhotoUrl) && Intrinsics.f(this.displayName, bVar.displayName);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final a getLocation() {
            return this.location;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getMapUrl() {
            return this.mapUrl;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public final int hashCode() {
            return (((((((((((((((((((((((((((((Long.hashCode(this.id) * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.type == null ? 0 : this.type.hashCode())) * 31) + (this.location == null ? 0 : this.location.hashCode())) * 31) + (this.country == null ? 0 : this.country.hashCode())) * 31) + (this.countryName == null ? 0 : this.countryName.hashCode())) * 31) + (this.state == null ? 0 : this.state.hashCode())) * 31) + (this.stateName == null ? 0 : this.stateName.hashCode())) * 31) + (this.city == null ? 0 : this.city.hashCode())) * 31) + (this.url == null ? 0 : this.url.hashCode())) * 31) + (this.mapUrl == null ? 0 : this.mapUrl.hashCode())) * 31) + (this.popularity == null ? 0 : this.popularity.hashCode())) * 31) + (this.trailsCount == null ? 0 : this.trailsCount.hashCode())) * 31) + (this.averageRating == null ? 0 : this.averageRating.hashCode())) * 31) + (this.profilePhotoUrl == null ? 0 : this.profilePhotoUrl.hashCode())) * 31) + (this.displayName != null ? this.displayName.hashCode() : 0);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getPopularity() {
            return this.popularity;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getState() {
            return this.state;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getStateName() {
            return this.stateName;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final Integer getTrailsCount() {
            return this.trailsCount;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final String getType() {
            return this.type;
        }

        public final String toString() {
            long j = this.id;
            String str = this.name;
            String str2 = this.type;
            a aVar = this.location;
            String str3 = this.country;
            String str4 = this.countryName;
            String str5 = this.state;
            String str6 = this.stateName;
            String str7 = this.city;
            String str8 = this.url;
            String str9 = this.mapUrl;
            String str10 = this.popularity;
            Integer num = this.trailsCount;
            Double d = this.averageRating;
            String str11 = this.profilePhotoUrl;
            String str12 = this.displayName;
            StringBuilder sbS = rr4.s(j, "Area(id=", ", name=", str);
            sbS.append(", type=");
            sbS.append(str2);
            sbS.append(", location=");
            sbS.append(aVar);
            rr4.B(sbS, ", country=", str3, ", countryName=", str4);
            rr4.B(sbS, ", state=", str5, ", stateName=", str6);
            rr4.B(sbS, ", city=", str7, ", url=", str8);
            rr4.B(sbS, ", mapUrl=", str9, ", popularity=", str10);
            sbS.append(", trailsCount=");
            sbS.append(num);
            sbS.append(", averageRating=");
            sbS.append(d);
            rr4.B(sbS, ", profilePhotoUrl=", str11, ", displayName=", str12);
            sbS.append(")");
            return sbS.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0005\u001a\u0004\b\n\u0010\u0006R\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0005\u001a\u0004\b\r\u0010\u0006R\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0005\u001a\u0004\b\t\u0010\u0006¨\u0006\u0011"}, d2 = {"Lec00$c;", "", "", "Lh30;", "a", "Ljava/util/List;", "()Ljava/util/List;", "activities", "Lj30;", "b", "c", "features", "Lk30;", DateTokenConverter.CONVERTER_KEY, "obstacles", "Li30;", "conditionOptions", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("activities")
        private final List<h30> activities;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("features")
        private final List<j30> features;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("obstacles")
        private final List<k30> obstacles;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("conditionOptions")
        private final List<i30> conditionOptions;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final List getActivities() {
            return this.activities;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final List getConditionOptions() {
            return this.conditionOptions;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final List getFeatures() {
            return this.features;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final List getObstacles() {
            return this.obstacles;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.f(this.activities, cVar.activities) && Intrinsics.f(this.features, cVar.features) && Intrinsics.f(this.obstacles, cVar.obstacles) && Intrinsics.f(this.conditionOptions, cVar.conditionOptions);
        }

        public final int hashCode() {
            return ((((((this.activities == null ? 0 : this.activities.hashCode()) * 31) + (this.features == null ? 0 : this.features.hashCode())) * 31) + (this.obstacles == null ? 0 : this.obstacles.hashCode())) * 31) + (this.conditionOptions != null ? this.conditionOptions.hashCode() : 0);
        }

        public final String toString() {
            List<h30> list = this.activities;
            List<j30> list2 = this.features;
            List<k30> list3 = this.obstacles;
            List<i30> list4 = this.conditionOptions;
            StringBuilder sbX = rr4.x("Attributes(activities=", ", features=", ", obstacles=", list, list2);
            sbX.append(list3);
            sbX.append(", conditionOptions=");
            sbX.append(list4);
            sbX.append(")");
            return sbX.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lec00$d;", "", "", "a", "J", "()J", "id", "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "slug", "c", "Ljava/lang/Long;", "()Ljava/lang/Long;", "verifiedMapId", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("id")
        private final long id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("slug")
        private final String slug;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("verifiedMapId")
        private final Long verifiedMapId;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getSlug() {
            return this.slug;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Long getVerifiedMapId() {
            return this.verifiedMapId;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.id == dVar.id && Intrinsics.f(this.slug, dVar.slug) && Intrinsics.f(this.verifiedMapId, dVar.verifiedMapId);
        }

        public final int hashCode() {
            return fbu.a(Long.hashCode(this.id) * 31, 31, this.slug) + (this.verifiedMapId == null ? 0 : this.verifiedMapId.hashCode());
        }

        public final String toString() {
            long j = this.id;
            String str = this.slug;
            Long l = this.verifiedMapId;
            StringBuilder sbS = rr4.s(j, "ChildTrail(id=", ", slug=", str);
            sbS.append(", verifiedMapId=");
            sbS.append(l);
            sbS.append(")");
            return sbS.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0003\u0010\u0010¨\u0006\u0012"}, d2 = {"Lec00$e;", "", "", "a", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "totalActivities", "Lec00$x;", "b", "Lec00$x;", "()Lec00$x;", "range", "", "Lec00$f;", "Ljava/util/List;", "()Ljava/util/List;", "days", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class e {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("totalActivities")
        private final Integer totalActivities;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("range")
        private final x range;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("days")
        private final List<f> days;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final List getDays() {
            return this.days;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final x getRange() {
            return this.range;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Integer getTotalActivities() {
            return this.totalActivities;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Intrinsics.f(this.totalActivities, eVar.totalActivities) && Intrinsics.f(this.range, eVar.range) && Intrinsics.f(this.days, eVar.days);
        }

        public final int hashCode() {
            return ((((this.totalActivities == null ? 0 : this.totalActivities.hashCode()) * 31) + (this.range == null ? 0 : this.range.hashCode())) * 31) + (this.days != null ? this.days.hashCode() : 0);
        }

        public final String toString() {
            Integer num = this.totalActivities;
            x xVar = this.range;
            List<f> list = this.days;
            StringBuilder sb = new StringBuilder("Daily(totalActivities=");
            sb.append(num);
            sb.append(", range=");
            sb.append(xVar);
            sb.append(", days=");
            return defpackage.u.l(")", sb, list);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u0003\u0010\u000b¨\u0006\r"}, d2 = {"Lec00$f;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "token", "", "Lec00$w;", "Ljava/util/List;", "()Ljava/util/List;", "hours", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class f {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("token")
        private final String token;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("hours")
        private final List<w> hours;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final List getHours() {
            return this.hours;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return Intrinsics.f(this.token, fVar.token) && Intrinsics.f(this.hours, fVar.hours);
        }

        public final int hashCode() {
            return ((this.token == null ? 0 : this.token.hashCode()) * 31) + (this.hours != null ? this.hours.hashCode() : 0);
        }

        public final String toString() {
            return coi.h("DayVisitations(token=", this.token, ", hours=", this.hours, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\u0003\u0010\u0010R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\t\u0010\u0010R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0010R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0014\u0010\u0010R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u001a"}, d2 = {"Lec00$g;", "", "", "a", "Ljava/lang/String;", "getActivity", "()Ljava/lang/String;", ggz.ACTIVITY, "", "b", "Ljava/lang/Double;", "c", "()Ljava/lang/Double;", "rating", "", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "difficulty", DateTokenConverter.CONVERTER_KEY, "duration", "e", "f", "visitorUsage", "seasonStart", "g", "seasonEnd", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class g {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName(ggz.ACTIVITY)
        private final String activity;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("rating")
        private final Double rating;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("difficulty")
        private final Integer difficulty;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("duration")
        private final Integer duration;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @SerializedName("visitorUsage")
        private final Integer visitorUsage;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @SerializedName("seasonStart")
        private final Integer seasonStart;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @SerializedName("seasonEnd")
        private final Integer seasonEnd;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Integer getDifficulty() {
            return this.difficulty;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Integer getDuration() {
            return this.duration;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Double getRating() {
            return this.rating;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Integer getSeasonEnd() {
            return this.seasonEnd;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Integer getSeasonStart() {
            return this.seasonStart;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return Intrinsics.f(this.activity, gVar.activity) && Intrinsics.f(this.rating, gVar.rating) && Intrinsics.f(this.difficulty, gVar.difficulty) && Intrinsics.f(this.duration, gVar.duration) && Intrinsics.f(this.visitorUsage, gVar.visitorUsage) && Intrinsics.f(this.seasonStart, gVar.seasonStart) && Intrinsics.f(this.seasonEnd, gVar.seasonEnd);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final Integer getVisitorUsage() {
            return this.visitorUsage;
        }

        public final int hashCode() {
            return ((((((((((((this.activity == null ? 0 : this.activity.hashCode()) * 31) + (this.rating == null ? 0 : this.rating.hashCode())) * 31) + (this.difficulty == null ? 0 : this.difficulty.hashCode())) * 31) + (this.duration == null ? 0 : this.duration.hashCode())) * 31) + (this.visitorUsage == null ? 0 : this.visitorUsage.hashCode())) * 31) + (this.seasonStart == null ? 0 : this.seasonStart.hashCode())) * 31) + (this.seasonEnd != null ? this.seasonEnd.hashCode() : 0);
        }

        public final String toString() {
            String str = this.activity;
            Double d = this.rating;
            Integer num = this.difficulty;
            Integer num2 = this.duration;
            Integer num3 = this.visitorUsage;
            Integer num4 = this.seasonStart;
            Integer num5 = this.seasonEnd;
            StringBuilder sb = new StringBuilder("DefaultActivityStats(activity=");
            sb.append(str);
            sb.append(", rating=");
            sb.append(d);
            sb.append(", difficulty=");
            sh5.x(sb, num, ", duration=", num2, ", visitorUsage=");
            sh5.x(sb, num3, ", seasonStart=", num4, ", seasonEnd=");
            return jwo.l(sb, num5, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0006\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0005\u0003\t\u000f\u0013\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0003\u0010\u0011R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\n\u001a\u0004\b\t\u0010\fR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u001c\u0010\u0006R\u001c\u0010 \u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006R\u001c\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001c\u0010%\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u0004\u001a\u0004\b$\u0010\u0006R\u001c\u0010(\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\u0004\u001a\u0004\b'\u0010\u0006R\u001c\u0010*\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006R\u001c\u0010-\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\n\u001a\u0004\b,\u0010\fR\u001c\u00103\u001a\u0004\u0018\u00010.8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001c\u00108\u001a\u0004\u0018\u0001048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b\u0015\u00107R$\u0010>\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u0001098\u0006X\u0087\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001c\u0010C\u001a\u0004\u0018\u00010?8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b\u0018\u0010BR$\u0010F\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u0001098\u0006X\u0087\u0004¢\u0006\f\n\u0004\bD\u0010;\u001a\u0004\bE\u0010=R\u001c\u0010K\u001a\u0004\u0018\u00010G8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\b\u001b\u0010JR\u001c\u0010M\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bL\u0010\u0004\u001a\u0004\b\u001e\u0010\u0006R$\u0010P\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u0001098\u0006X\u0087\u0004¢\u0006\f\n\u0004\bN\u0010;\u001a\u0004\bO\u0010=R\u001c\u0010S\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bQ\u0010\n\u001a\u0004\bR\u0010\fR\u001c\u0010Y\u001a\u0004\u0018\u00010T8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u001c\u0010\\\u001a\u0004\u0018\u00010T8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bZ\u0010V\u001a\u0004\b[\u0010XR\u001c\u0010^\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b]\u0010\u0004\u001a\u0004\b!\u0010\u0006R\u001c\u0010`\u001a\u0004\u0018\u00010.8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b_\u00100\u001a\u0004\b`\u00102R\u001c\u0010c\u001a\u0004\u0018\u00010T8\u0006X\u0087\u0004¢\u0006\f\n\u0004\ba\u0010V\u001a\u0004\bb\u0010XR\u001c\u0010f\u001a\u0004\u0018\u00010T8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bd\u0010V\u001a\u0004\be\u0010XR$\u0010i\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u0001098\u0006X\u0087\u0004¢\u0006\f\n\u0004\bg\u0010;\u001a\u0004\bh\u0010=R$\u0010l\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010j\u0018\u0001098\u0006X\u0087\u0004¢\u0006\f\n\u0004\bk\u0010;\u001a\u0004\b#\u0010=R\u001c\u0010n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bm\u0010\u0004\u001a\u0004\b&\u0010\u0006R\u001c\u0010s\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010rR\u001c\u0010x\u001a\u0004\u0018\u00010t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\b)\u0010wR\u001c\u0010{\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\by\u0010\u0004\u001a\u0004\bz\u0010\u0006R\u001d\u0010\u0080\u0001\u001a\u0004\u0018\u00010|8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b}\u0010~\u001a\u0004\b+\u0010\u007fR'\u0010\u0083\u0001\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u0001098\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010;\u001a\u0005\b\u0082\u0001\u0010=¨\u0006\u0084\u0001"}, d2 = {"Lec00$h;", "", "", "a", "Ljava/lang/String;", "getActivity", "()Ljava/lang/String;", ggz.ACTIVITY, "", "b", "Ljava/lang/Integer;", "getAssociatedTrailReviewId", "()Ljava/lang/Integer;", "associatedTrailReviewId", "Lec00$h$a;", "c", "Lec00$h$a;", "()Lec00$h$a;", "bounds", DateTokenConverter.CONVERTER_KEY, "canonicalTrailId", "e", "getComment", "comment", "f", "getContentPrivacy", "contentPrivacy", "g", "getCreatedAt", "createdAt", "h", "getDataUid", "dataUid", IntegerTokenConverter.CONVERTER_KEY, "description", "j", "getDescriptionLang", "descriptionLang", "k", "getDescriptionOriginal", "descriptionOriginal", "l", "descriptionSource", "m", "getDifficulty", "difficulty", "", "n", "Ljava/lang/Boolean;", "getHidden", "()Ljava/lang/Boolean;", "hidden", "", "o", "Ljava/lang/Long;", "()Ljava/lang/Long;", "id", "", "p", "Ljava/util/List;", "getInfoAttributes", "()Ljava/util/List;", "infoAttributes", "Lec00$h$b;", "q", "Lec00$h$b;", "()Lec00$h$b;", "location", "r", "getMapPhotos", "mapPhotos", "Lec00$h$c;", "s", "Lec00$h$c;", "()Lec00$h$c;", "metadata", "t", "name", "u", "getObstacles", "obstacles", "v", "getOriginalAtMapId", "originalAtMapId", "", "w", "Ljava/lang/Double;", "getPhotoCount", "()Ljava/lang/Double;", "photoCount", "x", "getPopularity", "popularity", "y", "presentationType", "z", "isPrivate", "A", "getProfilePhotoId", "profilePhotoId", "B", "getRating", "rating", "C", "getRatingAttributes", "ratingAttributes", "Lec00$h$d;", "D", "routes", "E", "slug", "F", "Ljava/lang/Object;", "getSplits", "()Ljava/lang/Object;", "splits", "Lec00$h$e;", "G", "Lec00$h$e;", "()Lec00$h$e;", "summaryStats", "H", "getTimezone", "timezone", "Lt620;", "I", "Lt620;", "()Lt620;", "user", "J", "getWaypoints", "waypoints", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class h {

        /* JADX INFO: renamed from: A, reason: from kotlin metadata */
        @SerializedName("profilePhotoId")
        private final Double profilePhotoId;

        /* JADX INFO: renamed from: B, reason: from kotlin metadata */
        @SerializedName("rating")
        private final Double rating;

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        @SerializedName("ratingAttributes")
        private final List<Object> ratingAttributes;

        /* JADX INFO: renamed from: D, reason: from kotlin metadata */
        @SerializedName("routes")
        private final List<d> routes;

        /* JADX INFO: renamed from: E, reason: from kotlin metadata */
        @SerializedName("slug")
        private final String slug;

        /* JADX INFO: renamed from: F, reason: from kotlin metadata */
        @SerializedName("splits")
        private final Object splits;

        /* JADX INFO: renamed from: G, reason: from kotlin metadata */
        @SerializedName("summaryStats")
        private final e summaryStats;

        /* JADX INFO: renamed from: H, reason: from kotlin metadata */
        @SerializedName("timezone")
        private final String timezone;

        /* JADX INFO: renamed from: I, reason: from kotlin metadata */
        @SerializedName("user")
        private final t620 user;

        /* JADX INFO: renamed from: J, reason: from kotlin metadata */
        @SerializedName("waypoints")
        private final List<Object> waypoints;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName(ggz.ACTIVITY)
        private final String activity;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("associatedTrailReviewId")
        private final Integer associatedTrailReviewId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("bounds")
        private final a bounds;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("trailId")
        private final Integer canonicalTrailId;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @SerializedName("comment")
        private final String comment;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @SerializedName("contentPrivacy")
        private final String contentPrivacy;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @SerializedName("created_at")
        private final String createdAt;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @SerializedName("dataUid")
        private final String dataUid;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @SerializedName("description")
        private final String description;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @SerializedName("description_lang")
        private final String descriptionLang;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @SerializedName("description_original")
        private final String descriptionOriginal;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        @SerializedName("description_source")
        private final String descriptionSource;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        @SerializedName("difficulty")
        private final Integer difficulty;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        @SerializedName("hidden")
        private final Boolean hidden;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        @SerializedName("id")
        private final Long id;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        @SerializedName("infoAttributes")
        private final List<Object> infoAttributes;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        @SerializedName("location")
        private final b location;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        @SerializedName("mapPhotos")
        private final List<Object> mapPhotos;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        @SerializedName("metadata")
        private final c metadata;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        @SerializedName("name")
        private final String name;

        /* JADX INFO: renamed from: u, reason: from kotlin metadata */
        @SerializedName("obstacles")
        private final List<Object> obstacles;

        /* JADX INFO: renamed from: v, reason: from kotlin metadata */
        @SerializedName("originalAtMapId")
        private final Integer originalAtMapId;

        /* JADX INFO: renamed from: w, reason: from kotlin metadata */
        @SerializedName("photoCount")
        private final Double photoCount;

        /* JADX INFO: renamed from: x, reason: from kotlin metadata */
        @SerializedName("popularity")
        private final Double popularity;

        /* JADX INFO: renamed from: y, reason: from kotlin metadata */
        @SerializedName("presentationType")
        private final String presentationType;

        /* JADX INFO: renamed from: z, reason: from kotlin metadata */
        @SerializedName("private")
        private final Boolean isPrivate;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\t\u0010\u0005R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\u000b\u0010\u0005¨\u0006\r"}, d2 = {"Lec00$h$a;", "", "", "a", "Ljava/lang/Double;", "()Ljava/lang/Double;", "latitudeBottomRight", "b", "latitudeTopLeft", "c", "longitudeBottomRight", DateTokenConverter.CONVERTER_KEY, "longitudeTopLeft", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("latitudeBottomRight")
            private final Double latitudeBottomRight;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("latitudeTopLeft")
            private final Double latitudeTopLeft;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("longitudeBottomRight")
            private final Double longitudeBottomRight;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @SerializedName("longitudeTopLeft")
            private final Double longitudeTopLeft;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Double getLatitudeBottomRight() {
                return this.latitudeBottomRight;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final Double getLatitudeTopLeft() {
                return this.latitudeTopLeft;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final Double getLongitudeBottomRight() {
                return this.longitudeBottomRight;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final Double getLongitudeTopLeft() {
                return this.longitudeTopLeft;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return Intrinsics.f(this.latitudeBottomRight, aVar.latitudeBottomRight) && Intrinsics.f(this.latitudeTopLeft, aVar.latitudeTopLeft) && Intrinsics.f(this.longitudeBottomRight, aVar.longitudeBottomRight) && Intrinsics.f(this.longitudeTopLeft, aVar.longitudeTopLeft);
            }

            public final int hashCode() {
                return ((((((this.latitudeBottomRight == null ? 0 : this.latitudeBottomRight.hashCode()) * 31) + (this.latitudeTopLeft == null ? 0 : this.latitudeTopLeft.hashCode())) * 31) + (this.longitudeBottomRight == null ? 0 : this.longitudeBottomRight.hashCode())) * 31) + (this.longitudeTopLeft != null ? this.longitudeTopLeft.hashCode() : 0);
            }

            public final String toString() {
                return "Bounds(latitudeBottomRight=" + this.latitudeBottomRight + ", latitudeTopLeft=" + this.latitudeTopLeft + ", longitudeBottomRight=" + this.longitudeBottomRight + ", longitudeTopLeft=" + this.longitudeTopLeft + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0005R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\t\u0010\u000fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0011\u0010\u0005R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0013\u0010\u0005¨\u0006\u0017"}, d2 = {"Lec00$h$b;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "city", "b", AdRevenueScheme.COUNTRY, "c", "getCountryId", "countryId", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Double;", "()Ljava/lang/Double;", "latitude", "e", "longitude", "f", "postalCode", "g", "region", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("city")
            private final String city;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName(AdRevenueScheme.COUNTRY)
            private final String country;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("country_id")
            private final String countryId;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @SerializedName("latitude")
            private final Double latitude;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @SerializedName("longitude")
            private final Double longitude;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            @SerializedName("postalCode")
            private final String postalCode;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            @SerializedName("region")
            private final String region;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getCity() {
                return this.city;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getCountry() {
                return this.country;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final Double getLatitude() {
                return this.latitude;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final Double getLongitude() {
                return this.longitude;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final String getPostalCode() {
                return this.postalCode;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.f(this.city, bVar.city) && Intrinsics.f(this.country, bVar.country) && Intrinsics.f(this.countryId, bVar.countryId) && Intrinsics.f(this.latitude, bVar.latitude) && Intrinsics.f(this.longitude, bVar.longitude) && Intrinsics.f(this.postalCode, bVar.postalCode) && Intrinsics.f(this.region, bVar.region);
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final String getRegion() {
                return this.region;
            }

            public final int hashCode() {
                return ((((((((((((this.city == null ? 0 : this.city.hashCode()) * 31) + (this.country == null ? 0 : this.country.hashCode())) * 31) + (this.countryId == null ? 0 : this.countryId.hashCode())) * 31) + (this.latitude == null ? 0 : this.latitude.hashCode())) * 31) + (this.longitude == null ? 0 : this.longitude.hashCode())) * 31) + (this.postalCode == null ? 0 : this.postalCode.hashCode())) * 31) + (this.region != null ? this.region.hashCode() : 0);
            }

            public final String toString() {
                String str = this.city;
                String str2 = this.country;
                String str3 = this.countryId;
                Double d = this.latitude;
                Double d2 = this.longitude;
                String str4 = this.postalCode;
                String str5 = this.region;
                StringBuilder sbW = rr4.w("Location(city=", str, ", country=", str2, ", countryId=");
                phd.o(sbW, str3, ", latitude=", d, ", longitude=");
                sbW.append(d2);
                sbW.append(", postalCode=");
                sbW.append(str4);
                sbW.append(", region=");
                return defpackage.u.p(sbW, str5, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\b\u0010\u0005R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\r\u0010\u0005R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u000f\u0010\u0005¨\u0006\u0013"}, d2 = {"Lec00$h$c;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "created", "", "b", "Ljava/lang/Double;", "getSource", "()Ljava/lang/Double;", "source", "c", "status", DateTokenConverter.CONVERTER_KEY, "timezone", "e", "updated", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("created")
            private final String created;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("source")
            private final Double source;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("status")
            private final String status;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @SerializedName("timezone")
            private final String timezone;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @SerializedName("updated")
            private final String updated;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getCreated() {
                return this.created;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getStatus() {
                return this.status;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getTimezone() {
                return this.timezone;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getUpdated() {
                return this.updated;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return Intrinsics.f(this.created, cVar.created) && Intrinsics.f(this.source, cVar.source) && Intrinsics.f(this.status, cVar.status) && Intrinsics.f(this.timezone, cVar.timezone) && Intrinsics.f(this.updated, cVar.updated);
            }

            public final int hashCode() {
                return ((((((((this.created == null ? 0 : this.created.hashCode()) * 31) + (this.source == null ? 0 : this.source.hashCode())) * 31) + (this.status == null ? 0 : this.status.hashCode())) * 31) + (this.timezone == null ? 0 : this.timezone.hashCode())) * 31) + (this.updated != null ? this.updated.hashCode() : 0);
            }

            public final String toString() {
                String str = this.created;
                Double d = this.source;
                String str2 = this.status;
                String str3 = this.timezone;
                String str4 = this.updated;
                StringBuilder sb = new StringBuilder("Metadata(created=");
                sb.append(str);
                sb.append(", source=");
                sb.append(d);
                sb.append(", status=");
                rr4.B(sb, str2, ", timezone=", str3, ", updated=");
                return defpackage.u.p(sb, str4, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001:\u0004\u0003\t\u000e\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0003\u0010\u000bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\t\u0010\u0011R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u000e\u0010\u0018R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0013\u0010\u001dR$\u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010 \u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0016\u0010#R\u001c\u0010*\u001a\u0004\u0018\u00010%8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010,\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\u000f\u001a\u0004\b\u001b\u0010\u0011R\u001c\u0010.\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010\n\u001a\u0004\b!\u0010\u000bR\u001c\u00101\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010\n\u001a\u0004\b0\u0010\u000bR\u001c\u00104\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010\u000f\u001a\u0004\b3\u0010\u0011R\u001c\u00107\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010\u000f\u001a\u0004\b6\u0010\u0011R\u001c\u0010:\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b8\u0010\u000f\u001a\u0004\b9\u0010\u0011¨\u0006;"}, d2 = {"Lec00$h$d;", "", "Lec00$h$d$a;", "a", "Lec00$h$d$a;", "getBounds", "()Lec00$h$d$a;", "bounds", "", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "canonicalTrailId", "", "c", "Ljava/lang/String;", "getCreatedAt", "()Ljava/lang/String;", "createdAt", DateTokenConverter.CONVERTER_KEY, "description", "", "e", "Ljava/lang/Long;", "()Ljava/lang/Long;", "id", "Lec00$h$d$b;", "f", "Lec00$h$d$b;", "()Lec00$h$d$b;", "lineGeoStats", "", "Lec00$h$d$c;", "g", "Ljava/util/List;", "()Ljava/util/List;", "lineSegments", "Lec00$h$d$d;", "h", "Lec00$h$d$d;", "getLocation", "()Lec00$h$d$d;", "location", IntegerTokenConverter.CONVERTER_KEY, "name", "j", "rating", "k", "getSequenceNum", "sequenceNum", "l", "getStatus", "status", "m", "getTimezone", "timezone", "n", "getUpdatedAt", "updatedAt", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("bounds")
            private final a bounds;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("trailId")
            private final Integer canonicalTrailId;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("createdAt")
            private final String createdAt;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @SerializedName("description")
            private final String description;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @SerializedName("id")
            private final Long id;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            @SerializedName("lineGeoStats")
            private final b lineGeoStats;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            @SerializedName("lineSegments")
            private final List<c> lineSegments;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            @SerializedName("location")
            private final C0046d location;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata */
            @SerializedName("name")
            private final String name;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata */
            @SerializedName("rating")
            private final Integer rating;

            /* JADX INFO: renamed from: k, reason: from kotlin metadata */
            @SerializedName("sequenceNum")
            private final Integer sequenceNum;

            /* JADX INFO: renamed from: l, reason: from kotlin metadata */
            @SerializedName("status")
            private final String status;

            /* JADX INFO: renamed from: m, reason: from kotlin metadata */
            @SerializedName("timezone")
            private final String timezone;

            /* JADX INFO: renamed from: n, reason: from kotlin metadata */
            @SerializedName("updatedAt")
            private final String updatedAt;

            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006¨\u0006\u0011"}, d2 = {"Lec00$h$d$a;", "", "", "a", "Ljava/lang/Double;", "getLatitudeBottomRight", "()Ljava/lang/Double;", "latitudeBottomRight", "b", "getLatitudeTopLeft", "latitudeTopLeft", "c", "getLongitudeBottomRight", "longitudeBottomRight", DateTokenConverter.CONVERTER_KEY, "getLongitudeTopLeft", "longitudeTopLeft", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class a {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                @SerializedName("latitudeBottomRight")
                private final Double latitudeBottomRight;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                @SerializedName("latitudeTopLeft")
                private final Double latitudeTopLeft;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                @SerializedName("longitudeBottomRight")
                private final Double longitudeBottomRight;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                @SerializedName("longitudeTopLeft")
                private final Double longitudeTopLeft;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof a)) {
                        return false;
                    }
                    a aVar = (a) obj;
                    return Intrinsics.f(this.latitudeBottomRight, aVar.latitudeBottomRight) && Intrinsics.f(this.latitudeTopLeft, aVar.latitudeTopLeft) && Intrinsics.f(this.longitudeBottomRight, aVar.longitudeBottomRight) && Intrinsics.f(this.longitudeTopLeft, aVar.longitudeTopLeft);
                }

                public final int hashCode() {
                    return ((((((this.latitudeBottomRight == null ? 0 : this.latitudeBottomRight.hashCode()) * 31) + (this.latitudeTopLeft == null ? 0 : this.latitudeTopLeft.hashCode())) * 31) + (this.longitudeBottomRight == null ? 0 : this.longitudeBottomRight.hashCode())) * 31) + (this.longitudeTopLeft != null ? this.longitudeTopLeft.hashCode() : 0);
                }

                public final String toString() {
                    return "Bounds(latitudeBottomRight=" + this.latitudeBottomRight + ", latitudeTopLeft=" + this.latitudeTopLeft + ", longitudeBottomRight=" + this.longitudeBottomRight + ", longitudeTopLeft=" + this.longitudeTopLeft + ")";
                }
            }

            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0003\u0010\u000bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\n\u001a\u0004\b\u0014\u0010\u000bR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\n\u001a\u0004\b\u000e\u0010\u000bR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\n\u001a\u0004\b\u0013\u0010\u000bR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\n\u001a\u0004\b\u0018\u0010\u000bR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\n\u001a\u0004\b\u0016\u0010\u000bR\u001c\u0010!\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\n\u001a\u0004\b\u001a\u0010\u000bR\u001c\u0010$\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\n\u001a\u0004\b#\u0010\u000b¨\u0006%"}, d2 = {"Lec00$h$d$b;", "", "Lec00$h$d$b$a;", "a", "Lec00$h$d$b$a;", "getAverageTimeToComplete", "()Lec00$h$d$b$a;", "averageTimeToComplete", "", "b", "Ljava/lang/Double;", "()Ljava/lang/Double;", "distanceTotal", "", "c", "Ljava/lang/String;", "getDurationFormatted", "()Ljava/lang/String;", "durationFormatted", DateTokenConverter.CONVERTER_KEY, "getDurationMinutes", "durationMinutes", "e", "elevationGain", "f", "elevationEnd", "g", "elevationLoss", "h", "elevationMin", IntegerTokenConverter.CONVERTER_KEY, "elevationMax", "j", "elevationStart", "k", "getLength", "length", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class b {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                @SerializedName("averageTimeToComplete")
                private final a averageTimeToComplete;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                @SerializedName("distanceTotal")
                private final Double distanceTotal;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                @SerializedName("durationFormatted")
                private final String durationFormatted;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                @SerializedName("durationMinutes")
                private final Double durationMinutes;

                /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                @SerializedName("elevationGain")
                private final Double elevationGain;

                /* JADX INFO: renamed from: f, reason: from kotlin metadata */
                @SerializedName("elevationEnd")
                private final Double elevationEnd;

                /* JADX INFO: renamed from: g, reason: from kotlin metadata */
                @SerializedName("elevationLoss")
                private final Double elevationLoss;

                /* JADX INFO: renamed from: h, reason: from kotlin metadata */
                @SerializedName("elevationMin")
                private final Double elevationMin;

                /* JADX INFO: renamed from: i, reason: from kotlin metadata */
                @SerializedName("elevationMax")
                private final Double elevationMax;

                /* JADX INFO: renamed from: j, reason: from kotlin metadata */
                @SerializedName("elevationStart")
                private final Double elevationStart;

                /* JADX INFO: renamed from: k, reason: from kotlin metadata */
                @SerializedName("length")
                private final Double length;

                /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u000b"}, d2 = {"Lec00$h$d$b$a;", "", "", "a", "Ljava/lang/String;", "getUnit", "()Ljava/lang/String;", "unit", "b", "getValue", "value", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
                public static final /* data */ class a {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @SerializedName("unit")
                    private final String unit;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    @SerializedName("value")
                    private final String value;

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof a)) {
                            return false;
                        }
                        a aVar = (a) obj;
                        return Intrinsics.f(this.unit, aVar.unit) && Intrinsics.f(this.value, aVar.value);
                    }

                    public final int hashCode() {
                        return ((this.unit == null ? 0 : this.unit.hashCode()) * 31) + (this.value != null ? this.value.hashCode() : 0);
                    }

                    public final String toString() {
                        return defpackage.u.k("AverageTimeToComplete(unit=", this.unit, ", value=", this.value, ")");
                    }
                }

                /* JADX INFO: renamed from: a, reason: from getter */
                public final Double getDistanceTotal() {
                    return this.distanceTotal;
                }

                /* JADX INFO: renamed from: b, reason: from getter */
                public final Double getElevationEnd() {
                    return this.elevationEnd;
                }

                /* JADX INFO: renamed from: c, reason: from getter */
                public final Double getElevationGain() {
                    return this.elevationGain;
                }

                /* JADX INFO: renamed from: d, reason: from getter */
                public final Double getElevationLoss() {
                    return this.elevationLoss;
                }

                /* JADX INFO: renamed from: e, reason: from getter */
                public final Double getElevationMax() {
                    return this.elevationMax;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof b)) {
                        return false;
                    }
                    b bVar = (b) obj;
                    return Intrinsics.f(this.averageTimeToComplete, bVar.averageTimeToComplete) && Intrinsics.f(this.distanceTotal, bVar.distanceTotal) && Intrinsics.f(this.durationFormatted, bVar.durationFormatted) && Intrinsics.f(this.durationMinutes, bVar.durationMinutes) && Intrinsics.f(this.elevationGain, bVar.elevationGain) && Intrinsics.f(this.elevationEnd, bVar.elevationEnd) && Intrinsics.f(this.elevationLoss, bVar.elevationLoss) && Intrinsics.f(this.elevationMin, bVar.elevationMin) && Intrinsics.f(this.elevationMax, bVar.elevationMax) && Intrinsics.f(this.elevationStart, bVar.elevationStart) && Intrinsics.f(this.length, bVar.length);
                }

                /* JADX INFO: renamed from: f, reason: from getter */
                public final Double getElevationMin() {
                    return this.elevationMin;
                }

                /* JADX INFO: renamed from: g, reason: from getter */
                public final Double getElevationStart() {
                    return this.elevationStart;
                }

                public final int hashCode() {
                    return ((((((((((((((((((((this.averageTimeToComplete == null ? 0 : this.averageTimeToComplete.hashCode()) * 31) + (this.distanceTotal == null ? 0 : this.distanceTotal.hashCode())) * 31) + (this.durationFormatted == null ? 0 : this.durationFormatted.hashCode())) * 31) + (this.durationMinutes == null ? 0 : this.durationMinutes.hashCode())) * 31) + (this.elevationGain == null ? 0 : this.elevationGain.hashCode())) * 31) + (this.elevationEnd == null ? 0 : this.elevationEnd.hashCode())) * 31) + (this.elevationLoss == null ? 0 : this.elevationLoss.hashCode())) * 31) + (this.elevationMin == null ? 0 : this.elevationMin.hashCode())) * 31) + (this.elevationMax == null ? 0 : this.elevationMax.hashCode())) * 31) + (this.elevationStart == null ? 0 : this.elevationStart.hashCode())) * 31) + (this.length != null ? this.length.hashCode() : 0);
                }

                public final String toString() {
                    a aVar = this.averageTimeToComplete;
                    Double d = this.distanceTotal;
                    String str = this.durationFormatted;
                    Double d2 = this.durationMinutes;
                    Double d3 = this.elevationGain;
                    Double d4 = this.elevationEnd;
                    Double d5 = this.elevationLoss;
                    Double d6 = this.elevationMin;
                    Double d7 = this.elevationMax;
                    Double d8 = this.elevationStart;
                    Double d9 = this.length;
                    StringBuilder sb = new StringBuilder("LineGeoStats(averageTimeToComplete=");
                    sb.append(aVar);
                    sb.append(", distanceTotal=");
                    sb.append(d);
                    sb.append(", durationFormatted=");
                    phd.o(sb, str, ", durationMinutes=", d2, ", elevationGain=");
                    phd.n(sb, d3, ", elevationEnd=", d4, ", elevationLoss=");
                    phd.n(sb, d5, ", elevationMin=", d6, ", elevationMax=");
                    phd.n(sb, d7, ", elevationStart=", d8, ", length=");
                    sb.append(d9);
                    sb.append(")");
                    return sb.toString();
                }
            }

            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0003\tR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0003\u0010\u000bR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\t\u0010\u0010R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000e\u0010\u0015R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lec00$h$d$c;", "", "", "a", "Ljava/lang/Integer;", "getId", "()Ljava/lang/Integer;", "id", "Lec00$h$d$c$a;", "b", "Lec00$h$d$c$a;", "()Lec00$h$d$c$a;", "lineGeoStats", "Lec00$h$d$c$b;", "c", "Lec00$h$d$c$b;", "()Lec00$h$d$c$b;", "polyline", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Long;", "()Ljava/lang/Long;", "sequenceNum", "", "e", "Ljava/lang/String;", "getStatus", "()Ljava/lang/String;", "status", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class c {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                @SerializedName("id")
                private final Integer id;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                @SerializedName("lineGeoStats")
                private final a lineGeoStats;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                @SerializedName("polyline")
                private final b polyline;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                @SerializedName("sequenceNum")
                private final Long sequenceNum;

                /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                @SerializedName("status")
                private final String status;

                /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\t\u0010\u0005R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\u000b\u0010\u0005R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\r\u0010\u0005R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u000f\u0010\u0005R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0011\u0010\u0005¨\u0006\u0013"}, d2 = {"Lec00$h$d$c$a;", "", "", "a", "Ljava/lang/Double;", "()Ljava/lang/Double;", "distanceTotal", "b", "elevationEnd", "c", "elevationGain", DateTokenConverter.CONVERTER_KEY, "elevationLoss", "e", "elevationMax", "f", "elevationMin", "g", "elevationStart", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
                public static final /* data */ class a {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @SerializedName("distanceTotal")
                    private final Double distanceTotal;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    @SerializedName("elevationEnd")
                    private final Double elevationEnd;

                    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                    @SerializedName("elevationGain")
                    private final Double elevationGain;

                    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                    @SerializedName("elevationLoss")
                    private final Double elevationLoss;

                    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                    @SerializedName("elevationMax")
                    private final Double elevationMax;

                    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
                    @SerializedName("elevationMin")
                    private final Double elevationMin;

                    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
                    @SerializedName("elevationStart")
                    private final Double elevationStart;

                    /* JADX INFO: renamed from: a, reason: from getter */
                    public final Double getDistanceTotal() {
                        return this.distanceTotal;
                    }

                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final Double getElevationEnd() {
                        return this.elevationEnd;
                    }

                    /* JADX INFO: renamed from: c, reason: from getter */
                    public final Double getElevationGain() {
                        return this.elevationGain;
                    }

                    /* JADX INFO: renamed from: d, reason: from getter */
                    public final Double getElevationLoss() {
                        return this.elevationLoss;
                    }

                    /* JADX INFO: renamed from: e, reason: from getter */
                    public final Double getElevationMax() {
                        return this.elevationMax;
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof a)) {
                            return false;
                        }
                        a aVar = (a) obj;
                        return Intrinsics.f(this.distanceTotal, aVar.distanceTotal) && Intrinsics.f(this.elevationEnd, aVar.elevationEnd) && Intrinsics.f(this.elevationGain, aVar.elevationGain) && Intrinsics.f(this.elevationLoss, aVar.elevationLoss) && Intrinsics.f(this.elevationMax, aVar.elevationMax) && Intrinsics.f(this.elevationMin, aVar.elevationMin) && Intrinsics.f(this.elevationStart, aVar.elevationStart);
                    }

                    /* JADX INFO: renamed from: f, reason: from getter */
                    public final Double getElevationMin() {
                        return this.elevationMin;
                    }

                    /* JADX INFO: renamed from: g, reason: from getter */
                    public final Double getElevationStart() {
                        return this.elevationStart;
                    }

                    public final int hashCode() {
                        return ((((((((((((this.distanceTotal == null ? 0 : this.distanceTotal.hashCode()) * 31) + (this.elevationEnd == null ? 0 : this.elevationEnd.hashCode())) * 31) + (this.elevationGain == null ? 0 : this.elevationGain.hashCode())) * 31) + (this.elevationLoss == null ? 0 : this.elevationLoss.hashCode())) * 31) + (this.elevationMax == null ? 0 : this.elevationMax.hashCode())) * 31) + (this.elevationMin == null ? 0 : this.elevationMin.hashCode())) * 31) + (this.elevationStart != null ? this.elevationStart.hashCode() : 0);
                    }

                    public final String toString() {
                        Double d = this.distanceTotal;
                        Double d2 = this.elevationEnd;
                        Double d3 = this.elevationGain;
                        Double d4 = this.elevationLoss;
                        Double d5 = this.elevationMax;
                        Double d6 = this.elevationMin;
                        Double d7 = this.elevationStart;
                        StringBuilder sb = new StringBuilder("LineGeoStats(distanceTotal=");
                        sb.append(d);
                        sb.append(", elevationEnd=");
                        sb.append(d2);
                        sb.append(", elevationGain=");
                        phd.n(sb, d3, ", elevationLoss=", d4, ", elevationMax=");
                        phd.n(sb, d5, ", elevationMin=", d6, ", elevationStart=");
                        sb.append(d7);
                        sb.append(")");
                        return sb.toString();
                    }
                }

                /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006¨\u0006\t"}, d2 = {"Lec00$h$d$c$b;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "pointsData", "indexedElevationData", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
                public static final /* data */ class b {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @SerializedName("pointsData")
                    private final String pointsData;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    @SerializedName("indexedElevationData")
                    private final String indexedElevationData;

                    /* JADX INFO: renamed from: a, reason: from getter */
                    public final String getIndexedElevationData() {
                        return this.indexedElevationData;
                    }

                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final String getPointsData() {
                        return this.pointsData;
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof b)) {
                            return false;
                        }
                        b bVar = (b) obj;
                        return Intrinsics.f(this.pointsData, bVar.pointsData) && Intrinsics.f(this.indexedElevationData, bVar.indexedElevationData);
                    }

                    public final int hashCode() {
                        return ((this.pointsData == null ? 0 : this.pointsData.hashCode()) * 31) + (this.indexedElevationData != null ? this.indexedElevationData.hashCode() : 0);
                    }

                    public final String toString() {
                        return defpackage.u.k("Polyline(pointsData=", this.pointsData, ", indexedElevationData=", this.indexedElevationData, ")");
                    }
                }

                /* JADX INFO: renamed from: a, reason: from getter */
                public final a getLineGeoStats() {
                    return this.lineGeoStats;
                }

                /* JADX INFO: renamed from: b, reason: from getter */
                public final b getPolyline() {
                    return this.polyline;
                }

                /* JADX INFO: renamed from: c, reason: from getter */
                public final Long getSequenceNum() {
                    return this.sequenceNum;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof c)) {
                        return false;
                    }
                    c cVar = (c) obj;
                    return Intrinsics.f(this.id, cVar.id) && Intrinsics.f(this.lineGeoStats, cVar.lineGeoStats) && Intrinsics.f(this.polyline, cVar.polyline) && Intrinsics.f(this.sequenceNum, cVar.sequenceNum) && Intrinsics.f(this.status, cVar.status);
                }

                public final int hashCode() {
                    return ((((((((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.lineGeoStats == null ? 0 : this.lineGeoStats.hashCode())) * 31) + (this.polyline == null ? 0 : this.polyline.hashCode())) * 31) + (this.sequenceNum == null ? 0 : this.sequenceNum.hashCode())) * 31) + (this.status != null ? this.status.hashCode() : 0);
                }

                public final String toString() {
                    Integer num = this.id;
                    a aVar = this.lineGeoStats;
                    b bVar = this.polyline;
                    Long l = this.sequenceNum;
                    String str = this.status;
                    StringBuilder sb = new StringBuilder("LineSegment(id=");
                    sb.append(num);
                    sb.append(", lineGeoStats=");
                    sb.append(aVar);
                    sb.append(", polyline=");
                    sb.append(bVar);
                    sb.append(", sequenceNum=");
                    sb.append(l);
                    sb.append(", status=");
                    return defpackage.u.p(sb, str, ")");
                }
            }

            /* JADX INFO: renamed from: ec00$h$d$d, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010!\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0004\u001a\u0004\b \u0010\u0006¨\u0006\""}, d2 = {"Lec00$h$d$d;", "", "", "a", "Ljava/lang/String;", "getCity", "()Ljava/lang/String;", "city", "b", "getCountry", AdRevenueScheme.COUNTRY, "", "c", "Ljava/lang/Integer;", "getCountryId", "()Ljava/lang/Integer;", "countryId", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Double;", "getLatitude", "()Ljava/lang/Double;", "latitude", "e", "getLongitude", "longitude", "f", "Ljava/lang/Object;", "getPostalCode", "()Ljava/lang/Object;", "postalCode", "g", "getRegion", "region", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class C0046d {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                @SerializedName("city")
                private final String city;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                @SerializedName(AdRevenueScheme.COUNTRY)
                private final String country;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                @SerializedName("country_id")
                private final Integer countryId;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                @SerializedName("latitude")
                private final Double latitude;

                /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                @SerializedName("longitude")
                private final Double longitude;

                /* JADX INFO: renamed from: f, reason: from kotlin metadata */
                @SerializedName("postalCode")
                private final Object postalCode;

                /* JADX INFO: renamed from: g, reason: from kotlin metadata */
                @SerializedName("region")
                private final String region;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0046d)) {
                        return false;
                    }
                    C0046d c0046d = (C0046d) obj;
                    return Intrinsics.f(this.city, c0046d.city) && Intrinsics.f(this.country, c0046d.country) && Intrinsics.f(this.countryId, c0046d.countryId) && Intrinsics.f(this.latitude, c0046d.latitude) && Intrinsics.f(this.longitude, c0046d.longitude) && Intrinsics.f(this.postalCode, c0046d.postalCode) && Intrinsics.f(this.region, c0046d.region);
                }

                public final int hashCode() {
                    return ((((((((((((this.city == null ? 0 : this.city.hashCode()) * 31) + (this.country == null ? 0 : this.country.hashCode())) * 31) + (this.countryId == null ? 0 : this.countryId.hashCode())) * 31) + (this.latitude == null ? 0 : this.latitude.hashCode())) * 31) + (this.longitude == null ? 0 : this.longitude.hashCode())) * 31) + (this.postalCode == null ? 0 : this.postalCode.hashCode())) * 31) + (this.region != null ? this.region.hashCode() : 0);
                }

                public final String toString() {
                    String str = this.city;
                    String str2 = this.country;
                    Integer num = this.countryId;
                    Double d = this.latitude;
                    Double d2 = this.longitude;
                    Object obj = this.postalCode;
                    String str3 = this.region;
                    StringBuilder sbW = rr4.w("Location(city=", str, ", country=", str2, ", countryId=");
                    sbW.append(num);
                    sbW.append(", latitude=");
                    sbW.append(d);
                    sbW.append(", longitude=");
                    sbW.append(d2);
                    sbW.append(", postalCode=");
                    sbW.append(obj);
                    sbW.append(", region=");
                    return defpackage.u.p(sbW, str3, ")");
                }
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Integer getCanonicalTrailId() {
                return this.canonicalTrailId;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final Long getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final b getLineGeoStats() {
                return this.lineGeoStats;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final List getLineSegments() {
                return this.lineSegments;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                return Intrinsics.f(this.bounds, dVar.bounds) && Intrinsics.f(this.canonicalTrailId, dVar.canonicalTrailId) && Intrinsics.f(this.createdAt, dVar.createdAt) && Intrinsics.f(this.description, dVar.description) && Intrinsics.f(this.id, dVar.id) && Intrinsics.f(this.lineGeoStats, dVar.lineGeoStats) && Intrinsics.f(this.lineSegments, dVar.lineSegments) && Intrinsics.f(this.location, dVar.location) && Intrinsics.f(this.name, dVar.name) && Intrinsics.f(this.rating, dVar.rating) && Intrinsics.f(this.sequenceNum, dVar.sequenceNum) && Intrinsics.f(this.status, dVar.status) && Intrinsics.f(this.timezone, dVar.timezone) && Intrinsics.f(this.updatedAt, dVar.updatedAt);
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final String getName() {
                return this.name;
            }

            /* JADX INFO: renamed from: g, reason: from getter */
            public final Integer getRating() {
                return this.rating;
            }

            public final int hashCode() {
                return ((((((((((((((((((((((((((this.bounds == null ? 0 : this.bounds.hashCode()) * 31) + (this.canonicalTrailId == null ? 0 : this.canonicalTrailId.hashCode())) * 31) + (this.createdAt == null ? 0 : this.createdAt.hashCode())) * 31) + (this.description == null ? 0 : this.description.hashCode())) * 31) + (this.id == null ? 0 : this.id.hashCode())) * 31) + (this.lineGeoStats == null ? 0 : this.lineGeoStats.hashCode())) * 31) + (this.lineSegments == null ? 0 : this.lineSegments.hashCode())) * 31) + (this.location == null ? 0 : this.location.hashCode())) * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.rating == null ? 0 : this.rating.hashCode())) * 31) + (this.sequenceNum == null ? 0 : this.sequenceNum.hashCode())) * 31) + (this.status == null ? 0 : this.status.hashCode())) * 31) + (this.timezone == null ? 0 : this.timezone.hashCode())) * 31) + (this.updatedAt != null ? this.updatedAt.hashCode() : 0);
            }

            public final String toString() {
                a aVar = this.bounds;
                Integer num = this.canonicalTrailId;
                String str = this.createdAt;
                String str2 = this.description;
                Long l = this.id;
                b bVar = this.lineGeoStats;
                List<c> list = this.lineSegments;
                C0046d c0046d = this.location;
                String str3 = this.name;
                Integer num2 = this.rating;
                Integer num3 = this.sequenceNum;
                String str4 = this.status;
                String str5 = this.timezone;
                String str6 = this.updatedAt;
                StringBuilder sb = new StringBuilder("Route(bounds=");
                sb.append(aVar);
                sb.append(", canonicalTrailId=");
                sb.append(num);
                sb.append(", createdAt=");
                rr4.B(sb, str, ", description=", str2, ", id=");
                sb.append(l);
                sb.append(", lineGeoStats=");
                sb.append(bVar);
                sb.append(", lineSegments=");
                sb.append(list);
                sb.append(", location=");
                sb.append(c0046d);
                sb.append(", name=");
                h18.u(sb, str3, ", rating=", num2, ", sequenceNum=");
                h18.r(sb, num3, ", status=", str4, ", timezone=");
                return rr4.r(sb, str5, ", updatedAt=", str6, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005R\u001c\u0010\r\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000e\u0010\u0005R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0010\u0010\u0005R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0012\u0010\u0005R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0014\u0010\u0005R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u000b\u001a\u0004\b\u0016\u0010\fR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u000b\u001a\u0004\b\u0018\u0010\fR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lec00$h$e;", "", "", "a", "Ljava/lang/Double;", "()Ljava/lang/Double;", "calories", "b", "distanceTotal", "", "c", "Ljava/lang/Long;", "()Ljava/lang/Long;", "duration", DateTokenConverter.CONVERTER_KEY, "elevationGain", "e", "elevationLoss", "f", "paceAverage", "g", "speedAverage", "h", "timeMoving", IntegerTokenConverter.CONVERTER_KEY, "timeTotal", "", "j", "Ljava/lang/String;", "getUpdatedAt", "()Ljava/lang/String;", "updatedAt", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class e {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("calories")
            private final Double calories;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("distanceTotal")
            private final Double distanceTotal;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("duration")
            private final Long duration;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @SerializedName("elevationGain")
            private final Double elevationGain;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @SerializedName("elevationLoss")
            private final Double elevationLoss;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            @SerializedName("paceAverage")
            private final Double paceAverage;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            @SerializedName("speedAverage")
            private final Double speedAverage;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            @SerializedName("timeMoving")
            private final Long timeMoving;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata */
            @SerializedName("timeTotal")
            private final Long timeTotal;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata */
            @SerializedName("updatedAt")
            private final String updatedAt;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Double getCalories() {
                return this.calories;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final Double getDistanceTotal() {
                return this.distanceTotal;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final Long getDuration() {
                return this.duration;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final Double getElevationGain() {
                return this.elevationGain;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final Double getElevationLoss() {
                return this.elevationLoss;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof e)) {
                    return false;
                }
                e eVar = (e) obj;
                return Intrinsics.f(this.calories, eVar.calories) && Intrinsics.f(this.distanceTotal, eVar.distanceTotal) && Intrinsics.f(this.duration, eVar.duration) && Intrinsics.f(this.elevationGain, eVar.elevationGain) && Intrinsics.f(this.elevationLoss, eVar.elevationLoss) && Intrinsics.f(this.paceAverage, eVar.paceAverage) && Intrinsics.f(this.speedAverage, eVar.speedAverage) && Intrinsics.f(this.timeMoving, eVar.timeMoving) && Intrinsics.f(this.timeTotal, eVar.timeTotal) && Intrinsics.f(this.updatedAt, eVar.updatedAt);
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final Double getPaceAverage() {
                return this.paceAverage;
            }

            /* JADX INFO: renamed from: g, reason: from getter */
            public final Double getSpeedAverage() {
                return this.speedAverage;
            }

            /* JADX INFO: renamed from: h, reason: from getter */
            public final Long getTimeMoving() {
                return this.timeMoving;
            }

            public final int hashCode() {
                return ((((((((((((((((((this.calories == null ? 0 : this.calories.hashCode()) * 31) + (this.distanceTotal == null ? 0 : this.distanceTotal.hashCode())) * 31) + (this.duration == null ? 0 : this.duration.hashCode())) * 31) + (this.elevationGain == null ? 0 : this.elevationGain.hashCode())) * 31) + (this.elevationLoss == null ? 0 : this.elevationLoss.hashCode())) * 31) + (this.paceAverage == null ? 0 : this.paceAverage.hashCode())) * 31) + (this.speedAverage == null ? 0 : this.speedAverage.hashCode())) * 31) + (this.timeMoving == null ? 0 : this.timeMoving.hashCode())) * 31) + (this.timeTotal == null ? 0 : this.timeTotal.hashCode())) * 31) + (this.updatedAt != null ? this.updatedAt.hashCode() : 0);
            }

            /* JADX INFO: renamed from: i, reason: from getter */
            public final Long getTimeTotal() {
                return this.timeTotal;
            }

            public final String toString() {
                Double d = this.calories;
                Double d2 = this.distanceTotal;
                Long l = this.duration;
                Double d3 = this.elevationGain;
                Double d4 = this.elevationLoss;
                Double d5 = this.paceAverage;
                Double d6 = this.speedAverage;
                Long l2 = this.timeMoving;
                Long l3 = this.timeTotal;
                String str = this.updatedAt;
                StringBuilder sb = new StringBuilder("SummaryStats(calories=");
                sb.append(d);
                sb.append(", distanceTotal=");
                sb.append(d2);
                sb.append(", duration=");
                sb.append(l);
                sb.append(", elevationGain=");
                sb.append(d3);
                sb.append(", elevationLoss=");
                phd.n(sb, d4, ", paceAverage=", d5, ", speedAverage=");
                sb.append(d6);
                sb.append(", timeMoving=");
                sb.append(l2);
                sb.append(", timeTotal=");
                sb.append(l3);
                sb.append(", updatedAt=");
                sb.append(str);
                sb.append(")");
                return sb.toString();
            }
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getBounds() {
            return this.bounds;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Integer getCanonicalTrailId() {
            return this.canonicalTrailId;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getDescriptionSource() {
            return this.descriptionSource;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Long getId() {
            return this.id;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return Intrinsics.f(this.activity, hVar.activity) && Intrinsics.f(this.associatedTrailReviewId, hVar.associatedTrailReviewId) && Intrinsics.f(this.bounds, hVar.bounds) && Intrinsics.f(this.canonicalTrailId, hVar.canonicalTrailId) && Intrinsics.f(this.comment, hVar.comment) && Intrinsics.f(this.contentPrivacy, hVar.contentPrivacy) && Intrinsics.f(this.createdAt, hVar.createdAt) && Intrinsics.f(this.dataUid, hVar.dataUid) && Intrinsics.f(this.description, hVar.description) && Intrinsics.f(this.descriptionLang, hVar.descriptionLang) && Intrinsics.f(this.descriptionOriginal, hVar.descriptionOriginal) && Intrinsics.f(this.descriptionSource, hVar.descriptionSource) && Intrinsics.f(this.difficulty, hVar.difficulty) && Intrinsics.f(this.hidden, hVar.hidden) && Intrinsics.f(this.id, hVar.id) && Intrinsics.f(this.infoAttributes, hVar.infoAttributes) && Intrinsics.f(this.location, hVar.location) && Intrinsics.f(this.mapPhotos, hVar.mapPhotos) && Intrinsics.f(this.metadata, hVar.metadata) && Intrinsics.f(this.name, hVar.name) && Intrinsics.f(this.obstacles, hVar.obstacles) && Intrinsics.f(this.originalAtMapId, hVar.originalAtMapId) && Intrinsics.f(this.photoCount, hVar.photoCount) && Intrinsics.f(this.popularity, hVar.popularity) && Intrinsics.f(this.presentationType, hVar.presentationType) && Intrinsics.f(this.isPrivate, hVar.isPrivate) && Intrinsics.f(this.profilePhotoId, hVar.profilePhotoId) && Intrinsics.f(this.rating, hVar.rating) && Intrinsics.f(this.ratingAttributes, hVar.ratingAttributes) && Intrinsics.f(this.routes, hVar.routes) && Intrinsics.f(this.slug, hVar.slug) && Intrinsics.f(this.splits, hVar.splits) && Intrinsics.f(this.summaryStats, hVar.summaryStats) && Intrinsics.f(this.timezone, hVar.timezone) && Intrinsics.f(this.user, hVar.user) && Intrinsics.f(this.waypoints, hVar.waypoints);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final b getLocation() {
            return this.location;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final c getMetadata() {
            return this.metadata;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public final int hashCode() {
            return ((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((this.activity == null ? 0 : this.activity.hashCode()) * 31) + (this.associatedTrailReviewId == null ? 0 : this.associatedTrailReviewId.hashCode())) * 31) + (this.bounds == null ? 0 : this.bounds.hashCode())) * 31) + (this.canonicalTrailId == null ? 0 : this.canonicalTrailId.hashCode())) * 31) + (this.comment == null ? 0 : this.comment.hashCode())) * 31) + (this.contentPrivacy == null ? 0 : this.contentPrivacy.hashCode())) * 31) + (this.createdAt == null ? 0 : this.createdAt.hashCode())) * 31) + (this.dataUid == null ? 0 : this.dataUid.hashCode())) * 31) + (this.description == null ? 0 : this.description.hashCode())) * 31) + (this.descriptionLang == null ? 0 : this.descriptionLang.hashCode())) * 31) + (this.descriptionOriginal == null ? 0 : this.descriptionOriginal.hashCode())) * 31) + (this.descriptionSource == null ? 0 : this.descriptionSource.hashCode())) * 31) + (this.difficulty == null ? 0 : this.difficulty.hashCode())) * 31) + (this.hidden == null ? 0 : this.hidden.hashCode())) * 31) + (this.id == null ? 0 : this.id.hashCode())) * 31) + (this.infoAttributes == null ? 0 : this.infoAttributes.hashCode())) * 31) + (this.location == null ? 0 : this.location.hashCode())) * 31) + (this.mapPhotos == null ? 0 : this.mapPhotos.hashCode())) * 31) + (this.metadata == null ? 0 : this.metadata.hashCode())) * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.obstacles == null ? 0 : this.obstacles.hashCode())) * 31) + (this.originalAtMapId == null ? 0 : this.originalAtMapId.hashCode())) * 31) + (this.photoCount == null ? 0 : this.photoCount.hashCode())) * 31) + (this.popularity == null ? 0 : this.popularity.hashCode())) * 31) + (this.presentationType == null ? 0 : this.presentationType.hashCode())) * 31) + (this.isPrivate == null ? 0 : this.isPrivate.hashCode())) * 31) + (this.profilePhotoId == null ? 0 : this.profilePhotoId.hashCode())) * 31) + (this.rating == null ? 0 : this.rating.hashCode())) * 31) + (this.ratingAttributes == null ? 0 : this.ratingAttributes.hashCode())) * 31) + (this.routes == null ? 0 : this.routes.hashCode())) * 31) + (this.slug == null ? 0 : this.slug.hashCode())) * 31) + (this.splits == null ? 0 : this.splits.hashCode())) * 31) + (this.summaryStats == null ? 0 : this.summaryStats.hashCode())) * 31) + (this.timezone == null ? 0 : this.timezone.hashCode())) * 31) + (this.user == null ? 0 : this.user.hashCode())) * 31) + (this.waypoints != null ? this.waypoints.hashCode() : 0);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getPresentationType() {
            return this.presentationType;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final List getRoutes() {
            return this.routes;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getSlug() {
            return this.slug;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final e getSummaryStats() {
            return this.summaryStats;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final t620 getUser() {
            return this.user;
        }

        public final String toString() {
            String str = this.activity;
            Integer num = this.associatedTrailReviewId;
            a aVar = this.bounds;
            Integer num2 = this.canonicalTrailId;
            String str2 = this.comment;
            String str3 = this.contentPrivacy;
            String str4 = this.createdAt;
            String str5 = this.dataUid;
            String str6 = this.description;
            String str7 = this.descriptionLang;
            String str8 = this.descriptionOriginal;
            String str9 = this.descriptionSource;
            Integer num3 = this.difficulty;
            Boolean bool = this.hidden;
            Long l = this.id;
            List<Object> list = this.infoAttributes;
            b bVar = this.location;
            List<Object> list2 = this.mapPhotos;
            c cVar = this.metadata;
            String str10 = this.name;
            List<Object> list3 = this.obstacles;
            Integer num4 = this.originalAtMapId;
            Double d2 = this.photoCount;
            Double d3 = this.popularity;
            String str11 = this.presentationType;
            Boolean bool2 = this.isPrivate;
            Double d4 = this.profilePhotoId;
            Double d5 = this.rating;
            List<Object> list4 = this.ratingAttributes;
            List<d> list5 = this.routes;
            String str12 = this.slug;
            Object obj = this.splits;
            e eVar = this.summaryStats;
            String str13 = this.timezone;
            t620 t620Var = this.user;
            List<Object> list6 = this.waypoints;
            StringBuilder sb = new StringBuilder("DefaultMap(activity=");
            sb.append(str);
            sb.append(", associatedTrailReviewId=");
            sb.append(num);
            sb.append(", bounds=");
            sb.append(aVar);
            sb.append(", canonicalTrailId=");
            sb.append(num2);
            sb.append(", comment=");
            rr4.B(sb, str2, ", contentPrivacy=", str3, ", createdAt=");
            rr4.B(sb, str4, ", dataUid=", str5, ", description=");
            rr4.B(sb, str6, ", descriptionLang=", str7, ", descriptionOriginal=");
            rr4.B(sb, str8, ", descriptionSource=", str9, ", difficulty=");
            sb.append(num3);
            sb.append(", hidden=");
            sb.append(bool);
            sb.append(", id=");
            sb.append(l);
            sb.append(", infoAttributes=");
            sb.append(list);
            sb.append(", location=");
            sb.append(bVar);
            sb.append(", mapPhotos=");
            sb.append(list2);
            sb.append(", metadata=");
            sb.append(cVar);
            sb.append(", name=");
            sb.append(str10);
            sb.append(", obstacles=");
            sb.append(list3);
            sb.append(", originalAtMapId=");
            sb.append(num4);
            sb.append(", photoCount=");
            phd.n(sb, d2, ", popularity=", d3, ", presentationType=");
            sb.append(str11);
            sb.append(", isPrivate=");
            sb.append(bool2);
            sb.append(", profilePhotoId=");
            phd.n(sb, d4, ", rating=", d5, ", ratingAttributes=");
            rr4.C(sb, list4, ", routes=", list5, ", slug=");
            sb.append(str12);
            sb.append(", splits=");
            sb.append(obj);
            sb.append(", summaryStats=");
            sb.append(eVar);
            sb.append(", timezone=");
            sb.append(str13);
            sb.append(", user=");
            sb.append(t620Var);
            sb.append(", waypoints=");
            sb.append(list6);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0003\u0005R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u0003\u0010\u000bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b\r\u0010\u000bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R\"\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010$\u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lec00$i;", "", "", "a", "Ljava/lang/Long;", "b", "()Ljava/lang/Long;", "id", "", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", LinkHeader.Parameters.Title, "c", "description", "photoHash", "e", "getTrailId", "trailId", "", "f", "Ljava/util/List;", "getTrailIds", "()Ljava/util/List;", "trailIds", "Lec00$i$a;", "g", "Lec00$i$a;", "getLocation", "()Lec00$i$a;", "location", "Lec00$i$b;", "h", "Lec00$i$b;", "getMetadata", "()Lec00$i$b;", "metadata", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class i {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("id")
        private final Long id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName(LinkHeader.Parameters.Title)
        private final String title;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("description")
        private final String description;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("photoHash")
        private final String photoHash;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @SerializedName("trailId")
        private final Long trailId;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @SerializedName("trailIds")
        private final List<Long> trailIds;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @SerializedName("location")
        private final a location;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @SerializedName("metadata")
        private final b metadata;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0006\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u001a"}, d2 = {"Lec00$i$a;", "", "", "a", "Ljava/lang/String;", "getPostalCode", "()Ljava/lang/String;", "postalCode", "b", "getCity", "city", "c", "getRegion", "region", DateTokenConverter.CONVERTER_KEY, "getCountry", AdRevenueScheme.COUNTRY, "", "e", "Ljava/lang/Double;", "getLatitude", "()Ljava/lang/Double;", "latitude", "f", "getLongitude", "longitude", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("postalCode")
            private final String postalCode;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("city")
            private final String city;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("region")
            private final String region;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @SerializedName(AdRevenueScheme.COUNTRY)
            private final String country;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @SerializedName("latitude")
            private final Double latitude;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            @SerializedName("longitude")
            private final Double longitude;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return Intrinsics.f(this.postalCode, aVar.postalCode) && Intrinsics.f(this.city, aVar.city) && Intrinsics.f(this.region, aVar.region) && Intrinsics.f(this.country, aVar.country) && Intrinsics.f(this.latitude, aVar.latitude) && Intrinsics.f(this.longitude, aVar.longitude);
            }

            public final int hashCode() {
                return ((((((((((this.postalCode == null ? 0 : this.postalCode.hashCode()) * 31) + (this.city == null ? 0 : this.city.hashCode())) * 31) + (this.region == null ? 0 : this.region.hashCode())) * 31) + (this.country == null ? 0 : this.country.hashCode())) * 31) + (this.latitude == null ? 0 : this.latitude.hashCode())) * 31) + (this.longitude != null ? this.longitude.hashCode() : 0);
            }

            public final String toString() {
                String str = this.postalCode;
                String str2 = this.city;
                String str3 = this.region;
                String str4 = this.country;
                Double d = this.latitude;
                Double d2 = this.longitude;
                StringBuilder sbW = rr4.w("Location(postalCode=", str, ", city=", str2, ", region=");
                rr4.B(sbW, str3, ", country=", str4, ", latitude=");
                sbW.append(d);
                sbW.append(", longitude=");
                sbW.append(d2);
                sbW.append(")");
                return sbW.toString();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\u000e"}, d2 = {"Lec00$i$b;", "", "", "a", "Ljava/lang/String;", "getCreated", "()Ljava/lang/String;", "created", "b", "getUpdated", "updated", "c", "getStatus", "status", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("created")
            private final String created;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("updated")
            private final String updated;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("status")
            private final String status;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.f(this.created, bVar.created) && Intrinsics.f(this.updated, bVar.updated) && Intrinsics.f(this.status, bVar.status);
            }

            public final int hashCode() {
                return ((((this.created == null ? 0 : this.created.hashCode()) * 31) + (this.updated == null ? 0 : this.updated.hashCode())) * 31) + (this.status != null ? this.status.hashCode() : 0);
            }

            public final String toString() {
                String str = this.created;
                String str2 = this.updated;
                return defpackage.u.p(rr4.w("Metadata(created=", str, ", updated=", str2, ", status="), this.status, ")");
            }
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Long getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPhotoHash() {
            return this.photoHash;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Intrinsics.f(this.id, iVar.id) && Intrinsics.f(this.title, iVar.title) && Intrinsics.f(this.description, iVar.description) && Intrinsics.f(this.photoHash, iVar.photoHash) && Intrinsics.f(this.trailId, iVar.trailId) && Intrinsics.f(this.trailIds, iVar.trailIds) && Intrinsics.f(this.location, iVar.location) && Intrinsics.f(this.metadata, iVar.metadata);
        }

        public final int hashCode() {
            return ((((((((((((((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + (this.description == null ? 0 : this.description.hashCode())) * 31) + (this.photoHash == null ? 0 : this.photoHash.hashCode())) * 31) + (this.trailId == null ? 0 : this.trailId.hashCode())) * 31) + (this.trailIds == null ? 0 : this.trailIds.hashCode())) * 31) + (this.location == null ? 0 : this.location.hashCode())) * 31) + (this.metadata != null ? this.metadata.hashCode() : 0);
        }

        public final String toString() {
            Long l = this.id;
            String str = this.title;
            String str2 = this.description;
            String str3 = this.photoHash;
            Long l2 = this.trailId;
            List<Long> list = this.trailIds;
            a aVar = this.location;
            b bVar = this.metadata;
            StringBuilder sbG = hza.g("DefaultPhoto(id=", l, ", title=", str, ", description=");
            rr4.B(sbG, str2, ", photoHash=", str3, ", trailId=");
            sbG.append(l2);
            sbG.append(", trailIds=");
            sbG.append(list);
            sbG.append(", location=");
            sbG.append(aVar);
            sbG.append(", metadata=");
            sbG.append(bVar);
            sbG.append(")");
            return sbG.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006¨\u0006\r"}, d2 = {"Lec00$j;", "", "", "a", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", LinkHeader.Parameters.Type, "b", "c", LinkHeader.Parameters.Title, "subtitle", "slug", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class j {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName(LinkHeader.Parameters.Type)
        private final String type;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName(LinkHeader.Parameters.Title)
        private final String title;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("subtitle")
        private final String subtitle;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("slug")
        private final String slug;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getSlug() {
            return this.slug;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getType() {
            return this.type;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return Intrinsics.f(this.type, jVar.type) && Intrinsics.f(this.title, jVar.title) && Intrinsics.f(this.subtitle, jVar.subtitle) && Intrinsics.f(this.slug, jVar.slug);
        }

        public final int hashCode() {
            return ((((((this.type == null ? 0 : this.type.hashCode()) * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + (this.subtitle == null ? 0 : this.subtitle.hashCode())) * 31) + (this.slug != null ? this.slug.hashCode() : 0);
        }

        public final String toString() {
            String str = this.type;
            String str2 = this.title;
            return rr4.r(rr4.w("Highlight(type=", str, ", title=", str2, ", subtitle="), this.subtitle, ", slug=", this.slug, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0003\u0010\u000bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0019\u001a\u0004\b\u0012\u0010\u001aR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u0015\u0010\u001a¨\u0006\u001d"}, d2 = {"Lec00$k;", "", "", "a", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "postalCode", "", "b", "Ljava/lang/Long;", "()Ljava/lang/Long;", "cityId", "c", "cityName", DateTokenConverter.CONVERTER_KEY, "h", "region", "e", IntegerTokenConverter.CONVERTER_KEY, "regionName", "f", "countryId", "countryName", "", "Ljava/lang/Double;", "()Ljava/lang/Double;", "latitude", "longitude", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class k {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("postalCode")
        private final String postalCode;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("city_id")
        private final Long cityId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("city")
        private final String cityName;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("region")
        private final String region;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @SerializedName("regionName")
        private final String regionName;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @SerializedName(AdRevenueScheme.COUNTRY)
        private final String countryId;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @SerializedName("country_name")
        private final String countryName;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @SerializedName("latitude")
        private final Double latitude;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @SerializedName("longitude")
        private final Double longitude;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Long getCityId() {
            return this.cityId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getCityName() {
            return this.cityName;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getCountryId() {
            return this.countryId;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getCountryName() {
            return this.countryName;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Double getLatitude() {
            return this.latitude;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return Intrinsics.f(this.postalCode, kVar.postalCode) && Intrinsics.f(this.cityId, kVar.cityId) && Intrinsics.f(this.cityName, kVar.cityName) && Intrinsics.f(this.region, kVar.region) && Intrinsics.f(this.regionName, kVar.regionName) && Intrinsics.f(this.countryId, kVar.countryId) && Intrinsics.f(this.countryName, kVar.countryName) && Intrinsics.f(this.latitude, kVar.latitude) && Intrinsics.f(this.longitude, kVar.longitude);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final Double getLongitude() {
            return this.longitude;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getPostalCode() {
            return this.postalCode;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getRegion() {
            return this.region;
        }

        public final int hashCode() {
            return ((((((((((((((((this.postalCode == null ? 0 : this.postalCode.hashCode()) * 31) + (this.cityId == null ? 0 : this.cityId.hashCode())) * 31) + (this.cityName == null ? 0 : this.cityName.hashCode())) * 31) + (this.region == null ? 0 : this.region.hashCode())) * 31) + (this.regionName == null ? 0 : this.regionName.hashCode())) * 31) + (this.countryId == null ? 0 : this.countryId.hashCode())) * 31) + (this.countryName == null ? 0 : this.countryName.hashCode())) * 31) + (this.latitude == null ? 0 : this.latitude.hashCode())) * 31) + (this.longitude != null ? this.longitude.hashCode() : 0);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getRegionName() {
            return this.regionName;
        }

        public final String toString() {
            String str = this.postalCode;
            Long l = this.cityId;
            String str2 = this.cityName;
            String str3 = this.region;
            String str4 = this.regionName;
            String str5 = this.countryId;
            String str6 = this.countryName;
            Double d = this.latitude;
            Double d2 = this.longitude;
            StringBuilder sbH = hza.h("Location(postalCode=", str, ", cityId=", l, ", cityName=");
            rr4.B(sbH, str2, ", region=", str3, ", regionName=");
            rr4.B(sbH, str4, ", countryId=", str5, ", countryName=");
            phd.o(sbH, str6, ", latitude=", d, ", longitude=");
            sbH.append(d2);
            sbH.append(")");
            return sbH.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u000b"}, d2 = {"Lec00$l;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "status", "created", "c", "updated", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class l {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("status")
        private final String status;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("created")
        private final String created;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("updated")
        private final String updated;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCreated() {
            return this.created;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getUpdated() {
            return this.updated;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return Intrinsics.f(this.status, lVar.status) && Intrinsics.f(this.created, lVar.created) && Intrinsics.f(this.updated, lVar.updated);
        }

        public final int hashCode() {
            return ((((this.status == null ? 0 : this.status.hashCode()) * 31) + (this.created == null ? 0 : this.created.hashCode())) * 31) + (this.updated != null ? this.updated.hashCode() : 0);
        }

        public final String toString() {
            String str = this.status;
            String str2 = this.created;
            return defpackage.u.p(rr4.w("Metadata(status=", str, ", created=", str2, ", updated="), this.updated, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0003\u0010\u0010¨\u0006\u0012"}, d2 = {"Lec00$m;", "", "", "a", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "totalActivities", "Lec00$x;", "b", "Lec00$x;", "()Lec00$x;", "range", "", "Lec00$w;", "Ljava/util/List;", "()Ljava/util/List;", "months", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("totalActivities")
        private final Integer totalActivities;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("range")
        private final x range;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("months")
        private final List<w> months;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final List getMonths() {
            return this.months;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final x getRange() {
            return this.range;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Integer getTotalActivities() {
            return this.totalActivities;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof m)) {
                return false;
            }
            m mVar = (m) obj;
            return Intrinsics.f(this.totalActivities, mVar.totalActivities) && Intrinsics.f(this.range, mVar.range) && Intrinsics.f(this.months, mVar.months);
        }

        public final int hashCode() {
            return ((((this.totalActivities == null ? 0 : this.totalActivities.hashCode()) * 31) + (this.range == null ? 0 : this.range.hashCode())) * 31) + (this.months != null ? this.months.hashCode() : 0);
        }

        public final String toString() {
            Integer num = this.totalActivities;
            x xVar = this.range;
            List<w> list = this.months;
            StringBuilder sb = new StringBuilder("Monthly(totalActivities=");
            sb.append(num);
            sb.append(", range=");
            sb.append(xVar);
            sb.append(", months=");
            return defpackage.u.l(")", sb, list);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b\b\u0010\u000b¨\u0006\u000e"}, d2 = {"Lec00$n;", "", "", "a", "J", "()J", "id", "", "b", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "slug", "name", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class n {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("id")
        private final long id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("slug")
        private final String slug;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("name")
        private final String name;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getSlug() {
            return this.slug;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof n)) {
                return false;
            }
            n nVar = (n) obj;
            return this.id == nVar.id && Intrinsics.f(this.slug, nVar.slug) && Intrinsics.f(this.name, nVar.name);
        }

        public final int hashCode() {
            return this.name.hashCode() + fbu.a(Long.hashCode(this.id) * 31, 31, this.slug);
        }

        public final String toString() {
            long j = this.id;
            String str = this.slug;
            return defpackage.u.q(rr4.s(j, "ParentTrail(id=", ", slug=", str), ", name=", this.name, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006¨\u0006\r"}, d2 = {"Lec00$o;", "", "", "a", "Ljava/lang/Boolean;", "c", "()Ljava/lang/Boolean;", "sights", "b", "months", "latest", DateTokenConverter.CONVERTER_KEY, "tour", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class o {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("sights")
        private final Boolean sights;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("months")
        private final Boolean months;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("latest")
        private final Boolean latest;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("tour")
        private final Boolean tour;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Boolean getLatest() {
            return this.latest;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Boolean getMonths() {
            return this.months;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Boolean getSights() {
            return this.sights;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Boolean getTour() {
            return this.tour;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof o)) {
                return false;
            }
            o oVar = (o) obj;
            return Intrinsics.f(this.sights, oVar.sights) && Intrinsics.f(this.months, oVar.months) && Intrinsics.f(this.latest, oVar.latest) && Intrinsics.f(this.tour, oVar.tour);
        }

        public final int hashCode() {
            return ((((((this.sights == null ? 0 : this.sights.hashCode()) * 31) + (this.months == null ? 0 : this.months.hashCode())) * 31) + (this.latest == null ? 0 : this.latest.hashCode())) * 31) + (this.tour != null ? this.tour.hashCode() : 0);
        }

        public final String toString() {
            return "PhotoGallerySectionPresence(sights=" + this.sights + ", months=" + this.months + ", latest=" + this.latest + ", tour=" + this.tour + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u0003\t\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\t\u0010\u0011R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u0013\u0010\fR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\n\u001a\u0004\b\u0016\u0010\fR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u001a\u001a\u0004\b\u000f\u0010\u001bR\u001c\u0010 \u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u001f\u0010\u001bR\u001c\u0010%\u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010&\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\n\u001a\u0004\b\u0003\u0010\fR\"\u0010-\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\"\u0010/\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010'8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010*\u001a\u0004\b)\u0010,¨\u00060"}, d2 = {"Lec00$p;", "", "", "a", "Ljava/lang/Long;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Long;", "id", "", "b", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "name", "Lec00$p$a;", "c", "Lec00$p$a;", "()Lec00$p$a;", "description", "h", "poiType", "e", IntegerTokenConverter.CONVERTER_KEY, "poiTypeLabel", "", "f", "Ljava/lang/Double;", "()Ljava/lang/Double;", "latitude", "longitude", "elevation", "j", "popularity", "Lec00$p$b;", "Lec00$p$b;", "k", "()Lec00$p$b;", "profilePhoto", "category", "", "Lec00$p$c;", "l", "Ljava/util/List;", "m", "()Ljava/util/List;", "trailsNearby", "Lbmt;", "relatedReviews", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class p {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("id")
        private final Long id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("name")
        private final String name;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("description")
        private final a description;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("poiType")
        private final String poiType;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @SerializedName("poiTypeLabel")
        private final String poiTypeLabel;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @SerializedName("latitude")
        private final Double latitude;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @SerializedName("longitude")
        private final Double longitude;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @SerializedName("elevation")
        private final Double elevation;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @SerializedName("popularity")
        private final Double popularity;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @SerializedName("profilePhoto")
        private final b profilePhoto;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @SerializedName("category")
        private final String category;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        @SerializedName("trailsNearby")
        private final List<c> trailsNearby;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        @SerializedName("relatedReviews")
        private final List<bmt> relatedReviews;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006¨\u0006\t"}, d2 = {"Lec00$p$a;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", ContentType.Text.TYPE, "attribution", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName(ContentType.Text.TYPE)
            private final String text;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("descriptionSourceUrl")
            private final String attribution;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getAttribution() {
                return this.attribution;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getText() {
                return this.text;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return Intrinsics.f(this.text, aVar.text) && Intrinsics.f(this.attribution, aVar.attribution);
            }

            public final int hashCode() {
                return ((this.text == null ? 0 : this.text.hashCode()) * 31) + (this.attribution != null ? this.attribution.hashCode() : 0);
            }

            public final String toString() {
                return defpackage.u.k("PoiDescriptionResponse(text=", this.text, ", attribution=", this.attribution, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u0003\u0010\u000b¨\u0006\u000e"}, d2 = {"Lec00$p$b;", "", "Lec00$p$b$a;", "a", "Lec00$p$b$a;", "c", "()Lec00$p$b$a;", "user", "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "createdAt", "attribution", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("user")
            private final a user;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("created_at")
            private final String createdAt;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("attribution")
            private final String attribution;

            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\n¨\u0006\u000f"}, d2 = {"Lec00$p$b$a;", "", "", "a", "Ljava/lang/Long;", "()Ljava/lang/Long;", "id", "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "name", "c", "getUuid", "uuid", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class a {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                @SerializedName("id")
                private final Long id;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                @SerializedName("name")
                private final String name;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                @SerializedName("uuid")
                private final String uuid;

                /* JADX INFO: renamed from: a, reason: from getter */
                public final Long getId() {
                    return this.id;
                }

                /* JADX INFO: renamed from: b, reason: from getter */
                public final String getName() {
                    return this.name;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof a)) {
                        return false;
                    }
                    a aVar = (a) obj;
                    return Intrinsics.f(this.id, aVar.id) && Intrinsics.f(this.name, aVar.name) && Intrinsics.f(this.uuid, aVar.uuid);
                }

                public final int hashCode() {
                    return ((((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.uuid != null ? this.uuid.hashCode() : 0);
                }

                public final String toString() {
                    Long l = this.id;
                    String str = this.name;
                    return defpackage.u.p(hza.g("PoiUserResponse(id=", l, ", name=", str, ", uuid="), this.uuid, ")");
                }
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getAttribution() {
                return this.attribution;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getCreatedAt() {
                return this.createdAt;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final a getUser() {
                return this.user;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.f(this.user, bVar.user) && Intrinsics.f(this.createdAt, bVar.createdAt) && Intrinsics.f(this.attribution, bVar.attribution);
            }

            public final int hashCode() {
                return ((((this.user == null ? 0 : this.user.hashCode()) * 31) + (this.createdAt == null ? 0 : this.createdAt.hashCode())) * 31) + (this.attribution != null ? this.attribution.hashCode() : 0);
            }

            public final String toString() {
                a aVar = this.user;
                String str = this.createdAt;
                String str2 = this.attribution;
                StringBuilder sb = new StringBuilder("PoiProfilePhotoResponse(user=");
                sb.append(aVar);
                sb.append(", createdAt=");
                sb.append(str);
                sb.append(", attribution=");
                return defpackage.u.p(sb, str2, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u000b\u0010\u0013R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0003\u0010\u0013¨\u0006\u0018"}, d2 = {"Lec00$p$c;", "", "", "a", "Ljava/lang/Long;", "b", "()Ljava/lang/Long;", "id", DateTokenConverter.CONVERTER_KEY, "mapId", "", "c", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "name", "", "Ljava/lang/Double;", "e", "()Ljava/lang/Double;", "rating", "length", "f", "difficulty", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("id")
            private final Long id;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("mapId")
            private final Long mapId;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("name")
            private final String name;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @SerializedName("rating")
            private final Double rating;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @SerializedName("length")
            private final Double length;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            @SerializedName("difficulty")
            private final Double difficulty;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Double getDifficulty() {
                return this.difficulty;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final Long getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final Double getLength() {
                return this.length;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final Long getMapId() {
                return this.mapId;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final Double getRating() {
                return this.rating;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return Intrinsics.f(this.id, cVar.id) && Intrinsics.f(this.mapId, cVar.mapId) && Intrinsics.f(this.name, cVar.name) && Intrinsics.f(this.rating, cVar.rating) && Intrinsics.f(this.length, cVar.length) && Intrinsics.f(this.difficulty, cVar.difficulty);
            }

            public final int hashCode() {
                return ((((((((((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.mapId == null ? 0 : this.mapId.hashCode())) * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.rating == null ? 0 : this.rating.hashCode())) * 31) + (this.length == null ? 0 : this.length.hashCode())) * 31) + (this.difficulty != null ? this.difficulty.hashCode() : 0);
            }

            public final String toString() {
                Long l = this.id;
                Long l2 = this.mapId;
                String str = this.name;
                Double d = this.rating;
                Double d2 = this.length;
                Double d3 = this.difficulty;
                StringBuilder sbD = phd.d("PoiTrailNearbyResponse(id=", l, ", mapId=", l2, ", name=");
                phd.o(sbD, str, ", rating=", d, ", length=");
                sbD.append(d2);
                sbD.append(", difficulty=");
                sbD.append(d3);
                sbD.append(")");
                return sbD.toString();
            }
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCategory() {
            return this.category;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final a getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Double getElevation() {
            return this.elevation;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Long getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Double getLatitude() {
            return this.latitude;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof p)) {
                return false;
            }
            p pVar = (p) obj;
            return Intrinsics.f(this.id, pVar.id) && Intrinsics.f(this.name, pVar.name) && Intrinsics.f(this.description, pVar.description) && Intrinsics.f(this.poiType, pVar.poiType) && Intrinsics.f(this.poiTypeLabel, pVar.poiTypeLabel) && Intrinsics.f(this.latitude, pVar.latitude) && Intrinsics.f(this.longitude, pVar.longitude) && Intrinsics.f(this.elevation, pVar.elevation) && Intrinsics.f(this.popularity, pVar.popularity) && Intrinsics.f(this.profilePhoto, pVar.profilePhoto) && Intrinsics.f(this.category, pVar.category) && Intrinsics.f(this.trailsNearby, pVar.trailsNearby) && Intrinsics.f(this.relatedReviews, pVar.relatedReviews);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final Double getLongitude() {
            return this.longitude;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getPoiType() {
            return this.poiType;
        }

        public final int hashCode() {
            return ((((((((((((((((((((((((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.description == null ? 0 : this.description.hashCode())) * 31) + (this.poiType == null ? 0 : this.poiType.hashCode())) * 31) + (this.poiTypeLabel == null ? 0 : this.poiTypeLabel.hashCode())) * 31) + (this.latitude == null ? 0 : this.latitude.hashCode())) * 31) + (this.longitude == null ? 0 : this.longitude.hashCode())) * 31) + (this.elevation == null ? 0 : this.elevation.hashCode())) * 31) + (this.popularity == null ? 0 : this.popularity.hashCode())) * 31) + (this.profilePhoto == null ? 0 : this.profilePhoto.hashCode())) * 31) + (this.category == null ? 0 : this.category.hashCode())) * 31) + (this.trailsNearby == null ? 0 : this.trailsNearby.hashCode())) * 31) + (this.relatedReviews != null ? this.relatedReviews.hashCode() : 0);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getPoiTypeLabel() {
            return this.poiTypeLabel;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final Double getPopularity() {
            return this.popularity;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final b getProfilePhoto() {
            return this.profilePhoto;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final List getRelatedReviews() {
            return this.relatedReviews;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final List getTrailsNearby() {
            return this.trailsNearby;
        }

        public final String toString() {
            Long l = this.id;
            String str = this.name;
            a aVar = this.description;
            String str2 = this.poiType;
            String str3 = this.poiTypeLabel;
            Double d = this.latitude;
            Double d2 = this.longitude;
            Double d3 = this.elevation;
            Double d4 = this.popularity;
            b bVar = this.profilePhoto;
            String str4 = this.category;
            List<c> list = this.trailsNearby;
            List<bmt> list2 = this.relatedReviews;
            StringBuilder sbG = hza.g("PoiResponse(id=", l, ", name=", str, ", description=");
            sbG.append(aVar);
            sbG.append(", poiType=");
            sbG.append(str2);
            sbG.append(", poiTypeLabel=");
            phd.o(sbG, str3, ", latitude=", d, ", longitude=");
            phd.n(sbG, d2, ", elevation=", d3, ", popularity=");
            sbG.append(d4);
            sbG.append(", profilePhoto=");
            sbG.append(bVar);
            sbG.append(", category=");
            yjx.w(sbG, str4, ", trailsNearby=", list, ", relatedReviews=");
            return defpackage.u.l(")", sbG, list2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006¨\u0006\b"}, d2 = {"Lec00$q;", "", "", "Lec00$p;", "a", "Ljava/util/List;", "()Ljava/util/List;", "results", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class q {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("results")
        private final List<p> results;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final List getResults() {
            return this.results;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof q) && Intrinsics.f(this.results, ((q) obj).results);
        }

        public final int hashCode() {
            if (this.results == null) {
                return 0;
            }
            return this.results.hashCode();
        }

        public final String toString() {
            return yjx.j("PointsOfInterestResponse(results=", ")", this.results);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006\"\u0004\b\u000f\u0010\bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u0011\u0010\bR$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006\"\u0004\b\u0013\u0010\b¨\u0006\u0015"}, d2 = {"Lec00$r;", "", "", "a", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "setOneStar", "(Ljava/lang/Integer;)V", "oneStar", "b", "e", "setTwoStar", "twoStar", DateTokenConverter.CONVERTER_KEY, "setThreeStar", "threeStar", "setFourStar", "fourStar", "setFiveStar", "fiveStar", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class r {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("1")
        private Integer oneStar = 0;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("2")
        private Integer twoStar = 0;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("3")
        private Integer threeStar = 0;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("4")
        private Integer fourStar = 0;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @SerializedName("5")
        private Integer fiveStar = 0;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Integer getFiveStar() {
            return this.fiveStar;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Integer getFourStar() {
            return this.fourStar;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Integer getOneStar() {
            return this.oneStar;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Integer getThreeStar() {
            return this.threeStar;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Integer getTwoStar() {
            return this.twoStar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof r)) {
                return false;
            }
            r rVar = (r) obj;
            return Intrinsics.f(this.oneStar, rVar.oneStar) && Intrinsics.f(this.twoStar, rVar.twoStar) && Intrinsics.f(this.threeStar, rVar.threeStar) && Intrinsics.f(this.fourStar, rVar.fourStar) && Intrinsics.f(this.fiveStar, rVar.fiveStar);
        }

        public final int hashCode() {
            return ((((((((this.oneStar == null ? 0 : this.oneStar.hashCode()) * 31) + (this.twoStar == null ? 0 : this.twoStar.hashCode())) * 31) + (this.threeStar == null ? 0 : this.threeStar.hashCode())) * 31) + (this.fourStar == null ? 0 : this.fourStar.hashCode())) * 31) + (this.fiveStar != null ? this.fiveStar.hashCode() : 0);
        }

        public final String toString() {
            Integer num = this.oneStar;
            Integer num2 = this.twoStar;
            Integer num3 = this.threeStar;
            Integer num4 = this.fourStar;
            Integer num5 = this.fiveStar;
            StringBuilder sb = new StringBuilder("RatingsBreakdown(oneStar=");
            sb.append(num);
            sb.append(", twoStar=");
            sb.append(num2);
            sb.append(", threeStar=");
            sh5.x(sb, num3, ", fourStar=", num4, ", fiveStar=");
            return jwo.l(sb, num5, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0005¨\u0006\n"}, d2 = {"Lec00$s;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "uid", "b", "getName", "name", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class s {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("uid")
        private final String uid;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("name")
        private final String name;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getUid() {
            return this.uid;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof s)) {
                return false;
            }
            s sVar = (s) obj;
            return Intrinsics.f(this.uid, sVar.uid) && Intrinsics.f(this.name, sVar.name);
        }

        public final int hashCode() {
            return ((this.uid == null ? 0 : this.uid.hashCode()) * 31) + (this.name != null ? this.name.hashCode() : 0);
        }

        public final String toString() {
            return defpackage.u.k("RouteType(uid=", this.uid, ", name=", this.name, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006¨\u0006\r"}, d2 = {"Lec00$t;", "", "", "a", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "reviewCount", "b", "photoCount", DateTokenConverter.CONVERTER_KEY, "trackCount", "completedCount", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class t {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("reviewCount")
        private final Integer reviewCount;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("photoCount")
        private final Integer photoCount;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("trackCount")
        private final Integer trackCount;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("completedCount")
        private final Integer completedCount;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Integer getCompletedCount() {
            return this.completedCount;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Integer getPhotoCount() {
            return this.photoCount;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Integer getReviewCount() {
            return this.reviewCount;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Integer getTrackCount() {
            return this.trackCount;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof t)) {
                return false;
            }
            t tVar = (t) obj;
            return Intrinsics.f(this.reviewCount, tVar.reviewCount) && Intrinsics.f(this.photoCount, tVar.photoCount) && Intrinsics.f(this.trackCount, tVar.trackCount) && Intrinsics.f(this.completedCount, tVar.completedCount);
        }

        public final int hashCode() {
            return ((((((this.reviewCount == null ? 0 : this.reviewCount.hashCode()) * 31) + (this.photoCount == null ? 0 : this.photoCount.hashCode())) * 31) + (this.trackCount == null ? 0 : this.trackCount.hashCode())) * 31) + (this.completedCount != null ? this.completedCount.hashCode() : 0);
        }

        public final String toString() {
            return "TrailCounts(reviewCount=" + this.reviewCount + ", photoCount=" + this.photoCount + ", trackCount=" + this.trackCount + ", completedCount=" + this.completedCount + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0003\u0010\u0018¨\u0006\u001a"}, d2 = {"Lec00$u;", "", "", "a", "Ljava/lang/Double;", "f", "()Ljava/lang/Double;", "length", "b", "e", "elevationStart", "c", "elevationGain", DateTokenConverter.CONVERTER_KEY, "elevationMax", "durationMinutes", "", "Ljava/lang/String;", "getDurationFormatted", "()Ljava/lang/String;", "durationFormatted", "Lec00$u$a;", "g", "Lec00$u$a;", "()Lec00$u$a;", "averageTimeToComplete", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class u {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("length")
        private final Double length;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("elevationStart")
        private final Double elevationStart;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("elevationGain")
        private final Double elevationGain;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("elevationMax")
        private final Double elevationMax;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @SerializedName("durationMinutes")
        private final Double durationMinutes;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @SerializedName("durationFormatted")
        private final String durationFormatted;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @SerializedName("averageTimeToComplete")
        private final a averageTimeToComplete;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006¨\u0006\t"}, d2 = {"Lec00$u$a;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "value", "unit", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("value")
            private final String value;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("unit")
            private final String unit;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getUnit() {
                return this.unit;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getValue() {
                return this.value;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return Intrinsics.f(this.value, aVar.value) && Intrinsics.f(this.unit, aVar.unit);
            }

            public final int hashCode() {
                return ((this.value == null ? 0 : this.value.hashCode()) * 31) + (this.unit != null ? this.unit.hashCode() : 0);
            }

            public final String toString() {
                return defpackage.u.k("AverageTimeToComplete(value=", this.value, ", unit=", this.unit, ")");
            }
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getAverageTimeToComplete() {
            return this.averageTimeToComplete;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Double getDurationMinutes() {
            return this.durationMinutes;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Double getElevationGain() {
            return this.elevationGain;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Double getElevationMax() {
            return this.elevationMax;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Double getElevationStart() {
            return this.elevationStart;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof u)) {
                return false;
            }
            u uVar = (u) obj;
            return Intrinsics.f(this.length, uVar.length) && Intrinsics.f(this.elevationStart, uVar.elevationStart) && Intrinsics.f(this.elevationGain, uVar.elevationGain) && Intrinsics.f(this.elevationMax, uVar.elevationMax) && Intrinsics.f(this.durationMinutes, uVar.durationMinutes) && Intrinsics.f(this.durationFormatted, uVar.durationFormatted) && Intrinsics.f(this.averageTimeToComplete, uVar.averageTimeToComplete);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final Double getLength() {
            return this.length;
        }

        public final int hashCode() {
            return ((((((((((((this.length == null ? 0 : this.length.hashCode()) * 31) + (this.elevationStart == null ? 0 : this.elevationStart.hashCode())) * 31) + (this.elevationGain == null ? 0 : this.elevationGain.hashCode())) * 31) + (this.elevationMax == null ? 0 : this.elevationMax.hashCode())) * 31) + (this.durationMinutes == null ? 0 : this.durationMinutes.hashCode())) * 31) + (this.durationFormatted == null ? 0 : this.durationFormatted.hashCode())) * 31) + (this.averageTimeToComplete != null ? this.averageTimeToComplete.hashCode() : 0);
        }

        public final String toString() {
            Double d = this.length;
            Double d2 = this.elevationStart;
            Double d3 = this.elevationGain;
            Double d4 = this.elevationMax;
            Double d5 = this.durationMinutes;
            String str = this.durationFormatted;
            a aVar = this.averageTimeToComplete;
            StringBuilder sb = new StringBuilder("TrailGeoStats(length=");
            sb.append(d);
            sb.append(", elevationStart=");
            sb.append(d2);
            sb.append(", elevationGain=");
            phd.n(sb, d3, ", elevationMax=", d4, ", durationMinutes=");
            sb.append(d5);
            sb.append(", durationFormatted=");
            sb.append(str);
            sb.append(", averageTimeToComplete=");
            sb.append(aVar);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u000e\u0010\u0014¨\u0006\u0016"}, d2 = {"Lec00$v;", "", "", "", "a", "Ljava/util/List;", "()Ljava/util/List;", "busynessLabels", "Lec00$e;", "b", "Lec00$e;", "()Lec00$e;", "daily", "Lec00$m;", "c", "Lec00$m;", DateTokenConverter.CONVERTER_KEY, "()Lec00$m;", "monthly", "Ljava/lang/String;", "()Ljava/lang/String;", "footer", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class v {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("busynessLabels")
        private final List<String> busynessLabels;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("daily")
        private final e daily;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("monthly")
        private final m monthly;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("footer")
        private final String footer;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final List getBusynessLabels() {
            return this.busynessLabels;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final e getDaily() {
            return this.daily;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getFooter() {
            return this.footer;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final m getMonthly() {
            return this.monthly;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof v)) {
                return false;
            }
            v vVar = (v) obj;
            return Intrinsics.f(this.busynessLabels, vVar.busynessLabels) && Intrinsics.f(this.daily, vVar.daily) && Intrinsics.f(this.monthly, vVar.monthly) && Intrinsics.f(this.footer, vVar.footer);
        }

        public final int hashCode() {
            return ((((((this.busynessLabels == null ? 0 : this.busynessLabels.hashCode()) * 31) + (this.daily == null ? 0 : this.daily.hashCode())) * 31) + (this.monthly == null ? 0 : this.monthly.hashCode())) * 31) + (this.footer != null ? this.footer.hashCode() : 0);
        }

        public final String toString() {
            return "Visitations(busynessLabels=" + this.busynessLabels + ", daily=" + this.daily + ", monthly=" + this.monthly + ", footer=" + this.footer + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000e\u001a\u0004\b\u0003\u0010\u000f¨\u0006\u0011"}, d2 = {"Lec00$w;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "token", "", "Ljava/lang/Double;", "c", "()Ljava/lang/Double;", "value", "", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "busynessLabelIndex", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class w {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("token")
        private final String token;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("value")
        private final Double value;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("busynessLabelIndex")
        private final Integer busynessLabelIndex;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Integer getBusynessLabelIndex() {
            return this.busynessLabelIndex;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Double getValue() {
            return this.value;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof w)) {
                return false;
            }
            w wVar = (w) obj;
            return Intrinsics.f(this.token, wVar.token) && Intrinsics.f(this.value, wVar.value) && Intrinsics.f(this.busynessLabelIndex, wVar.busynessLabelIndex);
        }

        public final int hashCode() {
            return ((((this.token == null ? 0 : this.token.hashCode()) * 31) + (this.value == null ? 0 : this.value.hashCode())) * 31) + (this.busynessLabelIndex != null ? this.busynessLabelIndex.hashCode() : 0);
        }

        public final String toString() {
            String str = this.token;
            Double d = this.value;
            Integer num = this.busynessLabelIndex;
            StringBuilder sb = new StringBuilder("VisitationsChartItem(token=");
            sb.append(str);
            sb.append(", value=");
            sb.append(d);
            sb.append(", busynessLabelIndex=");
            return jwo.l(sb, num, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006¨\u0006\t"}, d2 = {"Lec00$x;", "", "", "a", "Ljava/lang/Double;", "b", "()Ljava/lang/Double;", "min", "max", "QazaqTour.infra:infra-network-service-trail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class x {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("min")
        private final Double min;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("max")
        private final Double max;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Double getMax() {
            return this.max;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Double getMin() {
            return this.min;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof x)) {
                return false;
            }
            x xVar = (x) obj;
            return Intrinsics.f(this.min, xVar.min) && Intrinsics.f(this.max, xVar.max);
        }

        public final int hashCode() {
            return ((this.min == null ? 0 : this.min.hashCode()) * 31) + (this.max != null ? this.max.hashCode() : 0);
        }

        public final String toString() {
            return "VisitationsRange(min=" + this.min + ", max=" + this.max + ")";
        }
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final q getPointsOfInterestResponse() {
        return this.pointsOfInterestResponse;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final Double getPopularity() {
        return this.popularity;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final r getRatingsBreakdown() {
        return this.ratingsBreakdown;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final List getReviews() {
        return this.reviews;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final s getRouteType() {
        return this.routeType;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final String getSlug() {
        return this.slug;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final String getTips() {
        return this.tips;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final t getTrailCounts() {
        return this.trailCounts;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final u getTrailGeoStats() {
        return this.trailGeoStats;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final long getVerifiedMapId() {
        return this.verifiedMapId;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final v getVisitations() {
        return this.visitations;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAccessibilityPlainText() {
        return this.accessibilityPlainText;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getAlerts() {
        return this.alerts;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final b getArea() {
        return this.area;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final c getAttributes() {
        return this.attributes;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Long getCanonicalId() {
        return this.canonicalId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ec00)) {
            return false;
        }
        ec00 ec00Var = (ec00) obj;
        return Intrinsics.f(this.alerts, ec00Var.alerts) && Intrinsics.f(this.area, ec00Var.area) && Intrinsics.f(this.attributes, ec00Var.attributes) && Intrinsics.f(this.avgRating, ec00Var.avgRating) && Intrinsics.f(this.defaultActivityStats, ec00Var.defaultActivityStats) && Intrinsics.f(this.defaultMap, ec00Var.defaultMap) && Intrinsics.f(this.defaultPhoto, ec00Var.defaultPhoto) && Intrinsics.f(this.hideReviewSummary, ec00Var.hideReviewSummary) && Intrinsics.f(this.canonicalId, ec00Var.canonicalId) && Intrinsics.f(this.location, ec00Var.location) && Intrinsics.f(this.metadata, ec00Var.metadata) && Intrinsics.f(this.name, ec00Var.name) && Intrinsics.f(this.nameSource, ec00Var.nameSource) && Intrinsics.f(this.nameWithoutTags, ec00Var.nameWithoutTags) && Intrinsics.f(this.overview, ec00Var.overview) && Intrinsics.f(this.overviewSource, ec00Var.overviewSource) && Intrinsics.f(this.photoGallerySectionPresence, ec00Var.photoGallerySectionPresence) && Intrinsics.f(this.popularity, ec00Var.popularity) && Intrinsics.f(this.groupedTags, ec00Var.groupedTags) && Intrinsics.f(this.trailGeoStats, ec00Var.trailGeoStats) && Intrinsics.f(this.ratingsBreakdown, ec00Var.ratingsBreakdown) && Intrinsics.f(this.routeType, ec00Var.routeType) && Intrinsics.f(this.slug, ec00Var.slug) && Intrinsics.f(this.source, ec00Var.source) && Intrinsics.f(this.trailCounts, ec00Var.trailCounts) && Intrinsics.f(this.trailVersionId, ec00Var.trailVersionId) && this.verifiedMapId == ec00Var.verifiedMapId && Intrinsics.f(this.description, ec00Var.description) && Intrinsics.f(this.descriptionHtml, ec00Var.descriptionHtml) && Intrinsics.f(this.descriptionLang, ec00Var.descriptionLang) && Intrinsics.f(this.gettingThere, ec00Var.gettingThere) && Intrinsics.f(this.gettingThereLang, ec00Var.gettingThereLang) && Intrinsics.f(this.parkingFacilities, ec00Var.parkingFacilities) && Intrinsics.f(this.parkingFacilitiesLang, ec00Var.parkingFacilitiesLang) && Intrinsics.f(this.contactInfo, ec00Var.contactInfo) && Intrinsics.f(this.contactInfoLang, ec00Var.contactInfoLang) && Intrinsics.f(this.tips, ec00Var.tips) && Intrinsics.f(this.accessibilityPlainText, ec00Var.accessibilityPlainText) && Intrinsics.f(this.keyPoints, ec00Var.keyPoints) && Intrinsics.f(this.descriptionWithoutAlerts, ec00Var.descriptionWithoutAlerts) && Intrinsics.f(this.descriptionSource, ec00Var.descriptionSource) && Intrinsics.f(this.helpfulReview, ec00Var.helpfulReview) && Intrinsics.f(this.reviews, ec00Var.reviews) && Intrinsics.f(this.pointsOfInterestResponse, ec00Var.pointsOfInterestResponse) && Intrinsics.f(this.lowCellService, ec00Var.lowCellService) && Intrinsics.f(this.hasVisitations, ec00Var.hasVisitations) && Intrinsics.f(this.visitations, ec00Var.visitations) && Intrinsics.f(this.parentTrails, ec00Var.parentTrails) && Intrinsics.f(this.childTrails, ec00Var.childTrails) && Intrinsics.f(this.highlights, ec00Var.highlights);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final List getChildTrails() {
        return this.childTrails;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getContactInfo() {
        return this.contactInfo;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final g getDefaultActivityStats() {
        return this.defaultActivityStats;
    }

    public final int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((((((((defpackage.u.b((((((((((((((((((((((((((((((((((((((((((((((((((((this.alerts == null ? 0 : this.alerts.hashCode()) * 31) + (this.area == null ? 0 : this.area.hashCode())) * 31) + (this.attributes == null ? 0 : this.attributes.hashCode())) * 31) + (this.avgRating == null ? 0 : this.avgRating.hashCode())) * 31) + (this.defaultActivityStats == null ? 0 : this.defaultActivityStats.hashCode())) * 31) + (this.defaultMap == null ? 0 : this.defaultMap.hashCode())) * 31) + (this.defaultPhoto == null ? 0 : this.defaultPhoto.hashCode())) * 31) + (this.hideReviewSummary == null ? 0 : this.hideReviewSummary.hashCode())) * 31) + (this.canonicalId == null ? 0 : this.canonicalId.hashCode())) * 31) + (this.location == null ? 0 : this.location.hashCode())) * 31) + (this.metadata == null ? 0 : this.metadata.hashCode())) * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.nameSource == null ? 0 : this.nameSource.hashCode())) * 31) + (this.nameWithoutTags == null ? 0 : this.nameWithoutTags.hashCode())) * 31) + (this.overview == null ? 0 : this.overview.hashCode())) * 31) + (this.overviewSource == null ? 0 : this.overviewSource.hashCode())) * 31) + (this.photoGallerySectionPresence == null ? 0 : this.photoGallerySectionPresence.hashCode())) * 31) + (this.popularity == null ? 0 : this.popularity.hashCode())) * 31) + (this.groupedTags == null ? 0 : this.groupedTags.hashCode())) * 31) + (this.trailGeoStats == null ? 0 : this.trailGeoStats.hashCode())) * 31) + (this.ratingsBreakdown == null ? 0 : this.ratingsBreakdown.hashCode())) * 31) + (this.routeType == null ? 0 : this.routeType.hashCode())) * 31) + (this.slug == null ? 0 : this.slug.hashCode())) * 31) + (this.source == null ? 0 : this.source.hashCode())) * 31) + (this.trailCounts == null ? 0 : this.trailCounts.hashCode())) * 31) + (this.trailVersionId == null ? 0 : this.trailVersionId.hashCode())) * 31, 31, this.verifiedMapId) + (this.description == null ? 0 : this.description.hashCode())) * 31) + (this.descriptionHtml == null ? 0 : this.descriptionHtml.hashCode())) * 31) + (this.descriptionLang == null ? 0 : this.descriptionLang.hashCode())) * 31) + (this.gettingThere == null ? 0 : this.gettingThere.hashCode())) * 31) + (this.gettingThereLang == null ? 0 : this.gettingThereLang.hashCode())) * 31) + (this.parkingFacilities == null ? 0 : this.parkingFacilities.hashCode())) * 31) + (this.parkingFacilitiesLang == null ? 0 : this.parkingFacilitiesLang.hashCode())) * 31) + (this.contactInfo == null ? 0 : this.contactInfo.hashCode())) * 31) + (this.contactInfoLang == null ? 0 : this.contactInfoLang.hashCode())) * 31) + (this.tips == null ? 0 : this.tips.hashCode())) * 31) + (this.accessibilityPlainText == null ? 0 : this.accessibilityPlainText.hashCode())) * 31) + (this.keyPoints == null ? 0 : this.keyPoints.hashCode())) * 31) + (this.descriptionWithoutAlerts == null ? 0 : this.descriptionWithoutAlerts.hashCode())) * 31) + (this.descriptionSource == null ? 0 : this.descriptionSource.hashCode())) * 31) + (this.helpfulReview == null ? 0 : this.helpfulReview.hashCode())) * 31) + (this.reviews == null ? 0 : this.reviews.hashCode())) * 31) + (this.pointsOfInterestResponse == null ? 0 : this.pointsOfInterestResponse.hashCode())) * 31) + (this.lowCellService == null ? 0 : this.lowCellService.hashCode())) * 31) + (this.hasVisitations == null ? 0 : this.hasVisitations.hashCode())) * 31) + (this.visitations == null ? 0 : this.visitations.hashCode())) * 31) + (this.parentTrails == null ? 0 : this.parentTrails.hashCode())) * 31) + (this.childTrails == null ? 0 : this.childTrails.hashCode())) * 31) + (this.highlights != null ? this.highlights.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final h getDefaultMap() {
        return this.defaultMap;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final i getDefaultPhoto() {
        return this.defaultPhoto;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getDescriptionHtml() {
        return this.descriptionHtml;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getDescriptionWithoutAlerts() {
        return this.descriptionWithoutAlerts;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getGettingThere() {
        return this.gettingThere;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Boolean getHasVisitations() {
        return this.hasVisitations;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final Boolean getHideReviewSummary() {
        return this.hideReviewSummary;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final List getHighlights() {
        return this.highlights;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final k getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final Boolean getLowCellService() {
        return this.lowCellService;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final l getMetadata() {
        return this.metadata;
    }

    public final String toString() {
        List<a> list = this.alerts;
        b bVar = this.area;
        c cVar = this.attributes;
        Double d2 = this.avgRating;
        g gVar = this.defaultActivityStats;
        h hVar = this.defaultMap;
        i iVar = this.defaultPhoto;
        Boolean bool = this.hideReviewSummary;
        Long l2 = this.canonicalId;
        k kVar = this.location;
        l lVar = this.metadata;
        String str = this.name;
        String str2 = this.nameSource;
        String str3 = this.nameWithoutTags;
        String str4 = this.overview;
        String str5 = this.overviewSource;
        o oVar = this.photoGallerySectionPresence;
        Double d3 = this.popularity;
        List<Object> list2 = this.groupedTags;
        u uVar = this.trailGeoStats;
        r rVar = this.ratingsBreakdown;
        s sVar = this.routeType;
        String str6 = this.slug;
        Integer num = this.source;
        t tVar = this.trailCounts;
        Long l3 = this.trailVersionId;
        long j2 = this.verifiedMapId;
        String str7 = this.description;
        String str8 = this.descriptionHtml;
        String str9 = this.descriptionLang;
        String str10 = this.gettingThere;
        String str11 = this.gettingThereLang;
        String str12 = this.parkingFacilities;
        String str13 = this.parkingFacilitiesLang;
        String str14 = this.contactInfo;
        String str15 = this.contactInfoLang;
        String str16 = this.tips;
        String str17 = this.accessibilityPlainText;
        String str18 = this.keyPoints;
        String str19 = this.descriptionWithoutAlerts;
        String str20 = this.descriptionSource;
        String str21 = this.helpfulReview;
        List<bmt> list3 = this.reviews;
        q qVar = this.pointsOfInterestResponse;
        Boolean bool2 = this.lowCellService;
        Boolean bool3 = this.hasVisitations;
        v vVar = this.visitations;
        List<n> list4 = this.parentTrails;
        List<d> list5 = this.childTrails;
        List<j> list6 = this.highlights;
        StringBuilder sb = new StringBuilder("TrailPageApiModel(alerts=");
        sb.append(list);
        sb.append(", area=");
        sb.append(bVar);
        sb.append(", attributes=");
        sb.append(cVar);
        sb.append(", avgRating=");
        sb.append(d2);
        sb.append(", defaultActivityStats=");
        sb.append(gVar);
        sb.append(", defaultMap=");
        sb.append(hVar);
        sb.append(", defaultPhoto=");
        sb.append(iVar);
        sb.append(", hideReviewSummary=");
        sb.append(bool);
        sb.append(", canonicalId=");
        sb.append(l2);
        sb.append(", location=");
        sb.append(kVar);
        sb.append(", metadata=");
        sb.append(lVar);
        sb.append(", name=");
        sb.append(str);
        sb.append(", nameSource=");
        rr4.B(sb, str2, ", nameWithoutTags=", str3, ", overview=");
        rr4.B(sb, str4, ", overviewSource=", str5, ", photoGallerySectionPresence=");
        sb.append(oVar);
        sb.append(", popularity=");
        sb.append(d3);
        sb.append(", groupedTags=");
        sb.append(list2);
        sb.append(", trailGeoStats=");
        sb.append(uVar);
        sb.append(", ratingsBreakdown=");
        sb.append(rVar);
        sb.append(", routeType=");
        sb.append(sVar);
        sb.append(", slug=");
        h18.u(sb, str6, ", source=", num, ", trailCounts=");
        sb.append(tVar);
        sb.append(", trailVersionId=");
        sb.append(l3);
        sb.append(", verifiedMapId=");
        jg3.j(j2, ", description=", str7, sb);
        rr4.B(sb, ", descriptionHtml=", str8, ", descriptionLang=", str9);
        rr4.B(sb, ", gettingThere=", str10, ", gettingThereLang=", str11);
        rr4.B(sb, ", parkingFacilities=", str12, ", parkingFacilitiesLang=", str13);
        rr4.B(sb, ", contactInfo=", str14, ", contactInfoLang=", str15);
        rr4.B(sb, ", tips=", str16, ", accessibilityPlainText=", str17);
        rr4.B(sb, ", keyPoints=", str18, ", descriptionWithoutAlerts=", str19);
        rr4.B(sb, ", descriptionSource=", str20, ", helpfulReview=", str21);
        sb.append(", reviews=");
        sb.append(list3);
        sb.append(", pointsOfInterestResponse=");
        sb.append(qVar);
        sb.append(", lowCellService=");
        sb.append(bool2);
        sb.append(", hasVisitations=");
        sb.append(bool3);
        sb.append(", visitations=");
        sb.append(vVar);
        sb.append(", parentTrails=");
        sb.append(list4);
        sb.append(", childTrails=");
        sb.append(list5);
        sb.append(", highlights=");
        sb.append(list6);
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final String getNameWithoutTags() {
        return this.nameWithoutTags;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final String getOverview() {
        return this.overview;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final List getParentTrails() {
        return this.parentTrails;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final String getParkingFacilities() {
        return this.parkingFacilities;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final o getPhotoGallerySectionPresence() {
        return this.photoGallerySectionPresence;
    }
}
