package defpackage;

import android.net.ConnectivityManager;
import com.alltrails.alltrails.BasePhotoUploadFragment;
import com.alltrails.alltrails.StartActivity;
import com.alltrails.alltrails.community.feed.singlepost.SingleCommunityFeedPostActivity;
import com.alltrails.alltrails.community.page.CommunityActivity;
import com.alltrails.alltrails.component.ConfirmationDialogFragment;
import com.alltrails.alltrails.component.ProgressDialogFragment;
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
import com.alltrails.alltrails.ui.trail.recordings.TrailDetailsRecordingListFragment;
import com.alltrails.alltrails.ui.trail.reviews.TrailAddReviewActivity;
import com.alltrails.alltrails.ui.trail.reviews.TrailAddReviewFragment;
import com.alltrails.alltrails.ui.trail.reviews.TrailReviewEditBottomSheet;
import com.alltrails.alltrails.ui.user.CalorieInfoActivity;
import com.alltrails.alltrails.ui.user.CalorieInfoFragment;
import com.alltrails.alltrails.ui.user.contentlist.UserContentListActivity;
import com.alltrails.alltrails.ui.user.editprofile.EditProfileActivity;
import com.alltrails.alltrails.ui.user.profile.ProfileActivity;
import com.alltrails.alltrails.ui.user.reviews.FirstPartyReviewsFragment;
import com.alltrails.alltrails.ui.user.reviews.selfreviews.SelfReviewsFragment;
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
import java.util.HashSet;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b350 implements p61 {
    public final /* synthetic */ byte b = 0;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final Object k;
    public final Object l;
    public final Object m;
    public final Object n;
    public final Object o;
    public final Object p;
    public final Object q;
    public Object r;

    public b350(mk1 mk1Var, BaseFragment baseFragment, g0r g0rVar, hm2 hm2Var, mmc mmcVar, yuf yufVar, o16 o16Var, cdo cdoVar, b0s b0sVar, hm2 hm2Var2, pnc pncVar, ene eneVar) {
        mk1Var.getClass();
        baseFragment.getClass();
        g0rVar.getClass();
        mmcVar.getClass();
        o16Var.getClass();
        cdoVar.getClass();
        b0sVar.getClass();
        hm2Var2.getClass();
        pncVar.getClass();
        eneVar.getClass();
        this.c = mk1Var;
        this.d = baseFragment;
        this.e = g0rVar;
        this.f = hm2Var;
        this.g = mmcVar;
        this.h = yufVar;
        this.i = o16Var;
        this.j = cdoVar;
        this.k = b0sVar;
        this.l = hm2Var2;
        this.m = pncVar;
        this.n = eneVar;
        baseFragment.getLifecycle().a(mmcVar);
        x93 x93VarJ = x93.J(Boolean.TRUE);
        this.o = x93VarJ;
        boolean zE = g0rVar.e();
        long jP = hm2Var2.k.p();
        boolean zT = hm2Var.k.t();
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        this.p = x93.J(new jmc(mk1Var, zE, c4y.a, eneVar, zT, null, new q56(aaaVar), new jvp(), aaaVar, jP, aaaVar));
        final byte b = 0;
        this.q = myh.b(new Function0(this) { // from class: kmc
            public final /* synthetic */ b350 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                b350 b350Var = this.c;
                switch (b2) {
                    case 0:
                        m7i lifecycle = ((BaseFragment) b350Var.d).getLifecycle();
                        a4y a4yVar = (a4y) ((yuf) b350Var.h).c;
                        lifecycle.a(a4yVar);
                        v93 v93Var = a4yVar.h;
                        v93Var.getClass();
                        return new nhn(xc5.b(new vf3(v93Var, (byte) 5)), (byte) 0);
                    default:
                        x93 x93VarJ2 = x93.J(Boolean.valueOf(((hm2) b350Var.f).k.t()));
                        ((BaseFragment) b350Var.d).getLifecycle().a(new nmc(x93VarJ2, b350Var));
                        return x93VarJ2;
                }
            }
        });
        final byte b2 = 1;
        this.r = myh.b(new Function0(this) { // from class: kmc
            public final /* synthetic */ b350 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                b350 b350Var = this.c;
                switch (b3) {
                    case 0:
                        m7i lifecycle = ((BaseFragment) b350Var.d).getLifecycle();
                        a4y a4yVar = (a4y) ((yuf) b350Var.h).c;
                        lifecycle.a(a4yVar);
                        v93 v93Var = a4yVar.h;
                        v93Var.getClass();
                        return new nhn(xc5.b(new vf3(v93Var, (byte) 5)), (byte) 0);
                    default:
                        x93 x93VarJ2 = x93.J(Boolean.valueOf(((hm2) b350Var.f).k.t()));
                        ((BaseFragment) b350Var.d).getLifecycle().a(new nmc(x93VarJ2, b350Var));
                        return x93VarJ2;
                }
            }
        });
        ut3.l0(ln1.D0(x93VarJ.F(new k8c(new lmc(this, b), (byte) 4)), "FeedParsingResourcesProvider", null, null, new lmc(this, b2), 6), mk1Var);
    }

    public cu a() {
        byte b = this.b;
        Object obj = this.f;
        switch (b) {
            case 2:
                p28 p28Var = (p28) this.g;
                return gzs.a((pk5) obj, (hm2) p28Var.k3.get(), (mk1) ((dor) this.l).get(), (u8h) p28Var.p4.get());
            default:
                lx7 lx7Var = (lx7) obj;
                pk5 pk5Var = lx7Var.b;
                p28 p28Var2 = (p28) this.e;
                return gzs.a(pk5Var, (hm2) p28Var2.k3.get(), (mk1) lx7Var.a, (u8h) p28Var2.p4.get());
        }
    }

    public iu b() {
        byte b = this.b;
        Object obj = this.f;
        switch (b) {
            case 2:
                pk5 pk5Var = (pk5) obj;
                mk1 mk1Var = (mk1) ((dor) this.l).get();
                cu cuVarA = a();
                p28 p28Var = (p28) this.g;
                return gzs.b(pk5Var, mk1Var, cuVarA, new w9t(p28Var.f2(), p28Var.g2(), new swf((ti00) p28Var.r5.get())), f(), (to6) p28Var.L2.get(), (baw) p28Var.S8.get());
            default:
                lx7 lx7Var = (lx7) obj;
                pk5 pk5Var2 = lx7Var.b;
                mk1 mk1Var2 = (mk1) lx7Var.a;
                cu cuVarA2 = a();
                w9t w9tVarE = lx7Var.e();
                w120 w120VarF = f();
                p28 p28Var2 = (p28) this.e;
                return gzs.b(pk5Var2, mk1Var2, cuVarA2, w9tVarE, w120VarF, (to6) p28Var2.L2.get(), (baw) p28Var2.S8.get());
        }
    }

    public k3l c() {
        switch (this.b) {
            case 2:
                p28 p28Var = (p28) this.g;
                return new k3l(new iee((ozq) p28Var.u3.get()), (wde) p28Var.Wa.get(), p28Var.z(), (ao6) p28Var.ha.get(), (hz0) p28Var.T2.get(), (tfj) p28Var.D2.get());
            default:
                p28 p28Var2 = (p28) this.e;
                return new k3l(new iee((ozq) p28Var2.u3.get()), (wde) p28Var2.Wa.get(), p28Var2.z(), (ao6) p28Var2.ha.get(), (hz0) p28Var2.T2.get(), (tfj) p28Var2.D2.get());
        }
    }

    public ftg d() {
        p28 p28Var = (p28) this.g;
        return new ftg(p28Var.i1(), (v1k) p28Var.s5.get(), p28Var.G(), p28Var.P(), c(), (mgm) p28Var.p8.get());
    }

    public ga6 e() {
        switch (this.b) {
            case 2:
                p28 p28Var = (p28) this.g;
                return new ga6((h2r) p28Var.s4.get(), (g4y) p28Var.I3.get(), new xg8((ozq) p28Var.u3.get()));
            default:
                p28 p28Var2 = (p28) this.e;
                return new ga6((h2r) p28Var2.s4.get(), (g4y) p28Var2.I3.get(), new xg8((ozq) p28Var2.u3.get()));
        }
    }

    public w120 f() {
        byte b = this.b;
        Object obj = this.f;
        switch (b) {
            case 2:
                p28 p28Var = (p28) this.g;
                return gzs.h((pk5) obj, (o220) p28Var.da.get(), (p120) p28Var.h3.get());
            default:
                pk5 pk5Var = ((lx7) obj).b;
                p28 p28Var2 = (p28) this.e;
                return gzs.h(pk5Var, (o220) p28Var2.da.get(), (p120) p28Var2.h3.get());
        }
    }

    @Override // defpackage.p61
    public void t(Object obj) {
        byte b = this.b;
        Object obj2 = this.p;
        Object obj3 = this.h;
        Object obj4 = this.m;
        Object obj5 = this.f;
        Object obj6 = this.g;
        switch (b) {
            case 1:
                FirstPartyReviewsFragment firstPartyReviewsFragment = (FirstPartyReviewsFragment) obj;
                q18 q18Var = (q18) obj6;
                firstPartyReviewsFragment.b = q18Var.b();
                pl1 pl1VarA = xfg.a(12);
                pl1VarA.g(g5q.class, q18Var.P);
                pl1VarA.g(ihs.class, q18Var.S);
                pl1VarA.g(iet.class, q18Var.T);
                pl1VarA.g(mgt.class, q18Var.U);
                pl1VarA.g(art.class, q18Var.V);
                pl1VarA.g(net.class, q18Var.X);
                pl1VarA.g(xcp.class, q18Var.Y);
                pl1VarA.g(b9y.class, q18Var.B1);
                pl1VarA.g(dms.class, q18Var.D1);
                pl1VarA.g(mcr.class, q18Var.E1);
                pl1VarA.g(rhv.class, (rx7) obj4);
                pl1VarA.g(hnt.class, (rx7) obj2);
                firstPartyReviewsFragment.f = new el20(pl1VarA.d(true));
                firstPartyReviewsFragment.g = il9.a((dor) this.r);
                break;
            case 2:
                GuideActivity guideActivity = (GuideActivity) obj;
                p28 p28Var = (p28) obj6;
                guideActivity.h = (ast) p28Var.n6.get();
                guideActivity.k = (ofy) p28Var.c3.get();
                guideActivity.l = (ConnectivityManager) p28Var.W2.get();
                guideActivity.m = (s0o) p28Var.N3.get();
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
                pl1VarA2.g(SaveToListBottomSheetFragment.class, (rx7) obj3);
                guideActivity.n = new qi9(pl1VarA2.d(true));
                guideActivity.q = (aqu) ((dor) this.k).get();
                guideActivity.r = il9.a((rx7) obj4);
                guideActivity.t = il9.a(p28Var.va);
                guideActivity.v = (r7s) p28Var.d7.get();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                guideActivity.w = q0bVar;
                guideActivity.x = (da2) ((rx7) this.q).get();
                guideActivity.y = (har) ((dor) this.r).get();
                break;
            case 3:
                SelfReviewsFragment selfReviewsFragment = (SelfReviewsFragment) obj;
                q18 q18Var2 = (q18) obj6;
                selfReviewsFragment.b = q18Var2.b();
                p28 p28Var2 = (p28) obj5;
                pl1 pl1VarA3 = xfg.a(12);
                pl1VarA3.g(g5q.class, q18Var2.P);
                pl1VarA3.g(ihs.class, q18Var2.S);
                pl1VarA3.g(iet.class, q18Var2.T);
                pl1VarA3.g(mgt.class, q18Var2.U);
                pl1VarA3.g(art.class, q18Var2.V);
                pl1VarA3.g(net.class, q18Var2.X);
                pl1VarA3.g(xcp.class, q18Var2.Y);
                pl1VarA3.g(b9y.class, q18Var2.B1);
                pl1VarA3.g(dms.class, q18Var2.D1);
                pl1VarA3.g(mcr.class, q18Var2.E1);
                pl1VarA3.g(rhv.class, (e08) obj4);
                pl1VarA3.g(hnt.class, (e08) obj2);
                selfReviewsFragment.f = new el20(pl1VarA3.d(true));
                selfReviewsFragment.g = (hm2) p28Var2.U2.get();
                selfReviewsFragment.h = (hz0) p28Var2.T2.get();
                selfReviewsFragment.i = (z85) ((dor) this.r).get();
                break;
            default:
                TrailDetailsRecordingListFragment trailDetailsRecordingListFragment = (TrailDetailsRecordingListFragment) obj;
                lx7 lx7Var = (lx7) obj5;
                trailDetailsRecordingListFragment.b = lx7Var.b();
                p28 p28Var3 = (p28) this.e;
                trailDetailsRecordingListFragment.f = (ll00) p28Var3.zc.get();
                trailDetailsRecordingListFragment.g = (ti00) p28Var3.r5.get();
                trailDetailsRecordingListFragment.h = (io6) p28Var3.M2.get();
                trailDetailsRecordingListFragment.i = (hm2) p28Var3.k3.get();
                trailDetailsRecordingListFragment.j = (x710) p28Var3.Ac.get();
                trailDetailsRecordingListFragment.k = (hz0) p28Var3.T2.get();
                trailDetailsRecordingListFragment.l = (lmz) lx7Var.K.get();
                trailDetailsRecordingListFragment.n = (a4y) ((dor) obj6).get();
                trailDetailsRecordingListFragment.o = (eyv) ((dor) obj3).get();
                trailDetailsRecordingListFragment.q = (g0r) p28Var3.A2.get();
                trailDetailsRecordingListFragment.r = (jb6) ((dor) this.j).get();
                trailDetailsRecordingListFragment.s = (prj) ((dor) this.r).get();
                trailDetailsRecordingListFragment.t = new sju((byte) 6);
                trailDetailsRecordingListFragment.u = new wku((byte) 3);
                trailDetailsRecordingListFragment.v = new a64((s9) p28Var3.V2.get());
                trailDetailsRecordingListFragment.w = (ene) p28Var3.u4.get();
                break;
        }
    }

    public b350(p28 p28Var, tx7 tx7Var, lx7 lx7Var, igu iguVar, TrailDetailsRecordingListFragment trailDetailsRecordingListFragment) {
        this.e = p28Var;
        this.f = lx7Var;
        this.c = iguVar;
        this.d = trailDetailsRecordingListFragment;
        this.g = il9.b(new z38(p28Var, lx7Var, this, 0, (byte) 8));
        byte b = 8;
        this.h = gdw.a(new z38(p28Var, lx7Var, this, 1, b));
        this.i = il9.b(new z38(p28Var, lx7Var, this, 3, b));
        this.j = il9.b(new z38(p28Var, lx7Var, this, 2, b));
        this.k = il9.b(new z38(p28Var, lx7Var, this, 5, b));
        this.l = gdw.a(new z38(p28Var, lx7Var, this, 6, b));
        this.m = new z38(p28Var, lx7Var, this, 7, b);
        this.n = gdw.a(new z38(p28Var, lx7Var, this, 10, b));
        this.o = gdw.a(p28Var.C9);
        this.p = gdw.a(new z38(p28Var, lx7Var, this, 9, b));
        this.q = new z38(p28Var, lx7Var, this, 8, b);
        this.r = il9.b(new z38(p28Var, lx7Var, this, 4, b));
    }

    public /* synthetic */ b350(e18 e18Var) {
        this.c = (HashSet) e18Var.c;
        this.d = (HashSet) e18Var.n;
        this.f = (HashSet) e18Var.e;
        this.g = (HashSet) e18Var.f;
        this.e = (HashSet) e18Var.d;
        this.h = (HashSet) e18Var.g;
        this.i = (HashSet) e18Var.l;
        this.j = (HashSet) e18Var.h;
        this.k = (HashSet) e18Var.k;
        this.l = (HashSet) e18Var.i;
        this.m = (HashSet) e18Var.j;
        this.n = (HashSet) e18Var.o;
        this.q = (sn50) e18Var.q;
        this.o = (HashSet) e18Var.p;
        this.p = (HashSet) e18Var.m;
    }

    public b350(p28 p28Var, vo5 vo5Var, wku wkuVar, pk5 pk5Var, GuideActivity guideActivity) {
        this.g = p28Var;
        this.c = vo5Var;
        this.d = guideActivity;
        this.e = wkuVar;
        this.f = pk5Var;
        byte b = 23;
        this.h = new rx7(p28Var, this, 0, b);
        this.i = gdw.a(new rx7(p28Var, this, 3, b));
        this.j = gdw.a(new rx7(p28Var, this, 2, b));
        this.k = gdw.a(new rx7(p28Var, this, 1, b));
        this.l = il9.b(new rx7(p28Var, this, 5, b));
        this.m = new rx7(p28Var, this, 4, b);
        this.n = gdw.a(new rx7(p28Var, this, 8, b));
        this.o = gdw.a(p28Var.C9);
        this.p = gdw.a(new rx7(p28Var, this, 7, b));
        this.q = new rx7(p28Var, this, 6, b);
        this.r = gdw.a(new rx7(p28Var, this, 9, b));
    }

    public b350(p28 p28Var, q18 q18Var, igu iguVar, vo5 vo5Var, SelfReviewsFragment selfReviewsFragment) {
        this.f = p28Var;
        this.g = q18Var;
        this.c = iguVar;
        this.d = selfReviewsFragment;
        this.e = vo5Var;
        byte b = 29;
        this.h = il9.b(new e08(p28Var, this, 1, b));
        this.i = il9.b(new e08(p28Var, this, 3, b));
        this.j = il9.b(new e08(p28Var, this, 2, b));
        this.k = il9.b(new e08(p28Var, this, 5, b));
        this.l = il9.b(new e08(p28Var, this, 4, b));
        this.m = new e08(p28Var, this, 0, b);
        this.n = new e08(p28Var, this, 7, b);
        this.o = gdw.a(new e08(p28Var, this, 8, b));
        this.p = new e08(p28Var, this, 6, b);
        this.q = new e08(p28Var, this, 10, b);
        this.r = il9.b(new e08(p28Var, this, 9, b));
    }

    public b350(p28 p28Var, q18 q18Var, us5 us5Var, vo5 vo5Var, FirstPartyReviewsFragment firstPartyReviewsFragment) {
        this.f = p28Var;
        this.g = q18Var;
        this.c = us5Var;
        this.d = firstPartyReviewsFragment;
        this.e = vo5Var;
        byte b = 20;
        this.h = il9.b(new rx7(p28Var, this, 1, b));
        this.i = il9.b(new rx7(p28Var, this, 3, b));
        this.j = il9.b(new rx7(p28Var, this, 2, b));
        this.k = il9.b(new rx7(p28Var, this, 5, b));
        this.l = il9.b(new rx7(p28Var, this, 4, b));
        this.m = new rx7(p28Var, this, 0, b);
        this.n = new rx7(p28Var, this, 7, b);
        this.o = gdw.a(new rx7(p28Var, this, 8, b));
        this.p = new rx7(p28Var, this, 6, b);
        this.q = new rx7(p28Var, this, 10, b);
        this.r = il9.b(new rx7(p28Var, this, 9, b));
    }
}
