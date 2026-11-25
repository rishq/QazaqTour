package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v29 ov0[], still in use, count: 1, list:
  (r0v29 ov0[]) from 0x01bb: CONSTRUCTOR (r0v29 ov0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:444) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes.dex */
public final class ov0 {
    Unknown("unknown"),
    PoiPage("POI page"),
    AskAlltrails("ask alltrails"),
    CommunityFeed("community feed"),
    CommunityMyPosts("community my posts"),
    ExploreListView("explore list view"),
    ExploreMapView("explore map view"),
    ExploreTab("explore tab"),
    ForYouPage("for you page"),
    HikeEvent("hike event"),
    InspirationalListPage("inspirational list page"),
    LiveShareTrackingPage("live share tracking page"),
    LocationPage("location page"),
    MultiDayRoutePage("multi day route page"),
    ObservationIdResultsPage("observation ID results page"),
    ParksPage("parks page"),
    PhotoStory("photo story"),
    PressPage("press page"),
    SavedActivities("saved activities"),
    SavedAreas("saved areas"),
    SavedCompleted("saved completed"),
    SavedDownloads("saved downloads"),
    SavedLists("saved lists"),
    SavedParks("saved parks"),
    SavedTab("saved tab"),
    Seo("seo"),
    SponsoredList("sponsored list"),
    TripPlanner("trip planner"),
    WebTrailPage("web trail page");

    public static final nv0 Companion = new nv0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new ov0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1});
    }

    public ov0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final ov0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (ov0 ov0Var : values()) {
                if (Intrinsics.f(ov0Var.getAnalyticsValue(), str)) {
                    if (ov0Var == null) {
                        return Unknown;
                    }
                    return ov0Var;
                }
            }
            ov0Var = null;
            if (ov0Var == null) {
                return Unknown;
            }
            return ov0Var;
        }
    }

    public static ov0 valueOf(String str) {
        return (ov0) Enum.valueOf(ov0.class, str);
    }

    public static ov0[] values() {
        return (ov0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
