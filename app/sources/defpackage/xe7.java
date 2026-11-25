package defpackage;

import android.net.ConnectivityManager;
import ch.qos.logback.classic.Level;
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
import com.alltrails.alltrails.ui.connections.ConnectionsListFragment;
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
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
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
import com.alltrails.alltrails.ui.user.reviews.ThirdPartyReviewsFragment;
import com.alltrails.alltrails.ui.user.reviews.otheruserreviews.OtherUserReviewsFragment;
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
import com.alltrails.navigator.ui.changeroute.ChangeRouteFragment;
import com.alltrails.onboarding.ui.education.PlusEducationHubActivity;
import com.alltrails.onboarding.ui.welcome.PlusWelcomeActivity;
import com.alltrails.onboarding.ui.welcome.PlusWelcomeFragment;
import com.alltrails.outdoor.lens.ui.OutdoorLensActivity;
import com.alltrails.parks.download.alert.UiAlertParkDownloadStartedSnackbarFragment;
import com.alltrails.report.conditions.ui.ReportConditionsActivity;
import com.alltrails.shared.custom.route.gallery.ui.CustomRoutePhotoTourActivity;
import com.alltrails.shared.offline.ui.smartdownloads.SmartDownloadActivity;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xe7 implements p61 {
    public final /* synthetic */ byte b = 3;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public Object g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final Object k;
    public final Object l;
    public Object m;
    public final Object n;
    public final Object o;

    public xe7(p28 p28Var, y08 y08Var) {
        this.c = p28Var;
        this.d = y08Var;
        this.e = gdw.a(new kx7(p28Var, y08Var, this, 0, (byte) 3));
        byte b = 3;
        this.f = gdw.a(new kx7(p28Var, y08Var, this, 5, b));
        this.g = gdw.a(new kx7(p28Var, y08Var, this, 4, b));
        this.h = gdw.a(new kx7(p28Var, y08Var, this, 3, b));
        this.i = new kx7(p28Var, y08Var, this, 2, b);
        this.j = new kx7(p28Var, y08Var, this, 7, b);
        this.k = new kx7(p28Var, y08Var, this, 6, b);
        this.l = gdw.a(new kx7(p28Var, y08Var, this, 9, b));
        this.m = gdw.a(new kx7(p28Var, y08Var, this, 8, b));
        this.n = gdw.a(new kx7(p28Var, y08Var, this, 1, b));
        this.o = gdw.a(new kx7(p28Var, y08Var, this, 10, b));
    }

    public iu a() {
        pk5 pk5Var = (pk5) this.d;
        ParkDetailsActivity parkDetailsActivity = (ParkDetailsActivity) this.c;
        p28 p28Var = (p28) this.e;
        return gzs.b(pk5Var, parkDetailsActivity, gzs.a(pk5Var, (hm2) p28Var.k3.get(), parkDetailsActivity, (u8h) p28Var.p4.get()), p(), x(), (to6) p28Var.L2.get(), (baw) p28Var.S8.get());
    }

    public k3l b() {
        switch (this.b) {
            case 3:
                p28 p28Var = (p28) this.e;
                return new k3l(new iee((ozq) p28Var.u3.get()), (wde) p28Var.Wa.get(), p28Var.z(), (ao6) p28Var.ha.get(), (hz0) p28Var.T2.get(), (tfj) p28Var.D2.get());
            default:
                p28 p28Var2 = (p28) this.d;
                return new k3l(new iee((ozq) p28Var2.u3.get()), (wde) p28Var2.Wa.get(), p28Var2.z(), (ao6) p28Var2.ha.get(), (hz0) p28Var2.T2.get(), (tfj) p28Var2.D2.get());
        }
    }

    public ey7 c() {
        p28 p28Var = (p28) this.c;
        return new ey7((ofy) p28Var.c3.get(), il9.a((kx7) this.i), il9.a(p28Var.P2), il9.a(p28Var.S8), il9.a(p28Var.ia), il9.a((kx7) this.k), il9.a((kx7) this.j), il9.a((dor) this.m), il9.a((dor) this.e));
    }

    public qi9 d() {
        pl1 pl1VarA = xfg.a(92);
        p28 p28Var = (p28) this.e;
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
        pl1VarA.g(SaveToListBottomSheetFragment.class, (e08) this.f);
        pl1VarA.g(ListMapViewComposeFragment.class, (e08) this.g);
        return new qi9(pl1VarA.d(true));
    }

    public ftg e() {
        p28 p28Var = (p28) this.e;
        return new ftg(p28Var.i1(), (v1k) p28Var.s5.get(), p28Var.G(), p28Var.P(), b(), (mgm) p28Var.p8.get());
    }

    public t1u f() {
        return (t1u) ((e6x) this.i).getValue();
    }

    public m57 g() {
        Object next;
        Iterator it = ((Iterable) ((e6x) this.j).getValue()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((m57) next).e);
        m57 m57Var = (m57) next;
        return m57Var == null ? m57.f : m57Var;
    }

    public ga6 h() {
        switch (this.b) {
            case 3:
                p28 p28Var = (p28) this.e;
                return new ga6((h2r) p28Var.s4.get(), (g4y) p28Var.I3.get(), new xg8((ozq) p28Var.u3.get()));
            default:
                p28 p28Var2 = (p28) this.d;
                return new ga6((h2r) p28Var2.s4.get(), (g4y) p28Var2.I3.get(), new xg8((ozq) p28Var2.u3.get()));
        }
    }

    public pau i() {
        return ((rj7) ((e6x) this.h).getValue()).a.c;
    }

    public boolean j() {
        return ((rj7) ((g1s) this.k).b.getValue()).c instanceof kj7;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:47:0x010c  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0094, code lost:
    
        if (r(r6) == r0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e5, code lost:
    
        if (w(r9, r3, r4, r11, r6) == r0) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object k(java.util.List r9, java.util.List r10, defpackage.q0u r11, defpackage.vi7 r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instruction units count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xe7.k(java.util.List, java.util.List, q0u, vi7, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void l() {
        Object value;
        e6x e6xVar = (e6x) this.h;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, rj7.a((rj7) value, null, null, null, 0, false, true, 511)));
    }

    public k3l m() {
        phm phmVarN = n();
        ga6 ga6Var = new ga6();
        p28 p28Var = (p28) this.e;
        return new k3l(phmVarN, ga6Var, (ofy) p28Var.c3.get(), new dgn((ybp) p28Var.E7.get(), (ofy) p28Var.c3.get()), (ybp) p28Var.E7.get(), (hz0) p28Var.T2.get());
    }

    public phm n() {
        ParkDetailsActivity parkDetailsActivity = (ParkDetailsActivity) this.c;
        r7s r7sVar = (r7s) ((p28) this.e).d7.get();
        r7sVar.getClass();
        return new phm(parkDetailsActivity, r7sVar, (byte) 6);
    }

    public phm o() {
        p28 p28Var = (p28) this.d;
        return new phm(new wvp((hz0) p28Var.T2.get(), p28Var.g1(), new gwp((ozq) p28Var.u3.get()), new awp((ozq) p28Var.u3.get()), p28Var.a()), (io6) p28Var.M2.get());
    }

    public w9t p() {
        p28 p28Var = (p28) this.e;
        return new w9t(p28Var.f2(), p28Var.g2(), new swf((ti00) p28Var.r5.get()));
    }

    public void q(uz uzVar) {
        Object next;
        Object value;
        rj7 rj7Var;
        ij7 ij7Var;
        ag7 ag7VarA;
        String str;
        Object value2;
        ArrayList arrayList;
        e6x e6xVar = (e6x) this.j;
        uzVar.getClass();
        ofy ofyVar = (ofy) this.f;
        caz cazVar = (caz) this.o;
        ofyVar.f(cazVar);
        try {
            laz lazVar = new laz(ofyVar, cazVar);
            Iterator it = ((Iterable) e6xVar.getValue()).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((m57) next).a != uzVar);
            m57 m57Var = (m57) next;
            if (m57Var == null) {
                tfj.k(lazVar.d, "CustomRouteEditorContentDelegate", "activity type " + uzVar + " not found in activity types collection, defaulting to " + uz.Hiking, null, null, null, 28);
                m57Var = m57.f;
            }
            e6x e6xVar2 = (e6x) this.h;
            do {
                value = e6xVar2.getValue();
                rj7Var = (rj7) value;
                ag7 ag7Var = rj7Var.a;
                ij7Var = ij7.a;
                ag7VarA = ag7.a(ag7Var, null, null, m57Var.b, null, m57Var.c, 11);
                se7 se7VarA = se7.a((se7) this.g, null, null, m57Var, 3);
                this.g = se7VarA;
                str = se7VarA.b;
                int i = uz9.e;
            } while (!e6xVar2.k(value, rj7.a(rj7Var, ag7VarA, null, ij7Var, (str == null || StringsKt.T(str)) ? 390 : 420, false, false, 1010)));
            do {
                value2 = e6xVar.getValue();
                tfg tfgVar = (tfg) value2;
                arrayList = new ArrayList(jz4.q(10, tfgVar));
                for (m57 m57Var2 : tfgVar.b) {
                    uz uzVar2 = m57Var2.a;
                    boolean z = uzVar2 == uzVar;
                    pau pauVar = m57Var2.b;
                    x8g x8gVar = m57Var2.c;
                    String str2 = m57Var2.d;
                    uzVar2.getClass();
                    pauVar.getClass();
                    x8gVar.getClass();
                    str2.getClass();
                    arrayList.add(new m57(uzVar2, pauVar, x8gVar, str2, z));
                }
            } while (!e6xVar.k(value2, isg.c0(arrayList)));
            ofyVar.c(cazVar);
        } catch (Exception e) {
            ofyVar.e(cazVar);
            throw e;
        }
    }

    public Object r(Continuation continuation) {
        Object value;
        ((e6x) this.i).l(null);
        uz9 uz9Var = (uz9) this.d;
        se7 se7Var = (se7) this.g;
        apy apyVar = new apy(se7Var.a);
        String str = se7Var.b;
        m57 m57Var = se7Var.c;
        ag7 ag7Var = new ag7(apyVar, str, m57Var.b, uz9Var.c(), m57Var.c);
        v2y v2yVar = uz9Var.d;
        rj7 rj7Var = new rj7(ag7Var, new yf7(new o1a((vok) v2yVar.getValue(), isg.G(new t2a(0.0d, 0.0d, 0.0d, (vok) v2yVar.getValue(), new lcw(0.0d, 0.0d), null)), new b3a()), f3a.f), 0, false, 0.0d, null, null, null, 492);
        e6x e6xVar = (e6x) this.h;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, rj7Var));
        return Unit.a;
    }

    public void s(qj7 qj7Var) {
        e6x e6xVar = (e6x) this.h;
        while (true) {
            Object value = e6xVar.getValue();
            qj7 qj7Var2 = qj7Var;
            if (e6xVar.k(value, rj7.a((rj7) value, null, null, qj7Var2, 0, false, false, 1019))) {
                return;
            } else {
                qj7Var = qj7Var2;
            }
        }
    }

    @Override // defpackage.p61
    public void t(Object obj) {
        byte b = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.i;
        Object obj5 = this.n;
        Object obj6 = this.f;
        Object obj7 = this.e;
        Object obj8 = this.o;
        switch (b) {
            case 1:
                ChangeRouteFragment changeRouteFragment = (ChangeRouteFragment) obj;
                changeRouteFragment.b = ((y08) obj2).Q();
                changeRouteFragment.c = new t5a((baw) ((p28) obj3).S8.get(), new ypu((byte) 1), (jlx) ((dor) obj7).get(), (ghv) ((dor) obj5).get(), (wgc) ((dor) obj8).get());
                break;
            case 2:
                OtherUserReviewsFragment otherUserReviewsFragment = (OtherUserReviewsFragment) obj;
                q18 q18Var = (q18) obj6;
                otherUserReviewsFragment.b = q18Var.b();
                p28 p28Var = (p28) obj7;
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
                pl1VarA.g(fgt.class, (e08) obj4);
                pl1VarA.g(tmt.class, (e08) this.m);
                otherUserReviewsFragment.f = new el20(pl1VarA.d(true));
                otherUserReviewsFragment.g = (hm2) p28Var.U2.get();
                otherUserReviewsFragment.h = (hz0) p28Var.T2.get();
                otherUserReviewsFragment.i = (z85) ((dor) obj8).get();
                io6 io6Var = (io6) p28Var.l3.get();
                FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
                firebaseCrashlytics.getClass();
                otherUserReviewsFragment.j = new l75(io6Var, firebaseCrashlytics, (byte) 1);
                break;
            case 3:
                ParkDetailsActivity parkDetailsActivity = (ParkDetailsActivity) obj;
                p28 p28Var2 = (p28) obj7;
                parkDetailsActivity.h = (ast) p28Var2.n6.get();
                parkDetailsActivity.k = (ofy) p28Var2.c3.get();
                parkDetailsActivity.l = (ConnectivityManager) p28Var2.W2.get();
                parkDetailsActivity.m = (s0o) p28Var2.N3.get();
                parkDetailsActivity.n = d();
                parkDetailsActivity.q = (aqu) ((dor) obj4).get();
                parkDetailsActivity.r = (da2) ((e08) this.m).get();
                parkDetailsActivity.s = (har) ((dor) obj5).get();
                parkDetailsActivity.t = il9.a((e08) obj8);
                parkDetailsActivity.v = n();
                parkDetailsActivity.x = (xyb) p28Var2.ea.get();
                break;
            case 4:
                RecordingDetailFragment recordingDetailFragment = (RecordingDetailFragment) obj;
                w18 w18Var = (w18) obj7;
                recordingDetailFragment.b = w18Var.b();
                p28 p28Var3 = (p28) obj2;
                recordingDetailFragment.f = (ozq) p28Var3.u3.get();
                recordingDetailFragment.g = (sfk) p28Var3.E5.get();
                recordingDetailFragment.h = (r7s) p28Var3.d7.get();
                recordingDetailFragment.i = (hm2) p28Var3.U2.get();
                recordingDetailFragment.j = (s9) p28Var3.V2.get();
                recordingDetailFragment.k = (cgn) p28Var3.Y4.get();
                recordingDetailFragment.l = (v1k) p28Var3.s5.get();
                recordingDetailFragment.m = (j1k) p28Var3.f5.get();
                recordingDetailFragment.n = (hz0) p28Var3.T2.get();
                recordingDetailFragment.o = new aa9((hz0) p28Var3.T2.get(), (byte) 1);
                recordingDetailFragment.p = p28Var3.E0();
                o();
                recordingDetailFragment.q = (m4g) p28Var3.yc.get();
                recordingDetailFragment.r = w18Var.b();
                pl1 pl1VarA2 = xfg.a(10);
                pl1VarA2.g(g5q.class, w18Var.s);
                pl1VarA2.g(ihs.class, w18Var.v);
                pl1VarA2.g(iet.class, w18Var.w);
                pl1VarA2.g(mgt.class, w18Var.x);
                pl1VarA2.g(art.class, w18Var.y);
                pl1VarA2.g(net.class, w18Var.A);
                pl1VarA2.g(xcp.class, w18Var.B);
                pl1VarA2.g(b9y.class, w18Var.H);
                pl1VarA2.g(dfs.class, (kx7) obj6);
                pl1VarA2.g(gt20.class, (kx7) this.h);
                recordingDetailFragment.s = new el20(pl1VarA2.d(true));
                recordingDetailFragment.t = (df) ((dor) obj4).get();
                recordingDetailFragment.u = (ucs) w18Var.z.get();
                recordingDetailFragment.v = il9.a((dor) this.j);
                recordingDetailFragment.w = (da2) ((kx7) obj5).get();
                recordingDetailFragment.x = (fx7) ((dor) obj8).get();
                recordingDetailFragment.y = p28Var3.A();
                recordingDetailFragment.z = p28Var3.f0();
                recordingDetailFragment.A = (baw) p28Var3.S8.get();
                break;
            case 5:
                ThirdPartyReviewsFragment thirdPartyReviewsFragment = (ThirdPartyReviewsFragment) obj;
                q18 q18Var2 = (q18) obj6;
                thirdPartyReviewsFragment.b = q18Var2.b();
                p28 p28Var4 = (p28) obj7;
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
                pl1VarA3.g(fgt.class, (k28) obj4);
                pl1VarA3.g(tmt.class, (k28) this.m);
                thirdPartyReviewsFragment.f = new el20(pl1VarA3.d(true));
                ThirdPartyReviewsFragment thirdPartyReviewsFragment2 = (ThirdPartyReviewsFragment) obj3;
                io6 io6Var2 = (io6) p28Var4.l3.get();
                FirebaseCrashlytics firebaseCrashlytics2 = FirebaseCrashlytics.getInstance();
                firebaseCrashlytics2.getClass();
                thirdPartyReviewsFragment.g = new tnt(new mqy(thirdPartyReviewsFragment2, (byte) 0), new mqy(thirdPartyReviewsFragment2, (byte) 1), new l75(io6Var2, firebaseCrashlytics2, (byte) 1));
                thirdPartyReviewsFragment.h = il9.a((dor) obj8);
                break;
            default:
                ConnectionsListFragment connectionsListFragment = (ConnectionsListFragment) obj;
                qy7 qy7Var = (qy7) this.g;
                connectionsListFragment.b = qy7Var.b();
                p28 p28Var5 = (p28) obj6;
                pl1 pl1VarA4 = xfg.a(12);
                pl1VarA4.g(g5q.class, qy7Var.L);
                pl1VarA4.g(ihs.class, qy7Var.O);
                pl1VarA4.g(iet.class, qy7Var.P);
                pl1VarA4.g(mgt.class, qy7Var.Q);
                pl1VarA4.g(art.class, qy7Var.R);
                pl1VarA4.g(net.class, qy7Var.T);
                pl1VarA4.g(xcp.class, qy7Var.U);
                pl1VarA4.g(b9y.class, qy7Var.i1);
                pl1VarA4.g(dms.class, qy7Var.z1);
                pl1VarA4.g(c55.class, qy7Var.A1);
                pl1VarA4.g(p5j.class, qy7Var.F1);
                pl1VarA4.g(b56.class, (kx7) this.l);
                connectionsListFragment.f = new el20(pl1VarA4.d(true));
                connectionsListFragment.g = (hz0) p28Var5.T2.get();
                connectionsListFragment.h = (wic) p28Var5.Ia.get();
                connectionsListFragment.i = il9.a((dor) obj5);
                connectionsListFragment.j = (b06) ((dor) obj8).get();
                io6 io6Var3 = (io6) p28Var5.l3.get();
                FirebaseCrashlytics firebaseCrashlytics3 = FirebaseCrashlytics.getInstance();
                firebaseCrashlytics3.getClass();
                connectionsListFragment.k = new l75(io6Var3, firebaseCrashlytics3, (byte) 1);
                break;
        }
    }

    public void u(String str, String str2, boolean z) {
        Object value;
        rj7 rj7Var;
        ag7 ag7VarA;
        String str3;
        uz9 uz9Var = (uz9) this.d;
        str.getClass();
        if (z) {
            this.m = str;
        }
        se7 se7Var = (se7) this.g;
        if (StringsKt.T(str)) {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        if (str2 == null || StringsKt.T(str2)) {
            str2 = null;
        }
        this.g = se7.a(se7Var, str, str2, null, 4);
        e6x e6xVar = (e6x) this.h;
        do {
            value = e6xVar.getValue();
            rj7Var = (rj7) value;
            ag7 ag7Var = rj7Var.a;
            ag7VarA = ag7.a(ag7Var, new apy(((se7) this.g).a), ((se7) this.g).b, null, z ? uz9Var.c() : ag7Var.d, null, 20);
            str3 = ((se7) this.g).b;
            int i = uz9.e;
        } while (!e6xVar.k(value, rj7.a(rj7Var, ag7VarA, null, ij7.a, (str3 == null || StringsKt.T(str3)) ? 390 : 420, false, false, 1010)));
    }

    public void v(q0u q0uVar, List list) {
        Object value;
        rj7 rj7VarA;
        Object next;
        wbv wbvVar;
        list.getClass();
        e6x e6xVar = (e6x) this.h;
        do {
            value = e6xVar.getValue();
            rj7VarA = (rj7) value;
            zf7 zf7Var = rj7VarA.b;
            if (zf7Var instanceof yf7) {
                yf7 yf7Var = (yf7) zf7Var;
                f3a f3aVar = yf7Var.b;
                tfg tfgVar = f3aVar.a;
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                for (e3a e3aVar : tfgVar.b) {
                    boolean zA = q0u.a(e3aVar.a, q0uVar);
                    Iterator it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!q0u.b(((r0u) next).a, e3aVar.a));
                    r0u r0uVar = (r0u) next;
                    arrayList.add(new e3a(e3aVar.a, e3aVar.b, e3aVar.c, (r0uVar == null || (wbvVar = r0uVar.e) == null) ? e3aVar.d : x9j.e0(wbvVar), zA));
                }
                f3a f3aVar2 = new f3a(isg.c0(arrayList), q0uVar, f3aVar.c, f3aVar.d);
                o1a o1aVar = yf7Var.a;
                o1aVar.getClass();
                rj7VarA = rj7.a(rj7VarA, null, new yf7(o1aVar, f3aVar2), null, 0, false, false, 1021);
            }
        } while (!e6xVar.k(value, rj7VarA));
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0345  */
    /* JADX WARN: Code duplicated, block: B:196:0x0531  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [gr7] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r10v37, types: [rai] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v6, types: [double[][]] */
    /* JADX WARN: Type inference failed for: r13v10, types: [double[][]] */
    /* JADX WARN: Type inference failed for: r13v14, types: [double[][]] */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v47 */
    /* JADX WARN: Type inference failed for: r13v65 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v16, types: [double[]] */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v19, types: [double[]] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v40 */
    /* JADX WARN: Type inference failed for: r15v41 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v118 */
    /* JADX WARN: Type inference failed for: r2v50, types: [fr7] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r2v7, types: [fr7] */
    /* JADX WARN: Type inference failed for: r2v79 */
    /* JADX WARN: Type inference failed for: r2v80 */
    /* JADX WARN: Type inference failed for: r32v0 */
    /* JADX WARN: Type inference failed for: r32v1, types: [double[][], java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r32v16 */
    /* JADX WARN: Type inference failed for: r32v17 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r8v38 */
    public Object w(t1u t1uVar, List list, List list2, q0u q0uVar, yk6 yk6Var) throws Throwable {
        we7 we7Var;
        Throwable th;
        cuq cuqVar;
        List arrayList;
        se7 se7Var;
        String str;
        List list3;
        ?? fr7Var;
        we7 we7Var2;
        ?? r32;
        cuq cuqVar2;
        cuq cuqVar3;
        ?? gr7Var;
        double d;
        cuq cuqVar4;
        ?? r15;
        f3a f3aVar;
        int i;
        Collection collection;
        double dB;
        double[] dArr;
        double[][] dArr2;
        Object t2aVar;
        double d2;
        Double d3;
        Double d4;
        Object value;
        if (yk6Var instanceof we7) {
            we7Var = (we7) yk6Var;
            int i2 = we7Var.j;
            if ((i2 & Level.ALL_INT) != 0) {
                we7Var.j = i2 - Level.ALL_INT;
            } else {
                we7Var = new we7(this, yk6Var);
            }
        } else {
            we7Var = new we7(this, yk6Var);
        }
        we7 we7Var3 = we7Var;
        Object objB = we7Var3.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = we7Var3.j;
        Throwable th2 = null;
        if (i3 == 0) {
            hzg.W(objB);
            ((e6x) this.i).l(t1uVar);
            uz9 uz9Var = (uz9) this.d;
            se7 se7Var2 = (se7) this.g;
            we7Var3.j = 1;
            sd5 sd5Var = uz9Var.a;
            String str2 = se7Var2.b;
            if (str2 == null || StringsKt.T(str2)) {
                str2 = null;
            }
            List list4 = t1uVar.i;
            List list5 = list4;
            if (list5.isEmpty()) {
                th = null;
                cuqVar = t1uVar.a;
            } else {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = list4.iterator();
                while (it.hasNext()) {
                    oz4.w(arrayList2, t52.c(((s1u) it.next()).e.a));
                    th2 = th2;
                }
                th = th2;
                cuqVar = new cuq((double[][]) arrayList2.toArray(new double[0][]), ((s1u) CollectionsKt.U(list4)).e.b);
            }
            List list6 = list2;
            if (!(list6 instanceof Collection) || !list6.isEmpty()) {
                Iterator it2 = list6.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        arrayList = list;
                        break;
                    }
                    if (!((r0u) it2.next()).f) {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : list6) {
                            if (!((r0u) obj).f) {
                                arrayList3.add(obj);
                            }
                        }
                        arrayList = new ArrayList();
                        Iterator it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            oz4.w(arrayList, ((r0u) it3.next()).d);
                        }
                        break;
                    }
                }
            } else {
                arrayList = list;
                break;
            }
            if (list5.isEmpty()) {
                se7Var = se7Var2;
                str = str2;
                list3 = list4;
                fr7Var = th;
            } else {
                list2.getClass();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : list2) {
                    if (!((r0u) obj2).f) {
                        arrayList4.add(obj2);
                    }
                }
                List list7 = list4;
                ArrayList arrayList5 = new ArrayList(jz4.q(10, list7));
                Iterator it4 = list7.iterator();
                int i4 = 0;
                while (it4.hasNext()) {
                    Object next = it4.next();
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        iz4.p();
                        throw th;
                    }
                    s1u s1uVar = (s1u) next;
                    r0u r0uVar = (r0u) CollectionsKt.W(i4, arrayList4);
                    Object obj3 = r0uVar != null ? r0uVar.d : th;
                    if (obj3 == null) {
                        obj3 = y9a.b;
                    }
                    Iterator it5 = ((Iterable) obj3).iterator();
                    Iterator it6 = it4;
                    int length = 0;
                    while (it5.hasNext()) {
                        length += ((cci) it5.next()).a.a.length;
                        se7Var2 = se7Var2;
                    }
                    arrayList5.add(new er7(s1uVar.c, s1uVar.e.a.length, length));
                    i4 = i5;
                    it4 = it6;
                    str2 = str2;
                    se7Var2 = se7Var2;
                    list4 = list4;
                }
                se7Var = se7Var2;
                str = str2;
                list3 = list4;
                fr7Var = new fr7(arrayList5);
            }
            double d5 = t1uVar.f;
            arrayList.getClass();
            List list8 = arrayList;
            ArrayList arrayList6 = new ArrayList();
            Iterator it7 = list8.iterator();
            while (it7.hasNext()) {
                oz4.w(arrayList6, t52.c(((cci) it7.next()).a.a));
            }
            int size = arrayList6.size();
            ?? r13 = new double[size][];
            for (int i6 = 0; i6 < size; i6++) {
                r13[i6] = arrayList6.get(i6);
            }
            guq guqVar = ((cci) CollectionsKt.U(arrayList)).a.b;
            cuq cuqVar5 = new cuq(r13, guqVar);
            int iA = guqVar.a(fg9.LATITUDE);
            int iA2 = guqVar.a(fg9.LONGITUDE);
            guq guqVar2 = cuqVar.b;
            double[][] dArr3 = cuqVar.a;
            List list9 = arrayList;
            int iA3 = guqVar2.a(fg9.ELEVATION);
            if (fr7Var != 0) {
                int size2 = fr7Var.a.size();
                ?? r2 = fr7Var;
                if (size2 <= 1) {
                    r2 = th;
                }
                if (r2 != 0) {
                    int length2 = dArr3.length;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    ArrayList arrayList7 = r2.a;
                    Iterator it8 = arrayList7.iterator();
                    int i7 = 0;
                    while (it8.hasNext()) {
                        i7 += ((er7) it8.next()).a;
                        we7Var3 = we7Var3;
                    }
                    we7Var2 = we7Var3;
                    Iterator it9 = arrayList7.iterator();
                    int i8 = 0;
                    ?? r14 = r13;
                    while (it9.hasNext()) {
                        i8 += ((er7) it9.next()).b;
                        r14 = r14;
                    }
                    r32 = r14;
                    Iterator it10 = arrayList7.iterator();
                    int i9 = 0;
                    int i10 = 0;
                    double d6 = 0.0d;
                    while (it10.hasNext()) {
                        Iterator it11 = it10;
                        er7 er7Var = (er7) it10.next();
                        cuq cuqVar6 = cuqVar5;
                        int i11 = er7Var.a;
                        cuq cuqVar7 = cuqVar;
                        int i12 = er7Var.b;
                        double d7 = er7Var.c;
                        int i13 = 0;
                        while (i13 < i11) {
                            double d8 = d7;
                            int i14 = i7;
                            int i15 = length2;
                            int iD = ixr.d((int) (((i9 + i13) / i7) * length2), 0, length2 - 1);
                            float f = i11 > 1 ? i13 / (i11 - 1) : 0.0f;
                            int i16 = i13;
                            int i17 = i11;
                            linkedHashMap.put(Integer.valueOf(iD), Double.valueOf((((double) f) * d8) + d6));
                            Integer numValueOf = Integer.valueOf(iD);
                            int i18 = i12 - 1;
                            int i19 = (int) (f * i18);
                            if (i18 < 0) {
                                i18 = 0;
                            }
                            linkedHashMap2.put(numValueOf, Integer.valueOf(ixr.d((int) (((ixr.d(i19, 0, i18) + i10) / i8) * size), 0, size - 1)));
                            i13 = i16 + 1;
                            i11 = i17;
                            d7 = d8;
                            i7 = i14;
                            length2 = i15;
                        }
                        i9 += i11;
                        i10 += i12;
                        d6 += d7;
                        cuqVar5 = cuqVar6;
                        it10 = it11;
                        cuqVar = cuqVar7;
                        length2 = length2;
                    }
                    cuqVar2 = cuqVar5;
                    cuqVar3 = cuqVar;
                    gr7Var = new gr7(linkedHashMap, linkedHashMap2);
                } else {
                    we7Var2 = we7Var3;
                    r32 = r13;
                    cuqVar2 = cuqVar5;
                    cuqVar3 = cuqVar;
                    gr7Var = th;
                }
            } else {
                we7Var2 = we7Var3;
                r32 = r13;
                cuqVar2 = cuqVar5;
                cuqVar3 = cuqVar;
                gr7Var = th;
            }
            ?? r1 = gr7Var != 0 ? gr7Var.b : th;
            Double dValueOf = Double.valueOf(100000.0d);
            if (dArr3.length == size) {
                cuqVar4 = cuqVar2;
                d = 0.001d;
            } else {
                int length3 = dArr3.length - 1;
                if (r1 != 0) {
                    int length4 = dArr3.length;
                    ?? r16 = new double[length4][];
                    for (int i20 = 0; i20 < length4; i20++) {
                        if (i20 == 0) {
                            r15 = (double[]) w52.w(r32);
                        } else {
                            if (i20 == length3) {
                                r15 = (double[]) w52.J(r32);
                            } else {
                                Integer num = (Integer) r1.get(Integer.valueOf(i20));
                                r15 = r32[ixr.d(num != null ? num.intValue() : (int) ((i20 / length3) * (size - 1)), 0, size - 1)];
                            }
                            r16[i20] = r15;
                        }
                        r16[i20] = r15;
                    }
                    d = 0.001d;
                    cuqVar4 = new cuq(r16, new guq(iz4.j(fg9.LATITUDE, fg9.LONGITUDE), iz4.j(dValueOf, dValueOf)));
                } else {
                    d = 0.001d;
                    ArrayList arrayListK0 = x2j.k0(r32);
                    ArrayList arrayList8 = new ArrayList(arrayListK0.size());
                    arrayList8.add(new dr7(0.0d));
                    int size3 = arrayListK0.size();
                    double dB2 = 0.0d;
                    for (int i21 = 1; i21 < size3; i21++) {
                        dB2 += ((vie) arrayListK0.get(i21 - 1)).b((vie) arrayListK0.get(i21)) / 0.001d;
                        arrayList8.add(new dr7(dB2));
                    }
                    double d9 = length3 > 0 ? ((dr7) CollectionsKt.d0(arrayList8)).a / ((double) length3) : 0.0d;
                    int length5 = dArr3.length;
                    ?? r12 = new double[length5][];
                    int i22 = 0;
                    while (i22 < length5) {
                        r12[i22] = i22 == 0 ? (double[]) w52.w(r32) : i22 == length3 ? (double[]) w52.J(r32) : r32[ta20.V(((double) i22) * d9, arrayList8)];
                        i22++;
                    }
                    cuqVar4 = new cuq(r12, new guq(iz4.j(fg9.LATITUDE, fg9.LONGITUDE), iz4.j(dValueOf, dValueOf)));
                }
            }
            ?? r0 = gr7Var != 0 ? gr7Var.a : th;
            int length6 = dArr3.length - 1;
            if (length6 < 1) {
                length6 = 1;
            }
            float f2 = length6;
            ArrayList arrayListE0 = w52.e0(dArr3, cuqVar4.a);
            ArrayList arrayList9 = new ArrayList();
            Iterator it12 = arrayListE0.iterator();
            int i23 = 0;
            while (it12.hasNext()) {
                Object next2 = it12.next();
                int i24 = i23 + 1;
                if (i23 < 0) {
                    iz4.p();
                    throw th;
                }
                Pair pair = (Pair) next2;
                double[] dArr4 = (double[]) pair.b;
                double[] dArr5 = (double[]) pair.c;
                dArr4.getClass();
                ?? ValueOf = (iA3 < 0 || iA3 >= dArr4.length) ? th : Double.valueOf(dArr4[iA3]);
                if (ValueOf != 0) {
                    double dDoubleValue = ValueOf.doubleValue();
                    int i25 = i23 - 1;
                    double dDoubleValue2 = (r0 == 0 || (d4 = (Double) r0.get(Integer.valueOf(i23))) == null) ? ((double) (i23 / f2)) * d5 : d4.doubleValue();
                    double dDoubleValue3 = (r0 == 0 || (d3 = (Double) r0.get(Integer.valueOf(i25))) == null) ? ((double) (i25 / f2)) * d5 : d3.doubleValue();
                    double[] dArr6 = (double[]) w52.C(i25, dArr3);
                    if (dArr6 == null) {
                        d2 = 0.0d;
                    } else {
                        ?? ValueOf2 = (iA3 < 0 || iA3 >= dArr6.length) ? th : Double.valueOf(dArr6[iA3]);
                        if (ValueOf2 != 0) {
                            double dDoubleValue4 = ValueOf2.doubleValue();
                            double d10 = dDoubleValue2 - dDoubleValue3;
                            if (d10 > 0.0d) {
                                d2 = ((dDoubleValue - dDoubleValue4) * 100.0d) / d10;
                            } else {
                                d2 = 0.0d;
                            }
                        } else {
                            d2 = 0.0d;
                        }
                    }
                    dArr2 = dArr3;
                    t2aVar = new t2a(dDoubleValue2, dDoubleValue, d2, (vok) sd5Var.b.getValue(), new lcw(dArr5[iA], dArr5[iA2]), null);
                } else {
                    f2 = f2;
                    it12 = it12;
                    dArr2 = dArr3;
                    t2aVar = th;
                }
                if (t2aVar != null) {
                    arrayList9.add(t2aVar);
                }
                i23 = i24;
                sd5Var = sd5Var;
                f2 = f2;
                it12 = it12;
                dArr3 = dArr2;
            }
            tfg tfgVarC0 = isg.c0(arrayList9);
            List list10 = tfgVarC0.b;
            ArrayList arrayList10 = new ArrayList(jz4.q(10, list8));
            Iterator it13 = list8.iterator();
            while (it13.hasNext()) {
                arrayList10.add(((cci) it13.next()).a);
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            ArrayList arrayList11 = new ArrayList();
            for (Iterator it14 = arrayList10.iterator(); it14.hasNext(); it14 = it14) {
                cuq cuqVar8 = (cuq) it14.next();
                guq guqVar3 = cuqVar8.b;
                double[][] dArr7 = cuqVar8.a;
                int iA4 = guqVar3.a(fg9.LATITUDE);
                int iA5 = cuqVar8.b.a(fg9.LONGITUDE);
                double[] dArr8 = (double[]) w52.x(dArr7);
                Object objJ = (dArr8 == null || (dArr = (double[]) w52.K(dArr7)) == null) ? th : iz4.j(new lcw(dArr8[iA4], dArr8[iA5]), new lcw(dArr[iA4], dArr[iA5]));
                if (objJ != null) {
                    arrayList11.add(objJ);
                }
                list10 = list10;
            }
            List list11 = list10;
            Set setQ0 = CollectionsKt.Q0(jz4.r(arrayList11));
            ArrayList arrayList12 = new ArrayList(jz4.q(10, tfgVarC0));
            Iterator it15 = list11.iterator();
            while (it15.hasNext()) {
                arrayList12.add(((t2a) it15.next()).e);
            }
            ArrayList arrayList13 = new ArrayList();
            int i26 = 0;
            for (Object obj4 : arrayList12) {
                int i27 = i26 + 1;
                if (i26 < 0) {
                    iz4.p();
                    throw null;
                }
                lcw lcwVar = (lcw) obj4;
                oai oaiVar = new oai(i26, th);
                if (!setQ0.contains(lcwVar) || linkedHashSet.contains(lcwVar)) {
                    oaiVar = null;
                }
                if (oaiVar != null) {
                    linkedHashSet.add(lcwVar);
                } else {
                    oaiVar = null;
                }
                if (oaiVar != null) {
                    arrayList13.add(oaiVar);
                }
                i26 = i27;
                th = null;
            }
            cr7 cr7Var = new cr7(tfgVarC0, isg.c0(arrayList13), vzd.m(cuqVar4), vzd.m(cuqVar3));
            list2.getClass();
            ArrayList arrayList14 = new ArrayList();
            for (Object obj5 : list2) {
                if (!((r0u) obj5).f) {
                    arrayList14.add(obj5);
                }
            }
            if (arrayList14.size() <= 1 || list11.isEmpty()) {
                f3aVar = f3a.f;
            } else {
                List list12 = list3;
                ArrayList arrayList15 = new ArrayList(jz4.q(10, list12));
                Iterator it16 = list12.iterator();
                while (it16.hasNext()) {
                    arrayList15.add(Integer.valueOf(((s1u) it16.next()).e.a.length));
                }
                int iD0 = CollectionsKt.D0(arrayList15);
                if (iD0 > 0) {
                    int size4 = list11.size();
                    ArrayList arrayList16 = new ArrayList();
                    ArrayList arrayList17 = new ArrayList();
                    ArrayList arrayList18 = new ArrayList(jz4.q(10, arrayList14));
                    int i28 = 0;
                    int i29 = 0;
                    for (Object obj6 : arrayList14) {
                        int i30 = i28 + 1;
                        if (i28 < 0) {
                            iz4.p();
                            throw null;
                        }
                        r0u r0uVar2 = (r0u) obj6;
                        int iIntValue = ((Number) ((i28 < 0 || i28 >= arrayList15.size()) ? 0 : arrayList15.get(i28))).intValue();
                        ArrayList arrayList19 = arrayList15;
                        float f3 = iD0;
                        float f4 = i29 / f3;
                        float f5 = size4;
                        int i31 = (int) (f4 * f5);
                        int i32 = size4 - 1;
                        ArrayList arrayList20 = arrayList14;
                        int iD2 = ixr.d(i31, 0, i32);
                        i29 += iIntValue;
                        int iD3 = ixr.d(((int) ((i29 / f3) * f5)) - 1, iD2, i32);
                        if (i28 < arrayList20.size() - 1) {
                            arrayList16.add(Integer.valueOf(iD3));
                        }
                        List list13 = r0uVar2.d;
                        if (list13.size() <= 1) {
                            collection = y9a.b;
                            i = iD0;
                        } else {
                            List list14 = list13;
                            i = iD0;
                            ArrayList arrayList21 = new ArrayList(jz4.q(10, list14));
                            Iterator it17 = list14.iterator();
                            while (it17.hasNext()) {
                                ArrayList arrayListK1 = x2j.k0(((cci) it17.next()).a.a);
                                Iterator it18 = it17;
                                if (arrayListK1.size() < 2) {
                                    dB = 0.0d;
                                } else {
                                    int size5 = arrayListK1.size();
                                    int i33 = 1;
                                    dB = 0.0d;
                                    while (i33 < size5) {
                                        dB = (((vie) arrayListK1.get(i33 - 1)).b((vie) arrayListK1.get(i33)) / d) + dB;
                                        i33++;
                                        size5 = size5;
                                        arrayListK1 = arrayListK1;
                                    }
                                }
                                arrayList21.add(Double.valueOf(dB));
                                it17 = it18;
                            }
                            double dC0 = CollectionsKt.C0(arrayList21);
                            if (dC0 > 0.0d) {
                                int i34 = iD3 - iD2;
                                IntRange intRangeL = ixr.l(0, list13.size() - 1);
                                ArrayList arrayList22 = new ArrayList(jz4.q(10, intRangeL));
                                Iterator it19 = intRangeL.iterator();
                                double d11 = 0.0d;
                                while (((oug) it19).d) {
                                    double dDoubleValue5 = ((Number) arrayList21.get(((hug) it19).nextInt())).doubleValue() + d11;
                                    arrayList22.add(Integer.valueOf(ixr.d(((int) (((float) (dDoubleValue5 / dC0)) * i34)) + iD2, iD2, iD3)));
                                    d11 = dDoubleValue5;
                                }
                                collection = arrayList22;
                            } else {
                                collection = y9a.b;
                            }
                        }
                        arrayList17.addAll(collection);
                        arrayList18.add(new e3a(r0uVar2.a, iD2, iD3, x9j.e0(r0uVar2.e), q0uVar == null ? false : q0u.b(q0uVar.a, r0uVar2.a)));
                        arrayList15 = arrayList19;
                        i28 = i30;
                        size4 = size4;
                        iD0 = i;
                        arrayList14 = arrayList20;
                        arrayList16 = arrayList16;
                    }
                    tfg tfgVarC1 = isg.c0(arrayList18);
                    tfg tfgVarC2 = isg.c0(arrayList16);
                    ArrayList arrayList23 = new ArrayList(jz4.q(10, arrayList17));
                    Iterator it20 = arrayList17.iterator();
                    while (it20.hasNext()) {
                        arrayList23.add(new oai(((Number) it20.next()).intValue(), null));
                    }
                    f3aVar = new f3a(tfgVarC1, q0uVar, tfgVarC2, isg.c0(arrayList23));
                } else {
                    f3aVar = f3a.f;
                }
            }
            objB = uz9Var.b(se7Var, t1uVar, str, cr7Var, f3aVar, !list9.isEmpty(), we7Var2);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objB);
        }
        rj7 rj7Var = (rj7) objB;
        rj7Var.getClass();
        e6x e6xVar = (e6x) this.h;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, rj7Var));
        return Unit.a;
    }

    public w120 x() {
        pk5 pk5Var = (pk5) this.d;
        p28 p28Var = (p28) this.e;
        return gzs.h(pk5Var, (o220) p28Var.da.get(), (p120) p28Var.h3.get());
    }

    public xe7(p28 p28Var, qy7 qy7Var, nv5 nv5Var, vo5 vo5Var, ConnectionsListFragment connectionsListFragment) {
        this.f = p28Var;
        this.g = qy7Var;
        this.c = nv5Var;
        this.d = vo5Var;
        this.e = connectionsListFragment;
        this.h = il9.b(new kx7(p28Var, qy7Var, this, 1, (byte) 26));
        byte b = 26;
        this.i = gdw.a(new kx7(p28Var, qy7Var, this, 2, b));
        this.j = il9.b(new kx7(p28Var, qy7Var, this, 4, b));
        this.k = new kx7(p28Var, qy7Var, this, 3, b);
        this.l = new kx7(p28Var, qy7Var, this, 0, b);
        this.m = il9.b(new kx7(p28Var, qy7Var, this, 6, b));
        this.n = il9.b(new kx7(p28Var, qy7Var, this, 5, b));
        this.o = il9.b(new kx7(p28Var, qy7Var, this, 7, b));
    }

    public xe7(wu7 wu7Var, uz9 uz9Var, io6 io6Var, ofy ofyVar) {
        wu7Var.getClass();
        io6Var.getClass();
        ofyVar.getClass();
        this.c = wu7Var;
        this.d = uz9Var;
        this.e = io6Var;
        this.f = ofyVar;
        this.g = new se7("", null, m57.f);
        e6x e6xVarO = al6.O(new rj7(null, null, 0, false, 0.0d, null, null, null, 1023));
        this.h = e6xVarO;
        this.k = oo3.s(e6xVarO);
        e6x e6xVarO2 = al6.O(null);
        this.i = e6xVarO2;
        this.l = oo3.s(e6xVarO2);
        e6x e6xVarO3 = al6.O(isg.H(new m57[0]));
        this.j = e6xVarO3;
        this.n = j740.v(new ku5(e6xVarO3, (byte) 4));
        daz dazVar = eaz.V0;
        nfy[] nfyVarArr = {s2l.u};
        dazVar.getClass();
        this.o = new caz("CustomRouteEditorContentDelegate", nfyVarArr);
    }

    public xe7(p28 p28Var, hw5 hw5Var, pk5 pk5Var, ParkDetailsActivity parkDetailsActivity) {
        this.e = p28Var;
        this.c = parkDetailsActivity;
        this.d = pk5Var;
        byte b = 11;
        this.f = new e08(p28Var, this, 0, b);
        this.g = new e08(p28Var, this, 1, b);
        this.h = gdw.a(new e08(p28Var, this, 3, b));
        this.i = gdw.a(new e08(p28Var, this, 2, b));
        this.j = gdw.a(new e08(p28Var, this, 6, b));
        this.k = gdw.a(p28Var.C9);
        this.l = gdw.a(new e08(p28Var, this, 5, b));
        this.m = new e08(p28Var, this, 4, b);
        this.n = gdw.a(new e08(p28Var, this, 7, b));
        this.o = new e08(p28Var, this, 8, b);
    }

    public xe7(p28 p28Var, q18 q18Var, hw5 hw5Var, vo5 vo5Var, OtherUserReviewsFragment otherUserReviewsFragment) {
        this.e = p28Var;
        this.f = q18Var;
        this.c = otherUserReviewsFragment;
        this.d = vo5Var;
        byte b = 8;
        this.g = il9.b(new e08(p28Var, this, 1, b));
        this.h = gdw.a(new e08(p28Var, this, 2, b));
        this.i = new e08(p28Var, this, 0, b);
        this.j = il9.b(new e08(p28Var, this, 4, b));
        this.k = new e08(p28Var, this, 5, b);
        this.l = gdw.a(new e08(p28Var, this, 6, b));
        this.m = new e08(p28Var, this, 3, b);
        this.n = new e08(p28Var, this, b, b);
        this.o = il9.b(new e08(p28Var, this, 7, b));
    }

    public xe7(p28 p28Var, q18 q18Var, dbu dbuVar, vo5 vo5Var, ThirdPartyReviewsFragment thirdPartyReviewsFragment) {
        this.e = p28Var;
        this.f = q18Var;
        this.c = thirdPartyReviewsFragment;
        this.d = vo5Var;
        byte b = 6;
        this.g = il9.b(new k28(p28Var, this, 1, b));
        this.h = gdw.a(new k28(p28Var, this, 2, b));
        this.i = new k28(p28Var, this, 0, b);
        this.j = il9.b(new k28(p28Var, this, 4, b));
        this.k = new k28(p28Var, this, 5, b);
        this.l = gdw.a(new k28(p28Var, this, b, b));
        this.m = new k28(p28Var, this, 3, b);
        this.n = new k28(p28Var, this, 8, b);
        this.o = il9.b(new k28(p28Var, this, 7, b));
    }

    public xe7(p28 p28Var, w18 w18Var, fv5 fv5Var, RecordingDetailFragment recordingDetailFragment) {
        this.d = p28Var;
        this.e = w18Var;
        this.c = recordingDetailFragment;
        byte b = 10;
        this.f = new kx7(p28Var, w18Var, this, 0, b);
        this.g = gdw.a(new kx7(p28Var, w18Var, this, 2, b));
        this.h = new kx7(p28Var, w18Var, this, 1, b);
        this.i = gdw.a(new kx7(p28Var, w18Var, this, 3, b));
        this.j = il9.b(new kx7(p28Var, w18Var, this, 4, b));
        this.k = gdw.a(new kx7(p28Var, w18Var, this, 7, b));
        this.l = gdw.a(p28Var.C9);
        this.m = gdw.a(new kx7(p28Var, w18Var, this, 6, b));
        this.n = new kx7(p28Var, w18Var, this, 5, b);
        this.o = gdw.a(new kx7(p28Var, w18Var, this, 8, b));
    }
}
