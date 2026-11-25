package defpackage;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.gson.annotations.SerializedName;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.interactions.standard.generated.StandardPoi;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0006\u0003\b\u001c\t\u0015\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010&\u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010)\u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010%R\"\u0010-\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\u001d\u001a\u0004\b,\u0010\u001fR\u001a\u00103\u001a\u00020.8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\"\u00107\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010\u001d\u001a\u0004\b6\u0010\u001fR\"\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b8\u0010\u001d\u001a\u0004\b9\u0010\u001fR\u001c\u0010@\u001a\u0004\u0018\u00010;8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001c\u0010C\u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bA\u0010#\u001a\u0004\bB\u0010%R\u001a\u0010H\u001a\u00020;8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001c\u0010N\u001a\u0004\u0018\u00010I8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u001c\u0010Q\u001a\u0004\u0018\u00010;8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bO\u0010=\u001a\u0004\bP\u0010?¨\u0006R"}, d2 = {"Lcrb;", "", "Lcrb$a;", "a", "Lcrb$a;", "getContext", "()Lcrb$a;", CoreConstants.CONTEXT_SCOPE_VALUE, "Ljrb;", "b", "Ljrb;", "getLocation", "()Ljrb;", "location", "Lenb;", "c", "Lenb;", "getFilters", "()Lenb;", "filters", "Lcrb$e;", DateTokenConverter.CONVERTER_KEY, "Lcrb$e;", "getSort", "()Lcrb$e;", "sort", "", "Lcrb$b;", "e", "Ljava/util/List;", "getRecordAttributesToRetrieve", "()Ljava/util/List;", "recordAttributesToRetrieve", "", "f", "Ljava/lang/Integer;", "getMaxDistanceMeters", "()Ljava/lang/Integer;", "maxDistanceMeters", "g", "getMinResults", "minResults", "Lgnb;", "h", "getRecordTypesToReturn", "recordTypesToReturn", "Lcrb$c;", IntegerTokenConverter.CONVERTER_KEY, "Lcrb$c;", "getRecordTypeLimits", "()Lcrb$c;", "recordTypeLimits", "Lcrb$d;", "j", "getResultsToInclude", "resultsToInclude", "k", "getAnalyticsTags", "analyticsTags", "", "l", "Ljava/lang/Boolean;", "getExpandSearch", "()Ljava/lang/Boolean;", "expandSearch", "m", "getLimit", MapboxMap.QFE_LIMIT, "n", "Z", "getIncludeTrailUgc", "()Z", "includeTrailUgc", "", "o", "Ljava/lang/String;", "getQuery", "()Ljava/lang/String;", "query", "p", "getNls", "nls", "AllTrails:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class crb {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName(CoreConstants.CONTEXT_SCOPE_VALUE)
    private final a context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("location")
    private final jrb location;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("filters")
    private final enb filters;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("sort")
    private final e sort;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("recordAttributesToRetrieve")
    private final List<b> recordAttributesToRetrieve;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @SerializedName("maxDistance")
    private final Integer maxDistanceMeters;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @SerializedName("minResults")
    private final Integer minResults;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @SerializedName("recordTypesToReturn")
    private final List<gnb> recordTypesToReturn;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @SerializedName("recordTypeLimits")
    private final c recordTypeLimits;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @SerializedName("resultsToInclude")
    private final List<d> resultsToInclude;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @SerializedName("analyticsTags")
    private final List<Object> analyticsTags;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @SerializedName("expandSearch")
    private final Boolean expandSearch;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @SerializedName(MapboxMap.QFE_LIMIT)
    private final Integer limit;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @SerializedName("includeTrailUgc")
    private final boolean includeTrailUgc;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @SerializedName("query")
    private final String query;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @SerializedName("nls")
    private final Boolean nls;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcrb$a;", "", "Lcrb$a$a;", "a", "Lcrb$a$a;", "getViewport", "()Lcrb$a$a;", "viewport", "Lfnb;", "b", "Lfnb;", "getUserLocation", "()Lfnb;", "userLocation", "AllTrails:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("viewport")
        private final C0044a viewport;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("userLocation")
        private final fnb userLocation;

        /* JADX INFO: renamed from: crb$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcrb$a$a;", "", "", "a", "I", "getWidth", "()I", "width", "b", "getHeight", "height", "AllTrails:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class C0044a {
            public static final C0044a c = new C0044a(0, 0);

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("width")
            private final int width;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("height")
            private final int height;

            public C0044a(int i, int i2) {
                this.width = i;
                this.height = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0044a)) {
                    return false;
                }
                C0044a c0044a = (C0044a) obj;
                return this.width == c0044a.width && this.height == c0044a.height;
            }

            public final int hashCode() {
                return Integer.hashCode(this.height) + (Integer.hashCode(this.width) * 31);
            }

            public final String toString() {
                return fbu.e(this.width, this.height, "Viewport(width=", ", height=", ")");
            }
        }

        public a(C0044a c0044a, fnb fnbVar) {
            this.viewport = c0044a;
            this.userLocation = fnbVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.viewport, aVar.viewport) && Intrinsics.f(this.userLocation, aVar.userLocation);
        }

        public final int hashCode() {
            return ((this.viewport == null ? 0 : this.viewport.hashCode()) * 31) + (this.userLocation != null ? this.userLocation.hashCode() : 0);
        }

        public final String toString() {
            return "ExploreSearchRequestContext(viewport=" + this.viewport + ", userLocation=" + this.userLocation + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b<\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<¨\u0006="}, d2 = {"Lcrb$b;", "", "Geoloc", "ClusterGeoloc", "Activities", "AreaId", "AreaName", "AreaType", "AssociatedAreaIds", "AvgRating", "BackgroundColor", "CityName", "CountryName", "CreatedAt", "DifficultyRating", "DurationMins", "DurationMinsHiking", "DurationMinsTrailRunning", "DurationMinsMountainBiking", "DurationMinsCycling", "ElevationGain", "ElevationMeters", "Exclude", "Features", "Filters", "Guides", "HasGuides", "Id", "IndexedAt", "IsClosed", "Lat", "Length", "LocationType", "Lng", "Name", "NumPhotos", "NumReviews", "ObjectId", "Overview", "PhotoUrl", "PoiCount", "Popularity", "RouteType", "TrailCount", "TrailIds", "Type", "VerifiedMapId", "ShortName", "Source", "Slug", "StateName", "Subtype", "LocationLabel", "TypeLabel", "BoundaryPath", "TrailsCount", "ParkDownload", "IsInteractive", "Description", "PhotosCount", "Polyline", "AllTrails:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class b {

        @SerializedName("activities")
        public static final b Activities;

        @SerializedName("area_id")
        public static final b AreaId;

        @SerializedName("area_name")
        public static final b AreaName;

        @SerializedName("area_type")
        public static final b AreaType;

        @SerializedName("associated_area_ids")
        public static final b AssociatedAreaIds;

        @SerializedName("avg_rating")
        public static final b AvgRating;

        @SerializedName("background_color")
        public static final b BackgroundColor;

        @SerializedName("boundary_path")
        public static final b BoundaryPath;

        @SerializedName("city_name")
        public static final b CityName;

        @SerializedName("_cluster_geoloc")
        public static final b ClusterGeoloc;

        @SerializedName("country_name")
        public static final b CountryName;

        @SerializedName("created_at")
        public static final b CreatedAt;

        @SerializedName("description")
        public static final b Description;

        @SerializedName("difficulty_rating")
        public static final b DifficultyRating;

        @SerializedName("duration_minutes")
        public static final b DurationMins;

        @SerializedName("duration_minutes_cycling")
        public static final b DurationMinsCycling;

        @SerializedName("duration_minutes_hiking")
        public static final b DurationMinsHiking;

        @SerializedName("duration_minutes_mountain_biking")
        public static final b DurationMinsMountainBiking;

        @SerializedName("duration_minutes_trail_running")
        public static final b DurationMinsTrailRunning;

        @SerializedName("elevation_gain")
        public static final b ElevationGain;

        @SerializedName("elevation_meters")
        public static final b ElevationMeters;

        @SerializedName("exclude")
        public static final b Exclude;

        @SerializedName("features")
        public static final b Features;

        @SerializedName("filters")
        public static final b Filters;

        @SerializedName("_geoloc")
        public static final b Geoloc;

        @SerializedName("guides")
        public static final b Guides;

        @SerializedName("has_guides")
        public static final b HasGuides;

        @SerializedName("ID")
        public static final b Id;

        @SerializedName("indexed_at")
        public static final b IndexedAt;

        @SerializedName("is_closed")
        public static final b IsClosed;

        @SerializedName("is_interactive")
        public static final b IsInteractive;

        @SerializedName("lat")
        public static final b Lat;

        @SerializedName("length")
        public static final b Length;

        @SerializedName("lng")
        public static final b Lng;

        @SerializedName("location_label")
        public static final b LocationLabel;

        @SerializedName("location_type")
        public static final b LocationType;

        @SerializedName("name")
        public static final b Name;

        @SerializedName("num_photos")
        public static final b NumPhotos;

        @SerializedName("num_reviews")
        public static final b NumReviews;

        @SerializedName("objectID")
        public static final b ObjectId;

        @SerializedName("overview")
        public static final b Overview;

        @SerializedName("park_download")
        public static final b ParkDownload;

        @SerializedName("photo_url")
        public static final b PhotoUrl;

        @SerializedName("photos_count")
        public static final b PhotosCount;

        @SerializedName("poi_count")
        public static final b PoiCount;

        @SerializedName("polyline")
        public static final b Polyline;

        @SerializedName("popularity")
        public static final b Popularity;

        @SerializedName("route_type")
        public static final b RouteType;

        @SerializedName("short_name")
        public static final b ShortName;

        @SerializedName("slug")
        public static final b Slug;

        @SerializedName("source")
        public static final b Source;

        @SerializedName("state_name")
        public static final b StateName;

        @SerializedName("subtype")
        public static final b Subtype;

        @SerializedName("trail_count")
        public static final b TrailCount;

        @SerializedName("trail_ids")
        public static final b TrailIds;

        @SerializedName("trails_count")
        public static final b TrailsCount;

        @SerializedName(LinkHeader.Parameters.Type)
        public static final b Type;

        @SerializedName("type_label")
        public static final b TypeLabel;

        @SerializedName("verified_map_id")
        public static final b VerifiedMapId;
        public static final /* synthetic */ b[] b;
        public static final /* synthetic */ yra c;

        static {
            b bVar = new b("Geoloc", 0);
            Geoloc = bVar;
            b bVar2 = new b("ClusterGeoloc", 1);
            ClusterGeoloc = bVar2;
            b bVar3 = new b("Activities", 2);
            Activities = bVar3;
            b bVar4 = new b("AreaId", 3);
            AreaId = bVar4;
            b bVar5 = new b("AreaName", 4);
            AreaName = bVar5;
            b bVar6 = new b("AreaType", 5);
            AreaType = bVar6;
            b bVar7 = new b("AssociatedAreaIds", 6);
            AssociatedAreaIds = bVar7;
            b bVar8 = new b("AvgRating", 7);
            AvgRating = bVar8;
            b bVar9 = new b("BackgroundColor", 8);
            BackgroundColor = bVar9;
            b bVar10 = new b("CityName", 9);
            CityName = bVar10;
            b bVar11 = new b("CountryName", 10);
            CountryName = bVar11;
            b bVar12 = new b("CreatedAt", 11);
            CreatedAt = bVar12;
            b bVar13 = new b("DifficultyRating", 12);
            DifficultyRating = bVar13;
            b bVar14 = new b("DurationMins", 13);
            DurationMins = bVar14;
            b bVar15 = new b("DurationMinsHiking", 14);
            DurationMinsHiking = bVar15;
            b bVar16 = new b("DurationMinsTrailRunning", 15);
            DurationMinsTrailRunning = bVar16;
            b bVar17 = new b("DurationMinsMountainBiking", 16);
            DurationMinsMountainBiking = bVar17;
            b bVar18 = new b("DurationMinsCycling", 17);
            DurationMinsCycling = bVar18;
            b bVar19 = new b("ElevationGain", 18);
            ElevationGain = bVar19;
            b bVar20 = new b("ElevationMeters", 19);
            ElevationMeters = bVar20;
            b bVar21 = new b("Exclude", 20);
            Exclude = bVar21;
            b bVar22 = new b("Features", 21);
            Features = bVar22;
            b bVar23 = new b("Filters", 22);
            Filters = bVar23;
            b bVar24 = new b("Guides", 23);
            Guides = bVar24;
            b bVar25 = new b("HasGuides", 24);
            HasGuides = bVar25;
            b bVar26 = new b("Id", 25);
            Id = bVar26;
            b bVar27 = new b("IndexedAt", 26);
            IndexedAt = bVar27;
            b bVar28 = new b("IsClosed", 27);
            IsClosed = bVar28;
            b bVar29 = new b("Lat", 28);
            Lat = bVar29;
            b bVar30 = new b("Length", 29);
            Length = bVar30;
            b bVar31 = new b("LocationType", 30);
            LocationType = bVar31;
            b bVar32 = new b("Lng", 31);
            Lng = bVar32;
            b bVar33 = new b("Name", 32);
            Name = bVar33;
            b bVar34 = new b("NumPhotos", 33);
            NumPhotos = bVar34;
            b bVar35 = new b("NumReviews", 34);
            NumReviews = bVar35;
            b bVar36 = new b("ObjectId", 35);
            ObjectId = bVar36;
            b bVar37 = new b("Overview", 36);
            Overview = bVar37;
            b bVar38 = new b("PhotoUrl", 37);
            PhotoUrl = bVar38;
            b bVar39 = new b("PoiCount", 38);
            PoiCount = bVar39;
            b bVar40 = new b("Popularity", 39);
            Popularity = bVar40;
            b bVar41 = new b("RouteType", 40);
            RouteType = bVar41;
            b bVar42 = new b("TrailCount", 41);
            TrailCount = bVar42;
            b bVar43 = new b("TrailIds", 42);
            TrailIds = bVar43;
            b bVar44 = new b("Type", 43);
            Type = bVar44;
            b bVar45 = new b("VerifiedMapId", 44);
            VerifiedMapId = bVar45;
            b bVar46 = new b("ShortName", 45);
            ShortName = bVar46;
            b bVar47 = new b("Source", 46);
            Source = bVar47;
            b bVar48 = new b("Slug", 47);
            Slug = bVar48;
            b bVar49 = new b("StateName", 48);
            StateName = bVar49;
            b bVar50 = new b("Subtype", 49);
            Subtype = bVar50;
            b bVar51 = new b("LocationLabel", 50);
            LocationLabel = bVar51;
            b bVar52 = new b("TypeLabel", 51);
            TypeLabel = bVar52;
            b bVar53 = new b("BoundaryPath", 52);
            BoundaryPath = bVar53;
            b bVar54 = new b("TrailsCount", 53);
            TrailsCount = bVar54;
            b bVar55 = new b("ParkDownload", 54);
            ParkDownload = bVar55;
            b bVar56 = new b("IsInteractive", 55);
            IsInteractive = bVar56;
            b bVar57 = new b("Description", 56);
            Description = bVar57;
            b bVar58 = new b("PhotosCount", 57);
            PhotosCount = bVar58;
            b bVar59 = new b("Polyline", 58);
            Polyline = bVar59;
            b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14, bVar15, bVar16, bVar17, bVar18, bVar19, bVar20, bVar21, bVar22, bVar23, bVar24, bVar25, bVar26, bVar27, bVar28, bVar29, bVar30, bVar31, bVar32, bVar33, bVar34, bVar35, bVar36, bVar37, bVar38, bVar39, bVar40, bVar41, bVar42, bVar43, bVar44, bVar45, bVar46, bVar47, bVar48, bVar49, bVar50, bVar51, bVar52, bVar53, bVar54, bVar55, bVar56, bVar57, bVar58, bVar59};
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

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcrb$c;", "", "", "a", "Ljava/lang/Integer;", "getTrail", "()Ljava/lang/Integer;", "trail", "b", "getArea", "area", "c", "getPoi", StandardPoi.FEATURESET_ID, "AllTrails:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("trail")
        private final Integer trail;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("area")
        private final Integer area;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName(StandardPoi.FEATURESET_ID)
        private final Integer poi;

        public c(Integer num, Integer num2, Integer num3) {
            this.trail = num;
            this.area = num2;
            this.poi = num3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.f(this.trail, cVar.trail) && Intrinsics.f(this.area, cVar.area) && Intrinsics.f(this.poi, cVar.poi);
        }

        public final int hashCode() {
            return ((((this.trail == null ? 0 : this.trail.hashCode()) * 31) + (this.area == null ? 0 : this.area.hashCode())) * 31) + (this.poi != null ? this.poi.hashCode() : 0);
        }

        public final String toString() {
            Integer num = this.trail;
            Integer num2 = this.area;
            Integer num3 = this.poi;
            StringBuilder sb = new StringBuilder("RecordTypeLimits(trail=");
            sb.append(num);
            sb.append(", area=");
            sb.append(num2);
            sb.append(", poi=");
            return jwo.l(sb, num3, ")");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcrb$d;", "", "SearchResults", "BoundingBox", "Summary", "PlaceGeometry", "Place", "SearchConfig", "AllTrails:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class d {

        @SerializedName("boundingBox")
        public static final d BoundingBox;

        @SerializedName("place")
        public static final d Place;

        @SerializedName("placeGeometry")
        public static final d PlaceGeometry;

        @SerializedName("searchConfig")
        public static final d SearchConfig;

        @SerializedName("searchResults")
        public static final d SearchResults;

        @SerializedName("summary")
        public static final d Summary;
        public static final /* synthetic */ d[] b;
        public static final /* synthetic */ yra c;

        static {
            d dVar = new d("SearchResults", 0);
            SearchResults = dVar;
            d dVar2 = new d("BoundingBox", 1);
            BoundingBox = dVar2;
            d dVar3 = new d("Summary", 2);
            Summary = dVar3;
            d dVar4 = new d("PlaceGeometry", 3);
            PlaceGeometry = dVar4;
            d dVar5 = new d("Place", 4);
            Place = dVar5;
            d dVar6 = new d("SearchConfig", 5);
            SearchConfig = dVar6;
            d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5, dVar6};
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

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcrb$e;", "", "BestMatch", "Closest", "MostPopular", "NewlyAdded", "PeakFinder", "Seasonal", "AllTrails:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class e {

        @SerializedName("best_match")
        public static final e BestMatch;

        @SerializedName("closest")
        public static final e Closest;

        @SerializedName("most_popular")
        public static final e MostPopular;

        @SerializedName("newly_added")
        public static final e NewlyAdded;

        @SerializedName("peak_finder")
        public static final e PeakFinder;

        @SerializedName("seasonal")
        public static final e Seasonal;
        public static final /* synthetic */ e[] b;
        public static final /* synthetic */ yra c;

        static {
            e eVar = new e("BestMatch", 0);
            BestMatch = eVar;
            e eVar2 = new e("Closest", 1);
            Closest = eVar2;
            e eVar3 = new e("MostPopular", 2);
            MostPopular = eVar3;
            e eVar4 = new e("NewlyAdded", 3);
            NewlyAdded = eVar4;
            e eVar5 = new e("PeakFinder", 4);
            PeakFinder = eVar5;
            e eVar6 = new e("Seasonal", 5);
            Seasonal = eVar6;
            e[] eVarArr = {eVar, eVar2, eVar3, eVar4, eVar5, eVar6};
            b = eVarArr;
            c = new yra(eVarArr);
        }

        public static wra getEntries() {
            return c;
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) b.clone();
        }
    }

    public crb(a aVar, jrb jrbVar, enb enbVar, e eVar, ArrayList arrayList, Integer num, Integer num2, List list, c cVar, List list2, ArrayList arrayList2, Boolean bool, Integer num3, boolean z, String str, Boolean bool2) {
        this.context = aVar;
        this.location = jrbVar;
        this.filters = enbVar;
        this.sort = eVar;
        this.recordAttributesToRetrieve = arrayList;
        this.maxDistanceMeters = num;
        this.minResults = num2;
        this.recordTypesToReturn = list;
        this.recordTypeLimits = cVar;
        this.resultsToInclude = list2;
        this.analyticsTags = arrayList2;
        this.expandSearch = bool;
        this.limit = num3;
        this.includeTrailUgc = z;
        this.query = str;
        this.nls = bool2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof crb)) {
            return false;
        }
        crb crbVar = (crb) obj;
        return Intrinsics.f(this.context, crbVar.context) && Intrinsics.f(this.location, crbVar.location) && Intrinsics.f(this.filters, crbVar.filters) && this.sort == crbVar.sort && Intrinsics.f(this.recordAttributesToRetrieve, crbVar.recordAttributesToRetrieve) && Intrinsics.f(this.maxDistanceMeters, crbVar.maxDistanceMeters) && Intrinsics.f(this.minResults, crbVar.minResults) && Intrinsics.f(this.recordTypesToReturn, crbVar.recordTypesToReturn) && Intrinsics.f(this.recordTypeLimits, crbVar.recordTypeLimits) && Intrinsics.f(this.resultsToInclude, crbVar.resultsToInclude) && Intrinsics.f(this.analyticsTags, crbVar.analyticsTags) && Intrinsics.f(this.expandSearch, crbVar.expandSearch) && Intrinsics.f(this.limit, crbVar.limit) && this.includeTrailUgc == crbVar.includeTrailUgc && Intrinsics.f(this.query, crbVar.query) && Intrinsics.f(this.nls, crbVar.nls);
    }

    public final int hashCode() {
        return ((jg3.b((((((((((this.recordTypeLimits.hashCode() + ((((((((((((((((this.context == null ? 0 : this.context.hashCode()) * 31) + (this.location == null ? 0 : this.location.hashCode())) * 31) + (this.filters == null ? 0 : this.filters.hashCode())) * 31) + (this.sort == null ? 0 : this.sort.hashCode())) * 31) + (this.recordAttributesToRetrieve == null ? 0 : this.recordAttributesToRetrieve.hashCode())) * 31) + (this.maxDistanceMeters == null ? 0 : this.maxDistanceMeters.hashCode())) * 31) + (this.minResults == null ? 0 : this.minResults.hashCode())) * 31) + (this.recordTypesToReturn == null ? 0 : this.recordTypesToReturn.hashCode())) * 31)) * 31) + (this.resultsToInclude == null ? 0 : this.resultsToInclude.hashCode())) * 31) + (this.analyticsTags == null ? 0 : this.analyticsTags.hashCode())) * 31) + (this.expandSearch == null ? 0 : this.expandSearch.hashCode())) * 31) + (this.limit == null ? 0 : this.limit.hashCode())) * 31, 31, this.includeTrailUgc) + (this.query == null ? 0 : this.query.hashCode())) * 31) + (this.nls != null ? this.nls.hashCode() : 0);
    }

    public final String toString() {
        return "ExploreSearchRequestApiModel(context=" + this.context + ", location=" + this.location + ", filters=" + this.filters + ", sort=" + this.sort + ", recordAttributesToRetrieve=" + this.recordAttributesToRetrieve + ", maxDistanceMeters=" + this.maxDistanceMeters + ", minResults=" + this.minResults + ", recordTypesToReturn=" + this.recordTypesToReturn + ", recordTypeLimits=" + this.recordTypeLimits + ", resultsToInclude=" + this.resultsToInclude + ", analyticsTags=" + this.analyticsTags + ", expandSearch=" + this.expandSearch + ", limit=" + this.limit + ", includeTrailUgc=" + this.includeTrailUgc + ", query=" + this.query + ", nls=" + this.nls + ")";
    }
}
