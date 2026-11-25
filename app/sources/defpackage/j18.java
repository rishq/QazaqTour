package defpackage;

import com.alltrails.alltrails.BasePhotoUploadFragment;
import com.alltrails.alltrails.StartActivity;
import com.alltrails.alltrails.community.feed.singlepost.SingleCommunityFeedPostActivity;
import com.alltrails.alltrails.community.page.CommunityActivity;
import com.alltrails.alltrails.component.ConfirmationDialogFragment;
import com.alltrails.alltrails.component.ProgressDialogFragment;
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
import com.alltrails.ar.finder.ui.ArFinderPermissionFragment;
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
import com.alltrails.report.conditions.ui.ReportConditionsActivity;
import com.alltrails.shared.custom.route.gallery.ui.CustomRoutePhotoTourActivity;
import com.alltrails.shared.offline.ui.smartdownloads.SmartDownloadActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j18 implements p61 {
    public final dor A;
    public final e08 A1;
    public final e08 B;
    public final e08 B1;
    public final dor C;
    public final e08 C1;
    public final dor D;
    public final dor D1;
    public final dor E;
    public final dor E1;
    public final dor F;
    public final dor F1;
    public final dor G;
    public final dor G1;
    public final e08 H;
    public final e08 H1;
    public final dor I;
    public final e08 I1;
    public final dor J;
    public final dor K;
    public final dor L;
    public final dor M;
    public final dor N;
    public final dor O;
    public final dor P;
    public final dor Q;
    public final dor R;
    public final dor S;
    public final dor T;
    public final dor U;
    public final dor V;
    public final e08 W;
    public final dor X;
    public final dor Y;
    public final e08 Z;
    public final pk5 b;
    public final pw5 c;
    public final OutdoorLensActivity d;
    public final p28 e;
    public final dor f;
    public final dor g;
    public final dor h;
    public final dor i;
    public final e08 i1;
    public final dor j;
    public final e08 k;
    public final dor l;
    public final dor m;
    public final e08 n;
    public final e08 o;
    public final e08 p;
    public final e08 q;
    public final dor r;
    public final e08 s;
    public final e08 t;
    public final dor u;
    public final dor v;
    public final dor w;
    public final dor x;
    public final dor y;
    public final e08 y1;
    public final e08 z;
    public final e08 z1;

    public j18(p28 p28Var, pw5 pw5Var, pk5 pk5Var, OutdoorLensActivity outdoorLensActivity) {
        this.e = p28Var;
        this.b = pk5Var;
        this.c = pw5Var;
        this.d = outdoorLensActivity;
        this.f = h18.g(p28Var, this, 1);
        this.g = h18.g(p28Var, this, 2);
        this.h = h18.g(p28Var, this, 3);
        this.i = h18.g(p28Var, this, 4);
        this.j = h18.g(p28Var, this, 5);
        byte b = 9;
        this.k = new e08(p28Var, this, 0, b);
        this.l = h18.g(p28Var, this, 7);
        this.m = h18.g(p28Var, this, 8);
        this.n = new e08(p28Var, this, 6, b);
        this.o = new e08(p28Var, this, b, b);
        this.p = new e08(p28Var, this, 10, b);
        this.q = new e08(p28Var, this, 11, b);
        this.r = h18.g(p28Var, this, 13);
        this.s = new e08(p28Var, this, 12, b);
        this.t = new e08(p28Var, this, 14, b);
        this.u = gdw.a(new e08(p28Var, this, 16, b));
        this.v = gdw.a(new e08(p28Var, this, 17, b));
        this.w = gdw.a(new e08(p28Var, this, 18, b));
        this.x = gdw.a(new e08(p28Var, this, 19, b));
        this.y = gdw.a(new e08(p28Var, this, 20, b));
        this.z = new e08(p28Var, this, 15, b);
        this.A = il9.b(new e08(p28Var, this, 23, b));
        this.B = new e08(p28Var, this, 22, b);
        this.C = il9.b(new e08(p28Var, this, 24, b));
        this.D = h18.g(p28Var, this, 25);
        this.E = h18.g(p28Var, this, 26);
        this.F = h18.g(p28Var, this, 28);
        this.G = h18.g(p28Var, this, 27);
        this.H = new e08(p28Var, this, 21, b);
        this.I = h18.g(p28Var, this, 30);
        this.J = gdw.a(new e08(p28Var, this, 33, b));
        this.K = gdw.a(p28Var.C9);
        this.L = h18.g(p28Var, this, 32);
        this.M = gdw.a(new e08(p28Var, this, 31, b));
        this.N = h18.g(p28Var, this, 34);
        this.O = h18.g(p28Var, this, 35);
        this.P = h18.g(p28Var, this, 36);
        this.Q = h18.g(p28Var, this, 38);
        this.R = gdw.a(new e08(p28Var, this, 39, b));
        this.S = h18.g(p28Var, this, 37);
        this.T = h18.g(p28Var, this, 40);
        this.U = h18.g(p28Var, this, 41);
        this.V = h18.g(p28Var, this, 42);
        this.W = new e08(p28Var, this, 29, b);
        this.X = h18.g(p28Var, this, 45);
        this.Y = h18.g(p28Var, this, 44);
        this.Z = new e08(p28Var, this, 43, b);
        this.i1 = new e08(p28Var, this, 46, b);
        this.y1 = new e08(p28Var, this, 47, b);
        this.z1 = new e08(p28Var, this, 48, b);
        this.A1 = new e08(p28Var, this, 49, b);
        this.B1 = new e08(p28Var, this, 50, b);
        this.C1 = new e08(p28Var, this, 51, b);
        this.D1 = h18.g(p28Var, this, 53);
        this.E1 = h18.g(p28Var, this, 55);
        this.F1 = h18.g(p28Var, this, 54);
        this.G1 = h18.g(p28Var, this, 52);
        this.H1 = new e08(p28Var, this, 56, b);
        this.I1 = new e08(p28Var, this, 57, b);
    }

    public final cu a() {
        p28 p28Var = this.e;
        return gzs.a(this.b, (hm2) p28Var.k3.get(), (mk1) this.A.get(), (u8h) p28Var.p4.get());
    }

    public final iu b() {
        mk1 mk1Var = (mk1) this.A.get();
        cu cuVarA = a();
        p28 p28Var = this.e;
        return gzs.b(this.b, mk1Var, cuVarA, new w9t(p28Var.f2(), p28Var.g2(), new swf((ti00) p28Var.r5.get())), i(), (to6) p28Var.L2.get(), (baw) p28Var.S8.get());
    }

    public final k3l c() {
        p28 p28Var = this.e;
        return new k3l(new iee((ozq) p28Var.u3.get()), (wde) p28Var.Wa.get(), p28Var.z(), (ao6) p28Var.ha.get(), (hz0) p28Var.T2.get(), (tfj) p28Var.D2.get());
    }

    public final qi9 d() {
        pl1 pl1VarA = xfg.a(92);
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
        pl1VarA.g(ArFinderPermissionFragment.class, this.H1);
        pl1VarA.g(SaveToListBottomSheetFragment.class, this.I1);
        return new qi9(pl1VarA.d(true));
    }

    public final ftg e() {
        p28 p28Var = this.e;
        return new ftg(p28Var.i1(), (v1k) p28Var.s5.get(), p28Var.G(), p28Var.P(), c(), (mgm) p28Var.p8.get());
    }

    public final om9 f() {
        zyj zyjVar = (zyj) this.C.get();
        zyjVar.getClass();
        return new om9(new jb6(zyjVar.l));
    }

    public final ga6 g() {
        p28 p28Var = this.e;
        return new ga6((h2r) p28Var.s4.get(), (g4y) p28Var.I3.get(), new xg8((ozq) p28Var.u3.get()));
    }

    public final pn3 h() {
        p28 p28Var = this.e;
        return new pn3((ofy) p28Var.c3.get(), p28Var.c.b);
    }

    public final w120 i() {
        p28 p28Var = this.e;
        return gzs.h(this.b, (o220) p28Var.da.get(), (p120) p28Var.h3.get());
    }

    @Override // defpackage.p61
    public final void t(Object obj) {
        OutdoorLensActivity outdoorLensActivity = (OutdoorLensActivity) obj;
        pl1 pl1VarA = xfg.a(15);
        pl1VarA.g(g5q.class, this.k);
        pl1VarA.g(ihs.class, this.n);
        pl1VarA.g(iet.class, this.o);
        pl1VarA.g(mgt.class, this.p);
        pl1VarA.g(art.class, this.q);
        pl1VarA.g(net.class, this.s);
        pl1VarA.g(xcp.class, this.t);
        pl1VarA.g(b9y.class, this.z);
        pl1VarA.g(htn.class, this.H);
        pl1VarA.g(ky1.class, this.W);
        pl1VarA.g(emn.class, this.Z);
        pl1VarA.g(wpn.class, this.i1);
        pl1VarA.g(jrn.class, this.y1);
        pl1VarA.g(geo.class, this.z1);
        pl1VarA.g(cph.class, this.A1);
        outdoorLensActivity.c = new el20(pl1VarA.d(true));
        outdoorLensActivity.d = il9.a(this.B1);
        outdoorLensActivity.f = il9.a(this.C1);
        p28 p28Var = this.e;
        outdoorLensActivity.h = il9.a(p28Var.S8);
        outdoorLensActivity.i = (aqu) this.G1.get();
        outdoorLensActivity.j = d();
        outdoorLensActivity.k = (ofy) p28Var.c3.get();
    }
}
