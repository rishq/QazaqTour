package defpackage;

import android.net.ConnectivityManager;
import com.qazaqtour.qazaqtour.BasePhotoUploadFragment;
import com.qazaqtour.qazaqtour.StartActivity;
import com.qazaqtour.invalid.localmunity.feed.singlepost.SingleCommunityFeedPostActivity;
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
import com.qazaqtour.qazaqtour.ui.contentlist.listmapview.ListMapViewComposeFragment;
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
import com.qazaqtour.parks.download.alert.a;
import com.qazaqtour.report.conditions.ui.ReportConditionsActivity;
import com.qazaqtour.shared.custom.route.gallery.ui.CustomRoutePhotoTourActivity;
import com.qazaqtour.shared.offline.ui.smartdownloads.SmartDownloadActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m18 implements p61 {
    public final dor A;
    public final e08 A1;
    public final dor B;
    public final e08 B1;
    public final dor C;
    public final dor C1;
    public final dor D;
    public final e08 D1;
    public final dor E;
    public final e08 E1;
    public final dor F;
    public final dor F1;
    public final dor G;
    public final dor G1;
    public final dor H;
    public final dor H1;
    public final dor I;
    public final dor I1;
    public final dor J;
    public final dor J1;
    public final dor K;
    public final e08 K1;
    public final dor L;
    public final e08 L1;
    public final dor M;
    public final e08 M1;
    public final dor N;
    public final e08 N1;
    public final dor O;
    public final dor O1;
    public final dor P;
    public final e08 P1;
    public final dor Q;
    public final e08 Q1;
    public final dor R;
    public final dor R1;
    public final dor S;
    public final dor S1;
    public final dor T;
    public final dor T1;
    public final dor U;
    public final dor V;
    public final dor W;
    public final dor X;
    public final e08 Y;
    public final dor Z;
    public final sx5 b;
    public final pw5 c;
    public final wku d;
    public final ParkActivity e;
    public final pk5 f;
    public final p28 g;
    public final e08 h;
    public final e08 i;
    public final dor i1;
    public final dor j;
    public final dor k;
    public final dor l;
    public final dor m;
    public final dor n;
    public final dor o;
    public final dor p;
    public final dor q;
    public final dor r;
    public final dor s;
    public final dor t;
    public final dor u;
    public final dor v;
    public final dor w;
    public final dor x;
    public final dor y;
    public final e08 y1;
    public final dor z;
    public final e08 z1;

    public m18(p28 p28Var, wku wkuVar, pk5 pk5Var, pw5 pw5Var, sx5 sx5Var, ParkActivity parkActivity) {
        this.g = p28Var;
        this.b = sx5Var;
        this.c = pw5Var;
        this.d = wkuVar;
        this.e = parkActivity;
        this.f = pk5Var;
        byte b = 10;
        this.h = new e08(p28Var, this, 0, b);
        this.i = new e08(p28Var, this, 1, b);
        this.j = h18.h(p28Var, this, 3);
        this.k = il9.b(new e08(p28Var, this, 4, b));
        this.l = il9.b(new e08(p28Var, this, 5, b));
        this.m = il9.b(new e08(p28Var, this, 8, b));
        this.n = h18.h(p28Var, this, 10);
        this.o = h18.h(p28Var, this, 9);
        this.p = il9.b(new e08(p28Var, this, 7, b));
        this.q = il9.b(new e08(p28Var, this, 6, b));
        this.r = il9.b(new e08(p28Var, this, 11, b));
        this.s = il9.b(new e08(p28Var, this, 12, b));
        this.t = gdw.a(new e08(p28Var, this, 14, b));
        this.u = gdw.a(p28Var.C9);
        this.v = h18.h(p28Var, this, 13);
        this.w = il9.b(new e08(p28Var, this, 16, b));
        this.x = il9.b(new e08(p28Var, this, 17, b));
        this.y = h18.h(p28Var, this, 15);
        this.z = h18.h(p28Var, this, 18);
        this.A = h18.h(p28Var, this, 19);
        this.B = h18.h(p28Var, this, 20);
        this.C = h18.h(p28Var, this, 21);
        this.D = il9.b(new e08(p28Var, this, 25, b));
        this.E = il9.b(new e08(p28Var, this, 24, b));
        this.F = il9.b(new e08(p28Var, this, 26, b));
        this.G = il9.b(new e08(p28Var, this, 27, b));
        this.H = h18.h(p28Var, this, 29);
        this.I = h18.h(p28Var, this, 28);
        this.J = h18.h(p28Var, this, 30);
        this.K = h18.h(p28Var, this, 23);
        this.L = h18.h(p28Var, this, 31);
        this.M = h18.h(p28Var, this, 32);
        this.N = h18.h(p28Var, this, 22);
        this.O = h18.h(p28Var, this, 33);
        this.P = h18.h(p28Var, this, 2);
        this.Q = h18.h(p28Var, this, 35);
        this.R = h18.h(p28Var, this, 36);
        this.S = h18.h(p28Var, this, 37);
        this.T = h18.h(p28Var, this, 38);
        this.U = h18.h(p28Var, this, 39);
        this.V = h18.h(p28Var, this, 40);
        this.W = h18.h(p28Var, this, 41);
        this.X = h18.h(p28Var, this, 42);
        this.Y = new e08(p28Var, this, 34, b);
        this.Z = h18.h(p28Var, this, 44);
        this.i1 = h18.h(p28Var, this, 45);
        this.y1 = new e08(p28Var, this, 43, b);
        this.z1 = new e08(p28Var, this, 46, b);
        this.A1 = new e08(p28Var, this, 47, b);
        this.B1 = new e08(p28Var, this, 48, b);
        this.C1 = h18.h(p28Var, this, 50);
        this.D1 = new e08(p28Var, this, 49, b);
        this.E1 = new e08(p28Var, this, 51, b);
        this.F1 = gdw.a(new e08(p28Var, this, 53, b));
        this.G1 = gdw.a(new e08(p28Var, this, 54, b));
        this.H1 = gdw.a(new e08(p28Var, this, 55, b));
        this.I1 = gdw.a(new e08(p28Var, this, 56, b));
        this.J1 = gdw.a(new e08(p28Var, this, 57, b));
        this.K1 = new e08(p28Var, this, 52, b);
        this.L1 = new e08(p28Var, this, 58, b);
        this.M1 = new e08(p28Var, this, 59, b);
        this.N1 = new e08(p28Var, this, 60, b);
        this.O1 = il9.b(new e08(p28Var, this, 62, b));
        this.P1 = new e08(p28Var, this, 61, b);
        this.Q1 = new e08(p28Var, this, 63, b);
        this.R1 = h18.h(p28Var, this, 64);
        this.S1 = il9.b(new e08(p28Var, this, 65, b));
        this.T1 = il9.b(new e08(p28Var, this, 66, b));
    }

    public final cu a() {
        p28 p28Var = this.g;
        return gzs.a(this.f, (hm2) p28Var.k3.get(), (mk1) this.O1.get(), (u8h) p28Var.p4.get());
    }

    public final iu b() {
        mk1 mk1Var = (mk1) this.O1.get();
        cu cuVarA = a();
        w9t w9tVarJ = j();
        w120 w120VarK = k();
        p28 p28Var = this.g;
        return gzs.b(this.f, mk1Var, cuVarA, w9tVarJ, w120VarK, (to6) p28Var.L2.get(), (baw) p28Var.S8.get());
    }

    public final k3l c() {
        p28 p28Var = this.g;
        return new k3l(new iee((ozq) p28Var.u3.get()), (wde) p28Var.Wa.get(), p28Var.z(), (ao6) p28Var.ha.get(), (hz0) p28Var.T2.get(), (tfj) p28Var.D2.get());
    }

    public final qi9 d() {
        pl1 pl1VarA = xfg.a(92);
        p28 p28Var = this.g;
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
        pl1VarA.g(SaveToListBottomSheetFragment.class, this.h);
        pl1VarA.g(ListMapViewComposeFragment.class, this.i);
        return new qi9(pl1VarA.d(true));
    }

    public final ftg e() {
        p28 p28Var = this.g;
        return new ftg(p28Var.i1(), (v1k) p28Var.s5.get(), p28Var.G(), p28Var.P(), c(), (mgm) p28Var.p8.get());
    }

    public final mq50 f() {
        p28 p28Var = this.g;
        return new mq50((yza) p28Var.y4.get(), (mpv) p28Var.V7.get(), (ofy) p28Var.c3.get());
    }

    public final ga6 g() {
        p28 p28Var = this.g;
        return new ga6((h2r) p28Var.s4.get(), (g4y) p28Var.I3.get(), new xg8((ozq) p28Var.u3.get()));
    }

    public final y62 h() {
        p28 p28Var = this.g;
        return hki.r(this.b, (ybp) p28Var.E7.get(), (oap) this.s.get(), (yif) p28Var.y7.get(), (s0o) p28Var.N3.get(), (hz0) p28Var.T2.get(), (tfj) p28Var.D2.get(), (kpe) p28Var.kc.get(), new ecf((j6b) p28Var.r3.get()), (g830) this.v.get());
    }

    public final n8z i() {
        qbe qbeVar = (qbe) this.l.get();
        x8z x8zVar = (x8z) this.q.get();
        a8z a8zVar = (a8z) this.p.get();
        m8z m8zVar = (m8z) this.r.get();
        p28 p28Var = this.g;
        ofy ofyVar = (ofy) p28Var.c3.get();
        yif yifVar = (yif) p28Var.y7.get();
        lce lceVar = (lce) this.k.get();
        kpe kpeVar = (kpe) p28Var.kc.get();
        qbeVar.getClass();
        x8zVar.getClass();
        a8zVar.getClass();
        m8zVar.getClass();
        ofyVar.getClass();
        yifVar.getClass();
        lceVar.getClass();
        kpeVar.getClass();
        return new n8z(qbeVar, x8zVar, a8zVar, m8zVar, ofyVar, yifVar, lceVar, kpeVar);
    }

    public final w9t j() {
        p28 p28Var = this.g;
        return new w9t(p28Var.f2(), p28Var.g2(), new swf((ti00) p28Var.r5.get()));
    }

    public final w120 k() {
        p28 p28Var = this.g;
        return gzs.h(this.f, (o220) p28Var.da.get(), (p120) p28Var.h3.get());
    }

    @Override // defpackage.p61
    public final void t(Object obj) {
        ParkActivity parkActivity = (ParkActivity) obj;
        p28 p28Var = this.g;
        parkActivity.h = (ast) p28Var.n6.get();
        parkActivity.k = (ofy) p28Var.c3.get();
        parkActivity.l = (ConnectivityManager) p28Var.W2.get();
        parkActivity.m = (s0o) p28Var.N3.get();
        parkActivity.n = d();
        parkActivity.q = (aqu) this.P.get();
        pl1 pl1VarA = xfg.a(11);
        pl1VarA.g(g5q.class, this.Y);
        pl1VarA.g(ihs.class, this.y1);
        pl1VarA.g(iet.class, this.z1);
        pl1VarA.g(mgt.class, this.A1);
        pl1VarA.g(art.class, this.B1);
        pl1VarA.g(net.class, this.D1);
        pl1VarA.g(xcp.class, this.E1);
        pl1VarA.g(b9y.class, this.K1);
        pl1VarA.g(z9e.class, this.L1);
        pl1VarA.g(glp.class, this.M1);
        pl1VarA.g(b8z.class, this.N1);
        parkActivity.r = new el20(pl1VarA.d(true));
        parkActivity.s = il9.a(this.P1);
        parkActivity.t = (baw) p28Var.S8.get();
        parkActivity.x = (lce) this.k.get();
        parkActivity.y = (oap) this.s.get();
        parkActivity.z = (da2) this.Q1.get();
        parkActivity.A = (har) this.R1.get();
        parkActivity.B = (ofy) p28Var.c3.get();
        parkActivity.C = new d810((q810) p28Var.M7.get(), (ofy) p28Var.c3.get(), new vu4((ofy) p28Var.c3.get(), new qdf((hz0) p28Var.T2.get(), (byte) 1)), new a((ofy) p28Var.c3.get(), (ybp) p28Var.E7.get(), (to6) p28Var.L2.get(), (l9p) this.S1.get()), new com.qazaqtour.area.download.ui.alert.a((sz1) this.T1.get()));
        parkActivity.D = new f000((hgc) p28Var.r3.get(), new vi((hz0) p28Var.T2.get(), (byte) 6));
        parkActivity.E = (xyb) p28Var.ea.get();
    }
}
