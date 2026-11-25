package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v36 kl0[], still in use, count: 1, list:
  (r0v36 kl0[]) from 0x0232: CONSTRUCTOR (r0v36 kl0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:563) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class kl0 {
    Unknown("unknown"),
    Activity(ggz.ACTIVITY),
    AddCustomMap("add custom map"),
    AdvancedCustomRouteBuilder("advanced custom route builder"),
    AskQazaqTour("ask qazaqtour"),
    Community("community"),
    Contribute("contribute"),
    CustomRoute("custom route"),
    Explore("explore"),
    FoliageSplashMap("foliage splash map"),
    ForYouPage("for you page"),
    Geocontribute("geocontribute"),
    Guide("guide"),
    InspirationalListPage("inspirational list page"),
    LocationPage("location page"),
    Navigator("navigator"),
    OfflineExplore("offline explore"),
    ParkList("park list"),
    ParkPage("park page"),
    PhotoStory("photo story"),
    PressPage("press page"),
    SavedMap("saved map"),
    SavedTab("saved tab"),
    SavedTabAreasMapView("saved tab areas map view"),
    SeoPage("seo page"),
    Settings("settings"),
    SponsoredList("sponsored list"),
    Trail("trail"),
    TrailDetailsFloatingFooter("trail details floating footer"),
    TrailsManagePage("trails manage page"),
    TripPlanner("trip planner"),
    TripPlannerMap("trip planner map"),
    UserActivities("user activities"),
    UserLists("user lists"),
    UserMaps("user maps"),
    WebHomepage("web homepage");

    public static final jl0 Companion = new jl0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new kl0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0});
    }

    public kl0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final kl0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (kl0 kl0Var : values()) {
                if (Intrinsics.f(kl0Var.getAnalyticsValue(), str)) {
                    if (kl0Var == null) {
                        return Unknown;
                    }
                    return kl0Var;
                }
            }
            kl0Var = null;
            if (kl0Var == null) {
                return Unknown;
            }
            return kl0Var;
        }
    }

    public static kl0 valueOf(String str) {
        return (kl0) Enum.valueOf(kl0.class, str);
    }

    public static kl0[] values() {
        return (kl0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
