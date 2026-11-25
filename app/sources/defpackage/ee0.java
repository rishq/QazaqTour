package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v170 ee0[], still in use, count: 1, list:
  (r0v170 ee0[]) from 0x0b63: CONSTRUCTOR (r0v170 ee0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:2916) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ee0 {
    Unknown("unknown"),
    AddPhotoToTrail("Add Photo to Trail"),
    AddTrailToCompletedList("Add Trail to Completed List"),
    BannerOnExplore("Banner on Explore"),
    CellCoverageCallout("Cell Coverage Callout"),
    CompleteAuthentication("Complete Authentication"),
    CopyList("Copy List"),
    CreateList("Create List"),
    CreateMap("Create Map"),
    CustomRouteCardDownloadMap("Custom Route Card Download Map"),
    CustomRouteCardEditRoute("Custom Route Card Edit Route"),
    CustomRouteCardPhotoTour("Custom Route Card Photo Tour"),
    CustomRouteCardPreviewTrail("Custom Route Card Preview Trail"),
    CustomRouteDetailsPageDeepLink("Custom Route Details Page Deep Link"),
    CustomRouteDetailsPageMapCard("Custom Route Details Page Map Card"),
    CustomRouteDetailsPageNavigatorRouteOverview("Custom Route Details Page Navigator Route Overview"),
    CustomRouteDetailsPageSaveCustomRoute("Custom Route Details Page Save Custom Route"),
    DirectNav("Direct Nav"),
    DistanceAway("Distance Away"),
    DownloadAreaEmptyState("Download Area Empty State"),
    DownloadAreaMap("Download Area Map"),
    DownloadMapLayer("Download Map Layer"),
    DownloadTheRoute("Download the Route"),
    EditCalorieInfo("Edit Calorie Info"),
    EditContactsConnect("Edit Contacts Connect"),
    EditFacebookConnect("Edit Facebook Connect"),
    EditGarminConnect("Edit Garmin Connect"),
    EnableHealthIntegration("Enable Health Integration"),
    EnableLifeline("Enable Lifeline"),
    ExploreNullState("Explore Null State"),
    ExploreProBadge("Explore Pro Badge"),
    ExportMapFile("Export Map File"),
    Favorite("Favorite"),
    FeatureCardPreviewImage("Feature Card Preview Image"),
    FeatureCardTrailTour("Feature Card Trail Tour"),
    Flyover("Flyover"),
    FollowUser("Follow User"),
    ForceLoggedOut("Force Logged Out"),
    GalleryTour("Gallery Tour"),
    GalleryTourParks("Gallery Tour Parks"),
    GalleryTourTrailCard("Gallery Tour Trail Card"),
    GlobalNavMenu("Global Nav Menu"),
    Guide("Guide"),
    GuideIndex("Guide Index"),
    HitTheTrailCardDownloadMap("Hit the Trail Card Download Map"),
    HitTheTrailCardLiveShare("Hit the Trail Card Live Share"),
    HitTheTrailCardNavigate("Hit the Trail Card Navigate"),
    HitTheTrailCardOpenMap("Hit the Trail Card Open Map"),
    HitTheTrailCardOpenInApp("Hit the Trail Card Open in App"),
    HitTheTrailTrailPageHeaderButton("Hit the Trail Trail Page Header Button"),
    IgnMaps("IGN Maps"),
    ListDownloadButtonTapped("List Download Button Tapped"),
    LiveShare("Live Share"),
    LiveShareIntroScreen("Live Share Intro Screen"),
    LocationDirections("Location Directions"),
    LocationPageAppPromoModule("Location page app promo module"),
    LoggedOut("Logged Out"),
    MapViewDownloadCta("Map View Download CTA"),
    MemberDeals("Member Deals"),
    NavigateToFeature("Navigate to Feature"),
    NotificationSettingsLifelineReminders("Notification Settings Lifeline Reminders"),
    NotificationSettingsOffRouteAlerts("Notification Settings Off-Route Alerts"),
    ObservationIdCamera("Observation ID Camera"),
    ObservationIdLogbook("Observation ID Logbook"),
    OfflineExplore("Offline Explore"),
    OpenDeepLink("Open Deep Link"),
    PoiTrailDownload("POI Trail Download"),
    PoiTrailSave("POI Trail Save"),
    PoiFocusState("POI focus state"),
    PoiPageAppPromoModule("POI page app promo module"),
    ParkDownload("Park Download"),
    ParkPageAppPromoModule("Park page app promo module"),
    PeakAccess("Peak Access"),
    PermitReminder("Permit reminder"),
    PlanYourVisitShowMore("Plan Your Visit Show More"),
    PrintMap("Print Map"),
    ProFilters("Pro Filters"),
    RTTC("RTTC"),
    RestorePurchases("Restore Purchases"),
    ReturningUserPageView("Returning user page view"),
    ReviewTrail("Review Trail"),
    ReviewsPhotoTab("Reviews Photo Tab"),
    RichProfile("Rich Profile"),
    SaveFiltersTapped("Save Filters Tapped"),
    SaveRecordingAsMap("Save Recording As Map"),
    SaveTrail("Save Trail"),
    SaveTrailAsMap("Save Trail As Map"),
    SavedDownloadsNullStateGetProCta("Saved Downloads Null State Get Pro CTA"),
    SecondAppOpen("Second App Open"),
    SecondPageView("Second Page View"),
    SeeMoreActivities("See More Activities"),
    SeeMoreCompleted("See More Completed"),
    SeeMorePhotos("See More Photos"),
    SeeMoreReviews("See More Reviews"),
    SelectCommunityTab("Select Community Tab"),
    SelectHistoryTab("Select History Tab"),
    SelectMapLayer("Select Map Layer"),
    SelectMapOverlay("Select Map Overlay"),
    SelectPlanTab("Select Plan Tab"),
    SelectProfileTab("Select Profile Tab"),
    SelectRoute("Select Route"),
    SelectSavedTab("Select Saved Tab"),
    SendRoutesToCoros("Send Routes To Coros"),
    SendRoutesToGarmin("Send Routes To Garmin"),
    ShareList("Share List"),
    ShareLiveActivity("Share Live Activity"),
    ShareTrail("Share Trail"),
    StartRecording("Start Recording"),
    SuggestTrailEdit("Suggest Trail Edit"),
    SurfaceTypeShowOnMap("Surface Type Show on Map"),
    TapAdExplanation("Tap Ad Explanation"),
    TapMapDownloadNotification("Tap Map Download Notification"),
    TapProIndicator("Tap Pro Indicator"),
    TapProfileSocialConnections("Tap Profile Social Connections"),
    TapProfileUpgradeCta("Tap Profile Upgrade CTA"),
    TrailCardDownload("Trail Card Download"),
    TrailDetailDirections("Trail Detail Directions"),
    TrailDetailDownload("Trail Detail Download"),
    TrailDetailsWall3rdUniqueViewed("Trail Details Wall 3rd Unique Viewed"),
    UnauthenticatedUserAppOpen("Unauthenticated User App Open"),
    Upgrade("Upgrade"),
    ViewMapOnWatch("View Map on Watch"),
    ViewStaticMap("View Static Map"),
    ViewTrailPhotos("View Trail Photos"),
    WebPostSignup("Web Post Signup"),
    WrongTurnAlertBannerEnabled("Wrong Turn Alert Banner Enabled"),
    WrongTurnAlertNotificationsEnabled("Wrong Turn Alert Notifications Enabled"),
    AdvancedConditionsCustomRoutesCta("advanced conditions custom routes cta"),
    AdvancedConditionsLayerTapped("advanced conditions layer tapped"),
    AdvancedConditionsLayerTappedExploreMap("advanced conditions layer tapped explore map"),
    AdvancedConditionsPreviewEnded("advanced conditions preview ended"),
    AdvancedConditionsPreviewFromTrailPageEnded("advanced conditions preview from trail page ended"),
    AdvancedConditionsTrailPageCardTapped("advanced conditions trail page card tapped"),
    AdvancedCustomRouteBuilderToggle("advanced custom route builder toggle"),
    CommunityHeatmapsCustomRoutesCta("community heatmaps custom routes cta"),
    CommunityHeatmapsLayerTappedExploreMap("community heatmaps layer tapped explore map"),
    CommunityHeatmapsLayerTappedNavigatorMap("community heatmaps layer tapped navigator map"),
    CommunityHeatmapsLayerTappedTrailMap("community heatmaps layer tapped trail map"),
    CommunityHeatmapsPreviewEndedExploreMap("community heatmaps preview ended explore map"),
    CommunityHeatmapsPreviewEndedNavigatorMap("community heatmaps preview ended navigator map"),
    CommunityHeatmapsPreviewEndedTrailMap("community heatmaps preview ended trail map"),
    CreateInvite("create invite"),
    CustomRouteBuilderDropIn("custom route builder drop in"),
    CustomRouteBuilderSave("custom route builder save"),
    CustomRoutesExploreCtaTapped("custom routes explore cta tapped"),
    CustomRoutesFeatureCtaTapped("custom routes feature cta tapped"),
    CustomRoutesGlobalFooterTapped("custom routes global footer tapped"),
    CustomRoutesGlobalNavSavedTapped("custom routes global nav saved tapped"),
    CustomRoutesHomePageCtaTapped("custom routes home page cta tapped"),
    CustomRoutesIntroCtaTapped("custom routes intro cta tapped"),
    CustomRoutesNavigatorCtaTapped("custom routes navigator cta tapped"),
    CustomRoutesPreviewEnded("custom routes preview ended"),
    CustomRoutesSavedCtaTapped("custom routes saved cta tapped"),
    CustomRoutesTrailMapCtaTapped("custom routes trail map cta tapped"),
    CustomRoutesTrailPageCtaTapped("custom routes trail page cta tapped"),
    CustomRoutesTrailPageTooltipCtaTapped("custom routes trail page tooltip cta tapped"),
    FlexLandingPage("flex landing page"),
    GlobalNavInvitesTapped("global nav invites tapped"),
    GlobalNavListsTapped("global nav lists tapped"),
    ParkFocusState("park focus state"),
    RecentlyViewed("recently viewed"),
    RsvpToInvite("rsvp to invite"),
    ScrollAuth("scroll auth"),
    SmartDownloadsAppOpen("smart downloads app open"),
    SmartDownloadsLowBandwidthSliderVisual("smart downloads low bandwidth slider visual"),
    SmartDownloadsNearTrailhead("smart downloads near trailhead"),
    Tagalong("tagalong"),
    ThreeDMapsTapped("three d maps tapped"),
    TrailConditionsGroundConditionsUpsellCardTapped("trail conditions ground conditions upsell card tapped"),
    TrailConditionsMosquitoActivityUpsellCardTapped("trail conditions mosquito activity upsell card tapped"),
    TrailConditionsWeatherAlongTheTrailUpsellCardTapped("trail conditions weather along the trail upsell card tapped"),
    TrailDetailsInlineUpsellCarousel("trail details inline upsell carousel"),
    TripPlanner("trip planner"),
    TurnByTurnTapped("turn by turn tapped"),
    VisitationShowMore("visitation show more");

    public static final de0 Companion = new de0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new ee0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r2, r0, r1, r2, r0, r1, r0, r1, r0, r1, r2, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r2, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r2, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0});
    }

    public ee0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final ee0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (ee0 ee0Var : values()) {
                if (Intrinsics.f(ee0Var.getAnalyticsValue(), str)) {
                    if (ee0Var == null) {
                        return Unknown;
                    }
                    return ee0Var;
                }
            }
            ee0Var = null;
            if (ee0Var == null) {
                return Unknown;
            }
            return ee0Var;
        }
    }

    public static ee0 valueOf(String str) {
        return (ee0) Enum.valueOf(ee0.class, str);
    }

    public static ee0[] values() {
        return (ee0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
