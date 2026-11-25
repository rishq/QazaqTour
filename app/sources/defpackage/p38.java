package defpackage;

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
import com.alltrails.alltrails.ui.contentlist.components.alertdialog.ListActionModalDialogFragment;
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
import com.alltrails.report.conditions.ui.ReportConditionsActivity;
import com.alltrails.saved.area.ui.SavedAreasFragment;
import com.alltrails.saved.parks.ui.SavedParksFragment;
import com.alltrails.saved.parks.ui.sort.SavedParksSortFragment;
import com.alltrails.shared.custom.route.gallery.ui.CustomRoutePhotoTourActivity;
import com.alltrails.shared.offline.ui.smartdownloads.SmartDownloadActivity;
import dagger.android.support.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p38 implements p61 {
    public final dor A;
    public final dor B;
    public final dor C;
    public final dor D;
    public final dor E;
    public final dor F;
    public final dor G;
    public final dor H;
    public final dor I;
    public final dor J;
    public final dor K;
    public final dor L;
    public final dor M;
    public final dor N;
    public final dor O;
    public final /* synthetic */ byte b = 0;
    public final p28 c;
    public final dor d;
    public final dor e;
    public final dor f;
    public final dor g;
    public final dor h;
    public final dor i;
    public final dor j;
    public final dor k;
    public final Object l;
    public final Object m;
    public final Object n;
    public final Object o;
    public final Object p;
    public final Object q;
    public final Object r;
    public final dor s;
    public final dor t;
    public final dor u;
    public final dor v;
    public final dor w;
    public final dor x;
    public final dor y;
    public final dor z;

    public p38(p28 p28Var, xe7 xe7Var, vo5 vo5Var) {
        this.c = p28Var;
        this.m = xe7Var;
        this.l = vo5Var;
        this.d = gdw.a(new kx7(p28Var, xe7Var, this, 1, (byte) 29));
        this.e = gdw.a(new kx7(p28Var, xe7Var, this, 2, (byte) 29));
        this.f = gdw.a(new kx7(p28Var, xe7Var, this, 3, (byte) 29));
        this.g = gdw.a(new kx7(p28Var, xe7Var, this, 4, (byte) 29));
        this.h = gdw.a(new kx7(p28Var, xe7Var, this, 5, (byte) 29));
        this.i = gdw.a(new kx7(p28Var, xe7Var, this, 6, (byte) 29));
        this.j = gdw.a(new kx7(p28Var, xe7Var, this, 7, (byte) 29));
        this.k = gdw.a(new kx7(p28Var, xe7Var, this, 8, (byte) 29));
        this.n = new kx7(p28Var, xe7Var, this, 0, (byte) 29);
        this.o = gdw.a(new kx7(p28Var, xe7Var, this, 10, (byte) 29));
        this.p = gdw.a(new kx7(p28Var, xe7Var, this, 11, (byte) 29));
        this.q = new kx7(p28Var, xe7Var, this, 9, (byte) 29);
        this.r = new kx7(p28Var, xe7Var, this, 12, (byte) 29);
        this.s = new kx7(p28Var, xe7Var, this, 13, (byte) 29);
        this.t = new kx7(p28Var, xe7Var, this, 14, (byte) 29);
        this.u = gdw.a(new kx7(p28Var, xe7Var, this, 16, (byte) 29));
        this.v = new kx7(p28Var, xe7Var, this, 15, (byte) 29);
        this.w = new kx7(p28Var, xe7Var, this, 17, (byte) 29);
        this.x = gdw.a(new kx7(p28Var, xe7Var, this, 19, (byte) 29));
        this.y = gdw.a(new kx7(p28Var, xe7Var, this, 20, (byte) 29));
        this.z = gdw.a(new kx7(p28Var, xe7Var, this, 21, (byte) 29));
        this.A = gdw.a(new kx7(p28Var, xe7Var, this, 22, (byte) 29));
        this.B = gdw.a(new kx7(p28Var, xe7Var, this, 23, (byte) 29));
        this.C = new kx7(p28Var, xe7Var, this, 18, (byte) 29);
        this.D = gdw.a(new kx7(p28Var, xe7Var, this, 25, (byte) 29));
        this.E = new kx7(p28Var, xe7Var, this, 24, (byte) 29);
        this.F = gdw.a(new kx7(p28Var, xe7Var, this, 26, (byte) 29));
        this.G = gdw.a(new kx7(p28Var, xe7Var, this, 27, (byte) 29));
        this.H = gdw.a(new kx7(p28Var, xe7Var, this, 28, (byte) 29));
        this.I = new kx7(p28Var, xe7Var, this, 29, (byte) 29);
        this.J = gdw.a(new kx7(p28Var, xe7Var, this, 31, (byte) 29));
        this.K = new kx7(p28Var, xe7Var, this, 33, (byte) 29);
        this.L = gdw.a(new kx7(p28Var, xe7Var, this, 32, (byte) 29));
        this.M = il9.b(new kx7(p28Var, xe7Var, this, 35, (byte) 29));
        this.N = gdw.a(new kx7(p28Var, xe7Var, this, 34, (byte) 29));
        this.O = gdw.a(new kx7(p28Var, xe7Var, this, 30, (byte) 29));
    }

    public final cu a() {
        byte b = this.b;
        Object obj = this.m;
        p28 p28Var = this.c;
        switch (b) {
            case 0:
                e28 e28Var = (e28) this.r;
                return gzs.a(e28Var.c, (hm2) p28Var.k3.get(), (mk1) e28Var.i1.get(), (u8h) p28Var.p4.get());
            case 1:
                xe7 xe7Var = (xe7) obj;
                return gzs.a((pk5) xe7Var.d, (hm2) p28Var.k3.get(), (ParkDetailsActivity) xe7Var.c, (u8h) p28Var.p4.get());
            default:
                ey7 ey7Var = (ey7) obj;
                return gzs.a((pk5) ey7Var.n, (hm2) p28Var.k3.get(), (AreaTrailListActivity) ey7Var.o, (u8h) p28Var.p4.get());
        }
    }

    public final iu b() {
        byte b = this.b;
        Object obj = this.m;
        p28 p28Var = this.c;
        switch (b) {
            case 0:
                e28 e28Var = (e28) this.r;
                return gzs.b(e28Var.c, (mk1) e28Var.i1.get(), a(), e28Var.q(), i(), (to6) p28Var.L2.get(), (baw) p28Var.S8.get());
            case 1:
                xe7 xe7Var = (xe7) obj;
                return gzs.b((pk5) xe7Var.d, (ParkDetailsActivity) xe7Var.c, a(), xe7Var.p(), i(), (to6) p28Var.L2.get(), (baw) p28Var.S8.get());
            default:
                ey7 ey7Var = (ey7) obj;
                return gzs.b((pk5) ey7Var.n, (AreaTrailListActivity) ey7Var.o, a(), ey7Var.j(), i(), (to6) p28Var.L2.get(), (baw) p28Var.S8.get());
        }
    }

    public vhi c() {
        p28 p28Var = this.c;
        return new vhi((dc8) p28Var.D4.get(), p28Var.D(), (yif) p28Var.y7.get(), (io6) p28Var.M2.get(), (ti00) p28Var.r5.get(), d(), p28Var.r(), (ofy) p28Var.c3.get(), (y830) p28Var.h7.get(), new ov9(p28Var.D(), new evg(), (io6) p28Var.M2.get(), (ofy) p28Var.c3.get(), p28Var.D0(), d(), p28Var.g0(), p28Var.S0()));
    }

    public sb60 d() {
        byte b = this.b;
        p28 p28Var = this.c;
        switch (b) {
            case 1:
                dc8 dc8Var = (dc8) p28Var.D4.get();
                lc8 lc8VarD = p28Var.D();
                ofy ofyVar = (ofy) p28Var.c3.get();
                rgk rgkVar = (rgk) p28Var.o5.get();
                rgkVar.getClass();
                return new sb60(dc8Var, lc8VarD, ofyVar, rgkVar, (ya30) p28Var.Z4.get(), (es00) p28Var.N7.get());
            default:
                dc8 dc8Var2 = (dc8) p28Var.D4.get();
                lc8 lc8VarD2 = p28Var.D();
                ofy ofyVar2 = (ofy) p28Var.c3.get();
                rgk rgkVar2 = (rgk) p28Var.o5.get();
                rgkVar2.getClass();
                return new sb60(dc8Var2, lc8VarD2, ofyVar2, rgkVar2, (ya30) p28Var.Z4.get(), (es00) p28Var.N7.get());
        }
    }

    public lng e() {
        p28 p28Var = this.c;
        return new lng(new z340((cgn) p28Var.kb.get()), (v1k) p28Var.s5.get());
    }

    public o38 f() {
        p28 p28Var = this.c;
        jpi jpiVar = (jpi) p28Var.a6.get();
        sfk sfkVar = (sfk) p28Var.E5.get();
        v1k v1kVar = (v1k) p28Var.s5.get();
        e28 e28Var = (e28) this.r;
        return new o38(jpiVar, sfkVar, v1kVar, e28Var.g(), (s9) p28Var.V2.get(), (ti00) p28Var.r5.get(), p28Var.c.b, (io6) p28Var.M2.get(), (ofy) p28Var.c3.get(), (igi) p28Var.lb.get(), (yif) p28Var.y7.get(), e28Var.i(), (hz0) p28Var.T2.get(), p28Var.q0());
    }

    public voe g() {
        byte b = this.b;
        p28 p28Var = this.c;
        switch (b) {
            case 1:
                vo5 vo5Var = p28Var.k0;
                xyb xybVar = (xyb) p28Var.ea.get();
                xybVar.getClass();
                xyb xybVar2 = (xyb) p28Var.ea.get();
                xybVar2.getClass();
                return new voe(xybVar, xybVar2, (slw) p28Var.K7.get());
            default:
                vo5 vo5Var2 = p28Var.k0;
                xyb xybVar3 = (xyb) p28Var.ea.get();
                xybVar3.getClass();
                xyb xybVar4 = (xyb) p28Var.ea.get();
                xybVar4.getClass();
                return new voe(xybVar3, xybVar4, (slw) p28Var.K7.get());
        }
    }

    public qzi h() {
        return e00.s((sx5) this.l, (ContentListFragment) this.m, (u8h) this.c.p4.get());
    }

    public final w120 i() {
        byte b = this.b;
        Object obj = this.m;
        p28 p28Var = this.c;
        switch (b) {
            case 0:
                return gzs.h(((e28) this.r).c, (o220) p28Var.da.get(), (p120) p28Var.h3.get());
            case 1:
                return gzs.h((pk5) ((xe7) obj).d, (o220) p28Var.da.get(), (p120) p28Var.h3.get());
            default:
                return gzs.h((pk5) ((ey7) obj).n, (o220) p28Var.da.get(), (p120) p28Var.h3.get());
        }
    }

    public el20 j() {
        byte b = this.b;
        dor dorVar = this.E;
        dor dorVar2 = this.C;
        dor dorVar3 = this.w;
        dor dorVar4 = this.v;
        dor dorVar5 = this.t;
        dor dorVar6 = this.s;
        Object obj = this.r;
        Object obj2 = this.q;
        Object obj3 = this.n;
        switch (b) {
            case 1:
                pl1 pl1VarA = xfg.a(9);
                pl1VarA.g(g5q.class, (kx7) obj3);
                pl1VarA.g(ihs.class, (kx7) obj2);
                pl1VarA.g(iet.class, (kx7) obj);
                pl1VarA.g(mgt.class, (kx7) dorVar6);
                pl1VarA.g(art.class, (kx7) dorVar5);
                pl1VarA.g(net.class, (kx7) dorVar4);
                pl1VarA.g(xcp.class, (kx7) dorVar3);
                pl1VarA.g(b9y.class, (kx7) dorVar2);
                pl1VarA.g(g0k.class, (kx7) dorVar);
                return new el20(pl1VarA.d(true));
            default:
                pl1 pl1VarA2 = xfg.a(9);
                pl1VarA2.g(g5q.class, (z38) obj3);
                pl1VarA2.g(ihs.class, (z38) obj2);
                pl1VarA2.g(iet.class, (z38) obj);
                pl1VarA2.g(mgt.class, (z38) dorVar6);
                pl1VarA2.g(art.class, (z38) dorVar5);
                pl1VarA2.g(net.class, (z38) dorVar4);
                pl1VarA2.g(xcp.class, (z38) dorVar3);
                pl1VarA2.g(b9y.class, (z38) dorVar2);
                pl1VarA2.g(g0k.class, (z38) dorVar);
                return new el20(pl1VarA2.d(true));
        }
    }

    @Override // defpackage.p61
    public final void t(Object obj) {
        byte b = this.b;
        dor dorVar = this.H;
        dor dorVar2 = this.G;
        dor dorVar3 = this.F;
        dor dorVar4 = this.K;
        dor dorVar5 = this.O;
        p28 p28Var = this.c;
        Object obj2 = this.m;
        dor dorVar6 = this.I;
        switch (b) {
            case 0:
                ContentListFragment contentListFragment = (ContentListFragment) obj;
                pl1 pl1VarA = xfg.a(102);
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
                e28 e28Var = (e28) this.r;
                pl1VarA.g(ContentListFragment.class, e28Var.i);
                pl1VarA.g(SaveToListBottomSheetFragment.class, e28Var.j);
                pl1VarA.g(CollabListDecisionDrawerFragment.class, e28Var.k);
                pl1VarA.g(CollaboratorsDrawerFragment.class, e28Var.l);
                pl1VarA.g(InviteInformationModalDialog.class, e28Var.m);
                pl1VarA.g(PrivateContentsInListModalDialog.class, e28Var.n);
                pl1VarA.g(CollaboratorActionModalDialogFragment.class, e28Var.o);
                pl1VarA.g(ListMapViewComposeFragment.class, e28Var.p);
                pl1VarA.g(SavedParksFragment.class, e28Var.q);
                pl1VarA.g(SavedParksSortFragment.class, e28Var.r);
                pl1VarA.g(SavedAreasFragment.class, e28Var.s);
                pl1VarA.g(ListActionModalDialogFragment.class, (kx7) this.s);
                contentListFragment.b = new qi9(pl1VarA.d(true));
                pl1 pl1VarA2 = xfg.a(18);
                pl1VarA2.g(g5q.class, e28Var.H);
                pl1VarA2.g(ihs.class, e28Var.K);
                pl1VarA2.g(iet.class, e28Var.L);
                pl1VarA2.g(mgt.class, e28Var.M);
                pl1VarA2.g(art.class, e28Var.N);
                pl1VarA2.g(net.class, e28Var.P);
                pl1VarA2.g(xcp.class, e28Var.Q);
                pl1VarA2.g(b9y.class, e28Var.W);
                pl1VarA2.g(btu.class, e28Var.X);
                pl1VarA2.g(imi.class, (kx7) this.u);
                pl1VarA2.g(usf.class, e28Var.I1);
                pl1VarA2.g(osu.class, (kx7) this.v);
                pl1VarA2.g(epu.class, e28Var.L1);
                pl1VarA2.g(dms.class, e28Var.N1);
                pl1VarA2.g(fs6.class, e28Var.O1);
                pl1VarA2.g(bw4.class, (kx7) this.w);
                pl1VarA2.g(re6.class, (kx7) dorVar4);
                pl1VarA2.g(lgi.class, (kx7) this.L);
                contentListFragment.f = new el20(pl1VarA2.d(true));
                contentListFragment.g = (hm2) p28Var.U2.get();
                contentListFragment.h = kzw.e((wku) this.q, (jpi) p28Var.a6.get(), (hm2) p28Var.U2.get());
                contentListFragment.i = (xyb) p28Var.ea.get();
                sx5 sx5Var = (sx5) this.l;
                ContentListFragment contentListFragment2 = (ContentListFragment) obj2;
                contentListFragment.j = e00.k(sx5Var, e00.t(sx5Var, contentListFragment2, (hm2) p28Var.U2.get(), (sfk) p28Var.E5.get(), (cgn) p28Var.Y4.get(), (v1k) p28Var.s5.get(), (j1k) p28Var.f5.get(), p28Var.f0()));
                qzi qziVarH = h();
                mk1 mk1Var = (mk1) e28Var.i1.get();
                hn hnVar = (hn) p28Var.P6.get();
                b23 b23Var = (b23) this.j.get();
                hz0 hz0Var = (hz0) p28Var.T2.get();
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                dor dorVar7 = this.t;
                contentListFragment.k = new n640(qziVarH, new g23((mk1) e28Var.i1.get(), (hn) p28Var.P6.get(), contentListFragment2, (jiu) ((kx7) dorVar7).get(), (da2) e28Var.P1.get(), (s7s) p28Var.d7.get()), new qj2((hz0) p28Var.T2.get(), (byte) 1), new e23(mk1Var, hnVar, contentListFragment2, b23Var, hz0Var, gifVar, q0bVar, (jiu) ((kx7) dorVar7).get(), (s7s) p28Var.d7.get(), (da2) e28Var.P1.get(), (s9) p28Var.V2.get()));
                contentListFragment.l = il9.a((kx7) this.M);
                contentListFragment.m = e00.v(sx5Var, (hz0) p28Var.T2.get(), (yle) ((kx7) dorVar6).get());
                contentListFragment.n = il9.a(p28Var.W3);
                contentListFragment.p = il9.a((kx7) this.N);
                contentListFragment.r = il9.a((kx7) dorVar5);
                contentListFragment.t = il9.a((kx7) dorVar6);
                contentListFragment.v = (q810) p28Var.M7.get();
                contentListFragment.w = il9.a((kx7) this.J);
                contentListFragment.y = (fx7) e28Var.R1.get();
                contentListFragment.z = (eyv) this.k.get();
                contentListFragment.A = new owm((j6b) p28Var.r3.get());
                contentListFragment.B = (mlw) p28Var.H5.get();
                contentListFragment.C = (hn) p28Var.P6.get();
                break;
            case 1:
                ListMapViewComposeFragment listMapViewComposeFragment = (ListMapViewComposeFragment) obj;
                a.a(listMapViewComposeFragment, ((xe7) obj2).d());
                listMapViewComposeFragment.viewModelFactory = j();
                listMapViewComposeFragment.telemetry = (ofy) p28Var.c3.get();
                listMapViewComposeFragment.b = new i60(new kho((nx7) dorVar3.get(), (ox7) dorVar2.get(), (px7) dorVar.get(), (kx7) dorVar6, p28Var.e(), p28Var.q1(), (ofy) p28Var.c3.get(), (gmf) p28Var.s9.get()), (xak) p28Var.la.get(), (aqu) dorVar5.get(), j(), il9.a(p28Var.S8), (jiu) ((kx7) dorVar4).get(), (r7s) p28Var.d7.get(), (g4y) p28Var.I3.get(), (xyb) p28Var.ea.get(), (io6) p28Var.x8.get(), (ofy) p28Var.c3.get());
                listMapViewComposeFragment.c = il9.a(p28Var.qa);
                break;
            default:
                ListMapViewComposeFragment listMapViewComposeFragment2 = (ListMapViewComposeFragment) obj;
                a.a(listMapViewComposeFragment2, ((ey7) obj2).f());
                listMapViewComposeFragment2.viewModelFactory = j();
                listMapViewComposeFragment2.telemetry = (ofy) p28Var.c3.get();
                listMapViewComposeFragment2.b = new i60(new kho((nx7) dorVar3.get(), (ox7) dorVar2.get(), (px7) dorVar.get(), (z38) dorVar6, p28Var.e(), p28Var.q1(), (ofy) p28Var.c3.get(), (gmf) p28Var.s9.get()), (xak) p28Var.la.get(), (aqu) dorVar5.get(), j(), il9.a(p28Var.S8), (jiu) ((z38) dorVar4).get(), (r7s) p28Var.d7.get(), (g4y) p28Var.I3.get(), (xyb) p28Var.ea.get(), (io6) p28Var.x8.get(), (ofy) p28Var.c3.get());
                listMapViewComposeFragment2.c = il9.a(p28Var.qa);
                break;
        }
    }

    public p38(p28 p28Var, ey7 ey7Var, vo5 vo5Var) {
        this.c = p28Var;
        this.m = ey7Var;
        this.l = vo5Var;
        byte b = 1;
        this.d = gdw.a(new z38(p28Var, ey7Var, this, 1, b));
        this.e = gdw.a(new z38(p28Var, ey7Var, this, 2, b));
        this.f = gdw.a(new z38(p28Var, ey7Var, this, 3, b));
        this.g = gdw.a(new z38(p28Var, ey7Var, this, 4, b));
        this.h = gdw.a(new z38(p28Var, ey7Var, this, 5, b));
        this.i = gdw.a(new z38(p28Var, ey7Var, this, 6, b));
        this.j = gdw.a(new z38(p28Var, ey7Var, this, 7, b));
        this.k = gdw.a(new z38(p28Var, ey7Var, this, 8, b));
        this.n = new z38(p28Var, ey7Var, this, 0, b);
        this.o = gdw.a(new z38(p28Var, ey7Var, this, 10, b));
        this.p = gdw.a(new z38(p28Var, ey7Var, this, 11, b));
        this.q = new z38(p28Var, ey7Var, this, 9, b);
        this.r = new z38(p28Var, ey7Var, this, 12, b);
        this.s = new z38(p28Var, ey7Var, this, 13, b);
        this.t = new z38(p28Var, ey7Var, this, 14, b);
        this.u = gdw.a(new z38(p28Var, ey7Var, this, 16, b));
        this.v = new z38(p28Var, ey7Var, this, 15, b);
        this.w = new z38(p28Var, ey7Var, this, 17, b);
        this.x = gdw.a(new z38(p28Var, ey7Var, this, 19, b));
        this.y = gdw.a(new z38(p28Var, ey7Var, this, 20, b));
        this.z = gdw.a(new z38(p28Var, ey7Var, this, 21, b));
        this.A = gdw.a(new z38(p28Var, ey7Var, this, 22, b));
        this.B = gdw.a(new z38(p28Var, ey7Var, this, 23, b));
        this.C = new z38(p28Var, ey7Var, this, 18, b);
        this.D = gdw.a(new z38(p28Var, ey7Var, this, 25, b));
        this.E = new z38(p28Var, ey7Var, this, 24, b);
        this.F = gdw.a(new z38(p28Var, ey7Var, this, 26, b));
        this.G = gdw.a(new z38(p28Var, ey7Var, this, 27, b));
        this.H = gdw.a(new z38(p28Var, ey7Var, this, 28, b));
        this.I = new z38(p28Var, ey7Var, this, 29, b);
        this.J = gdw.a(new z38(p28Var, ey7Var, this, 31, b));
        this.K = new z38(p28Var, ey7Var, this, 33, b);
        this.L = gdw.a(new z38(p28Var, ey7Var, this, 32, b));
        this.M = il9.b(new z38(p28Var, ey7Var, this, 35, b));
        this.N = gdw.a(new z38(p28Var, ey7Var, this, 34, b));
        this.O = gdw.a(new z38(p28Var, ey7Var, this, 30, b));
    }

    public p38(p28 p28Var, e28 e28Var, sx5 sx5Var, vo5 vo5Var, wku wkuVar, igu iguVar, dbu dbuVar, ContentListFragment contentListFragment) {
        this.c = p28Var;
        this.r = e28Var;
        this.l = sx5Var;
        this.m = contentListFragment;
        this.n = vo5Var;
        this.o = iguVar;
        this.p = dbuVar;
        this.q = wkuVar;
        this.s = new kx7(p28Var, e28Var, this, 0, (byte) 22);
        this.t = new kx7(p28Var, e28Var, this, 2, (byte) 22);
        this.u = new kx7(p28Var, e28Var, this, 1, (byte) 22);
        this.v = new kx7(p28Var, e28Var, this, 3, (byte) 22);
        this.w = new kx7(p28Var, e28Var, this, 4, (byte) 22);
        this.d = gdw.a(new kx7(p28Var, e28Var, this, 6, (byte) 22));
        this.x = new kx7(p28Var, e28Var, this, 7, (byte) 22);
        this.y = new kx7(p28Var, e28Var, this, 8, (byte) 22);
        this.z = new kx7(p28Var, e28Var, this, 9, (byte) 22);
        this.A = new kx7(p28Var, e28Var, this, 10, (byte) 22);
        this.B = new kx7(p28Var, e28Var, this, 11, (byte) 22);
        this.C = new kx7(p28Var, e28Var, this, 13, (byte) 22);
        this.D = new kx7(p28Var, e28Var, this, 12, (byte) 22);
        this.E = new kx7(p28Var, e28Var, this, 14, (byte) 22);
        this.F = new kx7(p28Var, e28Var, this, 15, (byte) 22);
        this.e = gdw.a(new kx7(p28Var, e28Var, this, 16, (byte) 22));
        this.G = new kx7(p28Var, e28Var, this, 17, (byte) 22);
        this.f = gdw.a(new kx7(p28Var, e28Var, this, 18, (byte) 22));
        this.H = new kx7(p28Var, e28Var, this, 19, (byte) 22);
        this.I = new kx7(p28Var, e28Var, this, 20, (byte) 22);
        this.J = new kx7(p28Var, e28Var, this, 21, (byte) 22);
        this.g = gdw.a(new kx7(p28Var, e28Var, this, 22, (byte) 22));
        this.h = gdw.a(new kx7(p28Var, e28Var, this, 23, (byte) 22));
        this.i = gdw.a(new kx7(p28Var, e28Var, this, 24, (byte) 22));
        this.K = new kx7(p28Var, e28Var, this, 5, (byte) 22);
        this.L = new kx7(p28Var, e28Var, this, 25, (byte) 22);
        this.j = gdw.a(new kx7(p28Var, e28Var, this, 26, (byte) 22));
        this.M = new kx7(p28Var, e28Var, this, 27, (byte) 22);
        this.N = new kx7(p28Var, e28Var, this, 28, (byte) 22);
        this.O = new kx7(p28Var, e28Var, this, 29, (byte) 22);
        this.k = gdw.a(new kx7(p28Var, e28Var, this, 30, (byte) 22));
    }
}
