package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Rect;
import android.net.ConnectivityManager;
import android.util.Log;
import androidx.cardview.widget.CardView;
import androidx.media3.database.DatabaseIOException;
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
import com.alltrails.alltrails.ui.dialog.AttributeSelectionDialog;
import com.alltrails.alltrails.ui.dialog.ChoosePhotoTypeDialog;
import com.alltrails.alltrails.ui.dialog.ErrorDialog;
import com.alltrails.alltrails.ui.dialog.ItemSelectionDialog;
import com.alltrails.alltrails.ui.guides.GuideActivity;
import com.alltrails.alltrails.ui.guides.GuidesLandingPageActivity;
import com.alltrails.alltrails.ui.hiketogether.HikeTogetherEventActivity;
import com.alltrails.alltrails.ui.homepage.HomepageActivity;
import com.alltrails.alltrails.ui.list.createactivity.CreateListActivity;
import com.alltrails.alltrails.ui.map.EditWaypointActivity;
import com.alltrails.alltrails.ui.map.EditWaypointFragment;
import com.alltrails.alltrails.ui.map.TrackingSaveTrailSelectionListActivity;
import com.alltrails.alltrails.ui.map.layermenu.MapLayerMenuSheetFragment;
import com.alltrails.alltrails.ui.map.mapviewcontrols.gallery.GalleryPagerActivity;
import com.alltrails.alltrails.ui.map.mapviewcontrols.gallery.GalleryPagerFragment;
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
import com.alltrails.alltrails.ui.recordingshare.RecordingShareFragment;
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
import java.lang.reflect.Constructor;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class i550 implements n3p, p61, p0s {
    public static final String[] e = {"name", "length", "last_touch_timestamp"};
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;

    public i550(byte b) {
        this.b = b;
        switch (b) {
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                Set setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
                setSynchronizedSet.getClass();
                this.d = setSynchronizedSet;
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                this.c = new HashMap();
                this.d = new n030((byte) 18);
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
            default:
                this.c = new Rect();
                this.d = new Rect();
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                this.c = new HashMap();
                this.d = es4.b;
                break;
        }
    }

    public static es4 f(es4 es4Var, List list) {
        es4Var.getClass();
        Map map = es4Var.a;
        HashMap map2 = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                map2.remove(str);
            }
        }
        return new es4(map2);
    }

    public static void r(i550 i550Var, u76 u76Var, float f, int i) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        i550Var.q(u76Var, f);
    }

    public void A(byte[] bArr) {
        this.c = bArr;
    }

    public void B(byte[] bArr) {
        this.d = bArr;
    }

    public void C(int i, int i2, int i3, int i4) {
        CardView cardView = (CardView) this.d;
        cardView.e.set(i, i2, i3, i4);
        Rect rect = cardView.d;
        super/*android.view.View*/.setPadding(i + rect.left, i2 + rect.top, i3 + rect.right, i4 + rect.bottom);
    }

    public n640 D(ckl cklVar, String str) {
        cklVar.getClass();
        String strB = cklVar.b();
        strB.getClass();
        return new n640(this, new dvk(strB.concat(str)));
    }

    public void a(String str) {
        Set set = (Set) this.d;
        set.add(str);
        while (set.size() > 10) {
            set.remove(CollectionsKt.T(set));
        }
    }

    @Override // defpackage.n3p
    public Object b(ceh cehVar, ArrayList arrayList) {
        Object fctVar;
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.d;
        Class clsE = vbh.E(cehVar);
        Object m3pVar = concurrentHashMap.get(clsE);
        if (m3pVar == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(clsE, (m3pVar = new m3p()))) != null) {
            m3pVar = objPutIfAbsent;
        }
        m3p m3pVar2 = (m3p) m3pVar;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new qgh((fgh) it.next()));
        }
        ConcurrentHashMap concurrentHashMap2 = m3pVar2.a;
        Object obj = concurrentHashMap2.get(arrayList2);
        if (obj == null) {
            try {
                ect ectVar = gct.c;
                fctVar = (egh) ((Function2) this.c).invoke(cehVar, arrayList);
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            gct gctVar = new gct(fctVar);
            Object objPutIfAbsent2 = concurrentHashMap2.putIfAbsent(arrayList2, gctVar);
            obj = objPutIfAbsent2 == null ? gctVar : objPutIfAbsent2;
        }
        return ((gct) obj).b;
    }

    public void c(String str) {
        List listSynchronizedList = (List) this.c;
        if (listSynchronizedList == null) {
            listSynchronizedList = Collections.synchronizedList(new ArrayList());
            this.c = listSynchronizedList;
        }
        if (listSynchronizedList != null) {
            listSynchronizedList.add(str);
        }
    }

    public at2 d() {
        return new at2((byte[]) this.c, (byte[]) this.d);
    }

    public void e() {
        ko40 ko40Var = (ko40) this.c;
        if (ko40Var != null) {
            ((AtomicBoolean) ko40Var.d).set(true);
            ((ScheduledFuture) ko40Var.c).cancel(true);
        }
        this.c = null;
    }

    public qi9 g() {
        switch (this.b) {
            case 19:
                pl1 pl1VarA = xfg.a(91);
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
                pl1VarA.g(GalleryPagerFragment.class, (dz7) this.d);
                return new qi9(pl1VarA.d(true));
            default:
                pl1 pl1VarA2 = xfg.a(91);
                p28 p28Var2 = (p28) this.c;
                pl1VarA2.g(ModularUpsellFragment.class, p28Var2.N0);
                pl1VarA2.g(ProUpgradeActivity.class, p28Var2.O0);
                pl1VarA2.g(z13.class, p28Var2.P0);
                pl1VarA2.g(v23.class, p28Var2.Q0);
                pl1VarA2.g(CalorieInfoActivity.class, p28Var2.R0);
                pl1VarA2.g(EditWaypointActivity.class, p28Var2.S0);
                pl1VarA2.g(ShareActivity.class, p28Var2.T0);
                pl1VarA2.g(StartActivity.class, p28Var2.U0);
                pl1VarA2.g(TrackingSaveTrailSelectionListActivity.class, p28Var2.V0);
                pl1VarA2.g(TrailAddReviewActivity.class, p28Var2.W0);
                pl1VarA2.g(TrailPhotoEditActivity.class, p28Var2.X0);
                pl1VarA2.g(PlusWelcomeActivity.class, p28Var2.Y0);
                pl1VarA2.g(FullscreenActivity.class, p28Var2.Z0);
                pl1VarA2.g(UpgradeRequiredActivity.class, p28Var2.a1);
                pl1VarA2.g(AreaTrailListActivity.class, p28Var2.b1);
                pl1VarA2.g(AuthActivity.class, p28Var2.c1);
                pl1VarA2.g(AuthBottomSheetFragment.class, p28Var2.d1);
                pl1VarA2.g(LiveShareNotificationService.class, p28Var2.e1);
                pl1VarA2.g(CommunityActivity.class, p28Var2.f1);
                pl1VarA2.g(CreateListActivity.class, p28Var2.g1);
                pl1VarA2.g(EditProfileActivity.class, p28Var2.h1);
                pl1VarA2.g(LocationPromptFragment.class, p28Var2.i1);
                pl1VarA2.g(AttributeSelectionDialog.class, p28Var2.j1);
                pl1VarA2.g(BasePhotoUploadFragment.class, p28Var2.k1);
                pl1VarA2.g(CalorieInfoFragment.class, p28Var2.l1);
                pl1VarA2.g(ChoosePhotoTypeDialog.class, p28Var2.m1);
                pl1VarA2.g(ConfirmationDialogFragment.class, p28Var2.n1);
                pl1VarA2.g(EditWaypointFragment.class, p28Var2.o1);
                pl1VarA2.g(ErrorDialog.class, p28Var2.p1);
                pl1VarA2.g(ItemSelectionDialog.class, p28Var2.q1);
                pl1VarA2.g(MapPhotoUploadMenuFragment.class, p28Var2.r1);
                pl1VarA2.g(MapShareFragment.class, p28Var2.s1);
                pl1VarA2.g(ProgressDialogFragment.class, p28Var2.t1);
                pl1VarA2.g(RecordingTelemetryFragment.class, p28Var2.u1);
                pl1VarA2.g(SplitsBottomSheetFragment.class, p28Var2.v1);
                pl1VarA2.g(TrailAddReviewFragment.class, p28Var2.w1);
                pl1VarA2.g(TrailPhotoEditFragment.class, p28Var2.x1);
                pl1VarA2.g(TrailReviewEditBottomSheet.class, p28Var2.y1);
                pl1VarA2.g(RecentReviewsDialogFragment.class, p28Var2.z1);
                pl1VarA2.g(UiAlertParkDownloadStartedSnackbarFragment.class, p28Var2.A1);
                pl1VarA2.g(GalleryPagerActivity.class, p28Var2.B1);
                pl1VarA2.g(GuideActivity.class, p28Var2.C1);
                pl1VarA2.g(GuidesLandingPageActivity.class, p28Var2.D1);
                pl1VarA2.g(HomepageActivity.class, p28Var2.E1);
                pl1VarA2.g(HikeTogetherEventActivity.class, p28Var2.F1);
                pl1VarA2.g(InterstitialAdActivity.class, p28Var2.G1);
                pl1VarA2.g(MapControlsFragment.class, p28Var2.H1);
                pl1VarA2.g(NavigatorActivity.class, p28Var2.I1);
                pl1VarA2.g(OpenSourceAttributionFragment.class, p28Var2.J1);
                pl1VarA2.g(ParkActivity.class, p28Var2.K1);
                pl1VarA2.g(ParkDetailsActivity.class, p28Var2.L1);
                pl1VarA2.g(ParkDownloadEducationActivity.class, p28Var2.M1);
                pl1VarA2.g(PlusEducationHubActivity.class, p28Var2.N1);
                pl1VarA2.g(PhotoGalleryActivity.class, p28Var2.O1);
                pl1VarA2.g(PrivacyPreferenceChooserBottomSheetFragment.class, p28Var2.P1);
                pl1VarA2.g(PlusWelcomeFragment.class, p28Var2.Q1);
                pl1VarA2.g(ProfileActivity.class, p28Var2.R1);
                pl1VarA2.g(RecordingDetailActivity.class, p28Var2.S1);
                pl1VarA2.g(RecordingEditActivity.class, p28Var2.T1);
                pl1VarA2.g(RecordingExtendedListActivity.class, p28Var2.U1);
                pl1VarA2.g(RecordingShareActivity.class, p28Var2.V1);
                pl1VarA2.g(ReferralActivity.class, p28Var2.W1);
                pl1VarA2.g(SavedActivity.class, p28Var2.X1);
                pl1VarA2.g(TrackRecorderService.class, p28Var2.Y1);
                pl1VarA2.g(MapLayerDownloadService.class, p28Var2.Z1);
                pl1VarA2.g(AllTrailsWearableListenerService.class, p28Var2.a2);
                pl1VarA2.g(AllTrailsBrazeMessagingService.class, p28Var2.b2);
                pl1VarA2.g(ShareMemoriesActivity.class, p28Var2.c2);
                pl1VarA2.g(AllTrailsSettingsActivity.class, p28Var2.d2);
                pl1VarA2.g(SingleCommunityFeedPostActivity.class, p28Var2.e2);
                pl1VarA2.g(StampBookActivity.class, p28Var2.f2);
                pl1VarA2.g(UserContentListActivity.class, p28Var2.g2);
                pl1VarA2.g(UserStatsV2Activity.class, p28Var2.h2);
                pl1VarA2.g(WaypointListBottomSheetFragment.class, p28Var2.i2);
                pl1VarA2.g(ReportIssueActivity.class, p28Var2.j2);
                pl1VarA2.g(MapLayerMenuSheetFragment.class, p28Var2.k2);
                pl1VarA2.g(ToolboxActivity.class, p28Var2.l2);
                pl1VarA2.g(CustomRouteDetailsActivity.class, p28Var2.m2);
                pl1VarA2.g(CustomRouteEditorActivity.class, p28Var2.n2);
                pl1VarA2.g(CustomRoutePhotoTourActivity.class, p28Var2.o2);
                pl1VarA2.g(LiveShareIntroScreen.class, p28Var2.p2);
                pl1VarA2.g(ObservationsActivity.class, p28Var2.q2);
                pl1VarA2.g(OutdoorLensActivity.class, p28Var2.r2);
                pl1VarA2.g(CropRecordingActivity.class, p28Var2.s2);
                pl1VarA2.g(SubscriptionManagementActivity.class, p28Var2.t2);
                pl1VarA2.g(ReportConditionsActivity.class, p28Var2.u2);
                pl1VarA2.g(TripAssistantActivity.class, p28Var2.v2);
                pl1VarA2.g(ActivityMapActivity.class, p28Var2.w2);
                pl1VarA2.g(InspirationalContentActivity.class, p28Var2.x2);
                pl1VarA2.g(SmartDownloadActivity.class, p28Var2.y2);
                pl1VarA2.g(RecordingShareFragment.class, (dz7) this.d);
                return new qi9(pl1VarA2.d(true));
        }
    }

    @Override // defpackage.p0s
    public Object getValue(Object obj, dgh dghVar) {
        dghVar.getClass();
        if (((Boolean) ((e6) this.c).invoke()).booleanValue()) {
            return ((xvh) this.d).getValue();
        }
        return null;
    }

    public String h() {
        Set set = (Set) this.d;
        List list = (List) this.c;
        if ((list == null || list.isEmpty()) && set.isEmpty()) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List list2 = (List) this.c;
        if (list2 != null) {
            list2.getClass();
            if (!list2.isEmpty()) {
                List list3 = (List) this.c;
                list3.getClass();
                linkedHashMap.put("malformed_events", list3);
            }
        }
        if (!set.isEmpty()) {
            linkedHashMap.put("error_logs", CollectionsKt.M0(set));
        }
        String strValueOf = String.valueOf(p45.f0(linkedHashMap));
        List list4 = (List) this.c;
        if (list4 != null) {
            list4.clear();
        }
        set.clear();
        return strValueOf;
    }

    public HashMap i() throws DatabaseIOException {
        try {
            ((String) this.d).getClass();
            Cursor cursorQuery = ((z1x) this.c).getReadableDatabase().query((String) this.d, e, null, null, null, null, null);
            try {
                HashMap map = new HashMap(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(0);
                    string.getClass();
                    map.put(string, new lt3(cursorQuery.getLong(1), cursorQuery.getLong(2)));
                }
                cursorQuery.close();
                return map;
            } catch (Throwable th) {
                if (cursorQuery == null) {
                    throw th;
                }
                try {
                    cursorQuery.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (SQLException e2) {
            throw new DatabaseIOException(e2);
        }
    }

    public c7c j(Object... objArr) {
        Constructor constructorA;
        synchronized (((AtomicBoolean) this.d)) {
            if (!((AtomicBoolean) this.d).get()) {
                try {
                    constructorA = ((xk8) this.c).a();
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.d).set(true);
                    constructorA = null;
                } catch (Exception e2) {
                    throw new RuntimeException("Error instantiating extension", e2);
                }
            }
            constructorA = null;
        }
        if (constructorA == null) {
            return null;
        }
        try {
            return (c7c) constructorA.newInstance(objArr);
        } catch (Exception e3) {
            i1f.n("Unexpected error creating extractor", e3);
            return null;
        }
    }

    public void k(long j) throws DatabaseIOException {
        z1x z1xVar = (z1x) this.c;
        try {
            String hexString = Long.toHexString(j);
            this.d = "ExoPlayerCacheFileMetadata" + hexString;
            if (pf20.a(z1xVar.getReadableDatabase(), 2, hexString) != 1) {
                SQLiteDatabase writableDatabase = z1xVar.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    pf20.b(writableDatabase, 2, hexString);
                    writableDatabase.execSQL("DROP TABLE IF EXISTS " + ((String) this.d));
                    writableDatabase.execSQL("CREATE TABLE " + ((String) this.d) + " (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        } catch (SQLException e2) {
            throw new DatabaseIOException(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object l(yk6 yk6Var, String str, List list) {
        qm6 qm6Var;
        Object objB;
        if (yk6Var instanceof qm6) {
            qm6Var = (qm6) yk6Var;
            int i = qm6Var.j;
            if ((i & Level.ALL_INT) != 0) {
                qm6Var.j = i - Level.ALL_INT;
            } else {
                qm6Var = new qm6(this, yk6Var);
            }
        } else {
            qm6Var = new qm6(this, yk6Var);
        }
        Object obj = qm6Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = qm6Var.j;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.d;
            x11 x11Var = new x11(this, list, str, null, (byte) 2);
            qm6Var.j = 1;
            objB = yzaVar.b(x11Var, qm6Var);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objB = ((gct) obj).b;
        }
        if (gct.b(objB) != null) {
            return nm6.a;
        }
        List list2 = ((fdl) objB).a;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new b120(((tbt) it.next()).a));
        }
        return new om6(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
    
        if (r12 == r1) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m(defpackage.vie r9, defpackage.vie r10, boolean r11, defpackage.yk6 r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof defpackage.z54
            if (r0 == 0) goto L13
            r0 = r12
            z54 r0 = (defpackage.z54) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            z54 r0 = new z54
            r0.<init>(r8, r12)
        L18:
            java.lang.Object r12 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L3a
            if (r2 == r5) goto L32
            if (r2 != r3) goto L2b
            defpackage.hzg.W(r12)
            goto L82
        L2b:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            r8 = 0
            return r8
        L32:
            int r9 = r0.i
            boolean r11 = r0.h
            defpackage.hzg.W(r12)
            goto L63
        L3a:
            defpackage.hzg.W(r12)
            if (r10 == 0) goto L4f
            double r9 = r10.b(r9)
            double r9 = defpackage.xih.g(r9)
            r6 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r9 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r9 > 0) goto L4f
            r9 = r5
            goto L50
        L4f:
            r9 = r4
        L50:
            if (r9 == 0) goto L8b
            java.lang.Object r10 = r8.c
            iib r10 = (defpackage.iib) r10
            r0.h = r11
            r0.i = r9
            r0.l = r5
            java.lang.Object r12 = r10.a(r0)
            if (r12 != r1) goto L63
            goto L81
        L63:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r10 = r12.booleanValue()
            if (r10 == 0) goto L8b
            if (r11 != 0) goto L8a
            java.lang.Object r8 = r8.d
            zt9 r8 = (defpackage.zt9) r8
            ycd r8 = r8.u()
            r0.h = r11
            r0.i = r9
            r0.l = r3
            java.lang.Object r12 = defpackage.cn3.M(r8, r0)
            if (r12 != r1) goto L82
        L81:
            return r1
        L82:
            eez r12 = (defpackage.eez) r12
            boolean r8 = r12.isRecording()
            if (r8 == 0) goto L8b
        L8a:
            r4 = r5
        L8b:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r4)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i550.m(vie, vie, boolean, yk6):java.lang.Object");
    }

    public Object n(List list, pau pauVar, boolean z, Function1 function1, yk6 yk6Var) {
        b1u a1uVar;
        ur7 type;
        if (list.isEmpty()) {
            return sn3.a;
        }
        int size = list.size() - 1;
        int size2 = list.size();
        ArrayList arrayList = new ArrayList(size2);
        for (int i = 0; i < size2; i++) {
            int i2 = size - i;
            vie vieVarC = ((vr7) list.get(i2)).b().c();
            vr7 vr7Var = (vr7) CollectionsKt.W(i2 + 1, list);
            Iterable iterableD = vr7Var != null ? vr7Var.d() : null;
            if (iterableD == null) {
                iterableD = y9a.b;
            }
            List listV0 = CollectionsKt.v0(iterableD);
            tr7 tr7Var = vr7.a;
            if (i == 0 && z) {
                a1uVar = new a1u(vieVarC);
            } else if (i == size) {
                a1uVar = (b1u) function1.invoke(vieVarC);
            } else {
                a1uVar = listV0.isEmpty() ? new a1u(vieVarC) : new w0u(vieVarC);
            }
            if (vr7Var == null || (type = vr7Var.getType()) == null) {
                type = ur7.Empty;
            }
            tr7Var.getClass();
            arrayList.add(tr7.a(a1uVar, listV0, type));
        }
        return y(arrayList, pauVar, z, yk6Var);
    }

    public OkHttpClient o(Function1 function1) {
        t2o t2oVar = new t2o();
        t2oVar.c.add((sk2) this.c);
        function1.invoke(t2oVar);
        t2oVar.g = (i60) this.d;
        return t2oVar.b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object p(j2t j2tVar, long j, yk6 yk6Var) {
        wm4 wm4Var;
        if (yk6Var instanceof wm4) {
            wm4Var = (wm4) yk6Var;
            int i = wm4Var.j;
            if ((i & Level.ALL_INT) != 0) {
                wm4Var.j = i - Level.ALL_INT;
            } else {
                wm4Var = new wm4(this, yk6Var);
            }
        } else {
            wm4Var = new wm4(this, yk6Var);
        }
        Object obj = wm4Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wm4Var.j;
        Continuation continuation = null;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        yza yzaVar = (yza) this.d;
        xm4 xm4Var = new xm4(j, this, j2tVar, null);
        tr1 tr1Var = new tr1(2, continuation, (byte) 5);
        wm4Var.j = 1;
        Object objA = yzaVar.a(xm4Var, tr1Var, wm4Var);
        return objA == vo6Var ? vo6Var : objA;
    }

    public void q(u76 u76Var, float f) {
        byte b = u76Var.b;
        String str = "start";
        if (b != -2) {
            if (b == -1) {
                str = "end";
            } else if (b != 1) {
                Log.e("CCL", "verticalAnchorIndexToAnchorName: Unknown vertical index");
            } else {
                str = "right";
            }
        }
        ks3 ks3Var = new ks3(new char[0]);
        ks3Var.p(ss3.p(u76Var.a.toString()));
        ks3Var.p(ss3.p(str));
        ks3Var.p(new os3(f));
        ks3Var.p(new os3(0.0f));
        ((qs3) this.c).E((String) this.d, ks3Var);
    }

    public void s(yl0 yl0Var, wl0 wl0Var) {
        ((hz0) this.c).b(new d02(wl0Var, yl0Var, ((kx50) this.d).m().a.getAnalyticsValue()));
    }

    @Override // defpackage.p61
    public void t(Object obj) {
        switch (this.b) {
            case 18:
                AllTrailsBrazeMessagingService allTrailsBrazeMessagingService = (AllTrailsBrazeMessagingService) obj;
                allTrailsBrazeMessagingService.b = il9.a((yx7) this.d);
                allTrailsBrazeMessagingService.c = (ofy) ((p28) this.c).c3.get();
                break;
            case 19:
                GalleryPagerActivity galleryPagerActivity = (GalleryPagerActivity) obj;
                p28 p28Var = (p28) this.c;
                galleryPagerActivity.h = (ast) p28Var.n6.get();
                galleryPagerActivity.k = (ofy) p28Var.c3.get();
                galleryPagerActivity.l = (ConnectivityManager) p28Var.W2.get();
                galleryPagerActivity.m = (s0o) p28Var.N3.get();
                galleryPagerActivity.n = g();
                break;
            default:
                RecordingShareActivity recordingShareActivity = (RecordingShareActivity) obj;
                p28 p28Var2 = (p28) this.c;
                recordingShareActivity.h = (ast) p28Var2.n6.get();
                recordingShareActivity.k = (ofy) p28Var2.c3.get();
                recordingShareActivity.l = (ConnectivityManager) p28Var2.W2.get();
                recordingShareActivity.m = (s0o) p28Var2.N3.get();
                recordingShareActivity.n = g();
                break;
        }
    }

    public void u(es4 es4Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.c).entrySet()) {
            if (entry.getKey() != null) {
                rbc.f();
                return;
            } else {
                List list = (List) entry.getValue();
                if (!f(es4Var, list).equals(f((es4) this.d, list))) {
                    throw null;
                }
            }
        }
        this.d = es4Var;
    }

    public void v(tqd tqdVar) {
        c71 c71Var = (c71) this.d;
        swf swfVar = (swf) this.c;
        int i = tqdVar.b;
        if (i == 0) {
            c71Var.execute(new b6e(swfVar, tqdVar.a, (byte) 2));
        } else {
            c71Var.execute(new xw3((Object) swfVar, i, (byte) 0));
        }
    }

    public void w(String str) {
        lh9 lh9Var;
        synchronized (this) {
            try {
                Object obj = ((HashMap) this.c).get(str);
                mcj.I(obj, "Argument must not be null");
                lh9Var = (lh9) obj;
                int i = lh9Var.b;
                if (i < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + lh9Var.b);
                }
                int i2 = i - 1;
                lh9Var.b = i2;
                if (i2 == 0) {
                    lh9 lh9Var2 = (lh9) ((HashMap) this.c).remove(str);
                    if (!lh9Var2.equals(lh9Var)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + lh9Var + ", but actually removed: " + lh9Var2 + ", safeKey: " + str);
                    }
                    n030 n030Var = (n030) this.d;
                    synchronized (((ArrayDeque) n030Var.b)) {
                        try {
                            if (((ArrayDeque) n030Var.b).size() < 10) {
                                ((ArrayDeque) n030Var.b).offer(lh9Var2);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        lh9Var.a.unlock();
    }

    public void x(Set set) throws DatabaseIOException {
        ((String) this.d).getClass();
        try {
            SQLiteDatabase writableDatabase = ((z1x) this.c).getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete((String) this.d, "name = ?", new String[]{(String) it.next()});
                }
                writableDatabase.setTransactionSuccessful();
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e2) {
            throw new DatabaseIOException(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public Object y(ArrayList arrayList, pau pauVar, boolean z, yk6 yk6Var) {
        vn3 vn3Var;
        boolean z2;
        ArrayList arrayList2 = arrayList;
        ofy ofyVar = (ofy) this.d;
        if (yk6Var instanceof vn3) {
            vn3Var = (vn3) yk6Var;
            int i = vn3Var.l;
            if ((i & Level.ALL_INT) != 0) {
                vn3Var.l = i - Level.ALL_INT;
            } else {
                vn3Var = new vn3(this, yk6Var);
            }
        } else {
            vn3Var = new vn3(this, yk6Var);
        }
        Object obj = vn3Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vn3Var.l;
        int size = 0;
        if (i2 == 0) {
            hzg.W(obj);
            tab tabVar = (tab) this.c;
            vn3Var.h = arrayList2;
            vn3Var.i = z;
            vn3Var.l = 1;
            Object objB = tabVar.B(arrayList2, pauVar, false, vn3Var);
            if (objB == vo6Var) {
                return vo6Var;
            }
            obj = objB;
            z2 = z;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z2 = vn3Var.i;
            arrayList2 = vn3Var.h;
            hzg.W(obj);
        }
        y7u y7uVar = (y7u) obj;
        sn3 sn3Var = sn3.a;
        if (y7uVar == null) {
            tfj.k(ofyVar.a(), "BuildReversedPathsUseCase.Impl", "route update aborted: routing failed while reversing", null, null, null, 28);
            return sn3Var;
        }
        List list = y7uVar.b;
        ArrayList arrayListM = si3.M(arrayList2, list);
        if (arrayListM != null) {
            List listQ = z2 ? arrayListM : null;
            if (listQ == null) {
                listQ = CollectionsKt.Q(1, arrayListM);
            }
            return new tn3(listQ, y7uVar.c);
        }
        tfj tfjVarA = ofyVar.a();
        Iterator it = y7uVar.a.iterator();
        while (it.hasNext()) {
            size += ((vmw) it.next()).b.size();
        }
        tfj.k(tfjVarA, "BuildReversedPathsUseCase.Impl", fbu.e(size, list.size(), "route update aborted: routed polylines can't be matched to the reversed smart tap paths (expected = ", ", received = ", ")"), null, null, null, 28);
        return sn3Var;
    }

    public void z(long j, long j2, String str) throws DatabaseIOException {
        ((String) this.d).getClass();
        try {
            SQLiteDatabase writableDatabase = ((z1x) this.c).getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j));
            contentValues.put("last_touch_timestamp", Long.valueOf(j2));
            writableDatabase.replaceOrThrow((String) this.d, null, contentValues);
        } catch (SQLException e2) {
            throw new DatabaseIOException(e2);
        }
    }

    public /* synthetic */ i550(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    public i550(eha ehaVar, yza yzaVar) {
        this.b = (byte) 17;
        ehaVar.getClass();
        yzaVar.getClass();
        this.c = ehaVar;
        this.d = yzaVar;
    }

    public i550(hz0 hz0Var, kx50 kx50Var) {
        this.b = (byte) 5;
        hz0Var.getClass();
        this.c = hz0Var;
        this.d = kx50Var;
    }

    public i550(hja hjaVar, yza yzaVar) {
        this.b = (byte) 14;
        hjaVar.getClass();
        yzaVar.getClass();
        this.c = hjaVar;
        this.d = yzaVar;
    }

    public i550(e6 e6Var, Function0 function0) {
        this.b = (byte) 27;
        this.c = e6Var;
        this.d = myh.a(f2i.PUBLICATION, function0);
    }

    public i550(tbb tbbVar, g0r g0rVar) {
        this.b = (byte) 29;
        tbbVar.getClass();
        g0rVar.getClass();
        this.c = tbbVar;
        this.d = g0rVar;
    }

    public i550(String str, Set set) {
        this.b = (byte) 24;
        str.getClass();
        set.getClass();
        this.c = str;
        this.d = set;
    }

    public i550(tab tabVar, ofy ofyVar) {
        this.b = (byte) 9;
        ofyVar.getClass();
        this.c = tabVar;
        this.d = ofyVar;
    }

    public i550(qs3 qs3Var, int i) {
        this.b = (byte) 16;
        this.c = qs3Var;
        String str = "start";
        if (i != -2) {
            if (i == -1) {
                str = "end";
            } else if (i == 0) {
                str = "left";
            } else if (i != 1) {
                Log.e("CCL", "verticalAnchorIndexToAnchorName: Unknown vertical index");
            } else {
                str = "right";
            }
        }
        this.d = str;
    }

    public i550(z1x z1xVar) {
        this.b = (byte) 1;
        this.c = z1xVar;
    }

    public i550(xh xhVar, HashMap map, HashMap map2) {
        this.b = (byte) 2;
        this.c = xhVar;
        this.d = map;
    }

    public i550(Function2 function2) {
        this.b = (byte) 15;
        this.c = function2;
        this.d = new ConcurrentHashMap();
    }

    public i550(CardView cardView) {
        this.b = HttpConstants.CR;
        this.d = cardView;
    }

    public i550(rh8 rh8Var, c98 c98Var) {
        this.b = (byte) 22;
        this.d = rh8Var;
        this.c = c98Var;
    }

    public i550(xk8 xk8Var) {
        this.b = (byte) 23;
        this.c = xk8Var;
        this.d = new AtomicBoolean(false);
    }

    public i550(bz3 bz3Var) {
        this.b = (byte) 11;
        this.d = bz3Var;
        this.c = null;
    }

    public /* synthetic */ i550(byte b, boolean z) {
        this.b = b;
    }

    public i550(p28 p28Var, byte b) {
        this.b = b;
        switch (b) {
            case 19:
                this.c = p28Var;
                this.d = new dz7(p28Var, this, (byte) 2);
                break;
            case 20:
                this.c = p28Var;
                this.d = new dz7(p28Var, this, (byte) 7);
                break;
            default:
                this.c = p28Var;
                this.d = new yx7(p28Var, (byte) 0);
                break;
        }
    }
}
