package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import com.alltrails.alltrails.BasePhotoUploadFragment;
import com.alltrails.alltrails.StartActivity;
import com.alltrails.invalid.localmunity.feed.singlepost.SingleCommunityFeedPostActivity;
import com.alltrails.invalid.localmunity.page.CommunityActivity;
import com.alltrails.invalid.localponent.ConfirmationDialogFragment;
import com.alltrails.invalid.localponent.ProgressDialogFragment;
import com.alltrails.alltrails.track.recorder.LiveShareNotificationService;
import com.alltrails.alltrails.track.service.TrackRecorderService;
import com.alltrails.alltrails.ui.FullscreenActivity;
import com.alltrails.alltrails.ui.activityMap.ActivityMapActivity;
import com.alltrails.alltrails.ui.ads.InterstitialAdActivity;
import com.alltrails.alltrails.ui.areas.AreaTrailListActivity;
import com.alltrails.alltrails.ui.authentication.AuthActivity;
import com.alltrails.alltrails.ui.authentication.authbottomsheet.AuthBottomSheetFragment;
import com.alltrails.alltrails.ui.contentlist.ContentListFragment;
import com.alltrails.alltrails.ui.contentlist.collablists.invite.InviteInformationModalDialog;
import com.alltrails.alltrails.ui.contentlist.collablists.privacy.PrivateContentsInListModalDialog;
import com.alltrails.alltrails.ui.contentlist.listmapview.ListMapViewComposeFragment;
import com.alltrails.alltrails.ui.dialog.AttributeSelectionDialog;
import com.alltrails.alltrails.ui.dialog.ChoosePhotoTypeDialog;
import com.alltrails.alltrails.ui.dialog.ErrorDialog;
import com.alltrails.alltrails.ui.dialog.ItemSelectionDialog;
import com.alltrails.alltrails.ui.guides.GuideActivity;
import com.alltrails.alltrails.ui.guides.GuidesLandingPageActivity;
import com.alltrails.alltrails.ui.hiketogether.HikeTogetherEventActivity;
import com.alltrails.alltrails.ui.homepage.HomepageActivity;
import com.alltrails.alltrails.ui.list.bottomsheet.SaveToListBottomSheetFragment;
import com.alltrails.alltrails.ui.list.createactivity.CreateListActivity;
import com.alltrails.alltrails.ui.map.EditWaypointActivity;
import com.alltrails.alltrails.ui.map.EditWaypointFragment;
import com.alltrails.alltrails.ui.map.TrackingSaveTrailSelectionListActivity;
import com.alltrails.alltrails.ui.map.layermenu.MapLayerMenuSheetFragment;
import com.alltrails.alltrails.ui.map.mapviewcontrols.gallery.GalleryPagerActivity;
import com.alltrails.alltrails.ui.map.util.MapPhotoUploadMenuFragment;
import com.alltrails.alltrails.ui.map.util.mapcontrols.MapControlsFragment;
import com.alltrails.alltrails.ui.memories.ShareMemoriesActivity;
import com.alltrails.alltrails.ui.navigator.NavigatorActivity;
import com.alltrails.alltrails.ui.observations.ObservationsActivity;
import com.alltrails.alltrails.ui.parkdownloadeducation.ParkDownloadEducationActivity;
import com.alltrails.alltrails.ui.parks.ParkActivity;
import com.alltrails.alltrails.ui.parks.ParkDetailsActivity;
import com.alltrails.alltrails.ui.passport.StampBookActivity;
import com.alltrails.alltrails.ui.photo.PhotoGalleryActivity;
import com.alltrails.alltrails.ui.photo.TrailPhotoEditActivity;
import com.alltrails.alltrails.ui.photo.TrailPhotoEditFragment;
import com.alltrails.alltrails.ui.record.telemetry.RecordingTelemetryFragment;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailActivity;
import com.alltrails.alltrails.ui.recordingdetail.edit.RecordingEditActivity;
import com.alltrails.alltrails.ui.recordingdetail.splits.SplitsBottomSheetFragment;
import com.alltrails.alltrails.ui.recordingshare.RecordingShareActivity;
import com.alltrails.alltrails.ui.referral.ReferralActivity;
import com.alltrails.alltrails.ui.report.issue.ReportIssueActivity;
import com.alltrails.alltrails.ui.reviews.RecentReviewsDialogFragment;
import com.alltrails.alltrails.ui.saved.SavedActivity;
import com.alltrails.alltrails.ui.settings.AllTrailsSettingsActivity;
import com.alltrails.alltrails.ui.settings.advanced.opensource.OpenSourceAttributionFragment;
import com.alltrails.alltrails.ui.settings.privacy.chooser.PrivacyPreferenceChooserBottomSheetFragment;
import com.alltrails.alltrails.ui.sharing.MapShareFragment;
import com.alltrails.alltrails.ui.sharing.ShareActivity;
import com.alltrails.alltrails.ui.trail.recordings.RecordingExtendedListActivity;
import com.alltrails.alltrails.ui.trail.reviews.TrailAddReviewActivity;
import com.alltrails.alltrails.ui.trail.reviews.TrailAddReviewFragment;
import com.alltrails.alltrails.ui.trail.reviews.TrailReviewEditBottomSheet;
import com.alltrails.alltrails.ui.user.CalorieInfoActivity;
import com.alltrails.alltrails.ui.user.CalorieInfoFragment;
import com.alltrails.alltrails.ui.user.contentlist.UserContentListActivity;
import com.alltrails.alltrails.ui.user.editprofile.EditProfileActivity;
import com.alltrails.alltrails.ui.user.profile.ProfileActivity;
import com.alltrails.alltrails.ui.user.stats.v2.UserStatsV2Activity;
import com.alltrails.alltrails.ui.util.LocationPromptFragment;
import com.alltrails.alltrails.ui.waypoints.bottomsheet.WaypointListBottomSheetFragment;
import com.alltrails.alltrails.util.debugdrawer.ToolboxActivity;
import com.alltrails.braze.AllTrailsBrazeMessagingService;
import com.alltrails.byot.ui.CustomRouteEditorActivity;
import com.alltrails.cmty.collab.lists.ui.collaboratorsdrawer.CollaboratorsDrawerFragment;
import com.alltrails.cmty.collab.lists.ui.decisiondrawer.CollabListDecisionDrawerFragment;
import com.alltrails.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogFragment;
import com.alltrails.crop.recording.ui.CropRecordingActivity;
import com.alltrails.custom.route.details.ui.CustomRouteDetailsActivity;
import com.alltrails.feature.subscription.mgmt.ui.SubscriptionManagementActivity;
import com.alltrails.feature.sunset.UpgradeRequiredActivity;
import com.alltrails.feature.trip.assistant.ui.TripAssistantActivity;
import com.alltrails.growth.plus.upsell.ui.modular.ModularUpsellFragment;
import com.alltrails.growth.plus.upsell.ui.modular.ProUpgradeActivity;
import com.alltrails.infra.wear.datalayer.AllTrailsWearableListenerService;
import com.alltrails.inspiration.content.ui.InspirationalContentActivity;
import com.alltrails.map.data.service.MapLayerDownloadService;
import com.alltrails.navigator.liveshare.ui.LiveShareIntroScreen;
import com.alltrails.onboarding.ui.education.PlusEducationHubActivity;
import com.alltrails.onboarding.ui.welcome.PlusWelcomeActivity;
import com.alltrails.onboarding.ui.welcome.PlusWelcomeFragment;
import com.alltrails.outdoor.lens.ui.OutdoorLensActivity;
import com.alltrails.parks.download.alert.UiAlertParkDownloadStartedSnackbarFragment;
import com.alltrails.parks.download.alert.a;
import com.alltrails.report.conditions.ui.ReportConditionsActivity;
import com.alltrails.saved.area.ui.SavedAreasFragment;
import com.alltrails.saved.parks.ui.SavedParksFragment;
import com.alltrails.saved.parks.ui.sort.SavedParksSortFragment;
import com.alltrails.shared.custom.route.gallery.ui.CustomRoutePhotoTourActivity;
import com.alltrails.shared.offline.ui.smartdownloads.SmartDownloadActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e28 implements p61 {
    public final dor A;
    public final dor A1;
    public final dor B;
    public final dor B1;
    public final dor C;
    public final dor C1;
    public final dor D;
    public final dor D1;
    public final dor E;
    public final e08 E1;
    public final dor F;
    public final dor F1;
    public final dor G;
    public final dor G1;
    public final e08 H;
    public final dor H1;
    public final dor I;
    public final e08 I1;
    public final dor J;
    public final e08 J1;
    public final e08 K;
    public final e08 K1;
    public final e08 L;
    public final e08 L1;
    public final e08 M;
    public final dor M1;
    public final e08 N;
    public final e08 N1;
    public final dor O;
    public final e08 O1;
    public final e08 P;
    public final e08 P1;
    public final e08 Q;
    public final dor Q1;
    public final dor R;
    public final dor R1;
    public final dor S;
    public final dor S1;
    public final dor T;
    public final dor T1;
    public final dor U;
    public final dor U1;
    public final dor V;
    public final dor V1;
    public final e08 W;
    public final dor W1;
    public final e08 X;
    public final dor X1;
    public final dor Y;
    public final dor Y1;
    public final msg Z;
    public final dor Z1;
    public final dor a2;
    public final SavedActivity b;
    public final dor b2;
    public final pk5 c;
    public final dor c2;
    public final fv5 d;
    public final dor d2;
    public final ss4 e;
    public final dor e2;
    public final ypu f;
    public final dor f2;
    public final xpu g;
    public final p28 h;
    public final e08 i;
    public final dor i1;
    public final e08 j;
    public final e08 k;
    public final e08 l;
    public final e08 m;
    public final e08 n;
    public final e08 o;
    public final e08 p;
    public final e08 q;
    public final e08 r;
    public final e08 s;
    public final dor t;
    public final dor u;
    public final dor v;
    public final dor w;
    public final dor x;
    public final dor y;
    public final e08 y1;
    public final dor z;
    public final dor z1;

    public e28(p28 p28Var, xpu xpuVar, ss4 ss4Var, ypu ypuVar, pk5 pk5Var, fv5 fv5Var, SavedActivity savedActivity) {
        this.h = p28Var;
        this.b = savedActivity;
        this.c = pk5Var;
        this.d = fv5Var;
        this.e = ss4Var;
        this.f = ypuVar;
        this.g = xpuVar;
        byte b = 28;
        this.i = new e08(p28Var, this, 0, b);
        this.j = new e08(p28Var, this, 1, b);
        this.k = new e08(p28Var, this, 2, b);
        this.l = new e08(p28Var, this, 3, b);
        this.m = new e08(p28Var, this, 4, b);
        this.n = new e08(p28Var, this, 5, b);
        this.o = new e08(p28Var, this, 6, b);
        this.p = new e08(p28Var, this, 7, b);
        this.q = new e08(p28Var, this, 8, b);
        this.r = new e08(p28Var, this, 9, b);
        this.s = new e08(p28Var, this, 10, b);
        this.t = gdw.a(new e08(p28Var, this, 13, b));
        this.u = gdw.a(new e08(p28Var, this, 14, b));
        this.v = gdw.a(new e08(p28Var, this, 12, b));
        this.w = gdw.a(new e08(p28Var, this, 11, b));
        this.x = il9.b(new e08(p28Var, this, 15, b));
        this.y = il9.b(new e08(p28Var, this, 16, b));
        this.z = gdw.a(new e08(p28Var, this, 18, b));
        this.A = gdw.a(new e08(p28Var, this, 19, b));
        this.B = gdw.a(new e08(p28Var, this, 20, b));
        this.C = gdw.a(new e08(p28Var, this, 21, b));
        this.D = gdw.a(new e08(p28Var, this, 22, b));
        this.E = gdw.a(new e08(p28Var, this, 23, b));
        this.F = gdw.a(new e08(p28Var, this, 24, b));
        this.G = gdw.a(new e08(p28Var, this, 25, b));
        this.H = new e08(p28Var, this, 17, b);
        this.I = gdw.a(new e08(p28Var, this, 27, b));
        this.J = gdw.a(new e08(p28Var, this, b, b));
        this.K = new e08(p28Var, this, 26, b);
        this.L = new e08(p28Var, this, 29, b);
        this.M = new e08(p28Var, this, 30, b);
        this.N = new e08(p28Var, this, 31, b);
        this.O = gdw.a(new e08(p28Var, this, 33, b));
        this.P = new e08(p28Var, this, 32, b);
        this.Q = new e08(p28Var, this, 34, b);
        this.R = gdw.a(new e08(p28Var, this, 36, b));
        this.S = gdw.a(new e08(p28Var, this, 37, b));
        this.T = gdw.a(new e08(p28Var, this, 38, b));
        this.U = gdw.a(new e08(p28Var, this, 39, b));
        this.V = gdw.a(new e08(p28Var, this, 40, b));
        this.W = new e08(p28Var, this, 35, b);
        this.X = new e08(p28Var, this, 41, b);
        this.Y = il9.b(new e08(p28Var, this, 43, b));
        msg msgVar = new msg(savedActivity);
        this.Z = msgVar;
        this.i1 = il9.b(msgVar);
        this.y1 = new e08(p28Var, this, 44, b);
        this.z1 = gdw.a(new e08(p28Var, this, 46, b));
        this.A1 = gdw.a(p28Var.C9);
        this.B1 = gdw.a(new e08(p28Var, this, 45, b));
        this.C1 = gdw.a(new e08(p28Var, this, 47, b));
        this.D1 = il9.b(new e08(p28Var, this, 48, b));
        this.E1 = new e08(p28Var, this, 42, b);
        this.F1 = gdw.a(new e08(p28Var, this, 51, b));
        this.G1 = gdw.a(new e08(p28Var, this, 50, b));
        this.H1 = gdw.a(new e08(p28Var, this, 52, b));
        this.I1 = new e08(p28Var, this, 49, b);
        this.J1 = new e08(p28Var, this, 54, b);
        this.K1 = new e08(p28Var, this, 53, b);
        this.L1 = new e08(p28Var, this, 55, b);
        this.M1 = gdw.a(new e08(p28Var, this, 57, b));
        this.N1 = new e08(p28Var, this, 56, b);
        this.O1 = new e08(p28Var, this, 58, b);
        this.P1 = new e08(p28Var, this, 59, b);
        this.Q1 = il9.b(new e08(p28Var, this, 60, b));
        this.R1 = gdw.a(new e08(p28Var, this, 61, b));
        this.S1 = il9.b(this.Z);
        this.T1 = il9.b(new e08(p28Var, this, 62, b));
        this.U1 = il9.b(new e08(p28Var, this, 63, b));
        this.V1 = il9.b(new e08(p28Var, this, 65, b));
        this.W1 = il9.b(new e08(p28Var, this, 66, b));
        this.X1 = il9.b(new e08(p28Var, this, 64, b));
        this.Y1 = il9.b(new e08(p28Var, this, 68, b));
        this.Z1 = il9.b(new e08(p28Var, this, 69, b));
        this.a2 = il9.b(new e08(p28Var, this, 70, b));
        this.b2 = il9.b(new e08(p28Var, this, 67, b));
        this.c2 = il9.b(new e08(p28Var, this, 71, b));
        this.d2 = il9.b(new e08(p28Var, this, 72, b));
        this.e2 = il9.b(new e08(p28Var, this, 73, b));
        this.f2 = il9.b(new e08(p28Var, this, 74, b));
    }

    public final cu a() {
        p28 p28Var = this.h;
        return gzs.a(this.c, (hm2) p28Var.k3.get(), (mk1) this.i1.get(), (u8h) p28Var.p4.get());
    }

    public final iu b() {
        mk1 mk1Var = (mk1) this.i1.get();
        cu cuVarA = a();
        w9t w9tVarQ = q();
        w120 w120VarU = u();
        p28 p28Var = this.h;
        return gzs.b(this.c, mk1Var, cuVarA, w9tVarQ, w120VarU, (to6) p28Var.L2.get(), (baw) p28Var.S8.get());
    }

    public final i550 c() {
        p28 p28Var = this.h;
        return new i550((hz0) p28Var.T2.get(), p28Var.q0());
    }

    public final k3l d() {
        p28 p28Var = this.h;
        return new k3l(new iee((ozq) p28Var.u3.get()), (wde) p28Var.Wa.get(), p28Var.z(), (ao6) p28Var.ha.get(), (hz0) p28Var.T2.get(), (tfj) p28Var.D2.get());
    }

    public final mq50 e() {
        p28 p28Var = this.h;
        return new mq50((ow4) p28Var.jb.get(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get());
    }

    public final qi9 f() {
        pl1 pl1VarA = xfg.a(101);
        p28 p28Var = this.h;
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
        pl1VarA.g(AllTrailsWearableListenerService.class, p28Var.a2);
        pl1VarA.g(AllTrailsBrazeMessagingService.class, p28Var.b2);
        pl1VarA.g(ShareMemoriesActivity.class, p28Var.c2);
        pl1VarA.g(AllTrailsSettingsActivity.class, p28Var.d2);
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
        pl1VarA.g(ContentListFragment.class, this.i);
        pl1VarA.g(SaveToListBottomSheetFragment.class, this.j);
        pl1VarA.g(CollabListDecisionDrawerFragment.class, this.k);
        pl1VarA.g(CollaboratorsDrawerFragment.class, this.l);
        pl1VarA.g(InviteInformationModalDialog.class, this.m);
        pl1VarA.g(PrivateContentsInListModalDialog.class, this.n);
        pl1VarA.g(CollaboratorActionModalDialogFragment.class, this.o);
        pl1VarA.g(ListMapViewComposeFragment.class, this.p);
        pl1VarA.g(SavedParksFragment.class, this.q);
        pl1VarA.g(SavedParksSortFragment.class, this.r);
        pl1VarA.g(SavedAreasFragment.class, this.s);
        return new qi9(pl1VarA.d(true));
    }

    public final ftg g() {
        p28 p28Var = this.h;
        return new ftg(p28Var.i1(), (v1k) p28Var.s5.get(), p28Var.G(), p28Var.P(), d(), (mgm) p28Var.p8.get());
    }

    public final mq50 h() {
        p28 p28Var = this.h;
        return new mq50((yza) p28Var.y4.get(), (mpv) p28Var.V7.get(), (ofy) p28Var.c3.get());
    }

    public final ige i() {
        p28 p28Var = this.h;
        return new ige(new czj((ozq) p28Var.u3.get()), (g830) this.B1.get(), (baw) p28Var.S8.get(), (s0o) p28Var.N3.get());
    }

    public final ga6 j() {
        p28 p28Var = this.h;
        return new ga6((h2r) p28Var.s4.get(), (g4y) p28Var.I3.get(), new xg8((ozq) p28Var.u3.get()));
    }

    public final lse k() {
        p28 p28Var = this.h;
        Context context = p28Var.c.b;
        iop iopVar = new iop(new zdk(p28Var.Y0(), (kdp) p28Var.Qb.get(), (ofy) p28Var.c3.get(), (io6) p28Var.M2.get()), p28Var.E1(), p28Var.q(), new ko40((yza) p28Var.y4.get(), (mpv) p28Var.V7.get(), (ofy) p28Var.c3.get()), new src((yza) p28Var.y4.get(), (mpv) p28Var.V7.get(), (ofy) p28Var.c3.get(), (byte) 1), new src((yza) p28Var.y4.get(), (mpv) p28Var.V7.get(), (ofy) p28Var.c3.get(), (byte) 0), new tab(h(), p28Var.q()), new p9b(h(), p28Var.q(), (byte) 2), h(), (ofy) p28Var.c3.get());
        ofy ofyVar = (ofy) p28Var.c3.get();
        io6 io6Var = (io6) p28Var.l3.get();
        ofyVar.getClass();
        io6Var.getClass();
        return new lse(context, iopVar, ofyVar, io6Var);
    }

    public final vge l() {
        p28 p28Var = this.h;
        return kzw.a(this.f, (yza) p28Var.y4.get(), (gy10) p28Var.hb.get(), (ofy) p28Var.c3.get());
    }

    public final dl m() {
        p28 p28Var = this.h;
        return new dl(p28Var.c.b, (ti00) p28Var.r5.get(), (s9) p28Var.V2.get(), new vu((s9) p28Var.V2.get()), (sfk) p28Var.E5.get(), (ov7) this.H1.get(), p28Var.L(), new pn3(p28Var.c.b));
    }

    public final k5s n() {
        p28 p28Var = this.h;
        return new k5s(new phm((wfa) p28Var.Bc.get(), (yza) p28Var.y4.get()), o());
    }

    public final jli o() {
        p28 p28Var = this.h;
        return new jli((s9) p28Var.V2.get(), (ofy) p28Var.c3.get());
    }

    public final zt9 p() {
        p28 p28Var = this.h;
        return new zt9((ybp) p28Var.E7.get(), (ws00) p28Var.h8.get(), (ofy) p28Var.c3.get(), (io6) p28Var.M2.get(), (io6) p28Var.x8.get());
    }

    public final w9t q() {
        p28 p28Var = this.h;
        return new w9t(p28Var.f2(), p28Var.g2(), new swf((ti00) p28Var.r5.get()));
    }

    public final ov9 r() {
        usu usuVar = new usu((byte) 0);
        p28 p28Var = this.h;
        return new ov9(usuVar, (ybp) p28Var.E7.get(), p(), p28Var.g(), c(), (ofy) p28Var.c3.get(), (io6) p28Var.M2.get());
    }

    public final zdk s() {
        p28 p28Var = this.h;
        return new zdk((yif) p28Var.y7.get(), (kpe) p28Var.kc.get(), (s0o) p28Var.N3.get(), new zt9(p28Var.B2(), (s9) p28Var.V2.get(), (aqr) this.J1.get()));
    }

    @Override // defpackage.p61
    public final void t(Object obj) {
        SavedActivity savedActivity = (SavedActivity) obj;
        p28 p28Var = this.h;
        savedActivity.h = (ast) p28Var.n6.get();
        savedActivity.k = (ofy) p28Var.c3.get();
        savedActivity.l = (ConnectivityManager) p28Var.W2.get();
        savedActivity.m = (s0o) p28Var.N3.get();
        savedActivity.n = f();
        il9.a(p28Var.Q7);
        savedActivity.q = (hz0) p28Var.T2.get();
        savedActivity.r = (xo1) p28Var.J9.get();
        il9.a(p28Var.K9);
        savedActivity.s = (s9) p28Var.V2.get();
        savedActivity.t = (io6) p28Var.x8.get();
        savedActivity.u = (io6) p28Var.M2.get();
        savedActivity.v = (u8h) p28Var.p4.get();
        savedActivity.w = p28Var.P1();
        savedActivity.x = p28Var.a0();
        savedActivity.y = p28Var.n1();
        savedActivity.z = (fbr) this.w.get();
        savedActivity.A = il9.a(p28Var.S8);
        savedActivity.I = new d810((q810) p28Var.M7.get(), (ofy) p28Var.c3.get(), new vu4((ofy) p28Var.c3.get(), new qdf((hz0) p28Var.T2.get(), (byte) 1)), new a((ofy) p28Var.c3.get(), (ybp) p28Var.E7.get(), (to6) p28Var.L2.get(), (l9p) this.x.get()), new com.alltrails.area.download.ui.alert.a((sz1) this.y.get()));
        pl1 pl1VarA = xfg.a(15);
        pl1VarA.g(g5q.class, this.H);
        pl1VarA.g(ihs.class, this.K);
        pl1VarA.g(iet.class, this.L);
        pl1VarA.g(mgt.class, this.M);
        pl1VarA.g(art.class, this.N);
        pl1VarA.g(net.class, this.P);
        pl1VarA.g(xcp.class, this.Q);
        pl1VarA.g(b9y.class, this.W);
        pl1VarA.g(btu.class, this.X);
        pl1VarA.g(imi.class, this.E1);
        pl1VarA.g(usf.class, this.I1);
        pl1VarA.g(osu.class, this.K1);
        pl1VarA.g(epu.class, this.L1);
        pl1VarA.g(dms.class, this.N1);
        pl1VarA.g(fs6.class, this.O1);
        savedActivity.J = new el20(pl1VarA.d(true));
        savedActivity.K = (xyb) p28Var.ea.get();
        savedActivity.L = (r7s) p28Var.d7.get();
        savedActivity.M = (sfk) p28Var.E5.get();
        savedActivity.N = (da2) this.P1.get();
        savedActivity.O = (hmu) this.Y.get();
        savedActivity.P = new ipl();
        savedActivity.R = k();
        savedActivity.S = (j4y) this.Q1.get();
        savedActivity.Y = (fx7) this.R1.get();
    }

    public final w120 u() {
        p28 p28Var = this.h;
        return gzs.h(this.c, (o220) p28Var.da.get(), (p120) p28Var.h3.get());
    }
}
