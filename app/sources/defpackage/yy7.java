package defpackage;

import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.BasePhotoUploadFragment;
import com.alltrails.alltrails.StartActivity;
import com.alltrails.invalid.localmunity.feed.community.PagedCommunityFeedFragment;
import com.alltrails.invalid.localmunity.feed.community.b;
import com.alltrails.invalid.localmunity.feed.singlepost.SingleCommunityFeedPostActivity;
import com.alltrails.invalid.localmunity.page.CommunityActivity;
import com.alltrails.invalid.localponent.ConfirmationDialogFragment;
import com.alltrails.invalid.localponent.ProgressDialogFragment;
import com.alltrails.alltrails.track.recorder.LiveShareNotificationService;
import com.alltrails.alltrails.track.service.TrackRecorderService;
import com.alltrails.alltrails.ui.BaseFragment;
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
import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yy7 implements p61 {
    public final dor A;
    public final dor B;
    public final dor C;
    public final dor D;
    public final Object E;
    public final Object F;
    public final Object G;
    public final Object H;
    public final Object I;
    public final Object J;
    public final Object K;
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
    public final dor W;
    public final dor X;
    public final dor Y;
    public final /* synthetic */ byte b = 1;
    public final pk5 c;
    public final wku d;
    public final p28 e;
    public final dor f;
    public final dor g;
    public final dor h;
    public final dor i;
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
    public final dor z;

    public yy7(p28 p28Var, vo5 vo5Var, wku wkuVar, ypu ypuVar, ir5 ir5Var, pk5 pk5Var, fv5 fv5Var, CustomRouteDetailsActivity customRouteDetailsActivity) {
        this.e = p28Var;
        this.E = vo5Var;
        this.F = customRouteDetailsActivity;
        this.G = ir5Var;
        this.c = pk5Var;
        this.H = ypuVar;
        this.d = wkuVar;
        this.I = fv5Var;
        byte b = HttpConstants.CR;
        this.f = gdw.a(new rx7(p28Var, this, 2, b));
        this.g = gdw.a(new rx7(p28Var, this, 4, b));
        this.h = gdw.a(p28Var.C9);
        this.i = gdw.a(new rx7(p28Var, this, 3, b));
        this.J = new rx7(p28Var, this, 5, b);
        this.j = gdw.a(new rx7(p28Var, this, 6, b));
        this.k = gdw.a(new rx7(p28Var, this, 7, b));
        this.K = new rx7(p28Var, this, 8, b);
        this.l = gdw.a(new rx7(p28Var, this, 1, b));
        this.m = gdw.a(new rx7(p28Var, this, 0, b));
        this.n = gdw.a(new rx7(p28Var, this, 10, b));
        this.o = gdw.a(new rx7(p28Var, this, 11, b));
        this.p = gdw.a(new rx7(p28Var, this, 12, b));
        this.q = gdw.a(new rx7(p28Var, this, b, b));
        this.r = gdw.a(new rx7(p28Var, this, 14, b));
        this.L = new rx7(p28Var, this, 9, b);
        this.s = gdw.a(new rx7(p28Var, this, 16, b));
        this.t = gdw.a(new rx7(p28Var, this, 17, b));
        this.M = new rx7(p28Var, this, 15, b);
        this.N = new rx7(p28Var, this, 18, b);
        this.O = new rx7(p28Var, this, 19, b);
        this.P = new rx7(p28Var, this, 20, b);
        this.u = gdw.a(new rx7(p28Var, this, 22, b));
        this.Q = new rx7(p28Var, this, 21, b);
        this.R = new rx7(p28Var, this, 23, b);
        this.v = gdw.a(new rx7(p28Var, this, 25, b));
        this.w = gdw.a(new rx7(p28Var, this, 26, b));
        this.x = gdw.a(new rx7(p28Var, this, 27, b));
        this.y = gdw.a(new rx7(p28Var, this, 28, b));
        this.z = gdw.a(new rx7(p28Var, this, 29, b));
        this.S = new rx7(p28Var, this, 24, b);
        this.A = gdw.a(new rx7(p28Var, this, 31, b));
        this.T = new rx7(p28Var, this, 30, b);
        this.U = new rx7(p28Var, this, 32, b);
        this.V = new rx7(p28Var, this, 33, b);
        this.B = gdw.a(new rx7(p28Var, this, 36, b));
        this.C = gdw.a(new rx7(p28Var, this, 35, b));
        this.D = gdw.a(new rx7(p28Var, this, 37, b));
        this.W = new rx7(p28Var, this, 34, b);
        this.X = new rx7(p28Var, this, 38, b);
        this.Y = new rx7(p28Var, this, 39, b);
    }

    public cu a() {
        p28 p28Var = this.e;
        return gzs.a(this.c, (hm2) p28Var.k3.get(), (mk1) ((qy7) this.K).I1.get(), (u8h) p28Var.p4.get());
    }

    public final iu b() {
        byte b = this.b;
        p28 p28Var = this.e;
        switch (b) {
            case 0:
                CustomRouteDetailsActivity customRouteDetailsActivity = (CustomRouteDetailsActivity) this.F;
                hm2 hm2Var = (hm2) p28Var.k3.get();
                u8h u8hVar = (u8h) p28Var.p4.get();
                pk5 pk5Var = this.c;
                return gzs.b(pk5Var, customRouteDetailsActivity, gzs.a(pk5Var, hm2Var, customRouteDetailsActivity, u8hVar), new w9t(p28Var.f2(), p28Var.g2(), new swf((ti00) p28Var.r5.get())), i(), (to6) p28Var.L2.get(), (baw) p28Var.S8.get());
            default:
                return gzs.b(this.c, (mk1) ((qy7) this.K).I1.get(), a(), new w9t(p28Var.f2(), p28Var.g2(), new swf((ti00) p28Var.r5.get())), i(), (to6) p28Var.L2.get(), (baw) p28Var.S8.get());
        }
    }

    public vu c() {
        return new vu((s9) this.e.V2.get());
    }

    public final k3l d() {
        byte b = this.b;
        p28 p28Var = this.e;
        switch (b) {
            case 0:
                return new k3l(new iee((ozq) p28Var.u3.get()), (wde) p28Var.Wa.get(), p28Var.z(), (ao6) p28Var.ha.get(), (hz0) p28Var.T2.get(), (tfj) p28Var.D2.get());
            default:
                return new k3l(new iee((ozq) p28Var.u3.get()), (wde) this.s.get(), p28Var.z(), (ao6) p28Var.ha.get(), (hz0) p28Var.T2.get(), (tfj) p28Var.D2.get());
        }
    }

    public ftg e() {
        p28 p28Var = this.e;
        return new ftg(p28Var.i1(), (v1k) p28Var.s5.get(), p28Var.G(), p28Var.P(), d(), (mgm) p28Var.p8.get());
    }

    public sb60 f() {
        Fragment fragment = (Fragment) this.u.get();
        prj prjVar = (prj) this.w.get();
        ygz ygzVar = (ygz) this.t.get();
        jjc jjcVar = (jjc) this.x.get();
        p28 p28Var = this.e;
        return new sb60(fragment, prjVar, ygzVar, jjcVar, p28Var.k(), new tb60(new ki8((hgc) p28Var.r3.get(), (byte) 4), (u8h) p28Var.p4.get()));
    }

    public b350 g() {
        mk1 mk1Var = (mk1) ((qy7) this.K).I1.get();
        BaseFragment baseFragment = (BaseFragment) this.m.get();
        p28 p28Var = this.e;
        return new b350(mk1Var, baseFragment, (g0r) p28Var.A2.get(), p28Var.k(), (mmc) p28Var.ea.get(), new yuf(kzw.e(this.d, (jpi) p28Var.a6.get(), (hm2) p28Var.U2.get()), (byte) 23), (o16) p28Var.Da.get(), (cdo) p28Var.j6.get(), (b0s) p28Var.Na.get(), (hm2) p28Var.k3.get(), (pnc) this.Q.get(), (ene) p28Var.u4.get());
    }

    public final ga6 h() {
        byte b = this.b;
        p28 p28Var = this.e;
        switch (b) {
            case 0:
                break;
        }
        return new ga6((h2r) p28Var.s4.get(), (g4y) p28Var.I3.get(), new xg8((ozq) p28Var.u3.get()));
    }

    public final w120 i() {
        byte b = this.b;
        p28 p28Var = this.e;
        pk5 pk5Var = this.c;
        switch (b) {
            case 0:
                break;
        }
        return gzs.h(pk5Var, (o220) p28Var.da.get(), (p120) p28Var.h3.get());
    }

    @Override // defpackage.p61
    public final void t(Object obj) {
        byte b = this.b;
        dor dorVar = this.Y;
        dor dorVar2 = this.X;
        dor dorVar3 = this.V;
        dor dorVar4 = this.S;
        p28 p28Var = this.e;
        byte b2 = 1;
        switch (b) {
            case 0:
                CustomRouteDetailsActivity customRouteDetailsActivity = (CustomRouteDetailsActivity) obj;
                customRouteDetailsActivity.c = (aqu) this.m.get();
                pl1 pl1VarA = xfg.a(12);
                pl1VarA.g(g5q.class, (rx7) this.L);
                pl1VarA.g(ihs.class, (rx7) this.M);
                pl1VarA.g(iet.class, (rx7) this.N);
                pl1VarA.g(mgt.class, (rx7) this.O);
                pl1VarA.g(art.class, (rx7) this.P);
                pl1VarA.g(net.class, (rx7) this.Q);
                pl1VarA.g(xcp.class, (rx7) this.R);
                pl1VarA.g(b9y.class, (rx7) dorVar4);
                pl1VarA.g(blv.class, (rx7) this.T);
                pl1VarA.g(vjv.class, (rx7) this.U);
                pl1VarA.g(nz5.class, (rx7) dorVar3);
                pl1VarA.g(fs6.class, (rx7) this.W);
                customRouteDetailsActivity.d = new el20(pl1VarA.d(true));
                customRouteDetailsActivity.e = new ykg((r7s) p28Var.d7.get());
                customRouteDetailsActivity.f = (da2) ((rx7) dorVar2).get();
                customRouteDetailsActivity.g = new yuf((u8h) p28Var.p4.get());
                customRouteDetailsActivity.h = new jpl();
                customRouteDetailsActivity.i = (baw) p28Var.S8.get();
                customRouteDetailsActivity.j = p28Var.E0();
                customRouteDetailsActivity.k = new tab((s9) p28Var.V2.get(), (u8h) p28Var.p4.get());
                customRouteDetailsActivity.l = new pw5();
                customRouteDetailsActivity.m = (q810) p28Var.M7.get();
                pl1 pl1VarA2 = xfg.a(91);
                pl1VarA2.g(ModularUpsellFragment.class, p28Var.N0);
                pl1VarA2.g(ProUpgradeActivity.class, p28Var.O0);
                pl1VarA2.g(z13.class, p28Var.P0);
                pl1VarA2.g(v23.class, p28Var.Q0);
                pl1VarA2.g(CalorieInfoActivity.class, p28Var.R0);
                pl1VarA2.g(EditWaypointActivity.class, p28Var.S0);
                pl1VarA2.g(ShareActivity.class, p28Var.T0);
                pl1VarA2.g(StartActivity.class, p28Var.U0);
                pl1VarA2.g(TrackingSaveTrailSelectionListActivity.class, p28Var.V0);
                pl1VarA2.g(TrailAddReviewActivity.class, p28Var.W0);
                pl1VarA2.g(TrailPhotoEditActivity.class, p28Var.X0);
                pl1VarA2.g(PlusWelcomeActivity.class, p28Var.Y0);
                pl1VarA2.g(FullscreenActivity.class, p28Var.Z0);
                pl1VarA2.g(UpgradeRequiredActivity.class, p28Var.a1);
                pl1VarA2.g(AreaTrailListActivity.class, p28Var.b1);
                pl1VarA2.g(AuthActivity.class, p28Var.c1);
                pl1VarA2.g(AuthBottomSheetFragment.class, p28Var.d1);
                pl1VarA2.g(LiveShareNotificationService.class, p28Var.e1);
                pl1VarA2.g(CommunityActivity.class, p28Var.f1);
                pl1VarA2.g(CreateListActivity.class, p28Var.g1);
                pl1VarA2.g(EditProfileActivity.class, p28Var.h1);
                pl1VarA2.g(LocationPromptFragment.class, p28Var.i1);
                pl1VarA2.g(AttributeSelectionDialog.class, p28Var.j1);
                pl1VarA2.g(BasePhotoUploadFragment.class, p28Var.k1);
                pl1VarA2.g(CalorieInfoFragment.class, p28Var.l1);
                pl1VarA2.g(ChoosePhotoTypeDialog.class, p28Var.m1);
                pl1VarA2.g(ConfirmationDialogFragment.class, p28Var.n1);
                pl1VarA2.g(EditWaypointFragment.class, p28Var.o1);
                pl1VarA2.g(ErrorDialog.class, p28Var.p1);
                pl1VarA2.g(ItemSelectionDialog.class, p28Var.q1);
                pl1VarA2.g(MapPhotoUploadMenuFragment.class, p28Var.r1);
                pl1VarA2.g(MapShareFragment.class, p28Var.s1);
                pl1VarA2.g(ProgressDialogFragment.class, p28Var.t1);
                pl1VarA2.g(RecordingTelemetryFragment.class, p28Var.u1);
                pl1VarA2.g(SplitsBottomSheetFragment.class, p28Var.v1);
                pl1VarA2.g(TrailAddReviewFragment.class, p28Var.w1);
                pl1VarA2.g(TrailPhotoEditFragment.class, p28Var.x1);
                pl1VarA2.g(TrailReviewEditBottomSheet.class, p28Var.y1);
                pl1VarA2.g(RecentReviewsDialogFragment.class, p28Var.z1);
                pl1VarA2.g(UiAlertParkDownloadStartedSnackbarFragment.class, p28Var.A1);
                pl1VarA2.g(GalleryPagerActivity.class, p28Var.B1);
                pl1VarA2.g(GuideActivity.class, p28Var.C1);
                pl1VarA2.g(GuidesLandingPageActivity.class, p28Var.D1);
                pl1VarA2.g(HomepageActivity.class, p28Var.E1);
                pl1VarA2.g(HikeTogetherEventActivity.class, p28Var.F1);
                pl1VarA2.g(InterstitialAdActivity.class, p28Var.G1);
                pl1VarA2.g(MapControlsFragment.class, p28Var.H1);
                pl1VarA2.g(NavigatorActivity.class, p28Var.I1);
                pl1VarA2.g(OpenSourceAttributionFragment.class, p28Var.J1);
                pl1VarA2.g(ParkActivity.class, p28Var.K1);
                pl1VarA2.g(ParkDetailsActivity.class, p28Var.L1);
                pl1VarA2.g(ParkDownloadEducationActivity.class, p28Var.M1);
                pl1VarA2.g(PlusEducationHubActivity.class, p28Var.N1);
                pl1VarA2.g(PhotoGalleryActivity.class, p28Var.O1);
                pl1VarA2.g(PrivacyPreferenceChooserBottomSheetFragment.class, p28Var.P1);
                pl1VarA2.g(PlusWelcomeFragment.class, p28Var.Q1);
                pl1VarA2.g(ProfileActivity.class, p28Var.R1);
                pl1VarA2.g(RecordingDetailActivity.class, p28Var.S1);
                pl1VarA2.g(RecordingEditActivity.class, p28Var.T1);
                pl1VarA2.g(RecordingExtendedListActivity.class, p28Var.U1);
                pl1VarA2.g(RecordingShareActivity.class, p28Var.V1);
                pl1VarA2.g(ReferralActivity.class, p28Var.W1);
                pl1VarA2.g(SavedActivity.class, p28Var.X1);
                pl1VarA2.g(TrackRecorderService.class, p28Var.Y1);
                pl1VarA2.g(MapLayerDownloadService.class, p28Var.Z1);
                pl1VarA2.g(AllTrailsWearableListenerService.class, p28Var.a2);
                pl1VarA2.g(AllTrailsBrazeMessagingService.class, p28Var.b2);
                pl1VarA2.g(ShareMemoriesActivity.class, p28Var.c2);
                pl1VarA2.g(AllTrailsSettingsActivity.class, p28Var.d2);
                pl1VarA2.g(SingleCommunityFeedPostActivity.class, p28Var.e2);
                pl1VarA2.g(StampBookActivity.class, p28Var.f2);
                pl1VarA2.g(UserContentListActivity.class, p28Var.g2);
                pl1VarA2.g(UserStatsV2Activity.class, p28Var.h2);
                pl1VarA2.g(WaypointListBottomSheetFragment.class, p28Var.i2);
                pl1VarA2.g(ReportIssueActivity.class, p28Var.j2);
                pl1VarA2.g(MapLayerMenuSheetFragment.class, p28Var.k2);
                pl1VarA2.g(ToolboxActivity.class, p28Var.l2);
                pl1VarA2.g(CustomRouteDetailsActivity.class, p28Var.m2);
                pl1VarA2.g(CustomRouteEditorActivity.class, p28Var.n2);
                pl1VarA2.g(CustomRoutePhotoTourActivity.class, p28Var.o2);
                pl1VarA2.g(LiveShareIntroScreen.class, p28Var.p2);
                pl1VarA2.g(ObservationsActivity.class, p28Var.q2);
                pl1VarA2.g(OutdoorLensActivity.class, p28Var.r2);
                pl1VarA2.g(CropRecordingActivity.class, p28Var.s2);
                pl1VarA2.g(SubscriptionManagementActivity.class, p28Var.t2);
                pl1VarA2.g(ReportConditionsActivity.class, p28Var.u2);
                pl1VarA2.g(TripAssistantActivity.class, p28Var.v2);
                pl1VarA2.g(ActivityMapActivity.class, p28Var.w2);
                pl1VarA2.g(InspirationalContentActivity.class, p28Var.x2);
                pl1VarA2.g(SmartDownloadActivity.class, p28Var.y2);
                pl1VarA2.g(SaveToListBottomSheetFragment.class, (rx7) dorVar);
                customRouteDetailsActivity.n = new qi9(pl1VarA2.d(true));
                customRouteDetailsActivity.o = new lj4((ofy) p28Var.c3.get(), (byte) 1);
                break;
            default:
                PagedCommunityFeedFragment pagedCommunityFeedFragment = (PagedCommunityFeedFragment) obj;
                qy7 qy7Var = (qy7) this.K;
                pagedCommunityFeedFragment.b = qy7Var.b();
                pagedCommunityFeedFragment.f = (aqu) this.l.get();
                pagedCommunityFeedFragment.g = qy7Var.c();
                pagedCommunityFeedFragment.h = (mnc) dorVar4.get();
                pagedCommunityFeedFragment.i = g();
                pagedCommunityFeedFragment.j = (h65) dorVar3.get();
                pagedCommunityFeedFragment.k = (lnc) qy7Var.H1.get();
                pagedCommunityFeedFragment.l = new r65(new nnc(), g(), new a64((s9) p28Var.V2.get()), (ene) p28Var.u4.get());
                pagedCommunityFeedFragment.m = new sju(b2);
                pagedCommunityFeedFragment.n = new ihm((ofy) p28Var.c3.get(), (byte) 2);
                il9.a(p28Var.S8);
                pagedCommunityFeedFragment.o = il9.a(dorVar2);
                pagedCommunityFeedFragment.q = il9.a((kx7) dorVar);
                pagedCommunityFeedFragment.r = (a5j) p28Var.Ca.get();
                break;
        }
    }

    public yy7(p28 p28Var, qy7 qy7Var, b bVar, vo5 vo5Var, wku wkuVar, bkc bkcVar, us5 us5Var, xic xicVar, pk5 pk5Var, PagedCommunityFeedFragment pagedCommunityFeedFragment) {
        this.e = p28Var;
        this.K = qy7Var;
        this.E = bkcVar;
        this.F = xicVar;
        this.G = bVar;
        this.H = pagedCommunityFeedFragment;
        this.I = vo5Var;
        this.J = us5Var;
        this.c = pk5Var;
        this.d = wkuVar;
        this.f = h18.f(p28Var, qy7Var, this, 2);
        this.g = h18.f(p28Var, qy7Var, this, 5);
        this.h = h18.f(p28Var, qy7Var, this, 4);
        this.i = h18.f(p28Var, qy7Var, this, 3);
        byte b = 9;
        this.j = gdw.a(new kx7(p28Var, qy7Var, this, 6, b));
        byte b2 = 9;
        this.L = new kx7(p28Var, qy7Var, this, 7, b2);
        this.M = new kx7(p28Var, qy7Var, this, 8, b2);
        this.k = gdw.a(new kx7(p28Var, qy7Var, this, 1, b2));
        this.l = gdw.a(new kx7(p28Var, qy7Var, this, 0, b2));
        this.m = h18.f(p28Var, qy7Var, this, 10);
        this.N = new kx7(p28Var, qy7Var, this, 12, b);
        this.n = gdw.a(new kx7(p28Var, qy7Var, this, 15, (byte) 9));
        this.o = gdw.a(p28Var.C9);
        this.p = gdw.a(new kx7(p28Var, qy7Var, this, 14, (byte) 9));
        byte b3 = 9;
        this.q = gdw.a(new kx7(p28Var, qy7Var, this, 17, b3));
        this.r = gdw.a(new kx7(p28Var, qy7Var, this, 18, b3));
        this.s = gdw.a(new kx7(p28Var, qy7Var, this, 16, b3));
        this.O = new kx7(p28Var, qy7Var, this, 13, b3);
        this.t = h18.f(p28Var, qy7Var, this, 11);
        this.u = h18.f(p28Var, qy7Var, this, 19);
        this.v = gdw.a(new kx7(p28Var, qy7Var, this, 21, b));
        this.w = h18.f(p28Var, qy7Var, this, 20);
        this.x = gdw.a(new kx7(p28Var, qy7Var, this, 22, b));
        this.y = h18.f(p28Var, qy7Var, this, 25);
        this.z = h18.f(p28Var, qy7Var, this, 24);
        this.A = h18.f(p28Var, qy7Var, this, 23);
        this.B = h18.f(p28Var, qy7Var, this, 26);
        this.C = gdw.a(new kx7(p28Var, qy7Var, this, 27, b));
        this.D = h18.f(p28Var, qy7Var, this, 28);
        this.P = h18.f(p28Var, qy7Var, this, 29);
        this.Q = h18.f(p28Var, qy7Var, this, 31);
        this.R = h18.f(p28Var, qy7Var, this, 30);
        this.S = h18.f(p28Var, qy7Var, this, 9);
        this.T = h18.f(p28Var, qy7Var, this, 33);
        this.U = gdw.a(new kx7(p28Var, qy7Var, this, 34, b));
        this.V = h18.f(p28Var, qy7Var, this, 32);
        this.W = h18.f(p28Var, qy7Var, this, 36);
        this.X = h18.f(p28Var, qy7Var, this, 35);
        this.Y = new kx7(p28Var, qy7Var, this, 37, b);
    }
}
