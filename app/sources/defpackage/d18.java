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
import com.alltrails.alltrails.ui.navigator.NavigatorComposeFragment;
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
import com.alltrails.alltrails.ui.user.stats.v2.UserStatsV2Fragment;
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
import dagger.android.support.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d18 implements p61 {
    public final dor A;
    public final dor B;
    public final dor C;
    public final dor D;
    public final Object E;
    public final Object F;
    public final Object G;
    public final dor H;
    public final dor I;
    public final dor J;
    public final dor K;
    public final dor L;
    public final dor M;
    public final dor N;
    public final dor O;
    public final dor P;
    public final dor Q;
    public final /* synthetic */ byte b = 2;
    public final pk5 c;
    public final p28 d;
    public final dor e;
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

    public d18(p28 p28Var, gw7 gw7Var, wku wkuVar, pk5 pk5Var, UserStatsV2Fragment userStatsV2Fragment) {
        this.d = p28Var;
        this.G = gw7Var;
        this.E = wkuVar;
        this.F = userStatsV2Fragment;
        this.c = pk5Var;
        this.e = gdw.a(new kx7(p28Var, gw7Var, this, 1, (byte) 15));
        byte b = 15;
        this.f = gdw.a(new kx7(p28Var, gw7Var, this, 2, b));
        this.g = gdw.a(new kx7(p28Var, gw7Var, this, 3, b));
        this.h = gdw.a(new kx7(p28Var, gw7Var, this, 4, b));
        this.i = gdw.a(new kx7(p28Var, gw7Var, this, 5, b));
        this.H = new kx7(p28Var, gw7Var, this, 0, b);
        this.j = gdw.a(new kx7(p28Var, gw7Var, this, 7, b));
        this.k = gdw.a(new kx7(p28Var, gw7Var, this, 8, b));
        this.I = new kx7(p28Var, gw7Var, this, 6, b);
        this.J = new kx7(p28Var, gw7Var, this, 9, b);
        this.K = new kx7(p28Var, gw7Var, this, 10, b);
        this.L = new kx7(p28Var, gw7Var, this, 11, b);
        this.l = gdw.a(new kx7(p28Var, gw7Var, this, 13, b));
        this.M = new kx7(p28Var, gw7Var, this, 12, b);
        this.N = new kx7(p28Var, gw7Var, this, 14, b);
        this.m = gdw.a(new kx7(p28Var, gw7Var, this, 16, b));
        this.n = gdw.a(new kx7(p28Var, gw7Var, this, 17, b));
        this.o = gdw.a(new kx7(p28Var, gw7Var, this, 18, b));
        this.p = gdw.a(new kx7(p28Var, gw7Var, this, 19, b));
        this.q = gdw.a(new kx7(p28Var, gw7Var, this, 20, b));
        this.O = new kx7(p28Var, gw7Var, this, 15, b);
        this.r = il9.b(new kx7(p28Var, gw7Var, this, 22, b));
        this.s = gdw.a(new kx7(p28Var, gw7Var, this, 23, b));
        this.P = new kx7(p28Var, gw7Var, this, 24, b);
        this.t = gdw.a(new kx7(p28Var, gw7Var, this, 27, b));
        this.u = gdw.a(p28Var.C9);
        this.v = gdw.a(new kx7(p28Var, gw7Var, this, 26, b));
        this.Q = new kx7(p28Var, gw7Var, this, 25, b);
        this.w = il9.b(new kx7(p28Var, gw7Var, this, 21, b));
        this.x = il9.b(new kx7(p28Var, gw7Var, this, 30, b));
        this.y = il9.b(new kx7(p28Var, gw7Var, this, 31, b));
        this.z = il9.b(new kx7(p28Var, gw7Var, this, 32, b));
        this.A = il9.b(new kx7(p28Var, gw7Var, this, 33, b));
        this.B = il9.b(new kx7(p28Var, gw7Var, this, 34, b));
        this.C = gdw.a(new kx7(p28Var, gw7Var, this, 29, b));
        this.D = gdw.a(new kx7(p28Var, gw7Var, this, 28, b));
    }

    public final cu a() {
        byte b = this.b;
        Object obj = this.G;
        p28 p28Var = this.d;
        pk5 pk5Var = this.c;
        switch (b) {
            case 0:
                return gzs.a(pk5Var, (hm2) p28Var.k3.get(), (mk1) ((y08) obj).d3.get(), (u8h) p28Var.p4.get());
            case 1:
                return gzs.a(pk5Var, (hm2) p28Var.k3.get(), (TripAssistantActivity) obj, (u8h) p28Var.p4.get());
            default:
                return gzs.a(pk5Var, (hm2) p28Var.k3.get(), (mk1) ((dor) ((gw7) obj).f).get(), (u8h) p28Var.p4.get());
        }
    }

    public final iu b() {
        byte b = this.b;
        p28 p28Var = this.d;
        Object obj = this.G;
        switch (b) {
            case 0:
                return gzs.b(this.c, (mk1) ((y08) obj).d3.get(), a(), new w9t(p28Var.f2(), p28Var.g2(), new swf((ti00) p28Var.r5.get())), g(), (to6) p28Var.L2.get(), (baw) p28Var.S8.get());
            case 1:
                return gzs.b(this.c, (TripAssistantActivity) obj, a(), new w9t(p28Var.f2(), p28Var.g2(), new swf((ti00) p28Var.r5.get())), g(), (to6) p28Var.L2.get(), (baw) p28Var.S8.get());
            default:
                return gzs.b(this.c, (mk1) ((dor) ((gw7) obj).f).get(), a(), new w9t(p28Var.f2(), p28Var.g2(), new swf((ti00) p28Var.r5.get())), g(), (to6) p28Var.L2.get(), (baw) p28Var.S8.get());
        }
    }

    public k3l c() {
        byte b = this.b;
        p28 p28Var = this.d;
        switch (b) {
            case 0:
                return new k3l(((y08) this.G).g(), (wde) p28Var.Wa.get(), p28Var.z(), (ao6) p28Var.ha.get(), (hz0) p28Var.T2.get(), (tfj) p28Var.D2.get());
            default:
                return new k3l(new iee((ozq) p28Var.u3.get()), (wde) p28Var.Wa.get(), p28Var.z(), (ao6) p28Var.ha.get(), (hz0) p28Var.T2.get(), (tfj) p28Var.D2.get());
        }
    }

    public ey7 d() {
        p28 p28Var = this.d;
        return new ey7((ofy) p28Var.c3.get(), il9.a((kx7) this.O), il9.a(p28Var.P2), il9.a(p28Var.S8), il9.a(p28Var.ia), il9.a((kx7) this.Q), il9.a((kx7) this.P), il9.a(this.p), il9.a(this.k));
    }

    public ga6 e() {
        byte b = this.b;
        p28 p28Var = this.d;
        switch (b) {
            case 1:
                break;
        }
        return new ga6((h2r) p28Var.s4.get(), (g4y) p28Var.I3.get(), new xg8((ozq) p28Var.u3.get()));
    }

    public phm f() {
        p28 p28Var = this.d;
        return new phm(new wvp((hz0) p28Var.T2.get(), p28Var.g1(), new gwp((ozq) p28Var.u3.get()), new awp((ozq) p28Var.u3.get()), new yvp((ozq) p28Var.u3.get())), (io6) p28Var.M2.get());
    }

    public final w120 g() {
        byte b = this.b;
        p28 p28Var = this.d;
        pk5 pk5Var = this.c;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return gzs.h(pk5Var, (o220) p28Var.da.get(), (p120) p28Var.h3.get());
    }

    @Override // defpackage.p61
    public final void t(Object obj) {
        byte b = this.b;
        dor dorVar = this.O;
        dor dorVar2 = this.M;
        dor dorVar3 = this.J;
        dor dorVar4 = this.I;
        dor dorVar5 = this.H;
        Object obj2 = this.G;
        dor dorVar6 = this.q;
        p28 p28Var = this.d;
        dor dorVar7 = this.N;
        dor dorVar8 = this.L;
        dor dorVar9 = this.K;
        switch (b) {
            case 0:
                NavigatorComposeFragment navigatorComposeFragment = (NavigatorComposeFragment) obj;
                y08 y08Var = (y08) obj2;
                a.a(navigatorComposeFragment, y08Var.e());
                navigatorComposeFragment.viewModelFactory = y08Var.Q();
                navigatorComposeFragment.telemetry = (ofy) p28Var.c3.get();
                navigatorComposeFragment.c = (aqu) this.i.get();
                navigatorComposeFragment.d = (xak) p28Var.la.get();
                navigatorComposeFragment.e = (itj) y08Var.d2.get();
                mr5 mr5Var = y08Var.b;
                hki.a(mr5Var);
                qgm qgmVar = new qgm();
                al6.O(y44.CLASSIC);
                navigatorComposeFragment.f = qgmVar;
                navigatorComposeFragment.g = (ugm) y08Var.R2.get();
                navigatorComposeFragment.h = y08Var.E();
                navigatorComposeFragment.i = y08Var.F();
                navigatorComposeFragment.j = (ozq) p28Var.u3.get();
                navigatorComposeFragment.k = (g0r) p28Var.A2.get();
                navigatorComposeFragment.l = il9.a(y08Var.S2);
                navigatorComposeFragment.m = hki.a(mr5Var);
                navigatorComposeFragment.n = (r7s) p28Var.d7.get();
                navigatorComposeFragment.o = (hz0) p28Var.T2.get();
                navigatorComposeFragment.p = new t2h((qim) p28Var.rc.get());
                navigatorComposeFragment.q = (qim) p28Var.rc.get();
                navigatorComposeFragment.r = f();
                navigatorComposeFragment.s = (daj) p28Var.U6.get();
                navigatorComposeFragment.t = (nhf) this.j.get();
                navigatorComposeFragment.u = p28Var.v1();
                navigatorComposeFragment.v = (yti) p28Var.ua.get();
                navigatorComposeFragment.w = p28Var.g1();
                navigatorComposeFragment.x = new zvp((ozq) p28Var.u3.get());
                navigatorComposeFragment.y = (nd10) p28Var.sc.get();
                navigatorComposeFragment.z = (da2) ((kx7) dorVar7).get();
                navigatorComposeFragment.A = y08Var.G();
                navigatorComposeFragment.B = il9.a(y08Var.x2);
                cn3.D(tvu.e);
                navigatorComposeFragment.C = new pv5(new hw5());
                navigatorComposeFragment.D = (zd8) y08Var.I2.get();
                navigatorComposeFragment.E = (baw) p28Var.S8.get();
                navigatorComposeFragment.F = new t5a((baw) p28Var.S8.get(), new ypu((byte) 1), (jlx) this.k.get(), (ghv) dorVar6.get(), (wgc) this.r.get());
                navigatorComposeFragment.G = (ene) p28Var.u4.get();
                p28Var.L();
                navigatorComposeFragment.H = new ez6((hgc) p28Var.r3.get(), (byte) 2);
                navigatorComposeFragment.I = p28Var.C();
                navigatorComposeFragment.J = new wv((hgc) p28Var.r3.get(), (byte) 6);
                navigatorComposeFragment.K = p28Var.q1();
                navigatorComposeFragment.L = (xac) p28Var.n9.get();
                navigatorComposeFragment.M = (qac) p28Var.r9.get();
                navigatorComposeFragment.N = (u8h) p28Var.p4.get();
                navigatorComposeFragment.O = (io6) p28Var.x8.get();
                navigatorComposeFragment.P = (io6) p28Var.l3.get();
                navigatorComposeFragment.T = (c18) dorVar9.get();
                NavigatorActivity navigatorActivity = y08Var.c;
                navigatorComposeFragment.U = new pxn(navigatorActivity);
                p28 p28Var2 = y08Var.i;
                navigatorComposeFragment.V = new tab((s9) p28Var2.V2.get(), (u8h) p28Var2.p4.get());
                navigatorComposeFragment.W = new ipl();
                navigatorComposeFragment.X = p28Var.E0();
                navigatorComposeFragment.B1 = (fx7) dorVar8.get();
                p28Var.y2();
                navigatorComposeFragment.P1 = p28Var.s1();
                uqe uqeVar = new uqe((k8r) p28Var2.b6.get());
                ofy ofyVar = (ofy) p28Var2.c3.get();
                p5w p5wVar = (p5w) p28Var2.O9.get();
                hz0 hz0Var = (hz0) p28Var2.T2.get();
                hz0Var.getClass();
                navigatorComposeFragment.Q1 = new ozv(uqeVar, ofyVar, p5wVar, new d4w(navigatorActivity, hz0Var, ys0.Map));
                navigatorComposeFragment.R1 = (w4u) p28Var.ga.get();
                break;
            case 1:
                TripAssistantActivity tripAssistantActivity = (TripAssistantActivity) obj;
                dor dorVar10 = this.o;
                tripAssistantActivity.c = (aqu) dorVar10.get();
                tripAssistantActivity.d = (bv00) this.p.get();
                tripAssistantActivity.e = (uwl) dorVar6.get();
                tripAssistantActivity.f = (jiu) ((k28) dorVar5).get();
                tripAssistantActivity.g = (baw) p28Var.S8.get();
                pl1 pl1VarA = xfg.a(8);
                pl1VarA.g(g5q.class, (k28) dorVar4);
                pl1VarA.g(ihs.class, (k28) dorVar3);
                pl1VarA.g(iet.class, (k28) dorVar9);
                pl1VarA.g(mgt.class, (k28) dorVar8);
                pl1VarA.g(art.class, (k28) dorVar2);
                pl1VarA.g(net.class, (k28) dorVar7);
                pl1VarA.g(xcp.class, (k28) dorVar);
                pl1VarA.g(b9y.class, (k28) this.P);
                el20 el20Var = new el20(pl1VarA.d(true));
                aqu aquVar = (aqu) dorVar10.get();
                ofy ofyVar2 = (ofy) p28Var.c3.get();
                aquVar.getClass();
                ofyVar2.getClass();
                tnt tntVar = new tnt();
                tntVar.b = el20Var;
                tntVar.c = aquVar;
                tntVar.d = ofyVar2;
                uwl uwlVar = (uwl) dorVar6.get();
                uwlVar.getClass();
                zd00 zd00Var = new zd00(tntVar, uwlVar, (byte) 12);
                int i = cgg.d;
                tripAssistantActivity.h = new xgw(zd00Var);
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
                pl1VarA2.g(SaveToListBottomSheetFragment.class, (k28) this.Q);
                tripAssistantActivity.i = new qi9(pl1VarA2.d(true));
                break;
            default:
                UserStatsV2Fragment userStatsV2Fragment = (UserStatsV2Fragment) obj;
                a.a(userStatsV2Fragment, ((gw7) obj2).c());
                pl1 pl1VarA3 = xfg.a(8);
                pl1VarA3.g(g5q.class, (kx7) dorVar5);
                pl1VarA3.g(ihs.class, (kx7) dorVar4);
                pl1VarA3.g(iet.class, (kx7) dorVar3);
                pl1VarA3.g(mgt.class, (kx7) dorVar9);
                pl1VarA3.g(art.class, (kx7) dorVar8);
                pl1VarA3.g(net.class, (kx7) dorVar2);
                pl1VarA3.g(xcp.class, (kx7) dorVar7);
                pl1VarA3.g(b9y.class, (kx7) dorVar);
                userStatsV2Fragment.viewModelFactory = new el20(pl1VarA3.d(true));
                userStatsV2Fragment.telemetry = (ofy) p28Var.c3.get();
                userStatsV2Fragment.b = (prj) this.w.get();
                userStatsV2Fragment.c = (sfk) p28Var.E5.get();
                userStatsV2Fragment.d = (aqu) this.D.get();
                break;
        }
    }

    public d18(p28 p28Var, y08 y08Var, us5 us5Var, pk5 pk5Var, NavigatorComposeFragment navigatorComposeFragment) {
        this.d = p28Var;
        this.G = y08Var;
        this.c = pk5Var;
        this.E = us5Var;
        this.F = navigatorComposeFragment;
        this.e = sh5.n(p28Var, y08Var, this, 2);
        this.f = sh5.n(p28Var, y08Var, this, 3);
        this.g = sh5.n(p28Var, y08Var, this, 1);
        this.M = new kx7(p28Var, y08Var, this, 5, (byte) 8);
        this.h = sh5.n(p28Var, y08Var, this, 4);
        this.i = sh5.n(p28Var, y08Var, this, 0);
        byte b = 8;
        this.j = il9.b(new kx7(p28Var, y08Var, this, 6, b));
        this.N = new kx7(p28Var, y08Var, this, 7, b);
        this.k = sh5.n(p28Var, y08Var, this, 8);
        this.l = sh5.n(p28Var, y08Var, this, 13);
        this.m = sh5.n(p28Var, y08Var, this, 12);
        this.n = gdw.a(new kx7(p28Var, y08Var, this, 11, b));
        this.O = new kx7(p28Var, y08Var, this, 10, b);
        this.P = new kx7(p28Var, y08Var, this, 15, b);
        this.Q = new kx7(p28Var, y08Var, this, 14, b);
        this.o = sh5.n(p28Var, y08Var, this, 17);
        this.p = gdw.a(new kx7(p28Var, y08Var, this, 16, b));
        this.q = sh5.n(p28Var, y08Var, this, 9);
        this.r = sh5.n(p28Var, y08Var, this, 18);
        this.s = sh5.n(p28Var, y08Var, this, 21);
        this.t = sh5.n(p28Var, y08Var, this, 20);
        this.u = sh5.n(p28Var, y08Var, this, 22);
        this.v = sh5.n(p28Var, y08Var, this, 25);
        this.w = sh5.n(p28Var, y08Var, this, 24);
        this.x = sh5.n(p28Var, y08Var, this, 26);
        this.y = sh5.n(p28Var, y08Var, this, 27);
        this.z = sh5.n(p28Var, y08Var, this, 28);
        this.A = sh5.n(p28Var, y08Var, this, 29);
        this.B = sh5.n(p28Var, y08Var, this, 30);
        this.C = sh5.n(p28Var, y08Var, this, 31);
        this.D = sh5.n(p28Var, y08Var, this, 32);
        this.H = sh5.n(p28Var, y08Var, this, 23);
        this.I = sh5.n(p28Var, y08Var, this, 33);
        this.J = sh5.n(p28Var, y08Var, this, 34);
        this.K = sh5.n(p28Var, y08Var, this, 19);
        this.L = sh5.n(p28Var, y08Var, this, 35);
    }

    public d18(p28 p28Var, usu usuVar, u4u u4uVar, pk5 pk5Var, iyu iyuVar, TripAssistantActivity tripAssistantActivity) {
        this.d = p28Var;
        this.c = pk5Var;
        this.E = iyuVar;
        this.F = usuVar;
        this.G = tripAssistantActivity;
        byte b = 11;
        this.e = gdw.a(new k28(p28Var, this, 3, b));
        this.f = gdw.a(new k28(p28Var, this, 2, b));
        this.g = gdw.a(new k28(p28Var, this, 4, b));
        this.h = gdw.a(new k28(p28Var, this, 6, b));
        this.i = gdw.a(p28Var.C9);
        this.j = gdw.a(new k28(p28Var, this, 5, b));
        this.k = gdw.a(new k28(p28Var, this, 7, b));
        this.l = gdw.a(new k28(p28Var, this, 1, b));
        this.m = il9.b(new k28(p28Var, this, 9, b));
        this.n = gdw.a(new k28(p28Var, this, 8, b));
        this.o = gdw.a(new k28(p28Var, this, 0, b));
        this.p = il9.b(new k28(p28Var, this, 10, b));
        this.q = il9.b(new k28(p28Var, this, b, b));
        this.H = new k28(p28Var, this, 12, b);
        this.r = gdw.a(new k28(p28Var, this, 14, b));
        this.s = gdw.a(new k28(p28Var, this, 15, b));
        this.t = gdw.a(new k28(p28Var, this, 16, b));
        this.u = gdw.a(new k28(p28Var, this, 17, b));
        this.v = gdw.a(new k28(p28Var, this, 18, b));
        this.I = new k28(p28Var, this, 13, b);
        this.w = gdw.a(new k28(p28Var, this, 20, b));
        this.x = gdw.a(new k28(p28Var, this, 21, b));
        this.J = new k28(p28Var, this, 19, b);
        this.K = new k28(p28Var, this, 22, b);
        this.L = new k28(p28Var, this, 23, b);
        this.M = new k28(p28Var, this, 24, b);
        this.y = gdw.a(new k28(p28Var, this, 26, b));
        this.N = new k28(p28Var, this, 25, b);
        this.O = new k28(p28Var, this, 27, b);
        this.z = gdw.a(new k28(p28Var, this, 29, b));
        this.A = gdw.a(new k28(p28Var, this, 30, b));
        this.B = gdw.a(new k28(p28Var, this, 31, b));
        this.C = gdw.a(new k28(p28Var, this, 32, b));
        this.D = gdw.a(new k28(p28Var, this, 33, b));
        this.P = new k28(p28Var, this, 28, b);
        this.Q = new k28(p28Var, this, 34, b);
    }
}
