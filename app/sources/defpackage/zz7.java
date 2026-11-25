package defpackage;

import android.content.res.Resources;
import android.net.ConnectivityManager;
import com.alltrails.alltrails.BasePhotoUploadFragment;
import com.alltrails.alltrails.R;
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
import com.alltrails.alltrails.ui.dialog.AttributeSelectionDialog;
import com.alltrails.alltrails.ui.dialog.ChoosePhotoTypeDialog;
import com.alltrails.alltrails.ui.dialog.ErrorDialog;
import com.alltrails.alltrails.ui.dialog.ItemSelectionDialog;
import com.alltrails.alltrails.ui.gdpremailsignup.GdprEmailSignupFragment;
import com.alltrails.alltrails.ui.guides.GuideActivity;
import com.alltrails.alltrails.ui.guides.GuidesLandingPageActivity;
import com.alltrails.alltrails.ui.hiketogether.HikeTogetherEventActivity;
import com.alltrails.alltrails.ui.homepage.HomepageActivity;
import com.alltrails.alltrails.ui.homepage.HomepageFragment;
import com.alltrails.alltrails.ui.homepage.hybrid.compose.ExploreFragment;
import com.alltrails.alltrails.ui.list.bottomsheet.SaveToListBottomSheetFragment;
import com.alltrails.alltrails.ui.list.createactivity.CreateListActivity;
import com.alltrails.alltrails.ui.map.EditWaypointActivity;
import com.alltrails.alltrails.ui.map.EditWaypointFragment;
import com.alltrails.alltrails.ui.map.TrackingSaveTrailSelectionListActivity;
import com.alltrails.alltrails.ui.map.layermenu.MapLayerMenuSheetFragment;
import com.alltrails.alltrails.ui.map.mapviewcontrols.gallery.GalleryPagerActivity;
import com.alltrails.alltrails.ui.map.util.MapDisplayFragment;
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
import com.alltrails.shared.custom.route.gallery.ui.CustomRoutePhotoTourActivity;
import com.alltrails.shared.offline.ui.smartdownloads.SmartDownloadActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zz7 implements p61 {
    public final dor A;
    public final dor A1;
    public final rx7 B;
    public final rx7 B1;
    public final rx7 C;
    public final dor C1;
    public final rx7 D;
    public final dor D1;
    public final rx7 E;
    public final dor E1;
    public final dor F;
    public final dor F1;
    public final rx7 G;
    public final dor G1;
    public final rx7 H;
    public final dor H1;
    public final dor I;
    public final dor I1;
    public final dor J;
    public final dor J1;
    public final dor K;
    public final dor K1;
    public final dor L;
    public final dor L1;
    public final dor M;
    public final dor M1;
    public final rx7 N;
    public final dor N1;
    public final dor O;
    public final dor O1;
    public final dor P;
    public final dor P1;
    public final dor Q;
    public final dor Q1;
    public final rx7 R;
    public final rx7 R1;
    public final dor S;
    public final dor S1;
    public final rx7 T;
    public final dor T1;
    public final dor U;
    public final dor U1;
    public final rx7 V;
    public final dor V1;
    public final rx7 W;
    public final dor W1;
    public final dor X;
    public final dor X1;
    public final dor Y;
    public final rx7 Y1;
    public final dor Z;
    public final rx7 Z1;
    public final rx7 a2;
    public final HomepageActivity b;
    public final rx7 b2;
    public final mr5 c;
    public final rx7 c2;
    public final wku d;
    public final dor d2;
    public final p28 e;
    public final rx7 e2;
    public final rx7 f;
    public final rx7 f2;
    public final rx7 g;
    public final rx7 g2;
    public final rx7 h;
    public final rx7 h2;
    public final rx7 i;
    public final rx7 i1;
    public final dor i2;
    public final rx7 j;
    public final dor j2;
    public final dor k;
    public final dor k2;
    public final dor l;
    public final dor l2;
    public final dor m;
    public final dor m2;
    public final dor n;
    public final dor n2;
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
    public final rx7 y;
    public final dor y1;
    public final dor z;
    public final dor z1;

    public zz7(p28 p28Var, wku wkuVar, mr5 mr5Var, HomepageActivity homepageActivity) {
        this.e = p28Var;
        this.b = homepageActivity;
        this.c = mr5Var;
        this.d = wkuVar;
        byte b = 26;
        this.f = new rx7(p28Var, this, 0, b);
        this.g = new rx7(p28Var, this, 1, b);
        this.h = new rx7(p28Var, this, 2, b);
        this.i = new rx7(p28Var, this, 3, b);
        this.j = new rx7(p28Var, this, 4, b);
        this.k = gdw.a(new rx7(p28Var, this, 7, b));
        this.l = gdw.a(new rx7(p28Var, this, 8, b));
        this.m = gdw.a(new rx7(p28Var, this, 6, b));
        this.n = gdw.a(new rx7(p28Var, this, 5, b));
        this.o = sh5.i(p28Var, this, 9);
        this.p = sh5.i(p28Var, this, 10);
        this.q = gdw.a(new rx7(p28Var, this, 12, b));
        this.r = gdw.a(new rx7(p28Var, this, 13, b));
        this.s = gdw.a(new rx7(p28Var, this, 14, b));
        this.t = gdw.a(new rx7(p28Var, this, 15, b));
        this.u = gdw.a(new rx7(p28Var, this, 16, b));
        this.v = gdw.a(new rx7(p28Var, this, 17, b));
        this.w = gdw.a(new rx7(p28Var, this, 18, b));
        this.x = gdw.a(new rx7(p28Var, this, 19, b));
        this.y = new rx7(p28Var, this, 11, b);
        this.z = gdw.a(new rx7(p28Var, this, 21, b));
        this.A = gdw.a(new rx7(p28Var, this, 22, b));
        this.B = new rx7(p28Var, this, 20, b);
        this.C = new rx7(p28Var, this, 23, b);
        this.D = new rx7(p28Var, this, 24, b);
        this.E = new rx7(p28Var, this, 25, b);
        this.F = gdw.a(new rx7(p28Var, this, 27, b));
        this.G = new rx7(p28Var, this, b, b);
        this.H = new rx7(p28Var, this, 28, b);
        this.I = gdw.a(new rx7(p28Var, this, 30, b));
        this.J = gdw.a(new rx7(p28Var, this, 31, b));
        this.K = gdw.a(new rx7(p28Var, this, 32, b));
        this.L = gdw.a(new rx7(p28Var, this, 33, b));
        this.M = gdw.a(new rx7(p28Var, this, 34, b));
        this.N = new rx7(p28Var, this, 29, b);
        this.O = il9.b(new rx7(p28Var, this, 36, b));
        this.P = gdw.a(new rx7(p28Var, this, 37, b));
        this.Q = gdw.a(new rx7(p28Var, this, 38, b));
        this.R = new rx7(p28Var, this, 35, b);
        this.S = gdw.a(new rx7(p28Var, this, 40, b));
        this.T = new rx7(p28Var, this, 39, b);
        this.U = gdw.a(new rx7(p28Var, this, 42, b));
        this.V = new rx7(p28Var, this, 41, b);
        this.W = new rx7(p28Var, this, 43, b);
        this.X = gdw.a(new rx7(p28Var, this, 46, b));
        this.Y = gdw.a(p28Var.C9);
        this.Z = gdw.a(new rx7(p28Var, this, 45, b));
        this.i1 = new rx7(p28Var, this, 44, b);
        this.y1 = sh5.i(p28Var, this, 48);
        this.z1 = sh5.i(p28Var, this, 49);
        this.A1 = sh5.i(p28Var, this, 50);
        this.B1 = new rx7(p28Var, this, 47, b);
        this.C1 = sh5.i(p28Var, this, 52);
        this.D1 = sh5.i(p28Var, this, 53);
        this.E1 = sh5.i(p28Var, this, 54);
        this.F1 = sh5.i(p28Var, this, 55);
        this.G1 = gdw.a(new rx7(p28Var, this, 56, b));
        this.H1 = sh5.i(p28Var, this, 57);
        this.I1 = gdw.a(new rx7(p28Var, this, 59, b));
        this.J1 = il9.b(new rx7(p28Var, this, 58, b));
        this.K1 = il9.b(new rx7(p28Var, this, 60, b));
        this.L1 = il9.b(new rx7(p28Var, this, 61, b));
        this.M1 = il9.b(new rx7(p28Var, this, 64, b));
        this.N1 = il9.b(new rx7(p28Var, this, 63, b));
        this.O1 = il9.b(new rx7(p28Var, this, 62, b));
        this.P1 = il9.b(new rx7(p28Var, this, 65, b));
        this.Q1 = sh5.i(p28Var, this, 66);
        this.R1 = new rx7(p28Var, this, 51, b);
        this.S1 = sh5.i(p28Var, this, 69);
        this.T1 = sh5.i(p28Var, this, 70);
        this.U1 = sh5.i(p28Var, this, 71);
        this.V1 = sh5.i(p28Var, this, 68);
        this.W1 = sh5.i(p28Var, this, 72);
        this.X1 = sh5.i(p28Var, this, 73);
        this.Y1 = new rx7(p28Var, this, 67, b);
        this.Z1 = new rx7(p28Var, this, 74, b);
        this.a2 = new rx7(p28Var, this, 75, b);
        this.b2 = new rx7(p28Var, this, 76, b);
        this.c2 = new rx7(p28Var, this, 77, b);
        this.d2 = gdw.a(new rx7(p28Var, this, 78, b));
        this.e2 = new rx7(p28Var, this, 79, b);
        this.f2 = new rx7(p28Var, this, 80, b);
        this.g2 = new rx7(p28Var, this, 81, b);
        this.h2 = new rx7(p28Var, this, 82, b);
        this.i2 = sh5.i(p28Var, this, 83);
        this.j2 = sh5.i(p28Var, this, 84);
        this.k2 = il9.b(new rx7(p28Var, this, 86, b));
        this.l2 = sh5.i(p28Var, this, 85);
        this.m2 = sh5.i(p28Var, this, 87);
        this.n2 = sh5.i(p28Var, this, 88);
    }

    public final m3v A() {
        p28 p28Var = this.e;
        return new m3v((mpv) p28Var.V7.get(), (ofy) p28Var.c3.get(), (io6) p28Var.M2.get());
    }

    public final hys B() {
        p28 p28Var = this.e;
        return new hys((hz0) p28Var.T2.get(), (s9) p28Var.V2.get(), (ofy) p28Var.c3.get());
    }

    public final tnt C() {
        p28 p28Var = this.e;
        return new tnt((s9) p28Var.V2.get(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b));
    }

    public final f000 D() {
        p28 p28Var = this.e;
        return new f000((hgc) p28Var.r3.get(), new vi((hz0) p28Var.T2.get(), (byte) 6));
    }

    public final el20 E() {
        pl1 pl1VarA = xfg.a(20);
        pl1VarA.g(g5q.class, this.y);
        pl1VarA.g(ihs.class, this.B);
        pl1VarA.g(iet.class, this.C);
        pl1VarA.g(mgt.class, this.D);
        pl1VarA.g(art.class, this.E);
        pl1VarA.g(net.class, this.G);
        pl1VarA.g(xcp.class, this.H);
        pl1VarA.g(b9y.class, this.N);
        pl1VarA.g(gyi.class, this.R);
        pl1VarA.g(g0k.class, this.T);
        pl1VarA.g(dms.class, this.V);
        pl1VarA.g(hxf.class, this.W);
        pl1VarA.g(f7k.class, this.i1);
        pl1VarA.g(vzf.class, this.B1);
        pl1VarA.g(q3c.class, this.R1);
        pl1VarA.g(gxj.class, this.Y1);
        pl1VarA.g(xdo.class, this.Z1);
        pl1VarA.g(ekb.class, this.a2);
        pl1VarA.g(tmw.class, this.b2);
        pl1VarA.g(m230.class, this.c2);
        return new el20(pl1VarA.d(true));
    }

    public final k3l a() {
        p28 p28Var = this.e;
        return new k3l(new iee((ozq) p28Var.u3.get()), (wde) p28Var.Wa.get(), p28Var.z(), (ao6) p28Var.ha.get(), (hz0) p28Var.T2.get(), (tfj) p28Var.D2.get());
    }

    public final qi9 b() {
        pl1 pl1VarA = xfg.a(95);
        p28 p28Var = this.e;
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
        pl1VarA.g(HomepageFragment.class, this.f);
        pl1VarA.g(ExploreFragment.class, this.g);
        pl1VarA.g(GdprEmailSignupFragment.class, this.h);
        pl1VarA.g(SaveToListBottomSheetFragment.class, this.i);
        pl1VarA.g(MapDisplayFragment.class, this.j);
        return new qi9(pl1VarA.d(true));
    }

    public final ftg c() {
        p28 p28Var = this.e;
        return new ftg(p28Var.i1(), (v1k) p28Var.s5.get(), p28Var.G(), p28Var.P(), a(), (mgm) p28Var.p8.get());
    }

    public final iib d() {
        return new iib((j6b) this.e.r3.get(), (byte) 0);
    }

    public final iu e() {
        p28 p28Var = this.e;
        rt60 rt60VarR = p28Var.R();
        dne dneVar = (dne) this.C1.get();
        ofy ofyVar = (ofy) p28Var.c3.get();
        ncj ncjVar = (ncj) p28Var.xb.get();
        v7b v7bVar = (v7b) p28Var.wb.get();
        dfo dfoVar = new dfo(p28Var.R(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), new un8(p28Var.I3));
        ene eneVar = (ene) p28Var.u4.get();
        anc ancVarM0 = p28Var.m0();
        dneVar.getClass();
        ofyVar.getClass();
        ncjVar.getClass();
        v7bVar.getClass();
        eneVar.getClass();
        iu iuVar = new iu();
        iuVar.a = rt60VarR;
        iuVar.b = dneVar;
        iuVar.c = ofyVar;
        iuVar.d = ncjVar;
        iuVar.e = v7bVar;
        iuVar.f = dfoVar;
        iuVar.g = eneVar;
        iuVar.h = ancVarM0;
        return iuVar;
    }

    public final mq50 f() {
        p28 p28Var = this.e;
        return new mq50((yza) p28Var.y4.get(), (mpv) p28Var.V7.get(), (ofy) p28Var.c3.get());
    }

    public final ga6 g() {
        p28 p28Var = this.e;
        return new ga6((h2r) p28Var.s4.get(), (g4y) p28Var.I3.get(), new xg8((ozq) p28Var.u3.get()));
    }

    public final fzq h() {
        p28 p28Var = this.e;
        h1h h1hVar = (h1h) p28Var.vb.get();
        yza yzaVar = (yza) p28Var.y4.get();
        ofy ofyVar = (ofy) p28Var.c3.get();
        h1hVar.getClass();
        yzaVar.getClass();
        ofyVar.getClass();
        rt60 rt60Var = new rt60();
        rt60Var.b = h1hVar;
        rt60Var.c = yzaVar;
        rt60Var.d = ofyVar;
        return new fzq(rt60Var, (ofy) p28Var.c3.get());
    }

    public final dse i() {
        p28 p28Var = this.e;
        return new dse((r7s) p28Var.d7.get(), (pcz) p28Var.Q7.get(), (sfk) p28Var.E5.get(), (gvi) p28Var.a7.get(), (io6) p28Var.M2.get());
    }

    public final un8 j() {
        return new un8((vse) this.G1.get());
    }

    public final vxe k() {
        p28 p28Var = this.e;
        n030 n030VarL = p28Var.L();
        o220 o220Var = (o220) p28Var.da.get();
        s9 s9Var = (s9) p28Var.V2.get();
        vo5 vo5Var = p28Var.k0;
        xyb xybVar = (xyb) p28Var.ea.get();
        xybVar.getClass();
        xyb xybVar2 = (xyb) p28Var.ea.get();
        xybVar2.getClass();
        voe voeVar = new voe(xybVar, xybVar2, (slw) p28Var.K7.get());
        xyb xybVar3 = (xyb) p28Var.ea.get();
        xybVar3.getClass();
        return new vxe(n030VarL, o220Var, s9Var, voeVar, xybVar3, new sx5(), new hw5(), (slw) p28Var.K7.get(), (tfj) p28Var.D2.get(), (io6) p28Var.l3.get());
    }

    public final qdf l() {
        return new qdf((hz0) this.e.T2.get(), (byte) 0);
    }

    public final hjf m() {
        p28 p28Var = this.e;
        return new hjf((ozq) p28Var.u3.get(), (s9) p28Var.V2.get());
    }

    public final jjf n() {
        p28 p28Var = this.e;
        return new jjf((ozq) p28Var.u3.get(), (s9) p28Var.V2.get());
    }

    public final d9b o() {
        p28 p28Var = this.e;
        i77 i77Var = new i77((hz0) p28Var.T2.get(), (io6) p28Var.M2.get(), (byte) 2);
        d9b d9bVar = new d9b();
        d9bVar.c = i77Var;
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        d9bVar.d = m4wVarC;
        d9bVar.e = m4wVarC;
        e6x e6xVarO = al6.O(h9b.a);
        d9bVar.f = e6xVarO;
        d9bVar.g = oo3.s(e6xVarO);
        return d9bVar;
    }

    public final jad p() {
        p28 p28Var = this.e;
        return new jad((xac) p28Var.n9.get(), (qac) p28Var.r9.get(), (lhg) p28Var.pa.get(), (gmf) p28Var.s9.get());
    }

    public final anc q() {
        p28 p28Var = this.e;
        return new anc(p28Var.k1(), (xry) p28Var.Db.get());
    }

    public final zt9 r() {
        p28 p28Var = this.e;
        n6g n6gVar = (n6g) p28Var.ra.get();
        iqh iqhVar = new iqh((ozq) p28Var.u3.get(), p28Var.r1());
        String[] stringArray = p28Var.c.b.getResources().getStringArray(R.array.gdpr_country_codes);
        stringArray.getClass();
        return new zt9(n6gVar, iqhVar, stringArray, (io6) p28Var.M2.get(), (ofy) p28Var.c3.get());
    }

    public final zt9 s() {
        p28 p28Var = this.e;
        return new zt9((gvi) p28Var.a7.get(), (s0o) p28Var.N3.get(), (ysi) this.Q.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get());
    }

    @Override // defpackage.p61
    public final void t(Object obj) {
        HomepageActivity homepageActivity = (HomepageActivity) obj;
        p28 p28Var = this.e;
        homepageActivity.h = (ast) p28Var.n6.get();
        homepageActivity.k = (ofy) p28Var.c3.get();
        homepageActivity.l = (ConnectivityManager) p28Var.W2.get();
        homepageActivity.m = (s0o) p28Var.N3.get();
        homepageActivity.n = b();
        il9.a(p28Var.Q7);
        homepageActivity.q = (hz0) p28Var.T2.get();
        homepageActivity.r = (xo1) p28Var.J9.get();
        il9.a(p28Var.K9);
        homepageActivity.s = (s9) p28Var.V2.get();
        homepageActivity.t = (io6) p28Var.x8.get();
        homepageActivity.u = (io6) p28Var.M2.get();
        homepageActivity.v = (u8h) p28Var.p4.get();
        homepageActivity.w = p28Var.P1();
        homepageActivity.x = p28Var.a0();
        homepageActivity.y = p28Var.n1();
        homepageActivity.z = (fbr) this.n.get();
        homepageActivity.A = il9.a(p28Var.S8);
        homepageActivity.I = (xyb) p28Var.ea.get();
        homepageActivity.J = new d810((q810) p28Var.M7.get(), (ofy) p28Var.c3.get(), new vu4((ofy) p28Var.c3.get(), new qdf((hz0) p28Var.T2.get(), (byte) 1)), new a((ofy) p28Var.c3.get(), (ybp) p28Var.E7.get(), (to6) p28Var.L2.get(), (l9p) this.o.get()), new com.alltrails.area.download.ui.alert.a((sz1) this.p.get()));
        homepageActivity.K = E();
        hm2 hm2Var = (hm2) p28Var.U2.get();
        sfk sfkVar = (sfk) p28Var.E5.get();
        ti00 ti00Var = (ti00) p28Var.r5.get();
        io6 io6Var = (io6) p28Var.M2.get();
        hm2Var.getClass();
        sfkVar.getClass();
        ti00Var.getClass();
        io6Var.getClass();
        homepageActivity.L = il9.a(p28Var.aa);
        homepageActivity.N = il9.a(p28Var.U6);
        homepageActivity.P = il9.a(this.d2);
        homepageActivity.R = il9.a(this.e2);
        homepageActivity.T = il9.a(this.f2);
        homepageActivity.V = il9.a(this.g2);
        homepageActivity.X = p28Var.g1();
        homepageActivity.Y = new gwp((ozq) p28Var.u3.get());
        homepageActivity.Z = (da2) this.h2.get();
        p28Var.W0();
        homepageActivity.i1 = w();
    }

    public final g7 u() {
        l24 l24Var = (l24) this.X1.get();
        p28 p28Var = this.e;
        return new g7(l24Var, (Resources) p28Var.J2.get(), (ofy) p28Var.c3.get(), p28Var.m0());
    }

    public final czj v() {
        return new czj((ozq) this.e.u3.get());
    }

    public final phm w() {
        p28 p28Var = this.e;
        return new phm(new wvp((hz0) p28Var.T2.get(), p28Var.g1(), new gwp((ozq) p28Var.u3.get()), new awp((ozq) p28Var.u3.get()), new yvp((ozq) p28Var.u3.get())), (io6) p28Var.M2.get());
    }

    public final sb60 x() {
        return new sb60((yza) this.e.y4.get(), (sca) this.q.get(), (tfa) this.r.get(), (lna) this.s.get(), (wca) this.t.get(), (nga) this.u.get());
    }

    public final ki8 y() {
        return new ki8((hgc) this.e.r3.get(), (byte) 2);
    }

    public final zdk z() {
        return new zdk((yza) this.e.y4.get(), (sda) this.v.get(), (uma) this.w.get(), (cna) this.x.get());
    }
}
