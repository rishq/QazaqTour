package defpackage;

import com.qazaqtour.qazaqtour.BasePhotoUploadFragment;
import com.qazaqtour.qazaqtour.StartActivity;
import com.qazaqtour.invalid.localmunity.activitytabs.ActivityTabsFragment;
import com.qazaqtour.invalid.localmunity.connections.connectionrequestspage.ConnectionRequestsFragment;
import com.qazaqtour.invalid.localmunity.connections.connectpage.ConnectionsFragment;
import com.qazaqtour.invalid.localmunity.connections.friendsuggestionspage.FriendSuggestionsFragment;
import com.qazaqtour.invalid.localmunity.connections.integrations.permission.ConnectPermissionPromptFragment;
import com.qazaqtour.invalid.localmunity.connections.integrations.suggestions.ConnectSuggestionsFragment;
import com.qazaqtour.invalid.localmunity.feed.community.PagedCommunityFeedFragment;
import com.qazaqtour.invalid.localmunity.feed.review.AddOrEditReviewBottomSheet;
import com.qazaqtour.invalid.localmunity.feed.singlepost.SingleCommunityFeedPostActivity;
import com.qazaqtour.invalid.localmunity.feedpages.CommunityFeedPagesFragment;
import com.qazaqtour.invalid.localmunity.localfeed.search.ui.LocalFeedSearchFragment;
import com.qazaqtour.invalid.localmunity.notifications.NotificationsInboxFragment;
import com.qazaqtour.invalid.localmunity.page.CommunityActivity;
import com.qazaqtour.invalid.localponent.ConfirmationDialogFragment;
import com.qazaqtour.invalid.localponent.ProgressDialogFragment;
import com.qazaqtour.qazaqtour.track.recorder.LiveShareNotificationService;
import com.qazaqtour.qazaqtour.track.service.TrackRecorderService;
import com.qazaqtour.qazaqtour.ui.FullscreenActivity;
import com.qazaqtour.qazaqtour.ui.activityMap.ActivityMapActivity;
import com.qazaqtour.qazaqtour.ui.ads.InterstitialAdActivity;
import com.qazaqtour.qazaqtour.ui.areas.AreaTrailListActivity;
import com.qazaqtour.qazaqtour.ui.authentication.AuthActivity;
import com.qazaqtour.qazaqtour.ui.authentication.authbottomsheet.AuthBottomSheetFragment;
import com.qazaqtour.qazaqtour.ui.connections.ConnectionsListFragment;
import com.qazaqtour.qazaqtour.ui.connections.ConnectionsListOverflowFragment;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import com.qazaqtour.qazaqtour.ui.contentlist.components.alertdialog.ListActionModalDialogFragment;
import com.qazaqtour.qazaqtour.ui.dialog.AttributeSelectionDialog;
import com.qazaqtour.qazaqtour.ui.dialog.ChoosePhotoTypeDialog;
import com.qazaqtour.qazaqtour.ui.dialog.ErrorDialog;
import com.qazaqtour.qazaqtour.ui.dialog.ItemSelectionDialog;
import com.qazaqtour.qazaqtour.ui.guides.GuideActivity;
import com.qazaqtour.qazaqtour.ui.guides.GuidesLandingPageActivity;
import com.qazaqtour.qazaqtour.ui.hiketogether.HikeTogetherEventActivity;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageActivity;
import com.qazaqtour.qazaqtour.ui.list.bottomsheet.SaveToListBottomSheetFragment;
import com.qazaqtour.qazaqtour.ui.list.createactivity.CreateListActivity;
import com.qazaqtour.qazaqtour.ui.map.EditWaypointActivity;
import com.qazaqtour.qazaqtour.ui.map.EditWaypointFragment;
import com.qazaqtour.qazaqtour.ui.map.TrackingSaveTrailSelectionListActivity;
import com.qazaqtour.qazaqtour.ui.map.layermenu.MapLayerMenuSheetFragment;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.gallery.GalleryPagerActivity;
import com.qazaqtour.qazaqtour.ui.map.util.MapPhotoUploadMenuFragment;
import com.qazaqtour.qazaqtour.ui.map.util.mapcontrols.MapControlsFragment;
import com.qazaqtour.qazaqtour.ui.memories.ShareMemoriesActivity;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorActivity;
import com.qazaqtour.qazaqtour.ui.observations.ObservationsActivity;
import com.qazaqtour.qazaqtour.ui.parkdownloadeducation.ParkDownloadEducationActivity;
import com.qazaqtour.qazaqtour.ui.parks.ParkActivity;
import com.qazaqtour.qazaqtour.ui.parks.ParkDetailsActivity;
import com.qazaqtour.qazaqtour.ui.passport.StampBookActivity;
import com.qazaqtour.qazaqtour.ui.photo.PhotoGalleryActivity;
import com.qazaqtour.qazaqtour.ui.photo.TrailPhotoEditActivity;
import com.qazaqtour.qazaqtour.ui.photo.TrailPhotoEditFragment;
import com.qazaqtour.qazaqtour.ui.record.telemetry.RecordingTelemetryFragment;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailActivity;
import com.qazaqtour.qazaqtour.ui.recordingdetail.edit.RecordingEditActivity;
import com.qazaqtour.qazaqtour.ui.recordingdetail.splits.SplitsBottomSheetFragment;
import com.qazaqtour.qazaqtour.ui.recordingshare.RecordingShareActivity;
import com.qazaqtour.qazaqtour.ui.referral.ReferralActivity;
import com.qazaqtour.qazaqtour.ui.report.issue.ReportIssueActivity;
import com.qazaqtour.qazaqtour.ui.reviews.RecentReviewsDialogFragment;
import com.qazaqtour.qazaqtour.ui.saved.SavedActivity;
import com.qazaqtour.qazaqtour.ui.settings.QazaqTourSettingsActivity;
import com.qazaqtour.qazaqtour.ui.settings.advanced.opensource.OpenSourceAttributionFragment;
import com.qazaqtour.qazaqtour.ui.settings.privacy.chooser.PrivacyPreferenceChooserBottomSheetFragment;
import com.qazaqtour.qazaqtour.ui.sharing.MapShareFragment;
import com.qazaqtour.qazaqtour.ui.sharing.ShareActivity;
import com.qazaqtour.qazaqtour.ui.trail.recordings.RecordingExtendedListActivity;
import com.qazaqtour.qazaqtour.ui.trail.reviews.TrailAddReviewActivity;
import com.qazaqtour.qazaqtour.ui.trail.reviews.TrailAddReviewFragment;
import com.qazaqtour.qazaqtour.ui.trail.reviews.TrailReviewEditBottomSheet;
import com.qazaqtour.qazaqtour.ui.user.CalorieInfoActivity;
import com.qazaqtour.qazaqtour.ui.user.CalorieInfoFragment;
import com.qazaqtour.qazaqtour.ui.user.contentlist.UserContentListActivity;
import com.qazaqtour.qazaqtour.ui.user.editprofile.EditProfileActivity;
import com.qazaqtour.qazaqtour.ui.user.profile.ProfileActivity;
import com.qazaqtour.qazaqtour.ui.user.stats.v2.UserStatsV2Activity;
import com.qazaqtour.qazaqtour.ui.util.LocationPromptFragment;
import com.qazaqtour.qazaqtour.ui.waypoints.bottomsheet.WaypointListBottomSheetFragment;
import com.qazaqtour.qazaqtour.util.debugdrawer.ToolboxActivity;
import com.qazaqtour.braze.QazaqTourBrazeMessagingService;
import com.qazaqtour.byot.ui.CustomRouteEditorActivity;
import com.qazaqtour.crop.recording.ui.CropRecordingActivity;
import com.qazaqtour.custom.route.details.ui.CustomRouteDetailsActivity;
import com.qazaqtour.feature.subscription.mgmt.ui.SubscriptionManagementActivity;
import com.qazaqtour.feature.sunset.UpgradeRequiredActivity;
import com.qazaqtour.feature.trip.assistant.ui.TripAssistantActivity;
import com.qazaqtour.growth.plus.upsell.ui.modular.ModularUpsellFragment;
import com.qazaqtour.growth.plus.upsell.ui.modular.ProUpgradeActivity;
import com.qazaqtour.infra.wear.datalayer.QazaqTourWearableListenerService;
import com.qazaqtour.inspiration.content.ui.InspirationalContentActivity;
import com.qazaqtour.map.data.service.MapLayerDownloadService;
import com.qazaqtour.navigator.liveshare.ui.LiveShareIntroScreen;
import com.qazaqtour.onboarding.ui.education.PlusEducationHubActivity;
import com.qazaqtour.onboarding.ui.welcome.PlusWelcomeActivity;
import com.qazaqtour.onboarding.ui.welcome.PlusWelcomeFragment;
import com.qazaqtour.outdoor.lens.ui.OutdoorLensActivity;
import com.qazaqtour.parks.download.alert.UiAlertParkDownloadStartedSnackbarFragment;
import com.qazaqtour.report.conditions.ui.ReportConditionsActivity;
import com.qazaqtour.shared.custom.route.gallery.ui.CustomRoutePhotoTourActivity;
import com.qazaqtour.shared.offline.ui.smartdownloads.SmartDownloadActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t38 implements p61 {
    public final dor A;
    public final dor B;
    public final kx7 C;
    public final dor D;
    public final kx7 E;
    public final kx7 F;
    public final dor G;
    public final dor H;
    public final dor I;
    public final kx7 J;
    public final kx7 K;
    public final dor L;
    public final kx7 M;
    public final kx7 N;
    public final kx7 O;
    public final kx7 P;
    public final kx7 Q;
    public final dor R;
    public final dor S;
    public final ypu b;
    public final sx5 c;
    public final ContentListFragment d;
    public final vo5 e;
    public final igu f;
    public final dbu g;
    public final wku h;
    public final pk5 i;
    public final p28 j;
    public final qy7 k;
    public final kx7 l;
    public final kx7 m;
    public final dor n;
    public final dor o;
    public final kx7 p;
    public final kx7 q;
    public final kx7 r;
    public final kx7 s;
    public final kx7 t;
    public final kx7 u;
    public final kx7 v;
    public final kx7 w;
    public final kx7 x;
    public final dor y;
    public final dor z;

    public t38(p28 p28Var, qy7 qy7Var, sx5 sx5Var, vo5 vo5Var, wku wkuVar, pk5 pk5Var, ypu ypuVar, igu iguVar, dbu dbuVar, ContentListFragment contentListFragment) {
        this.j = p28Var;
        this.k = qy7Var;
        this.b = ypuVar;
        this.c = sx5Var;
        this.d = contentListFragment;
        this.e = vo5Var;
        this.f = iguVar;
        this.g = dbuVar;
        this.h = wkuVar;
        this.i = pk5Var;
        this.l = new kx7(p28Var, qy7Var, this, 0, (byte) 27);
        byte b = 27;
        this.m = new kx7(p28Var, qy7Var, this, 1, b);
        this.n = gdw.a(new kx7(p28Var, qy7Var, this, 4, b));
        this.o = gdw.a(new kx7(p28Var, qy7Var, this, 3, b));
        this.p = new kx7(p28Var, qy7Var, this, 5, b);
        this.q = new kx7(p28Var, qy7Var, this, 6, b);
        this.r = new kx7(p28Var, qy7Var, this, 7, b);
        this.s = new kx7(p28Var, qy7Var, this, 8, b);
        this.t = new kx7(p28Var, qy7Var, this, 9, b);
        this.u = new kx7(p28Var, qy7Var, this, 11, b);
        this.v = new kx7(p28Var, qy7Var, this, 10, b);
        this.w = new kx7(p28Var, qy7Var, this, 12, b);
        this.x = new kx7(p28Var, qy7Var, this, 13, b);
        this.y = gdw.a(new kx7(p28Var, qy7Var, this, 15, b));
        this.z = gdw.a(p28Var.C9);
        this.A = gdw.a(new kx7(p28Var, qy7Var, this, 14, b));
        this.B = gdw.a(new kx7(p28Var, qy7Var, this, 16, b));
        this.C = new kx7(p28Var, qy7Var, this, 17, b);
        this.D = gdw.a(new kx7(p28Var, qy7Var, this, 18, b));
        this.E = new kx7(p28Var, qy7Var, this, 19, b);
        this.F = new kx7(p28Var, qy7Var, this, 20, b);
        this.G = gdw.a(new kx7(p28Var, qy7Var, this, 21, b));
        this.H = gdw.a(new kx7(p28Var, qy7Var, this, 22, b));
        this.I = gdw.a(new kx7(p28Var, qy7Var, this, 23, b));
        this.J = new kx7(p28Var, qy7Var, this, 2, b);
        this.K = new kx7(p28Var, qy7Var, this, 24, b);
        this.L = gdw.a(new kx7(p28Var, qy7Var, this, 25, b));
        this.M = new kx7(p28Var, qy7Var, this, 26, b);
        this.N = new kx7(p28Var, qy7Var, this, 27, b);
        this.O = new kx7(p28Var, qy7Var, this, 28, b);
        this.P = new kx7(p28Var, qy7Var, this, 29, b);
        this.Q = new kx7(p28Var, qy7Var, this, 30, b);
        this.R = gdw.a(new kx7(p28Var, qy7Var, this, 31, b));
        this.S = gdw.a(new kx7(p28Var, qy7Var, this, 32, b));
    }

    public final cu a() {
        p28 p28Var = this.j;
        return gzs.a(this.i, (hm2) p28Var.k3.get(), (mk1) this.k.I1.get(), (u8h) p28Var.p4.get());
    }

    public final iu b() {
        mk1 mk1Var = (mk1) this.k.I1.get();
        cu cuVarA = a();
        p28 p28Var = this.j;
        return gzs.b(this.i, mk1Var, cuVarA, new w9t(p28Var.f2(), p28Var.g2(), new swf((ti00) p28Var.r5.get())), k(), (to6) p28Var.L2.get(), (baw) p28Var.S8.get());
    }

    public final k3l c() {
        p28 p28Var = this.j;
        return new k3l(new iee((ozq) p28Var.u3.get()), (wde) p28Var.Wa.get(), p28Var.z(), (ao6) p28Var.ha.get(), (hz0) p28Var.T2.get(), (tfj) p28Var.D2.get());
    }

    public final lng d() {
        p28 p28Var = this.j;
        return new lng(new z340((cgn) p28Var.kb.get()), (v1k) p28Var.s5.get());
    }

    public final ftg e() {
        p28 p28Var = this.j;
        return new ftg(p28Var.i1(), (v1k) p28Var.s5.get(), p28Var.G(), p28Var.P(), c(), (mgm) p28Var.p8.get());
    }

    public final o38 f() {
        p28 p28Var = this.j;
        return new o38((jpi) p28Var.a6.get(), (sfk) p28Var.E5.get(), (v1k) p28Var.s5.get(), e(), (s9) p28Var.V2.get(), (ti00) p28Var.r5.get(), p28Var.c.b, (io6) p28Var.M2.get(), (ofy) p28Var.c3.get(), (igi) p28Var.lb.get(), (yif) p28Var.y7.get(), g(), (hz0) p28Var.T2.get(), p28Var.q0());
    }

    public final ige g() {
        p28 p28Var = this.j;
        return new ige(new czj((ozq) p28Var.u3.get()), (g830) this.A.get(), (baw) p28Var.S8.get(), (s0o) p28Var.N3.get());
    }

    public final k3l h() {
        p28 p28Var = this.j;
        ya30 ya30Var = (ya30) p28Var.Z4.get();
        zfk zfkVarM1 = p28Var.m1();
        ti00 ti00Var = (ti00) p28Var.r5.get();
        slw slwVar = (slw) p28Var.K7.get();
        io6 io6Var = (io6) p28Var.M2.get();
        io6 io6Var2 = (io6) p28Var.l3.get();
        q0b q0bVar = tvu.a;
        cn3.D(q0bVar);
        return new k3l(ya30Var, zfkVarM1, ti00Var, slwVar, io6Var, io6Var2, q0bVar);
    }

    public final ga6 i() {
        p28 p28Var = this.j;
        return new ga6((h2r) p28Var.s4.get(), (g4y) p28Var.I3.get(), new xg8((ozq) p28Var.u3.get()));
    }

    public final qzi j() {
        return e00.s(this.c, this.d, (u8h) this.j.p4.get());
    }

    public final w120 k() {
        p28 p28Var = this.j;
        return gzs.h(this.i, (o220) p28Var.da.get(), (p120) p28Var.h3.get());
    }

    @Override // defpackage.p61
    public final void t(Object obj) {
        ContentListFragment contentListFragment = (ContentListFragment) obj;
        pl1 pl1VarA = xfg.a(106);
        p28 p28Var = this.j;
        pl1VarA.g(ModularUpsellFragment.class, p28Var.N0);
        pl1VarA.g(ProUpgradeActivity.class, p28Var.O0);
        pl1VarA.g(z13.class, p28Var.P0);
        pl1VarA.g(v23.class, p28Var.Q0);
        pl1VarA.g(CalorieInfoActivity.class, p28Var.R0);
        pl1VarA.g(EditWaypointActivity.class, p28Var.S0);
        pl1VarA.g(ShareActivity.class, p28Var.T0);
        pl1VarA.g(StartActivity.class, p28Var.U0);
        pl1VarA.g(TrackingSaveTrailSelectionListActivity.class, p28Var.V0);
        pl1VarA.g(TrailAddReviewActivity.class, p28Var.W0);
        pl1VarA.g(TrailPhotoEditActivity.class, p28Var.X0);
        pl1VarA.g(PlusWelcomeActivity.class, p28Var.Y0);
        pl1VarA.g(FullscreenActivity.class, p28Var.Z0);
        pl1VarA.g(UpgradeRequiredActivity.class, p28Var.a1);
        pl1VarA.g(AreaTrailListActivity.class, p28Var.b1);
        pl1VarA.g(AuthActivity.class, p28Var.c1);
        pl1VarA.g(AuthBottomSheetFragment.class, p28Var.d1);
        pl1VarA.g(LiveShareNotificationService.class, p28Var.e1);
        pl1VarA.g(CommunityActivity.class, p28Var.f1);
        pl1VarA.g(CreateListActivity.class, p28Var.g1);
        pl1VarA.g(EditProfileActivity.class, p28Var.h1);
        pl1VarA.g(LocationPromptFragment.class, p28Var.i1);
        pl1VarA.g(AttributeSelectionDialog.class, p28Var.j1);
        pl1VarA.g(BasePhotoUploadFragment.class, p28Var.k1);
        pl1VarA.g(CalorieInfoFragment.class, p28Var.l1);
        pl1VarA.g(ChoosePhotoTypeDialog.class, p28Var.m1);
        pl1VarA.g(ConfirmationDialogFragment.class, p28Var.n1);
        pl1VarA.g(EditWaypointFragment.class, p28Var.o1);
        pl1VarA.g(ErrorDialog.class, p28Var.p1);
        pl1VarA.g(ItemSelectionDialog.class, p28Var.q1);
        pl1VarA.g(MapPhotoUploadMenuFragment.class, p28Var.r1);
        pl1VarA.g(MapShareFragment.class, p28Var.s1);
        pl1VarA.g(ProgressDialogFragment.class, p28Var.t1);
        pl1VarA.g(RecordingTelemetryFragment.class, p28Var.u1);
        pl1VarA.g(SplitsBottomSheetFragment.class, p28Var.v1);
        pl1VarA.g(TrailAddReviewFragment.class, p28Var.w1);
        pl1VarA.g(TrailPhotoEditFragment.class, p28Var.x1);
        pl1VarA.g(TrailReviewEditBottomSheet.class, p28Var.y1);
        pl1VarA.g(RecentReviewsDialogFragment.class, p28Var.z1);
        pl1VarA.g(UiAlertParkDownloadStartedSnackbarFragment.class, p28Var.A1);
        pl1VarA.g(GalleryPagerActivity.class, p28Var.B1);
        pl1VarA.g(GuideActivity.class, p28Var.C1);
        pl1VarA.g(GuidesLandingPageActivity.class, p28Var.D1);
        pl1VarA.g(HomepageActivity.class, p28Var.E1);
        pl1VarA.g(HikeTogetherEventActivity.class, p28Var.F1);
        pl1VarA.g(InterstitialAdActivity.class, p28Var.G1);
        pl1VarA.g(MapControlsFragment.class, p28Var.H1);
        pl1VarA.g(NavigatorActivity.class, p28Var.I1);
        pl1VarA.g(OpenSourceAttributionFragment.class, p28Var.J1);
        pl1VarA.g(ParkActivity.class, p28Var.K1);
        pl1VarA.g(ParkDetailsActivity.class, p28Var.L1);
        pl1VarA.g(ParkDownloadEducationActivity.class, p28Var.M1);
        pl1VarA.g(PlusEducationHubActivity.class, p28Var.N1);
        pl1VarA.g(PhotoGalleryActivity.class, p28Var.O1);
        pl1VarA.g(PrivacyPreferenceChooserBottomSheetFragment.class, p28Var.P1);
        pl1VarA.g(PlusWelcomeFragment.class, p28Var.Q1);
        pl1VarA.g(ProfileActivity.class, p28Var.R1);
        pl1VarA.g(RecordingDetailActivity.class, p28Var.S1);
        pl1VarA.g(RecordingEditActivity.class, p28Var.T1);
        pl1VarA.g(RecordingExtendedListActivity.class, p28Var.U1);
        pl1VarA.g(RecordingShareActivity.class, p28Var.V1);
        pl1VarA.g(ReferralActivity.class, p28Var.W1);
        pl1VarA.g(SavedActivity.class, p28Var.X1);
        pl1VarA.g(TrackRecorderService.class, p28Var.Y1);
        pl1VarA.g(MapLayerDownloadService.class, p28Var.Z1);
        pl1VarA.g(QazaqTourWearableListenerService.class, p28Var.a2);
        pl1VarA.g(QazaqTourBrazeMessagingService.class, p28Var.b2);
        pl1VarA.g(ShareMemoriesActivity.class, p28Var.c2);
        pl1VarA.g(QazaqTourSettingsActivity.class, p28Var.d2);
        pl1VarA.g(SingleCommunityFeedPostActivity.class, p28Var.e2);
        pl1VarA.g(StampBookActivity.class, p28Var.f2);
        pl1VarA.g(UserContentListActivity.class, p28Var.g2);
        pl1VarA.g(UserStatsV2Activity.class, p28Var.h2);
        pl1VarA.g(WaypointListBottomSheetFragment.class, p28Var.i2);
        pl1VarA.g(ReportIssueActivity.class, p28Var.j2);
        pl1VarA.g(MapLayerMenuSheetFragment.class, p28Var.k2);
        pl1VarA.g(ToolboxActivity.class, p28Var.l2);
        pl1VarA.g(CustomRouteDetailsActivity.class, p28Var.m2);
        pl1VarA.g(CustomRouteEditorActivity.class, p28Var.n2);
        pl1VarA.g(CustomRoutePhotoTourActivity.class, p28Var.o2);
        pl1VarA.g(LiveShareIntroScreen.class, p28Var.p2);
        pl1VarA.g(ObservationsActivity.class, p28Var.q2);
        pl1VarA.g(OutdoorLensActivity.class, p28Var.r2);
        pl1VarA.g(CropRecordingActivity.class, p28Var.s2);
        pl1VarA.g(SubscriptionManagementActivity.class, p28Var.t2);
        pl1VarA.g(ReportConditionsActivity.class, p28Var.u2);
        pl1VarA.g(TripAssistantActivity.class, p28Var.v2);
        pl1VarA.g(ActivityMapActivity.class, p28Var.w2);
        pl1VarA.g(InspirationalContentActivity.class, p28Var.x2);
        pl1VarA.g(SmartDownloadActivity.class, p28Var.y2);
        qy7 qy7Var = this.k;
        pl1VarA.g(PagedCommunityFeedFragment.class, qy7Var.h);
        pl1VarA.g(ConnectionsFragment.class, qy7Var.i);
        pl1VarA.g(CommunityFeedPagesFragment.class, qy7Var.j);
        pl1VarA.g(ActivityTabsFragment.class, qy7Var.k);
        pl1VarA.g(FriendSuggestionsFragment.class, qy7Var.l);
        pl1VarA.g(ConnectionRequestsFragment.class, qy7Var.m);
        pl1VarA.g(ConnectionsListFragment.class, qy7Var.n);
        pl1VarA.g(ConnectionsListOverflowFragment.class, qy7Var.o);
        pl1VarA.g(NotificationsInboxFragment.class, qy7Var.p);
        pl1VarA.g(ContentListFragment.class, qy7Var.q);
        pl1VarA.g(ConnectPermissionPromptFragment.class, qy7Var.r);
        pl1VarA.g(ConnectSuggestionsFragment.class, qy7Var.s);
        pl1VarA.g(LocalFeedSearchFragment.class, qy7Var.t);
        pl1VarA.g(AddOrEditReviewBottomSheet.class, qy7Var.u);
        pl1VarA.g(SaveToListBottomSheetFragment.class, qy7Var.v);
        pl1VarA.g(ListActionModalDialogFragment.class, this.l);
        contentListFragment.b = new qi9(pl1VarA.d(true));
        pl1 pl1VarA2 = xfg.a(14);
        pl1VarA2.g(g5q.class, qy7Var.L);
        pl1VarA2.g(ihs.class, qy7Var.O);
        pl1VarA2.g(iet.class, qy7Var.P);
        pl1VarA2.g(mgt.class, qy7Var.Q);
        pl1VarA2.g(art.class, qy7Var.R);
        pl1VarA2.g(net.class, qy7Var.T);
        pl1VarA2.g(xcp.class, qy7Var.U);
        pl1VarA2.g(b9y.class, qy7Var.i1);
        pl1VarA2.g(dms.class, qy7Var.z1);
        pl1VarA2.g(c55.class, qy7Var.A1);
        pl1VarA2.g(p5j.class, qy7Var.F1);
        pl1VarA2.g(bw4.class, this.m);
        pl1VarA2.g(re6.class, this.J);
        pl1VarA2.g(lgi.class, this.K);
        contentListFragment.f = new el20(pl1VarA2.d(true));
        contentListFragment.g = (hm2) p28Var.U2.get();
        contentListFragment.h = kzw.e(this.h, (jpi) p28Var.a6.get(), (hm2) p28Var.U2.get());
        contentListFragment.i = (xyb) p28Var.ea.get();
        hm2 hm2Var = (hm2) p28Var.U2.get();
        sfk sfkVar = (sfk) p28Var.E5.get();
        cgn cgnVar = (cgn) p28Var.Y4.get();
        v1k v1kVar = (v1k) p28Var.s5.get();
        j1k j1kVar = (j1k) p28Var.f5.get();
        xi50 xi50VarF0 = p28Var.f0();
        sx5 sx5Var = this.c;
        ContentListFragment contentListFragment2 = this.d;
        contentListFragment.j = e00.k(sx5Var, e00.t(sx5Var, contentListFragment2, hm2Var, sfkVar, cgnVar, v1kVar, j1kVar, xi50VarF0));
        qzi qziVarJ = j();
        mk1 mk1Var = (mk1) qy7Var.I1.get();
        hn hnVar = (hn) p28Var.P6.get();
        b23 b23Var = (b23) this.L.get();
        hz0 hz0Var = (hz0) p28Var.T2.get();
        gif gifVar = tvu.e;
        cn3.D(gifVar);
        q0b q0bVar = tvu.a;
        cn3.D(q0bVar);
        kx7 kx7Var = this.M;
        jiu jiuVar = (jiu) kx7Var.get();
        s7s s7sVar = (s7s) p28Var.d7.get();
        kx7 kx7Var2 = this.N;
        contentListFragment.k = new n640(qziVarJ, new g23((mk1) qy7Var.I1.get(), (hn) p28Var.P6.get(), contentListFragment2, (jiu) kx7Var.get(), (da2) kx7Var2.get(), (s7s) p28Var.d7.get()), new qj2((hz0) p28Var.T2.get(), (byte) 1), new e23(mk1Var, hnVar, contentListFragment2, b23Var, hz0Var, gifVar, q0bVar, jiuVar, s7sVar, (da2) kx7Var2.get(), (s9) p28Var.V2.get()));
        contentListFragment.l = il9.a(this.O);
        contentListFragment.m = e00.v(sx5Var, (hz0) p28Var.T2.get(), (yle) qy7Var.E1.get());
        contentListFragment.n = il9.a(p28Var.W3);
        contentListFragment.p = il9.a(this.P);
        contentListFragment.r = il9.a(this.Q);
        contentListFragment.t = il9.a(qy7Var.E1);
        contentListFragment.v = (q810) p28Var.M7.get();
        contentListFragment.w = il9.a(this.F);
        contentListFragment.y = (fx7) this.R.get();
        contentListFragment.z = (eyv) this.S.get();
        contentListFragment.A = new owm((j6b) p28Var.r3.get());
        contentListFragment.B = (mlw) p28Var.H5.get();
        contentListFragment.C = (hn) p28Var.P6.get();
    }
}
