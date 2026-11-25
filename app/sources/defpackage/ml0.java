package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v46 ml0[], still in use, count: 1, list:
  (r0v46 ml0[]) from 0x02dc: CONSTRUCTOR (r0v46 ml0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:733) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ml0 {
    Unknown("unknown"),
    ActivityEnds("activity ends"),
    ActivityStarts("activity starts"),
    AdminTrailheads("admin trailheads"),
    Airquality("airquality"),
    CommunityActivity("community activity"),
    CommunityWaypoints("community waypoints"),
    CustomBasemap("custom basemap"),
    CustomOverlay("custom overlay"),
    DisplayOriginalPolyline("display original polyline"),
    FallFoliage("fall foliage"),
    GroundConditions("ground conditions"),
    GroundReports("ground reports"),
    Heatmap("heatmap"),
    LastSavedRoute("last saved route"),
    LidarHillshade("lidar hillshade"),
    LightPollution("light_pollution"),
    MapsAll("maps all"),
    MostRecent50("most recent 50"),
    NearbyTrails("nearby_trails"),
    PendingTrails("pending trails"),
    PersonalHeatmap("personal heatmap"),
    PhotoHotspots("photo hotspots"),
    Photos("photos"),
    Photospots("photospots"),
    Pois("pois"),
    Pollen("pollen"),
    Polygons("polygons"),
    Precipitation("precipitation"),
    PrivateLands("private lands"),
    PublicLands("public lands"),
    RecordingsAll("recordings all"),
    RecordingsLast60Days("recordings last 60 days"),
    RecordingsPopular("recordings popular"),
    SlopeAngle("slope angle"),
    SnowDepth("snow-depth"),
    Surface("surface"),
    Temperature("temperature"),
    Topography("topography"),
    WaymarkedCycling("waymarked cycling"),
    WaymarkedHiking("waymarked hiking"),
    WaymarkedMountainBiking("waymarked mountain biking"),
    Waypoints("waypoints"),
    Weather("weather"),
    Wildfires("wildfires"),
    YourWaypoints("your waypoints");

    public static final ll0 Companion = new ll0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new ml0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0});
    }

    public ml0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final ml0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (ml0 ml0Var : values()) {
                if (Intrinsics.f(ml0Var.getAnalyticsValue(), str)) {
                    if (ml0Var == null) {
                        return Unknown;
                    }
                    return ml0Var;
                }
            }
            ml0Var = null;
            if (ml0Var == null) {
                return Unknown;
            }
            return ml0Var;
        }
    }

    public static ml0 valueOf(String str) {
        return (ml0) Enum.valueOf(ml0.class, str);
    }

    public static ml0[] values() {
        return (ml0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
