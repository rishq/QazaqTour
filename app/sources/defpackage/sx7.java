package defpackage;

import android.net.ConnectivityManager;
import androidx.fragment.app.Fragment;
import com.qazaqtour.qazaqtour.BasePhotoUploadFragment;
import com.qazaqtour.qazaqtour.StartActivity;
import com.qazaqtour.invalid.localmunity.connections.connectionrequestspage.ConnectionRequestsFragment;
import com.qazaqtour.invalid.localmunity.connections.connectpage.ConnectionsFragment;
import com.qazaqtour.invalid.localmunity.connections.friendsuggestionspage.FriendSuggestionsFragment;
import com.qazaqtour.invalid.localmunity.connections.integrations.permission.ConnectPermissionPromptFragment;
import com.qazaqtour.invalid.localmunity.connections.integrations.suggestions.ConnectSuggestionsFragment;
import com.qazaqtour.invalid.localmunity.feed.review.AddOrEditReviewBottomSheet;
import com.qazaqtour.invalid.localmunity.feed.singlepost.SingleCommunityFeedPostActivity;
import com.qazaqtour.invalid.localmunity.page.CommunityActivity;
import com.qazaqtour.invalid.localponent.ConfirmationDialogFragment;
import com.qazaqtour.invalid.localponent.ProgressDialogFragment;
import com.qazaqtour.qazaqtour.track.recorder.LiveShareNotificationService;
import com.qazaqtour.qazaqtour.track.service.TrackRecorderService;
import com.qazaqtour.qazaqtour.ui.BaseFragment;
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
import com.qazaqtour.qazaqtour.ui.user.detail.UserDetailsFragment;
import com.qazaqtour.qazaqtour.ui.user.editprofile.EditProfileActivity;
import com.qazaqtour.qazaqtour.ui.user.editprofile.EditProfilePhotoOptionBottomSheetFragment;
import com.qazaqtour.qazaqtour.ui.user.followlists.FollowListsFragment;
import com.qazaqtour.qazaqtour.ui.user.profile.ProfileActivity;
import com.qazaqtour.qazaqtour.ui.user.profile.feed.UserProfileFeedFragment;
import com.qazaqtour.qazaqtour.ui.user.profile.photo.FullProfilePhotoFragment;
import com.qazaqtour.qazaqtour.ui.user.profile.photo.UserProfilePhotoFragment;
import com.qazaqtour.qazaqtour.ui.user.reviews.FirstPartyReviewsFragment;
import com.qazaqtour.qazaqtour.ui.user.reviews.ThirdPartyReviewsFragment;
import com.qazaqtour.qazaqtour.ui.user.reviews.otheruserreviews.OtherUserReviewsFragment;
import com.qazaqtour.qazaqtour.ui.user.reviews.selfreviews.SelfReviewsFragment;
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
import com.qazaqtour.memories.ui.interop.ShareMemoriesFragment;
import com.qazaqtour.navigator.liveshare.ui.LiveShareIntroScreen;
import com.qazaqtour.onboarding.ui.education.PlusEducationHubActivity;
import com.qazaqtour.onboarding.ui.welcome.PlusWelcomeActivity;
import com.qazaqtour.onboarding.ui.welcome.PlusWelcomeFragment;
import com.qazaqtour.outdoor.lens.ui.OutdoorLensActivity;
import com.qazaqtour.parks.download.alert.UiAlertParkDownloadStartedSnackbarFragment;
import com.qazaqtour.report.conditions.ui.ReportConditionsActivity;
import com.qazaqtour.shared.custom.route.gallery.ui.CustomRoutePhotoTourActivity;
import com.qazaqtour.shared.offline.ui.smartdownloads.SmartDownloadActivity;
import dagger.android.support.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sx7 implements p61 {
    public final dor A;
    public final Object B;
    public final Object C;
    public final Object D;
    public final Object E;
    public final Object F;
    public final Object G;
    public final Object H;
    public final dor I;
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
    public final /* synthetic */ byte b = 0;
    public final Object c;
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

    public sx7(p28 p28Var, evg evgVar, s2l s2lVar, pk5 pk5Var, ActivityMapActivity activityMapActivity) {
        byte b = 0;
        this.d = p28Var;
        this.B = s2lVar;
        this.c = pk5Var;
        this.C = evgVar;
        this.D = activityMapActivity;
        this.E = new rx7(p28Var, this, b, b);
        this.e = gdw.a(new rx7(p28Var, this, 1, b));
        this.f = gdw.a(new rx7(p28Var, this, 2, b));
        this.g = gdw.a(new rx7(p28Var, this, 3, b));
        this.F = new rx7(p28Var, this, 4, b);
        this.h = il9.b(new rx7(p28Var, this, 8, b));
        this.G = new rx7(p28Var, this, 7, b);
        this.i = gdw.a(new rx7(p28Var, this, 6, b));
        this.j = il9.b(new rx7(p28Var, this, 10, b));
        this.k = gdw.a(new rx7(p28Var, this, 9, b));
        this.l = gdw.a(new rx7(p28Var, this, 5, b));
        this.m = gdw.a(new rx7(p28Var, this, 12, b));
        this.n = gdw.a(new rx7(p28Var, this, 13, b));
        this.o = gdw.a(new rx7(p28Var, this, 14, b));
        this.p = gdw.a(new rx7(p28Var, this, 15, b));
        this.q = gdw.a(new rx7(p28Var, this, 16, b));
        this.H = new rx7(p28Var, this, 11, b);
        this.r = gdw.a(new rx7(p28Var, this, 18, b));
        this.s = gdw.a(new rx7(p28Var, this, 19, b));
        this.I = new rx7(p28Var, this, 17, b);
        this.J = new rx7(p28Var, this, 20, b);
        this.K = new rx7(p28Var, this, 21, b);
        this.L = new rx7(p28Var, this, 22, b);
        this.t = gdw.a(new rx7(p28Var, this, 24, b));
        this.M = new rx7(p28Var, this, 23, b);
        this.N = new rx7(p28Var, this, 25, b);
        this.u = gdw.a(new rx7(p28Var, this, 27, b));
        this.v = gdw.a(new rx7(p28Var, this, 28, b));
        this.w = gdw.a(new rx7(p28Var, this, 29, b));
        this.x = gdw.a(new rx7(p28Var, this, 30, b));
        this.y = gdw.a(new rx7(p28Var, this, 31, b));
        this.O = new rx7(p28Var, this, 26, b);
        this.z = gdw.a(new rx7(p28Var, this, 33, b));
        this.P = new rx7(p28Var, this, 32, b);
        this.A = gdw.a(new rx7(p28Var, this, 36, b));
        this.R = gdw.a(p28Var.C9);
        this.S = gdw.a(new rx7(p28Var, this, 35, b));
        this.Q = new rx7(p28Var, this, 34, b);
    }

    public cu a() {
        byte b = this.b;
        Object obj = this.H;
        p28 p28Var = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return gzs.a((pk5) obj2, (hm2) p28Var.k3.get(), (mk1) this.h.get(), (u8h) p28Var.p4.get());
            case 3:
                return gzs.a((pk5) obj2, (hm2) p28Var.k3.get(), (mk1) ((q18) obj).R1.get(), (u8h) p28Var.p4.get());
            default:
                return gzs.a((pk5) obj2, (hm2) p28Var.k3.get(), (mk1) ((q18) obj).R1.get(), (u8h) p28Var.p4.get());
        }
    }

    public iu b() {
        byte b = this.b;
        Object obj = this.H;
        p28 p28Var = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return gzs.b((pk5) obj2, (mk1) this.h.get(), a(), new w9t(p28Var.f2(), p28Var.g2(), new swf((ti00) p28Var.r5.get())), o(), (to6) p28Var.L2.get(), (baw) p28Var.S8.get());
            case 1:
                pk5 pk5Var = (pk5) obj2;
                ObservationsActivity observationsActivity = (ObservationsActivity) this.C;
                return gzs.b(pk5Var, observationsActivity, gzs.a(pk5Var, (hm2) p28Var.k3.get(), observationsActivity, (u8h) p28Var.p4.get()), new w9t(p28Var.f2(), p28Var.g2(), new swf((ti00) p28Var.r5.get())), o(), (to6) p28Var.L2.get(), (baw) p28Var.S8.get());
            case 2:
            default:
                return gzs.b((pk5) obj2, (mk1) ((q18) obj).R1.get(), a(), new w9t(p28Var.f2(), p28Var.g2(), new swf((ti00) p28Var.r5.get())), o(), (to6) p28Var.L2.get(), (baw) p28Var.S8.get());
            case 3:
                return gzs.b((pk5) obj2, (mk1) ((q18) obj).R1.get(), a(), new w9t(p28Var.f2(), p28Var.g2(), new swf((ti00) p28Var.r5.get())), o(), (to6) p28Var.L2.get(), (baw) p28Var.S8.get());
        }
    }

    public k3l c() {
        byte b = this.b;
        p28 p28Var = this.d;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 3:
                break;
        }
        return new k3l(new iee((ozq) p28Var.u3.get()), (wde) p28Var.Wa.get(), p28Var.z(), (ao6) p28Var.ha.get(), (hz0) p28Var.T2.get(), (tfj) p28Var.D2.get());
    }

    public lng d() {
        p28 p28Var = this.d;
        return new lng(new z340((cgn) p28Var.kb.get()), (v1k) p28Var.s5.get());
    }

    public ftg e() {
        byte b = this.b;
        p28 p28Var = this.d;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return new ftg(p28Var.i1(), (v1k) p28Var.s5.get(), p28Var.G(), p28Var.P(), c(), (mgm) p28Var.p8.get());
    }

    public om9 f() {
        ObservationsActivity observationsActivity = (ObservationsActivity) this.C;
        p28 p28Var = this.d;
        hm2 hm2Var = (hm2) p28Var.U2.get();
        sfk sfkVar = (sfk) p28Var.E5.get();
        cgn cgnVar = (cgn) p28Var.Y4.get();
        v1k v1kVar = (v1k) p28Var.s5.get();
        j1k j1kVar = (j1k) p28Var.f5.get();
        xi50 xi50VarF0 = p28Var.f0();
        hm2Var.getClass();
        sfkVar.getClass();
        cgnVar.getClass();
        v1kVar.getClass();
        j1kVar.getClass();
        al5 al5Var = new al5();
        zyj zyjVar = new zyj(hm2Var, sfkVar, cgnVar, v1kVar, j1kVar, al5Var, null, xi50VarF0);
        observationsActivity.getLifecycle().a(new gd6(zyjVar, al5Var, (byte) 6));
        return new om9(new jb6(zyjVar.l));
    }

    public o38 g() {
        p28 p28Var = this.d;
        return new o38((jpi) p28Var.a6.get(), (sfk) p28Var.E5.get(), (v1k) p28Var.s5.get(), e(), (s9) p28Var.V2.get(), (ti00) p28Var.r5.get(), p28Var.c.b, (io6) p28Var.M2.get(), (ofy) p28Var.c3.get(), (igi) p28Var.lb.get(), (yif) p28Var.y7.get(), j(), (hz0) p28Var.T2.get(), p28Var.q0());
    }

    public sb60 h() {
        Fragment fragment = (Fragment) this.q.get();
        prj prjVar = (prj) this.s.get();
        ygz ygzVar = (ygz) this.p.get();
        jjc jjcVar = (jjc) this.t.get();
        p28 p28Var = this.d;
        return new sb60(fragment, prjVar, ygzVar, jjcVar, p28Var.k(), new tb60(new ki8((hgc) p28Var.r3.get(), (byte) 4), (u8h) p28Var.p4.get()));
    }

    public ko40 i() {
        p28 p28Var = this.d;
        io6 io6Var = (io6) p28Var.M2.get();
        io6Var.getClass();
        xp30 xp30Var = new xp30();
        xp30Var.b = io6Var;
        return new ko40(xp30Var, new xi50((io6) p28Var.M2.get()), new zxm(kf60.B(p28Var.c.b), (io6) p28Var.M2.get()), (byte) 29);
    }

    public ige j() {
        p28 p28Var = this.d;
        return new ige(new czj((ozq) p28Var.u3.get()), (g830) this.h.get(), (baw) p28Var.S8.get(), (s0o) p28Var.N3.get());
    }

    public ga6 k() {
        byte b = this.b;
        p28 p28Var = this.d;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 3:
                break;
        }
        return new ga6((h2r) p28Var.s4.get(), (g4y) p28Var.I3.get(), new xg8((ozq) p28Var.u3.get()));
    }

    public pn3 l() {
        p28 p28Var = this.d;
        return new pn3((ofy) p28Var.c3.get(), p28Var.c.b);
    }

    public qzi m() {
        return e00.s((sx5) this.C, (ContentListFragment) this.D, (u8h) this.d.p4.get());
    }

    public wvp n() {
        p28 p28Var = this.d;
        return new wvp((hz0) p28Var.T2.get(), p28Var.g1(), new gwp((ozq) p28Var.u3.get()), new awp((ozq) p28Var.u3.get()), p28Var.a());
    }

    public w120 o() {
        byte b = this.b;
        p28 p28Var = this.d;
        Object obj = this.c;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 3:
                break;
        }
        return gzs.h((pk5) obj, (o220) p28Var.da.get(), (p120) p28Var.h3.get());
    }

    @Override // defpackage.p61
    public final void t(Object obj) {
        byte b = this.b;
        dor dorVar = this.Q;
        dor dorVar2 = this.I;
        Object obj2 = this.H;
        p28 p28Var = this.d;
        switch (b) {
            case 0:
                ActivityMapActivity activityMapActivity = (ActivityMapActivity) obj;
                activityMapActivity.h = (ast) p28Var.n6.get();
                activityMapActivity.k = (ofy) p28Var.c3.get();
                activityMapActivity.l = (ConnectivityManager) p28Var.W2.get();
                activityMapActivity.m = (s0o) p28Var.N3.get();
                pl1 pl1VarA = xfg.a(91);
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
                pl1VarA.g(SaveToListBottomSheetFragment.class, (rx7) this.E);
                activityMapActivity.n = new qi9(pl1VarA.d(true));
                kho khoVar = new kho((nx7) this.e.get(), (ox7) this.f.get(), (px7) this.g.get(), (rx7) this.F, p28Var.e(), p28Var.q1(), (ofy) p28Var.c3.get(), (gmf) p28Var.s9.get());
                xak xakVar = (xak) p28Var.la.get();
                aqu aquVar = (aqu) this.l.get();
                pl1 pl1VarA2 = xfg.a(9);
                pl1VarA2.g(g5q.class, (rx7) obj2);
                pl1VarA2.g(ihs.class, (rx7) dorVar2);
                pl1VarA2.g(iet.class, (rx7) this.J);
                pl1VarA2.g(mgt.class, (rx7) this.K);
                pl1VarA2.g(art.class, (rx7) this.L);
                pl1VarA2.g(net.class, (rx7) this.M);
                pl1VarA2.g(xcp.class, (rx7) this.N);
                pl1VarA2.g(b9y.class, (rx7) this.O);
                pl1VarA2.g(g0k.class, (rx7) this.P);
                activityMapActivity.q = new i60(khoVar, xakVar, aquVar, new el20(pl1VarA2.d(true)), il9.a(p28Var.S8), (jiu) ((rx7) this.G).get(), (r7s) p28Var.d7.get(), (g4y) p28Var.I3.get(), (xyb) p28Var.ea.get(), (io6) p28Var.x8.get(), (ofy) p28Var.c3.get());
                activityMapActivity.r = il9.a(p28Var.qa);
                activityMapActivity.s = (da2) ((rx7) dorVar).get();
                activityMapActivity.t = (s9) p28Var.V2.get();
                break;
            case 1:
                ObservationsActivity observationsActivity = (ObservationsActivity) obj;
                observationsActivity.h = (ast) p28Var.n6.get();
                observationsActivity.k = (ofy) p28Var.c3.get();
                observationsActivity.l = (ConnectivityManager) p28Var.W2.get();
                observationsActivity.m = (s0o) p28Var.N3.get();
                pl1 pl1VarA3 = xfg.a(91);
                pl1VarA3.g(ModularUpsellFragment.class, p28Var.N0);
                pl1VarA3.g(ProUpgradeActivity.class, p28Var.O0);
                pl1VarA3.g(z13.class, p28Var.P0);
                pl1VarA3.g(v23.class, p28Var.Q0);
                pl1VarA3.g(CalorieInfoActivity.class, p28Var.R0);
                pl1VarA3.g(EditWaypointActivity.class, p28Var.S0);
                pl1VarA3.g(ShareActivity.class, p28Var.T0);
                pl1VarA3.g(StartActivity.class, p28Var.U0);
                pl1VarA3.g(TrackingSaveTrailSelectionListActivity.class, p28Var.V0);
                pl1VarA3.g(TrailAddReviewActivity.class, p28Var.W0);
                pl1VarA3.g(TrailPhotoEditActivity.class, p28Var.X0);
                pl1VarA3.g(PlusWelcomeActivity.class, p28Var.Y0);
                pl1VarA3.g(FullscreenActivity.class, p28Var.Z0);
                pl1VarA3.g(UpgradeRequiredActivity.class, p28Var.a1);
                pl1VarA3.g(AreaTrailListActivity.class, p28Var.b1);
                pl1VarA3.g(AuthActivity.class, p28Var.c1);
                pl1VarA3.g(AuthBottomSheetFragment.class, p28Var.d1);
                pl1VarA3.g(LiveShareNotificationService.class, p28Var.e1);
                pl1VarA3.g(CommunityActivity.class, p28Var.f1);
                pl1VarA3.g(CreateListActivity.class, p28Var.g1);
                pl1VarA3.g(EditProfileActivity.class, p28Var.h1);
                pl1VarA3.g(LocationPromptFragment.class, p28Var.i1);
                pl1VarA3.g(AttributeSelectionDialog.class, p28Var.j1);
                pl1VarA3.g(BasePhotoUploadFragment.class, p28Var.k1);
                pl1VarA3.g(CalorieInfoFragment.class, p28Var.l1);
                pl1VarA3.g(ChoosePhotoTypeDialog.class, p28Var.m1);
                pl1VarA3.g(ConfirmationDialogFragment.class, p28Var.n1);
                pl1VarA3.g(EditWaypointFragment.class, p28Var.o1);
                pl1VarA3.g(ErrorDialog.class, p28Var.p1);
                pl1VarA3.g(ItemSelectionDialog.class, p28Var.q1);
                pl1VarA3.g(MapPhotoUploadMenuFragment.class, p28Var.r1);
                pl1VarA3.g(MapShareFragment.class, p28Var.s1);
                pl1VarA3.g(ProgressDialogFragment.class, p28Var.t1);
                pl1VarA3.g(RecordingTelemetryFragment.class, p28Var.u1);
                pl1VarA3.g(SplitsBottomSheetFragment.class, p28Var.v1);
                pl1VarA3.g(TrailAddReviewFragment.class, p28Var.w1);
                pl1VarA3.g(TrailPhotoEditFragment.class, p28Var.x1);
                pl1VarA3.g(TrailReviewEditBottomSheet.class, p28Var.y1);
                pl1VarA3.g(RecentReviewsDialogFragment.class, p28Var.z1);
                pl1VarA3.g(UiAlertParkDownloadStartedSnackbarFragment.class, p28Var.A1);
                pl1VarA3.g(GalleryPagerActivity.class, p28Var.B1);
                pl1VarA3.g(GuideActivity.class, p28Var.C1);
                pl1VarA3.g(GuidesLandingPageActivity.class, p28Var.D1);
                pl1VarA3.g(HomepageActivity.class, p28Var.E1);
                pl1VarA3.g(HikeTogetherEventActivity.class, p28Var.F1);
                pl1VarA3.g(InterstitialAdActivity.class, p28Var.G1);
                pl1VarA3.g(MapControlsFragment.class, p28Var.H1);
                pl1VarA3.g(NavigatorActivity.class, p28Var.I1);
                pl1VarA3.g(OpenSourceAttributionFragment.class, p28Var.J1);
                pl1VarA3.g(ParkActivity.class, p28Var.K1);
                pl1VarA3.g(ParkDetailsActivity.class, p28Var.L1);
                pl1VarA3.g(ParkDownloadEducationActivity.class, p28Var.M1);
                pl1VarA3.g(PlusEducationHubActivity.class, p28Var.N1);
                pl1VarA3.g(PhotoGalleryActivity.class, p28Var.O1);
                pl1VarA3.g(PrivacyPreferenceChooserBottomSheetFragment.class, p28Var.P1);
                pl1VarA3.g(PlusWelcomeFragment.class, p28Var.Q1);
                pl1VarA3.g(ProfileActivity.class, p28Var.R1);
                pl1VarA3.g(RecordingDetailActivity.class, p28Var.S1);
                pl1VarA3.g(RecordingEditActivity.class, p28Var.T1);
                pl1VarA3.g(RecordingExtendedListActivity.class, p28Var.U1);
                pl1VarA3.g(RecordingShareActivity.class, p28Var.V1);
                pl1VarA3.g(ReferralActivity.class, p28Var.W1);
                pl1VarA3.g(SavedActivity.class, p28Var.X1);
                pl1VarA3.g(TrackRecorderService.class, p28Var.Y1);
                pl1VarA3.g(MapLayerDownloadService.class, p28Var.Z1);
                pl1VarA3.g(QazaqTourWearableListenerService.class, p28Var.a2);
                pl1VarA3.g(QazaqTourBrazeMessagingService.class, p28Var.b2);
                pl1VarA3.g(ShareMemoriesActivity.class, p28Var.c2);
                pl1VarA3.g(QazaqTourSettingsActivity.class, p28Var.d2);
                pl1VarA3.g(SingleCommunityFeedPostActivity.class, p28Var.e2);
                pl1VarA3.g(StampBookActivity.class, p28Var.f2);
                pl1VarA3.g(UserContentListActivity.class, p28Var.g2);
                pl1VarA3.g(UserStatsV2Activity.class, p28Var.h2);
                pl1VarA3.g(WaypointListBottomSheetFragment.class, p28Var.i2);
                pl1VarA3.g(ReportIssueActivity.class, p28Var.j2);
                pl1VarA3.g(MapLayerMenuSheetFragment.class, p28Var.k2);
                pl1VarA3.g(ToolboxActivity.class, p28Var.l2);
                pl1VarA3.g(CustomRouteDetailsActivity.class, p28Var.m2);
                pl1VarA3.g(CustomRouteEditorActivity.class, p28Var.n2);
                pl1VarA3.g(CustomRoutePhotoTourActivity.class, p28Var.o2);
                pl1VarA3.g(LiveShareIntroScreen.class, p28Var.p2);
                pl1VarA3.g(ObservationsActivity.class, p28Var.q2);
                pl1VarA3.g(OutdoorLensActivity.class, p28Var.r2);
                pl1VarA3.g(CropRecordingActivity.class, p28Var.s2);
                pl1VarA3.g(SubscriptionManagementActivity.class, p28Var.t2);
                pl1VarA3.g(ReportConditionsActivity.class, p28Var.u2);
                pl1VarA3.g(TripAssistantActivity.class, p28Var.v2);
                pl1VarA3.g(ActivityMapActivity.class, p28Var.w2);
                pl1VarA3.g(InspirationalContentActivity.class, p28Var.x2);
                pl1VarA3.g(SmartDownloadActivity.class, p28Var.y2);
                pl1VarA3.g(SaveToListBottomSheetFragment.class, (e08) this.D);
                observationsActivity.n = new qi9(pl1VarA3.d(true));
                pl1 pl1VarA4 = xfg.a(12);
                pl1VarA4.g(g5q.class, (e08) this.E);
                pl1VarA4.g(ihs.class, (e08) this.F);
                pl1VarA4.g(iet.class, (e08) this.G);
                pl1VarA4.g(mgt.class, (e08) obj2);
                pl1VarA4.g(art.class, (e08) dorVar2);
                pl1VarA4.g(net.class, (e08) this.J);
                pl1VarA4.g(xcp.class, (e08) this.K);
                pl1VarA4.g(b9y.class, (e08) this.L);
                pl1VarA4.g(htn.class, (e08) this.N);
                pl1VarA4.g(emn.class, (e08) this.O);
                pl1VarA4.g(wpn.class, (e08) this.P);
                pl1VarA4.g(jrn.class, (e08) dorVar);
                observationsActivity.q = new el20(pl1VarA4.d(true));
                observationsActivity.r = (da2) ((e08) this.R).get();
                observationsActivity.s = (har) this.A.get();
                observationsActivity.u = il9.a(p28Var.S8);
                observationsActivity.w = il9.a((e08) this.S);
                break;
            case 2:
                ShareMemoriesFragment shareMemoriesFragment = (ShareMemoriesFragment) obj;
                a.a(shareMemoriesFragment, ((pl40) this.B).f());
                pl1 pl1VarA5 = xfg.a(8);
                pl1VarA5.g(g5q.class, (kx7) this.c);
                pl1VarA5.g(ihs.class, (kx7) this.C);
                pl1VarA5.g(iet.class, (kx7) this.D);
                pl1VarA5.g(mgt.class, (kx7) this.E);
                pl1VarA5.g(art.class, (kx7) this.F);
                pl1VarA5.g(net.class, (kx7) this.G);
                pl1VarA5.g(xcp.class, (kx7) obj2);
                pl1VarA5.g(b9y.class, (kx7) dorVar2);
                shareMemoriesFragment.viewModelFactory = new el20(pl1VarA5.d(true));
                shareMemoriesFragment.telemetry = (ofy) p28Var.c3.get();
                shareMemoriesFragment.b = (aqu) dorVar.get();
                shareMemoriesFragment.c = p28Var.c2();
                shareMemoriesFragment.d = (baw) p28Var.S8.get();
                break;
            case 3:
                UserProfileFeedFragment userProfileFeedFragment = (UserProfileFeedFragment) obj;
                q18 q18Var = (q18) obj2;
                userProfileFeedFragment.b = q18Var.b();
                userProfileFeedFragment.f = q18Var.c();
                userProfileFeedFragment.g = (aqu) this.k.get();
                userProfileFeedFragment.h = (h65) dorVar.get();
                nnc nncVar = new nnc();
                mk1 mk1Var = (mk1) q18Var.R1.get();
                BaseFragment baseFragment = (BaseFragment) this.l.get();
                g0r g0rVar = (g0r) p28Var.A2.get();
                hm2 hm2VarK = p28Var.k();
                mmc mmcVar = (mmc) p28Var.ea.get();
                wku wkuVar = q18Var.e;
                p28 p28Var2 = q18Var.h;
                userProfileFeedFragment.i = new r65(nncVar, new b350(mk1Var, baseFragment, g0rVar, hm2VarK, mmcVar, new yuf(kzw.e(wkuVar, (jpi) p28Var2.a6.get(), (hm2) p28Var2.U2.get()), (byte) 23), (o16) p28Var.Da.get(), (cdo) p28Var.j6.get(), (b0s) p28Var.Na.get(), (hm2) p28Var.k3.get(), (pnc) this.R.get(), (ene) p28Var.u4.get()), new a64((s9) p28Var.V2.get()), (ene) p28Var.u4.get());
                userProfileFeedFragment.j = new ihm((ofy) p28Var.c3.get(), (byte) 2);
                break;
            default:
                ContentListFragment contentListFragment = (ContentListFragment) obj;
                pl1 pl1VarA6 = xfg.a(111);
                pl1VarA6.g(ModularUpsellFragment.class, p28Var.N0);
                pl1VarA6.g(ProUpgradeActivity.class, p28Var.O0);
                pl1VarA6.g(z13.class, p28Var.P0);
                pl1VarA6.g(v23.class, p28Var.Q0);
                pl1VarA6.g(CalorieInfoActivity.class, p28Var.R0);
                pl1VarA6.g(EditWaypointActivity.class, p28Var.S0);
                pl1VarA6.g(ShareActivity.class, p28Var.T0);
                pl1VarA6.g(StartActivity.class, p28Var.U0);
                pl1VarA6.g(TrackingSaveTrailSelectionListActivity.class, p28Var.V0);
                pl1VarA6.g(TrailAddReviewActivity.class, p28Var.W0);
                pl1VarA6.g(TrailPhotoEditActivity.class, p28Var.X0);
                pl1VarA6.g(PlusWelcomeActivity.class, p28Var.Y0);
                pl1VarA6.g(FullscreenActivity.class, p28Var.Z0);
                pl1VarA6.g(UpgradeRequiredActivity.class, p28Var.a1);
                pl1VarA6.g(AreaTrailListActivity.class, p28Var.b1);
                pl1VarA6.g(AuthActivity.class, p28Var.c1);
                pl1VarA6.g(AuthBottomSheetFragment.class, p28Var.d1);
                pl1VarA6.g(LiveShareNotificationService.class, p28Var.e1);
                pl1VarA6.g(CommunityActivity.class, p28Var.f1);
                pl1VarA6.g(CreateListActivity.class, p28Var.g1);
                pl1VarA6.g(EditProfileActivity.class, p28Var.h1);
                pl1VarA6.g(LocationPromptFragment.class, p28Var.i1);
                pl1VarA6.g(AttributeSelectionDialog.class, p28Var.j1);
                pl1VarA6.g(BasePhotoUploadFragment.class, p28Var.k1);
                pl1VarA6.g(CalorieInfoFragment.class, p28Var.l1);
                pl1VarA6.g(ChoosePhotoTypeDialog.class, p28Var.m1);
                pl1VarA6.g(ConfirmationDialogFragment.class, p28Var.n1);
                pl1VarA6.g(EditWaypointFragment.class, p28Var.o1);
                pl1VarA6.g(ErrorDialog.class, p28Var.p1);
                pl1VarA6.g(ItemSelectionDialog.class, p28Var.q1);
                pl1VarA6.g(MapPhotoUploadMenuFragment.class, p28Var.r1);
                pl1VarA6.g(MapShareFragment.class, p28Var.s1);
                pl1VarA6.g(ProgressDialogFragment.class, p28Var.t1);
                pl1VarA6.g(RecordingTelemetryFragment.class, p28Var.u1);
                pl1VarA6.g(SplitsBottomSheetFragment.class, p28Var.v1);
                pl1VarA6.g(TrailAddReviewFragment.class, p28Var.w1);
                pl1VarA6.g(TrailPhotoEditFragment.class, p28Var.x1);
                pl1VarA6.g(TrailReviewEditBottomSheet.class, p28Var.y1);
                pl1VarA6.g(RecentReviewsDialogFragment.class, p28Var.z1);
                pl1VarA6.g(UiAlertParkDownloadStartedSnackbarFragment.class, p28Var.A1);
                pl1VarA6.g(GalleryPagerActivity.class, p28Var.B1);
                pl1VarA6.g(GuideActivity.class, p28Var.C1);
                pl1VarA6.g(GuidesLandingPageActivity.class, p28Var.D1);
                pl1VarA6.g(HomepageActivity.class, p28Var.E1);
                pl1VarA6.g(HikeTogetherEventActivity.class, p28Var.F1);
                pl1VarA6.g(InterstitialAdActivity.class, p28Var.G1);
                pl1VarA6.g(MapControlsFragment.class, p28Var.H1);
                pl1VarA6.g(NavigatorActivity.class, p28Var.I1);
                pl1VarA6.g(OpenSourceAttributionFragment.class, p28Var.J1);
                pl1VarA6.g(ParkActivity.class, p28Var.K1);
                pl1VarA6.g(ParkDetailsActivity.class, p28Var.L1);
                pl1VarA6.g(ParkDownloadEducationActivity.class, p28Var.M1);
                pl1VarA6.g(PlusEducationHubActivity.class, p28Var.N1);
                pl1VarA6.g(PhotoGalleryActivity.class, p28Var.O1);
                pl1VarA6.g(PrivacyPreferenceChooserBottomSheetFragment.class, p28Var.P1);
                pl1VarA6.g(PlusWelcomeFragment.class, p28Var.Q1);
                pl1VarA6.g(ProfileActivity.class, p28Var.R1);
                pl1VarA6.g(RecordingDetailActivity.class, p28Var.S1);
                pl1VarA6.g(RecordingEditActivity.class, p28Var.T1);
                pl1VarA6.g(RecordingExtendedListActivity.class, p28Var.U1);
                pl1VarA6.g(RecordingShareActivity.class, p28Var.V1);
                pl1VarA6.g(ReferralActivity.class, p28Var.W1);
                pl1VarA6.g(SavedActivity.class, p28Var.X1);
                pl1VarA6.g(TrackRecorderService.class, p28Var.Y1);
                pl1VarA6.g(MapLayerDownloadService.class, p28Var.Z1);
                pl1VarA6.g(QazaqTourWearableListenerService.class, p28Var.a2);
                pl1VarA6.g(QazaqTourBrazeMessagingService.class, p28Var.b2);
                pl1VarA6.g(ShareMemoriesActivity.class, p28Var.c2);
                pl1VarA6.g(QazaqTourSettingsActivity.class, p28Var.d2);
                pl1VarA6.g(SingleCommunityFeedPostActivity.class, p28Var.e2);
                pl1VarA6.g(StampBookActivity.class, p28Var.f2);
                pl1VarA6.g(UserContentListActivity.class, p28Var.g2);
                pl1VarA6.g(UserStatsV2Activity.class, p28Var.h2);
                pl1VarA6.g(WaypointListBottomSheetFragment.class, p28Var.i2);
                pl1VarA6.g(ReportIssueActivity.class, p28Var.j2);
                pl1VarA6.g(MapLayerMenuSheetFragment.class, p28Var.k2);
                pl1VarA6.g(ToolboxActivity.class, p28Var.l2);
                pl1VarA6.g(CustomRouteDetailsActivity.class, p28Var.m2);
                pl1VarA6.g(CustomRouteEditorActivity.class, p28Var.n2);
                pl1VarA6.g(CustomRoutePhotoTourActivity.class, p28Var.o2);
                pl1VarA6.g(LiveShareIntroScreen.class, p28Var.p2);
                pl1VarA6.g(ObservationsActivity.class, p28Var.q2);
                pl1VarA6.g(OutdoorLensActivity.class, p28Var.r2);
                pl1VarA6.g(CropRecordingActivity.class, p28Var.s2);
                pl1VarA6.g(SubscriptionManagementActivity.class, p28Var.t2);
                pl1VarA6.g(ReportConditionsActivity.class, p28Var.u2);
                pl1VarA6.g(TripAssistantActivity.class, p28Var.v2);
                pl1VarA6.g(ActivityMapActivity.class, p28Var.w2);
                pl1VarA6.g(InspirationalContentActivity.class, p28Var.x2);
                pl1VarA6.g(SmartDownloadActivity.class, p28Var.y2);
                q18 q18Var2 = (q18) obj2;
                pl1VarA6.g(UserDetailsFragment.class, q18Var2.i);
                pl1VarA6.g(SelfReviewsFragment.class, q18Var2.j);
                pl1VarA6.g(OtherUserReviewsFragment.class, q18Var2.k);
                pl1VarA6.g(FollowListsFragment.class, q18Var2.l);
                pl1VarA6.g(ConnectionsListFragment.class, q18Var2.m);
                pl1VarA6.g(ConnectionsListOverflowFragment.class, q18Var2.n);
                pl1VarA6.g(EditProfilePhotoOptionBottomSheetFragment.class, q18Var2.o);
                pl1VarA6.g(ConnectionsFragment.class, q18Var2.p);
                pl1VarA6.g(ConnectionRequestsFragment.class, q18Var2.q);
                pl1VarA6.g(FriendSuggestionsFragment.class, q18Var2.r);
                pl1VarA6.g(FullProfilePhotoFragment.class, q18Var2.s);
                pl1VarA6.g(ConnectPermissionPromptFragment.class, q18Var2.t);
                pl1VarA6.g(ConnectSuggestionsFragment.class, q18Var2.u);
                pl1VarA6.g(UserProfileFeedFragment.class, q18Var2.v);
                pl1VarA6.g(AddOrEditReviewBottomSheet.class, q18Var2.w);
                pl1VarA6.g(UserProfilePhotoFragment.class, q18Var2.x);
                pl1VarA6.g(ContentListFragment.class, q18Var2.y);
                pl1VarA6.g(ThirdPartyReviewsFragment.class, q18Var2.z);
                pl1VarA6.g(FirstPartyReviewsFragment.class, q18Var2.A);
                pl1VarA6.g(SaveToListBottomSheetFragment.class, q18Var2.B);
                pl1VarA6.g(ListActionModalDialogFragment.class, (kx7) dorVar2);
                contentListFragment.b = new qi9(pl1VarA6.d(true));
                pl1 pl1VarA7 = xfg.a(13);
                pl1VarA7.g(g5q.class, q18Var2.P);
                pl1VarA7.g(ihs.class, q18Var2.S);
                pl1VarA7.g(iet.class, q18Var2.T);
                pl1VarA7.g(mgt.class, q18Var2.U);
                pl1VarA7.g(art.class, q18Var2.V);
                pl1VarA7.g(net.class, q18Var2.X);
                pl1VarA7.g(xcp.class, q18Var2.Y);
                pl1VarA7.g(b9y.class, q18Var2.B1);
                pl1VarA7.g(dms.class, q18Var2.D1);
                pl1VarA7.g(mcr.class, q18Var2.E1);
                pl1VarA7.g(bw4.class, (kx7) this.J);
                pl1VarA7.g(re6.class, (kx7) this.w);
                pl1VarA7.g(lgi.class, (kx7) this.x);
                contentListFragment.f = new el20(pl1VarA7.d(true));
                contentListFragment.g = (hm2) p28Var.U2.get();
                contentListFragment.h = kzw.e(q18Var2.e, (jpi) p28Var.a6.get(), (hm2) p28Var.U2.get());
                contentListFragment.i = (xyb) p28Var.ea.get();
                sx5 sx5Var = (sx5) this.C;
                ContentListFragment contentListFragment2 = (ContentListFragment) this.D;
                contentListFragment.j = e00.k(sx5Var, e00.t(sx5Var, contentListFragment2, (hm2) p28Var.U2.get(), (sfk) p28Var.E5.get(), (cgn) p28Var.Y4.get(), (v1k) p28Var.s5.get(), (j1k) p28Var.f5.get(), p28Var.f0()));
                qzi qziVarM = m();
                mk1 mk1Var2 = (mk1) q18Var2.R1.get();
                hn hnVar = (hn) p28Var.P6.get();
                b23 b23Var = (b23) this.n.get();
                hz0 hz0Var = (hz0) p28Var.T2.get();
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                contentListFragment.k = new n640(qziVarM, new g23((mk1) q18Var2.R1.get(), (hn) p28Var.P6.get(), contentListFragment2, (jiu) ((kx7) this.y).get(), (da2) ((kx7) this.z).get(), (s7s) p28Var.d7.get()), new qj2((hz0) p28Var.T2.get(), (byte) 1), new e23(mk1Var2, hnVar, contentListFragment2, b23Var, hz0Var, gifVar, q0bVar, (jiu) ((kx7) this.y).get(), (s7s) p28Var.d7.get(), (da2) ((kx7) this.z).get(), (s9) p28Var.V2.get()));
                contentListFragment.l = il9.a((kx7) this.A);
                contentListFragment.m = e00.v(sx5Var, (hz0) p28Var.T2.get(), (yle) ((kx7) this.u).get());
                contentListFragment.n = il9.a(p28Var.W3);
                contentListFragment.p = il9.a((kx7) this.R);
                contentListFragment.r = il9.a((kx7) this.S);
                contentListFragment.t = il9.a((kx7) this.u);
                contentListFragment.v = (q810) p28Var.M7.get();
                contentListFragment.w = il9.a((kx7) this.v);
                contentListFragment.y = (fx7) this.o.get();
                contentListFragment.z = (eyv) this.p.get();
                contentListFragment.A = new owm((j6b) p28Var.r3.get());
                contentListFragment.B = (mlw) p28Var.H5.get();
                contentListFragment.C = (hn) p28Var.P6.get();
                break;
        }
    }

    public sx7(p28 p28Var, q18 q18Var, sx5 sx5Var, vo5 vo5Var, pk5 pk5Var, ypu ypuVar, igu iguVar, dbu dbuVar, ContentListFragment contentListFragment) {
        this.d = p28Var;
        this.H = q18Var;
        this.B = ypuVar;
        this.C = sx5Var;
        this.D = contentListFragment;
        this.E = vo5Var;
        this.F = iguVar;
        this.G = dbuVar;
        this.c = pk5Var;
        this.I = new kx7(p28Var, q18Var, this, 0, (byte) 20);
        byte b = 20;
        this.J = new kx7(p28Var, q18Var, this, 1, b);
        this.e = gdw.a(new kx7(p28Var, q18Var, this, 3, b));
        this.K = new kx7(p28Var, q18Var, this, 4, b);
        this.L = new kx7(p28Var, q18Var, this, 5, b);
        this.M = new kx7(p28Var, q18Var, this, 6, b);
        this.N = new kx7(p28Var, q18Var, this, 7, b);
        this.O = new kx7(p28Var, q18Var, this, 8, b);
        this.P = new kx7(p28Var, q18Var, this, 10, b);
        this.Q = new kx7(p28Var, q18Var, this, 9, b);
        this.q = new kx7(p28Var, q18Var, this, 11, b);
        this.r = new kx7(p28Var, q18Var, this, 12, b);
        this.f = gdw.a(new kx7(p28Var, q18Var, this, 14, b));
        this.g = gdw.a(p28Var.C9);
        this.h = gdw.a(new kx7(p28Var, q18Var, this, 13, b));
        this.i = gdw.a(new kx7(p28Var, q18Var, this, 15, b));
        this.s = new kx7(p28Var, q18Var, this, 16, b);
        this.j = gdw.a(new kx7(p28Var, q18Var, this, 17, b));
        this.t = new kx7(p28Var, q18Var, this, 18, b);
        this.u = new kx7(p28Var, q18Var, this, 19, b);
        this.v = new kx7(p28Var, q18Var, this, 20, b);
        this.k = gdw.a(new kx7(p28Var, q18Var, this, 21, b));
        this.l = gdw.a(new kx7(p28Var, q18Var, this, 22, b));
        this.m = gdw.a(new kx7(p28Var, q18Var, this, 23, b));
        this.w = new kx7(p28Var, q18Var, this, 2, b);
        this.x = new kx7(p28Var, q18Var, this, 24, b);
        this.n = gdw.a(new kx7(p28Var, q18Var, this, 25, b));
        this.y = new kx7(p28Var, q18Var, this, 26, b);
        this.z = new kx7(p28Var, q18Var, this, 27, b);
        this.A = new kx7(p28Var, q18Var, this, 28, b);
        this.R = new kx7(p28Var, q18Var, this, 29, b);
        this.S = new kx7(p28Var, q18Var, this, 30, b);
        this.o = gdw.a(new kx7(p28Var, q18Var, this, 31, b));
        this.p = gdw.a(new kx7(p28Var, q18Var, this, 32, b));
    }

    public sx7(p28 p28Var, pl40 pl40Var) {
        this.d = p28Var;
        this.B = pl40Var;
        this.e = h18.l(p28Var, pl40Var, this, 1);
        this.f = h18.l(p28Var, pl40Var, this, 2);
        this.g = h18.l(p28Var, pl40Var, this, 3);
        this.h = h18.l(p28Var, pl40Var, this, 4);
        this.i = h18.l(p28Var, pl40Var, this, 5);
        this.j = h18.l(p28Var, pl40Var, this, 6);
        this.k = h18.l(p28Var, pl40Var, this, 7);
        this.l = h18.l(p28Var, pl40Var, this, 8);
        this.c = new kx7(p28Var, pl40Var, this, 0, (byte) 11);
        this.m = h18.l(p28Var, pl40Var, this, 10);
        this.n = h18.l(p28Var, pl40Var, this, 11);
        byte b = 11;
        this.C = new kx7(p28Var, pl40Var, this, 9, b);
        this.D = new kx7(p28Var, pl40Var, this, 12, b);
        this.E = new kx7(p28Var, pl40Var, this, 13, b);
        this.F = new kx7(p28Var, pl40Var, this, 14, b);
        this.o = h18.l(p28Var, pl40Var, this, 16);
        this.G = new kx7(p28Var, pl40Var, this, 15, b);
        this.H = new kx7(p28Var, pl40Var, this, 17, b);
        this.p = gdw.a(new kx7(p28Var, pl40Var, this, 19, b));
        this.q = gdw.a(new kx7(p28Var, pl40Var, this, 20, b));
        this.r = gdw.a(new kx7(p28Var, pl40Var, this, 21, b));
        this.s = gdw.a(new kx7(p28Var, pl40Var, this, 22, b));
        this.t = gdw.a(new kx7(p28Var, pl40Var, this, 23, b));
        this.I = new kx7(p28Var, pl40Var, this, 18, b);
        this.u = h18.l(p28Var, pl40Var, this, 27);
        this.v = h18.l(p28Var, pl40Var, this, 28);
        this.w = h18.l(p28Var, pl40Var, this, 29);
        this.x = h18.l(p28Var, pl40Var, this, 30);
        this.y = h18.l(p28Var, pl40Var, this, 31);
        this.z = h18.l(p28Var, pl40Var, this, 32);
        this.A = h18.l(p28Var, pl40Var, this, 33);
        this.R = h18.l(p28Var, pl40Var, this, 26);
        this.S = h18.l(p28Var, pl40Var, this, 35);
        this.J = h18.l(p28Var, pl40Var, this, 36);
        this.K = h18.l(p28Var, pl40Var, this, 34);
        this.L = h18.l(p28Var, pl40Var, this, 37);
        this.M = h18.l(p28Var, pl40Var, this, 38);
        this.N = h18.l(p28Var, pl40Var, this, 39);
        this.O = h18.l(p28Var, pl40Var, this, 40);
        this.P = h18.l(p28Var, pl40Var, this, 25);
        this.Q = h18.l(p28Var, pl40Var, this, 24);
    }

    public sx7(p28 p28Var, vo5 vo5Var, pk5 pk5Var, ObservationsActivity observationsActivity) {
        this.d = p28Var;
        this.c = pk5Var;
        this.B = vo5Var;
        this.C = observationsActivity;
        byte b = 6;
        this.D = new e08(p28Var, this, 0, b);
        this.e = gdw.a(new e08(p28Var, this, 2, b));
        this.f = gdw.a(new e08(p28Var, this, 3, b));
        this.g = gdw.a(new e08(p28Var, this, 4, b));
        this.h = gdw.a(new e08(p28Var, this, 5, b));
        this.i = gdw.a(new e08(p28Var, this, b, b));
        this.E = new e08(p28Var, this, 1, b);
        this.j = gdw.a(new e08(p28Var, this, 8, b));
        this.k = gdw.a(new e08(p28Var, this, 9, b));
        this.F = new e08(p28Var, this, 7, b);
        this.G = new e08(p28Var, this, 10, b);
        this.H = new e08(p28Var, this, 11, b);
        this.I = new e08(p28Var, this, 12, b);
        this.l = gdw.a(new e08(p28Var, this, 14, b));
        this.J = new e08(p28Var, this, 13, b);
        this.K = new e08(p28Var, this, 15, b);
        this.m = gdw.a(new e08(p28Var, this, 17, b));
        this.n = gdw.a(new e08(p28Var, this, 18, b));
        this.o = gdw.a(new e08(p28Var, this, 19, b));
        this.p = gdw.a(new e08(p28Var, this, 20, b));
        this.q = gdw.a(new e08(p28Var, this, 21, b));
        this.L = new e08(p28Var, this, 16, b);
        this.M = new e08(p28Var, this, 23, b);
        this.r = gdw.a(new e08(p28Var, this, 24, b));
        this.s = gdw.a(new e08(p28Var, this, 25, b));
        this.t = gdw.a(new e08(p28Var, this, 27, b));
        this.u = gdw.a(new e08(p28Var, this, 26, b));
        this.N = new e08(p28Var, this, 22, b);
        this.v = gdw.a(new e08(p28Var, this, 30, b));
        this.w = gdw.a(new e08(p28Var, this, 29, b));
        this.x = gdw.a(new e08(p28Var, this, 32, b));
        this.y = gdw.a(p28Var.C9);
        this.z = gdw.a(new e08(p28Var, this, 31, b));
        this.O = new e08(p28Var, this, 28, b);
        this.P = new e08(p28Var, this, 33, b);
        this.Q = new e08(p28Var, this, 34, b);
        this.R = new e08(p28Var, this, 35, b);
        this.A = gdw.a(new e08(p28Var, this, 36, b));
        this.S = new e08(p28Var, this, 37, b);
    }

    public sx7(p28 p28Var, q18 q18Var, bkc bkcVar, us5 us5Var, xic xicVar, o420 o420Var, vo5 vo5Var, pk5 pk5Var, UserProfileFeedFragment userProfileFeedFragment) {
        this.d = p28Var;
        this.H = q18Var;
        this.B = bkcVar;
        this.C = xicVar;
        this.D = o420Var;
        this.E = userProfileFeedFragment;
        this.F = vo5Var;
        this.G = us5Var;
        this.c = pk5Var;
        this.e = il9.b(new kx7(p28Var, q18Var, this, 2, (byte) 14));
        byte b = 14;
        this.f = il9.b(new kx7(p28Var, q18Var, this, 5, b));
        this.g = il9.b(new kx7(p28Var, q18Var, this, 4, b));
        this.h = il9.b(new kx7(p28Var, q18Var, this, 3, b));
        this.i = gdw.a(new kx7(p28Var, q18Var, this, 6, b));
        this.I = new kx7(p28Var, q18Var, this, 7, b);
        this.J = new kx7(p28Var, q18Var, this, 8, b);
        this.j = gdw.a(new kx7(p28Var, q18Var, this, 1, b));
        this.k = gdw.a(new kx7(p28Var, q18Var, this, 0, b));
        this.l = il9.b(new kx7(p28Var, q18Var, this, 10, b));
        this.K = new kx7(p28Var, q18Var, this, 13, b);
        this.m = gdw.a(new kx7(p28Var, q18Var, this, 16, b));
        this.n = gdw.a(p28Var.C9);
        this.o = gdw.a(new kx7(p28Var, q18Var, this, 15, b));
        this.L = new kx7(p28Var, q18Var, this, 14, b);
        this.p = il9.b(new kx7(p28Var, q18Var, this, 12, b));
        this.q = il9.b(new kx7(p28Var, q18Var, this, 17, b));
        this.r = gdw.a(new kx7(p28Var, q18Var, this, 19, b));
        this.s = il9.b(new kx7(p28Var, q18Var, this, 18, b));
        this.t = gdw.a(new kx7(p28Var, q18Var, this, 20, b));
        this.u = il9.b(new kx7(p28Var, q18Var, this, 23, b));
        this.v = il9.b(new kx7(p28Var, q18Var, this, 22, b));
        this.w = il9.b(new kx7(p28Var, q18Var, this, 21, b));
        this.x = il9.b(new kx7(p28Var, q18Var, this, 24, b));
        this.y = gdw.a(new kx7(p28Var, q18Var, this, 25, b));
        this.z = il9.b(new kx7(p28Var, q18Var, this, 26, b));
        this.A = il9.b(new kx7(p28Var, q18Var, this, 27, b));
        this.R = il9.b(new kx7(p28Var, q18Var, this, 29, b));
        this.S = il9.b(new kx7(p28Var, q18Var, this, 28, b));
        this.M = new kx7(p28Var, q18Var, this, 30, b);
        this.N = il9.b(new kx7(p28Var, q18Var, this, 11, b));
        this.O = il9.b(new kx7(p28Var, q18Var, this, 31, b));
        this.P = gdw.a(new kx7(p28Var, q18Var, this, 32, b));
        this.Q = il9.b(new kx7(p28Var, q18Var, this, 9, b));
    }
}
