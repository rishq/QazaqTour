package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.text.TextUtils;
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
import com.alltrails.alltrails.ui.trail.flyovers.ui.FlyoverFragment;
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
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import dagger.android.support.a;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ey7 implements p61 {
    public final /* synthetic */ byte b = 4;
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
    public final Object r;
    public final Object s;

    /* JADX WARN: Code restructure failed: missing block: B:26:0x01d7, code lost:
    
        if ((r6 instanceof defpackage.dei) != false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ey7(android.content.Context r11, android.content.res.Resources r12, defpackage.c6x r13, defpackage.w7i r14) {
        /*
            Method dump skipped, instruction units count: 613
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ey7.<init>(android.content.Context, android.content.res.Resources, c6x, w7i):void");
    }

    public static Integer q(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            return Integer.valueOf(Color.rgb(jSONObject2.getInt("r"), jSONObject2.getInt("g"), jSONObject2.getInt("b")));
        } catch (JSONException unused) {
            return null;
        }
    }

    public static final yn50 r(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("reason");
        String strOptString2 = jSONObject.optString("ping_url");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
            return null;
        }
        return new yn50(strOptString, strOptString2);
    }

    public cu a() {
        e28 e28Var = (e28) this.o;
        pk5 pk5Var = e28Var.c;
        p28 p28Var = (p28) this.c;
        return gzs.a(pk5Var, (hm2) p28Var.k3.get(), (mk1) e28Var.i1.get(), (u8h) p28Var.p4.get());
    }

    public iu b() {
        byte b = this.b;
        Object obj = this.c;
        Object obj2 = this.o;
        switch (b) {
            case 0:
                pk5 pk5Var = (pk5) this.n;
                AreaTrailListActivity areaTrailListActivity = (AreaTrailListActivity) obj2;
                p28 p28Var = (p28) obj;
                return gzs.b(pk5Var, areaTrailListActivity, gzs.a(pk5Var, (hm2) p28Var.k3.get(), areaTrailListActivity, (u8h) p28Var.p4.get()), j(), l(), (to6) p28Var.L2.get(), (baw) p28Var.S8.get());
            default:
                e28 e28Var = (e28) obj2;
                p28 p28Var2 = (p28) obj;
                return gzs.b(e28Var.c, (mk1) e28Var.i1.get(), a(), e28Var.q(), l(), (to6) p28Var2.L2.get(), (baw) p28Var2.S8.get());
        }
    }

    public vhi c() {
        p28 p28Var = (p28) this.c;
        return new vhi((dc8) p28Var.D4.get(), p28Var.D(), (yif) p28Var.y7.get(), (io6) p28Var.M2.get(), (ti00) p28Var.r5.get(), e(), p28Var.r(), (ofy) p28Var.c3.get(), (y830) p28Var.h7.get(), new ov9(p28Var.D(), new evg(), (io6) p28Var.M2.get(), (ofy) p28Var.c3.get(), p28Var.D0(), e(), p28Var.g0(), p28Var.S0()));
    }

    public k3l d() {
        p28 p28Var = (p28) this.c;
        return new k3l(new iee((ozq) p28Var.u3.get()), (wde) ((dor) this.l).get(), p28Var.z(), (ao6) p28Var.ha.get(), (hz0) p28Var.T2.get(), (tfj) p28Var.D2.get());
    }

    public sb60 e() {
        p28 p28Var = (p28) this.c;
        dc8 dc8Var = (dc8) p28Var.D4.get();
        lc8 lc8VarD = p28Var.D();
        ofy ofyVar = (ofy) p28Var.c3.get();
        rgk rgkVar = (rgk) p28Var.o5.get();
        rgkVar.getClass();
        return new sb60(dc8Var, lc8VarD, ofyVar, rgkVar, (ya30) p28Var.Z4.get(), (es00) p28Var.N7.get());
    }

    public qi9 f() {
        pl1 pl1VarA = xfg.a(92);
        p28 p28Var = (p28) this.c;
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
        pl1VarA.g(SaveToListBottomSheetFragment.class, (rx7) this.p);
        pl1VarA.g(ListMapViewComposeFragment.class, (rx7) this.q);
        return new qi9(pl1VarA.d(true));
    }

    public ftg g() {
        p28 p28Var = (p28) this.c;
        return new ftg(p28Var.i1(), (v1k) p28Var.s5.get(), p28Var.G(), p28Var.P(), d(), (mgm) p28Var.p8.get());
    }

    public voe h() {
        p28 p28Var = (p28) this.c;
        vo5 vo5Var = p28Var.k0;
        xyb xybVar = (xyb) p28Var.ea.get();
        xybVar.getClass();
        xyb xybVar2 = (xyb) p28Var.ea.get();
        xybVar2.getClass();
        return new voe(xybVar, xybVar2, (slw) p28Var.K7.get());
    }

    public ga6 i() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                p28 p28Var = (p28) obj;
                return new ga6((h2r) p28Var.s4.get(), (g4y) p28Var.I3.get(), new xg8((ozq) p28Var.u3.get()));
            default:
                p28 p28Var2 = (p28) obj;
                return new ga6((h2r) p28Var2.s4.get(), (g4y) p28Var2.I3.get(), new xg8((ozq) p28Var2.u3.get()));
        }
    }

    public w9t j() {
        p28 p28Var = (p28) this.c;
        return new w9t(p28Var.f2(), p28Var.g2(), new swf((ti00) p28Var.r5.get()));
    }

    public fmu k() {
        p28 p28Var = (p28) this.c;
        return new fmu((ybp) p28Var.E7.get(), c(), (ya30) p28Var.Z4.get(), (rle) p28Var.E5.get(), (ti00) p28Var.r5.get(), (slw) p28Var.K7.get(), (io6) p28Var.M2.get(), (ofy) p28Var.c3.get());
    }

    public w120 l() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                p28 p28Var = (p28) obj;
                return gzs.h((pk5) this.n, (o220) p28Var.da.get(), (p120) p28Var.h3.get());
            default:
                p28 p28Var2 = (p28) obj;
                return gzs.h(((e28) this.o).c, (o220) p28Var2.da.get(), (p120) p28Var2.h3.get());
        }
    }

    public el20 m() {
        pl1 pl1VarA = xfg.a(16);
        e28 e28Var = (e28) this.o;
        pl1VarA.g(g5q.class, e28Var.H);
        pl1VarA.g(ihs.class, e28Var.K);
        pl1VarA.g(iet.class, e28Var.L);
        pl1VarA.g(mgt.class, e28Var.M);
        pl1VarA.g(art.class, e28Var.N);
        pl1VarA.g(net.class, e28Var.P);
        pl1VarA.g(xcp.class, e28Var.Q);
        pl1VarA.g(b9y.class, e28Var.W);
        pl1VarA.g(btu.class, e28Var.X);
        pl1VarA.g(imi.class, (z38) this.q);
        pl1VarA.g(usf.class, e28Var.I1);
        pl1VarA.g(osu.class, (z38) this.r);
        pl1VarA.g(epu.class, (z38) this.s);
        pl1VarA.g(dms.class, e28Var.N1);
        pl1VarA.g(fs6.class, e28Var.O1);
        pl1VarA.g(g0k.class, (z38) this.l);
        return new el20(pl1VarA.d(true));
    }

    public lpi n(JSONObject jSONObject, boolean z) {
        if (jSONObject == null) {
            return f660.c;
        }
        final String strOptString = jSONObject.optString(RtspHeaders.Values.URL);
        if (TextUtils.isEmpty(strOptString)) {
            return f660.c;
        }
        final double dOptDouble = jSONObject.optDouble("scale", 1.0d);
        final boolean zOptBoolean = jSONObject.optBoolean("is_transparent", true);
        final int iOptInt = jSONObject.optInt("width", -1);
        final int iOptInt2 = jSONObject.optInt("height", -1);
        if (z) {
            return ha50.e(new yc40(null, Uri.parse(strOptString), dOptDouble, iOptInt, iOptInt2));
        }
        final m750 m750Var = (m750) this.o;
        m750Var.a.getClass();
        sp40 sp40Var = new sp40();
        qi40.a.o(new lh40(strOptString, sp40Var));
        z460 z460VarG = ha50.g(ha50.g(sp40Var, new iz50() { // from class: l750
            @Override // defpackage.iz50
            public final Object apply(Object obj) {
                byte[] bArr = ((j040) obj).b;
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inDensity = (int) (dOptDouble * 160.0d);
                if (!zOptBoolean) {
                    options.inPreferredConfig = Bitmap.Config.RGB_565;
                }
                qa40 qa40Var = xa40.N5;
                qb40 qb40Var = qb40.d;
                boolean zBooleanValue = ((Boolean) qb40Var.c.a(qa40Var)).booleanValue();
                m750 m750Var2 = m750Var;
                if (zBooleanValue) {
                    options.inJustDecodeBounds = true;
                    m750Var2.a(bArr, options);
                    options.inJustDecodeBounds = false;
                    int i = options.outWidth * options.outHeight;
                    if (i > 0) {
                        options.inSampleSize = 1 << ((33 - Integer.numberOfLeadingZeros((i - 1) / ((Integer) qb40Var.c.a(xa40.O5)).intValue())) / 2);
                    }
                }
                return m750Var2.a(bArr, options);
            }
        }, m750Var.c), new iz50() { // from class: o750
            @Override // defpackage.iz50
            public final Object apply(Object obj) {
                return new yc40(new BitmapDrawable(Resources.getSystem(), (Bitmap) obj), Uri.parse(strOptString), dOptDouble, iOptInt, iOptInt2);
            }
        }, (pp40) this.s);
        return jSONObject.optBoolean("require") ? ha50.h(z460VarG, new jg40((Object) z460VarG, (byte) 6), qp40.g) : ha50.c(z460VarG, Exception.class, new ry30((byte) 2), qp40.g);
    }

    public lpi o(JSONArray jSONArray, boolean z, boolean z2) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return ha50.e(Collections.EMPTY_LIST);
        }
        ArrayList arrayList = new ArrayList();
        int length = z2 ? jSONArray.length() : 1;
        for (int i = 0; i < length; i++) {
            arrayList.add(n(jSONArray.optJSONObject(i), z));
        }
        return ha50.g(new h560(o160.t(arrayList), true), new ew30((byte) 9), (pp40) this.s);
    }

    public y460 p(JSONObject jSONObject, fp50 fp50Var, hp50 hp50Var) {
        zzr zzrVar;
        String strOptString = jSONObject.optString("base_url");
        String strOptString2 = jSONObject.optString("html");
        byte b = 0;
        int iOptInt = jSONObject.optInt("width", 0);
        int iOptInt2 = jSONObject.optInt("height", 0);
        if (iOptInt != 0) {
            zzrVar = new zzr((Context) this.n, new wo(iOptInt, iOptInt2));
        } else if (iOptInt2 != 0) {
            iOptInt = 0;
            zzrVar = new zzr((Context) this.n, new wo(iOptInt, iOptInt2));
        } else {
            zzrVar = zzr.e0();
        }
        a850 a850Var = (a850) this.e;
        a850Var.getClass();
        y460 y460VarH = ha50.h(f660.c, new q750(a850Var, zzrVar, fp50Var, hp50Var, strOptString, strOptString2, (byte) 1), a850Var.b);
        return ha50.h(y460VarH, new p750(y460VarH, b), qp40.g);
    }

    @Override // defpackage.p61
    public void t(Object obj) {
        byte b = this.b;
        Object obj2 = this.s;
        Object obj3 = this.m;
        Object obj4 = this.e;
        Object obj5 = this.o;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                AreaTrailListActivity areaTrailListActivity = (AreaTrailListActivity) obj;
                p28 p28Var = (p28) obj6;
                areaTrailListActivity.h = (ast) p28Var.n6.get();
                areaTrailListActivity.k = (ofy) p28Var.c3.get();
                areaTrailListActivity.l = (ConnectivityManager) p28Var.W2.get();
                areaTrailListActivity.m = (s0o) p28Var.N3.get();
                areaTrailListActivity.n = f();
                areaTrailListActivity.q = (aqu) ((dor) obj4).get();
                areaTrailListActivity.r = (da2) ((rx7) this.r).get();
                areaTrailListActivity.s = (har) ((dor) obj3).get();
                areaTrailListActivity.t = il9.a((rx7) obj2);
                r7s r7sVar = (r7s) p28Var.d7.get();
                r7sVar.getClass();
                areaTrailListActivity.v = new zk60((AreaTrailListActivity) obj5, r7sVar, (byte) 5);
                areaTrailListActivity.x = (xyb) p28Var.ea.get();
                break;
            case 1:
                FlyoverFragment flyoverFragment = (FlyoverFragment) obj;
                lx7 lx7Var = (lx7) this.n;
                flyoverFragment.b = lx7Var.b();
                p28 p28Var2 = (p28) obj6;
                flyoverFragment.f = (aqu) ((dor) obj2).get();
                flyoverFragment.g = (baw) p28Var2.S8.get();
                lx7Var.g();
                break;
            default:
                ListMapViewComposeFragment listMapViewComposeFragment = (ListMapViewComposeFragment) obj;
                a.a(listMapViewComposeFragment, ((e28) obj5).f());
                listMapViewComposeFragment.viewModelFactory = m();
                p28 p28Var3 = (p28) obj6;
                listMapViewComposeFragment.telemetry = (ofy) p28Var3.c3.get();
                listMapViewComposeFragment.b = new i60(new kho((nx7) ((dor) obj4).get(), (ox7) ((dor) this.f).get(), (px7) ((dor) this.g).get(), (z38) obj3, p28Var3.e(), p28Var3.q1(), (ofy) p28Var3.c3.get(), (gmf) p28Var3.s9.get()), (xak) p28Var3.la.get(), (aqu) ((dor) this.k).get(), m(), il9.a(p28Var3.S8), (jiu) ((z38) this.p).get(), (r7s) p28Var3.d7.get(), (g4y) p28Var3.I3.get(), (xyb) p28Var3.ea.get(), (io6) p28Var3.x8.get(), (ofy) p28Var3.c3.get());
                listMapViewComposeFragment.c = il9.a(p28Var3.qa);
                break;
        }
    }

    public ey7(Context context, m750 m750Var, x340 x340Var, VersionInfoParcel versionInfoParcel, g620 g620Var, i840 i840Var, pp40 pp40Var, dq50 dq50Var, a850 a850Var, i950 i950Var, ScheduledExecutorService scheduledExecutorService, pa50 pa50Var, it50 it50Var, cf50 cf50Var, y850 y850Var, cg50 cg50Var, eq50 eq50Var) {
        this.n = context;
        this.o = m750Var;
        this.c = x340Var;
        this.p = versionInfoParcel;
        this.q = g620Var;
        this.r = i840Var;
        this.s = pp40Var;
        this.d = dq50Var.i;
        this.e = a850Var;
        this.f = i950Var;
        this.g = scheduledExecutorService;
        this.i = pa50Var;
        this.j = it50Var;
        this.k = cf50Var;
        this.h = y850Var;
        this.l = cg50Var;
        this.m = eq50Var;
    }

    public ey7(p28 p28Var, tx7 tx7Var, lx7 lx7Var, fv5 fv5Var) {
        this.c = p28Var;
        this.n = lx7Var;
        byte b = 17;
        this.d = gdw.a(new rx7(p28Var, this, 2, b));
        this.e = gdw.a(new rx7(p28Var, this, 1, b));
        this.f = gdw.a(new rx7(p28Var, this, 4, b));
        this.g = gdw.a(new rx7(p28Var, this, 3, b));
        this.h = gdw.a(new rx7(p28Var, this, 5, b));
        this.i = gdw.a(new rx7(p28Var, this, 6, b));
        this.j = gdw.a(new rx7(p28Var, this, 7, b));
        this.k = gdw.a(new rx7(p28Var, this, 9, b));
        this.l = gdw.a(new rx7(p28Var, this, 10, b));
        this.m = gdw.a(new rx7(p28Var, this, 11, b));
        this.o = gdw.a(new rx7(p28Var, this, 13, b));
        this.p = gdw.a(p28Var.C9);
        this.q = gdw.a(new rx7(p28Var, this, 12, b));
        this.r = gdw.a(new rx7(p28Var, this, 8, b));
        this.s = gdw.a(new rx7(p28Var, this, 0, b));
    }

    public ey7(ofy ofyVar, wvh wvhVar, wvh wvhVar2, wvh wvhVar3, wvh wvhVar4, wvh wvhVar5, wvh wvhVar6, wvh wvhVar7, wvh wvhVar8) {
        final byte b = 3;
        ofyVar.getClass();
        wvhVar.getClass();
        wvhVar2.getClass();
        wvhVar3.getClass();
        wvhVar4.getClass();
        wvhVar5.getClass();
        wvhVar6.getClass();
        wvhVar7.getClass();
        wvhVar8.getClass();
        this.n = ofyVar;
        this.o = wvhVar;
        this.c = wvhVar2;
        this.p = wvhVar3;
        this.q = wvhVar4;
        this.r = wvhVar5;
        this.s = wvhVar6;
        this.d = wvhVar7;
        this.e = wvhVar8;
        final byte b2 = 0;
        Function0 function0 = new Function0(this) { // from class: d6a
            public final /* synthetic */ ey7 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                ey7 ey7Var = this.c;
                switch (b3) {
                    case 0:
                        return (orr) ((wvh) ey7Var.o).get();
                    case 1:
                        return (ki) ((wvh) ey7Var.c).get();
                    case 2:
                        return (baw) ((wvh) ey7Var.p).get();
                    case 3:
                        return (ymx) ((wvh) ey7Var.q).get();
                    case 4:
                        return (crr) ((wvh) ey7Var.r).get();
                    case 5:
                        return (aqr) ((wvh) ey7Var.s).get();
                    case 6:
                        return (fwe) ((wvh) ey7Var.d).get();
                    default:
                        return (jlx) ((wvh) ey7Var.e).get();
                }
            }
        };
        f2i f2iVar = f2i.NONE;
        this.f = myh.a(f2iVar, function0);
        final byte b3 = 1;
        this.g = myh.a(f2iVar, new Function0(this) { // from class: d6a
            public final /* synthetic */ ey7 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                ey7 ey7Var = this.c;
                switch (b4) {
                    case 0:
                        return (orr) ((wvh) ey7Var.o).get();
                    case 1:
                        return (ki) ((wvh) ey7Var.c).get();
                    case 2:
                        return (baw) ((wvh) ey7Var.p).get();
                    case 3:
                        return (ymx) ((wvh) ey7Var.q).get();
                    case 4:
                        return (crr) ((wvh) ey7Var.r).get();
                    case 5:
                        return (aqr) ((wvh) ey7Var.s).get();
                    case 6:
                        return (fwe) ((wvh) ey7Var.d).get();
                    default:
                        return (jlx) ((wvh) ey7Var.e).get();
                }
            }
        });
        final byte b4 = 2;
        this.h = myh.a(f2iVar, new Function0(this) { // from class: d6a
            public final /* synthetic */ ey7 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b5 = b4;
                ey7 ey7Var = this.c;
                switch (b5) {
                    case 0:
                        return (orr) ((wvh) ey7Var.o).get();
                    case 1:
                        return (ki) ((wvh) ey7Var.c).get();
                    case 2:
                        return (baw) ((wvh) ey7Var.p).get();
                    case 3:
                        return (ymx) ((wvh) ey7Var.q).get();
                    case 4:
                        return (crr) ((wvh) ey7Var.r).get();
                    case 5:
                        return (aqr) ((wvh) ey7Var.s).get();
                    case 6:
                        return (fwe) ((wvh) ey7Var.d).get();
                    default:
                        return (jlx) ((wvh) ey7Var.e).get();
                }
            }
        });
        this.i = myh.a(f2iVar, new Function0(this) { // from class: d6a
            public final /* synthetic */ ey7 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b5 = b;
                ey7 ey7Var = this.c;
                switch (b5) {
                    case 0:
                        return (orr) ((wvh) ey7Var.o).get();
                    case 1:
                        return (ki) ((wvh) ey7Var.c).get();
                    case 2:
                        return (baw) ((wvh) ey7Var.p).get();
                    case 3:
                        return (ymx) ((wvh) ey7Var.q).get();
                    case 4:
                        return (crr) ((wvh) ey7Var.r).get();
                    case 5:
                        return (aqr) ((wvh) ey7Var.s).get();
                    case 6:
                        return (fwe) ((wvh) ey7Var.d).get();
                    default:
                        return (jlx) ((wvh) ey7Var.e).get();
                }
            }
        });
        final byte b5 = 4;
        this.j = myh.a(f2iVar, new Function0(this) { // from class: d6a
            public final /* synthetic */ ey7 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b6 = b5;
                ey7 ey7Var = this.c;
                switch (b6) {
                    case 0:
                        return (orr) ((wvh) ey7Var.o).get();
                    case 1:
                        return (ki) ((wvh) ey7Var.c).get();
                    case 2:
                        return (baw) ((wvh) ey7Var.p).get();
                    case 3:
                        return (ymx) ((wvh) ey7Var.q).get();
                    case 4:
                        return (crr) ((wvh) ey7Var.r).get();
                    case 5:
                        return (aqr) ((wvh) ey7Var.s).get();
                    case 6:
                        return (fwe) ((wvh) ey7Var.d).get();
                    default:
                        return (jlx) ((wvh) ey7Var.e).get();
                }
            }
        });
        final byte b6 = 5;
        this.k = myh.a(f2iVar, new Function0(this) { // from class: d6a
            public final /* synthetic */ ey7 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b7 = b6;
                ey7 ey7Var = this.c;
                switch (b7) {
                    case 0:
                        return (orr) ((wvh) ey7Var.o).get();
                    case 1:
                        return (ki) ((wvh) ey7Var.c).get();
                    case 2:
                        return (baw) ((wvh) ey7Var.p).get();
                    case 3:
                        return (ymx) ((wvh) ey7Var.q).get();
                    case 4:
                        return (crr) ((wvh) ey7Var.r).get();
                    case 5:
                        return (aqr) ((wvh) ey7Var.s).get();
                    case 6:
                        return (fwe) ((wvh) ey7Var.d).get();
                    default:
                        return (jlx) ((wvh) ey7Var.e).get();
                }
            }
        });
        final byte b7 = 6;
        this.l = myh.a(f2iVar, new Function0(this) { // from class: d6a
            public final /* synthetic */ ey7 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b8 = b7;
                ey7 ey7Var = this.c;
                switch (b8) {
                    case 0:
                        return (orr) ((wvh) ey7Var.o).get();
                    case 1:
                        return (ki) ((wvh) ey7Var.c).get();
                    case 2:
                        return (baw) ((wvh) ey7Var.p).get();
                    case 3:
                        return (ymx) ((wvh) ey7Var.q).get();
                    case 4:
                        return (crr) ((wvh) ey7Var.r).get();
                    case 5:
                        return (aqr) ((wvh) ey7Var.s).get();
                    case 6:
                        return (fwe) ((wvh) ey7Var.d).get();
                    default:
                        return (jlx) ((wvh) ey7Var.e).get();
                }
            }
        });
        final byte b8 = 7;
        this.m = myh.a(f2iVar, new Function0(this) { // from class: d6a
            public final /* synthetic */ ey7 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b9 = b8;
                ey7 ey7Var = this.c;
                switch (b9) {
                    case 0:
                        return (orr) ((wvh) ey7Var.o).get();
                    case 1:
                        return (ki) ((wvh) ey7Var.c).get();
                    case 2:
                        return (baw) ((wvh) ey7Var.p).get();
                    case 3:
                        return (ymx) ((wvh) ey7Var.q).get();
                    case 4:
                        return (crr) ((wvh) ey7Var.r).get();
                    case 5:
                        return (aqr) ((wvh) ey7Var.s).get();
                    case 6:
                        return (fwe) ((wvh) ey7Var.d).get();
                    default:
                        return (jlx) ((wvh) ey7Var.e).get();
                }
            }
        });
    }

    public ey7(p28 p28Var, e0t e0tVar, pk5 pk5Var, AreaTrailListActivity areaTrailListActivity) {
        this.c = p28Var;
        this.n = pk5Var;
        this.o = areaTrailListActivity;
        byte b = 4;
        this.p = new rx7(p28Var, this, 0, b);
        this.q = new rx7(p28Var, this, 1, b);
        this.d = gdw.a(new rx7(p28Var, this, 3, b));
        this.e = gdw.a(new rx7(p28Var, this, 2, b));
        this.f = gdw.a(new rx7(p28Var, this, 6, b));
        this.g = gdw.a(p28Var.C9);
        this.h = gdw.a(new rx7(p28Var, this, 5, b));
        this.i = gdw.a(new rx7(p28Var, this, 8, b));
        this.j = gdw.a(new rx7(p28Var, this, 9, b));
        this.k = gdw.a(new rx7(p28Var, this, 10, b));
        this.l = gdw.a(new rx7(p28Var, this, 7, b));
        this.r = new rx7(p28Var, this, b, b);
        this.m = gdw.a(new rx7(p28Var, this, 11, b));
        this.s = new rx7(p28Var, this, 12, b);
    }

    public ey7(p28 p28Var, e28 e28Var, vo5 vo5Var) {
        this.c = p28Var;
        this.o = e28Var;
        this.n = vo5Var;
        byte b = 0;
        this.p = new z38(p28Var, e28Var, this, 1, b);
        this.q = new z38(p28Var, e28Var, this, 0, b);
        this.r = new z38(p28Var, e28Var, this, 2, b);
        this.s = new z38(p28Var, e28Var, this, 3, b);
        this.d = gdw.a(new z38(p28Var, e28Var, this, 5, b));
        this.l = new z38(p28Var, e28Var, this, 4, b);
        this.e = gdw.a(new z38(p28Var, e28Var, this, 6, b));
        this.f = gdw.a(new z38(p28Var, e28Var, this, 7, b));
        this.g = gdw.a(new z38(p28Var, e28Var, this, 8, b));
        this.m = new z38(p28Var, e28Var, this, 9, b);
        this.h = gdw.a(new z38(p28Var, e28Var, this, 11, b));
        this.i = il9.b(new z38(p28Var, e28Var, this, 13, b));
        this.j = gdw.a(new z38(p28Var, e28Var, this, 12, b));
        this.k = gdw.a(new z38(p28Var, e28Var, this, 10, b));
    }
}
