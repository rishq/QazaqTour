package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v48 ys0[], still in use, count: 1, list:
  (r0v48 ys0[]) from 0x02fd: CONSTRUCTOR (r0v48 ys0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:766) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ys0 {
    Unknown("unknown"),
    TrailActivityCard("TrailActivityCard"),
    Activity(ggz.ACTIVITY),
    ActivityElevationGraph("activity elevation graph"),
    ActivityFallStats("activity fall stats"),
    ActivityPolyline("activity polyline"),
    ActivityPolylineAndStats("activity polyline and stats"),
    ActivitySplits("activity splits"),
    ActivityStats("activity stats"),
    activityPhotoAndStats("activityPhotoAndStats"),
    activityStaticMapAndStats("activityStaticMapAndStats"),
    Challenge("challenge"),
    Event("event"),
    FeaturedActivityView("featured activity view"),
    Guide("guide"),
    GuideIndex("guide index"),
    HikeEvent("hike event"),
    InspirationalList("inspirational list"),
    List("list"),
    LocationPage("location page"),
    Map(b40.PRESENTATION_TYPE_MAP),
    MapDetailsOverflow("map details overflow"),
    nationalParkStampCollectiveCollage("nationalParkStampCollectiveCollage"),
    nationalParkStampCollectiveCollageWithStats("nationalParkStampCollectiveCollageWithStats"),
    nationalParkStampCollectiveList("nationalParkStampCollectiveList"),
    nationalParkStampCollectiveListWithStats("nationalParkStampCollectiveListWithStats"),
    nationalParkStampIndividualBlank("nationalParkStampIndividualBlank"),
    nationalParkStampIndividualColor("nationalParkStampIndividualColor"),
    NewRecording("new_recording"),
    Park("park"),
    ParkPassport("park passport"),
    ParkStamp("park stamp"),
    PetAvatarStats("pet avatar stats"),
    PhotoGallery("photo gallery"),
    Profile("profile"),
    Recap("recap"),
    Recording("recording"),
    Referral("referral"),
    SponsoredList("sponsored list"),
    StatsAchievement("stats achievement"),
    StatsHighlight("stats highlight"),
    TagalongActivityDetails("tagalong activity details"),
    TagalongPostActivity("tagalong post-activity"),
    Trail("trail"),
    TrailCardAndPolylineAsset("trail card and polyline asset"),
    TrailCardOnGalleryGrid("trail card on gallery grid"),
    TrailCardTransparentAsset("trail card transparent asset"),
    TripPlanner("trip planner"),
    YearInReview("year in review");

    public static final xs0 Companion = new xs0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new ys0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0, r1, r0, r1, r2, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0});
    }

    public ys0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final ys0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (ys0 ys0Var : values()) {
                if (Intrinsics.f(ys0Var.getAnalyticsValue(), str)) {
                    if (ys0Var == null) {
                        return Unknown;
                    }
                    return ys0Var;
                }
            }
            ys0Var = null;
            if (ys0Var == null) {
                return Unknown;
            }
            return ys0Var;
        }
    }

    public static ys0 valueOf(String str) {
        return (ys0) Enum.valueOf(ys0.class, str);
    }

    public static ys0[] values() {
        return (ys0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
