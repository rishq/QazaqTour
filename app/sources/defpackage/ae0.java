package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v106 ae0[], still in use, count: 1, list:
  (r0v106 ae0[]) from 0x06d8: CONSTRUCTOR (r0v106 ae0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:1753) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ae0 {
    Unknown("unknown"),
    ActivityDetails("activity details"),
    ActivityTabEventsView("activity tab events view"),
    AskAlltrails("ask alltrails"),
    AskAlltrailsResults("ask alltrails results"),
    CommunityTabFeedView("community tab feed view"),
    CommunityTabIndividualFirstPartyPostView("community tab individual first party post view"),
    CommunityTabIndividualThirdPartyPostView("community tab individual third party post view"),
    CommunityTabLocationFeedView("community tab location feed view"),
    CommunityTabMyPostsView("community tab my posts view"),
    CustomRouteDetails("custom route details"),
    CustomRouteSavedList("custom route saved list"),
    ExploreSideBar("explore side bar"),
    ExploreTabHomepageView("explore tab homepage view"),
    ExploreTabListView("explore tab list view"),
    ExploreTabListViewParkMode("explore tab list view park mode"),
    ExploreTabMapView("explore tab map view"),
    ExploreTabMapViewParkMode("explore tab map view park mode"),
    ExploreTabTrailDetailsView("explore tab trail details view"),
    FirstPartyActivitiesMapView("first party activities map view"),
    FirstPartyActivitiesView("first party activities view"),
    FirstPartyCompletedMapView("first party completed map view"),
    FirstPartyCompletedView("first party completed view"),
    FirstPartyMapsMapView("first party maps map view"),
    FirstPartyMapsView("first party maps view"),
    FirstPartyStatsHighlights("first party stats highlights"),
    FirstPartyStatsProgressGraph("first party stats progress graph"),
    FirstPartyStatsView("first party stats view"),
    FirstPartyStatsViewMapDetails("first party stats view map details"),
    ForYouPageListPage("for you page list page"),
    ForYouPageMainPage("for you page main page"),
    Guide("guide"),
    HighlightsCarousel("highlights carousel"),
    HikeEventDetails("hike event details"),
    ImmersiveSearch("immersive search"),
    InspirationalListPage("inspirational list page"),
    InvitesPage("invites page"),
    LiveShareTrackingPage("live share tracking page"),
    LocationPage("location page"),
    LocationPageList("location page list"),
    LocationPageMap("location page map"),
    MapDetails("map details"),
    MobileWebTrailDetailsCtaBar("mobile web trail details cta bar"),
    MultiDayRoutePageSegmentList("multi day route page segment list"),
    NavigatorRoutePickerLists("navigator route picker lists"),
    NavigatorRoutePickerNearbyTrails("navigator route picker nearby trails"),
    NearbyTrailCard("nearby trail card"),
    ObservationIdResultsPage("observation ID results page"),
    OfflineExplore("offline explore"),
    ParkPage("park page"),
    ParksPageGallery("parks page gallery"),
    ParksPagePopularTrails("parks page popular trails"),
    PhotoStory("photo story"),
    PoiPage("poi page"),
    PressPage("press page"),
    PressPageList("press page list"),
    PressPageMap("press page map"),
    ProfilePage("profile page"),
    ProgressBarGraph("progress bar graph"),
    RecentlyViewedCard("recently viewed card"),
    RecommendedCard("recommended card"),
    SavedTabActivitiesMapView("saved tab activities map view"),
    SavedTabActivitiesView("saved tab activities view"),
    SavedTabAreasListView("saved tab areas list view"),
    SavedTabAreasMapView("saved tab areas map view"),
    SavedTabCompletedMapView("saved tab completed map view"),
    SavedTabCompletedView("saved tab completed view"),
    SavedTabCustomMapsMapView("saved tab custom maps map view"),
    SavedTabCustomMapsView("saved tab custom maps view"),
    SavedTabDownloadsMapView("saved tab downloads map view"),
    SavedTabDownloadsView("saved tab downloads view"),
    SavedTabInvitesView("saved tab invites view"),
    SavedTabListProgressTracker("saved tab list progress tracker"),
    SavedTabListsMapView("saved tab lists map view"),
    SavedTabListsView("saved tab lists view"),
    SavedTabParksListsView("saved tab parks lists view"),
    SavedTabParksMapView("saved tab parks map view"),
    SavedTabRecentlyViewedList("saved tab recently viewed list"),
    SearchResult("search result"),
    SponsoredListPageExploreMore("sponsored list page explore more"),
    SponsoredListPageMap("sponsored list page map"),
    SponsoredListPageTrailList("sponsored list page trail list"),
    ThirdPartyActivitiesMapView("third party activities map view"),
    ThirdPartyActivitiesView("third party activities view"),
    ThirdPartyCompletedMapView("third party completed map view"),
    ThirdPartyCompletedView("third party completed view"),
    ThirdPartyListsMapView("third party lists map view"),
    ThirdPartyListsView("third party lists view"),
    ThirdPartyMapsMapView("third party maps map view"),
    ThirdPartyMapsView("third party maps view"),
    ThirdPartyProfilePosts("third party profile posts"),
    ThirdPartyStatsView("third party stats view"),
    TrailBanner("trail banner"),
    TrailDetailReviewShowActivity("trail detail review show activity"),
    TrailDetails("trail details"),
    TrailDetailsActivitiesView("trail details activities view"),
    TrailDetailsFloatingFooter("trail details floating footer"),
    TrailDetailsPartOfMultiDayRoute("trail details part of multi day route"),
    TripPlannerMap("trip planner map"),
    TripPlannerNonOwnerView("trip planner non-owner view"),
    TripPlannerTrailList("trip planner trail list"),
    WebExploreNavMenu("web explore nav menu"),
    WebHomePageSponsoredListCarousel("web home page sponsored list carousel"),
    WebHomepageButtonGroupBelowSearchBar("web homepage button group below search bar"),
    WebHomepageRiver("web homepage river"),
    WebTrailPageTopModule("web trail page top module");

    public static final zd0 Companion = new zd0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new ae0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0});
    }

    public ae0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final ae0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (ae0 ae0Var : values()) {
                if (Intrinsics.f(ae0Var.getAnalyticsValue(), str)) {
                    if (ae0Var == null) {
                        return Unknown;
                    }
                    return ae0Var;
                }
            }
            ae0Var = null;
            if (ae0Var == null) {
                return Unknown;
            }
            return ae0Var;
        }
    }

    public static ae0 valueOf(String str) {
        return (ae0) Enum.valueOf(ae0.class, str);
    }

    public static ae0[] values() {
        return (ae0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
