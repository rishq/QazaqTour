package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.media.MediaCodec;
import android.net.ConnectivityManager;
import android.os.Binder;
import android.util.Log;
import android.view.textclassifier.TextClassifier;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatTextView;
import ch.qos.logback.classic.Level;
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
import com.alltrails.alltrails.ui.contentlist.collablists.privacy.PrivateContentsInListModalDialog;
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
import com.alltrails.alltrails.ui.map.TrackingSaveTrailSelectionListFragment;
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
import com.alltrails.alltrails.ui.user.editprofile.EditProfileFragment;
import com.alltrails.alltrails.ui.user.profile.ProfileActivity;
import com.alltrails.alltrails.ui.user.stats.v2.UserStatsV2Activity;
import com.alltrails.alltrails.ui.util.LocationPromptFragment;
import com.alltrails.alltrails.ui.waypoints.bottomsheet.WaypointListBottomSheetFragment;
import com.alltrails.alltrails.util.debugdrawer.ToolboxActivity;
import com.alltrails.alltrails.util.network.ExecuteNetworkCall$ResponseFailureException;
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
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class zk60 implements lk60, mm1, cm9, pfu, rat, t5e, p61 {
    public static zk60 e;
    public static final t6c f = new t6c();
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;

    public zk60(byte b) {
        this.b = b;
        switch (b) {
            case 1:
                this.c = myh.b(new ijb(0, f, t6c.class, "singleThreadedDispatcher", "singleThreadedDispatcher()Lkotlinx/coroutines/CoroutineDispatcher;", 0, (byte) 19));
                this.d = myh.b(new p37(this, (byte) 29));
                break;
            case 7:
                break;
            case 17:
                this.c = new HashMap();
                this.d = new ArrayList();
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                this.c = new je20();
                this.d = new je20();
                break;
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.c = byteArrayOutputStream;
                this.d = new DataOutputStream(byteArrayOutputStream);
                break;
            default:
                this.c = null;
                this.d = null;
                break;
        }
    }

    public void A(int i) {
        super/*android.widget.TextView*/.setLastBaselineToBottomHeight(i);
    }

    public void B(ct2 ct2Var) {
        this.c = ct2Var;
    }

    public void C(uf5 uf5Var) {
        this.d = uf5Var;
    }

    public void D(TextClassifier textClassifier) {
        super/*android.widget.TextView*/.setTextClassifier(textClassifier);
    }

    public void E(String str) {
        Toast toast = (Toast) this.d;
        if (toast != null) {
            toast.cancel();
        }
        Toast toastMakeText = Toast.makeText((Context) this.c, str, 0);
        this.d = toastMakeText;
        if (toastMakeText != null) {
            toastMakeText.show();
        }
    }

    public void F(j34 j34Var, zq2 zq2Var) {
        yq2 yq2Var;
        if (zq2Var == null || zq2Var.a != 8) {
            switch (w44.a[j34Var.ordinal()]) {
                case 1:
                    a54 a54Var = (a54) this.c;
                    synchronized (a54Var.b) {
                        Iterator it = a54Var.e.entrySet().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                yq2Var = new yq2(u44.PENDING_OPEN, null);
                            } else if (((z44) ((Map.Entry) it.next()).getValue()).a == j34.CLOSING) {
                                yq2Var = new yq2(u44.OPENING, null);
                            }
                        }
                    }
                    break;
                case 2:
                    yq2Var = new yq2(u44.OPENING, zq2Var);
                    break;
                case 3:
                case 4:
                    yq2Var = new yq2(u44.OPEN, zq2Var);
                    break;
                case 5:
                case 6:
                    yq2Var = new yq2(u44.CLOSING, zq2Var);
                    break;
                case 7:
                case 8:
                    yq2Var = new yq2(u44.CLOSED, zq2Var);
                    break;
                default:
                    qfu.h(j34Var, "Unknown internal camera state: ");
                    return;
            }
        } else {
            yq2Var = new yq2(u44.CLOSED, zq2Var);
        }
        chj.D("CameraStateMachine", "New public camera state " + yq2Var + " from " + j34Var + " and " + zq2Var);
        if (Objects.equals((yq2) ((mgl) this.d).d(), yq2Var)) {
            return;
        }
        chj.D("CameraStateMachine", "Publishing new public camera state " + yq2Var);
        ((mgl) this.d).i(yq2Var);
    }

    @Override // defpackage.cm9
    public void L(String str, String str2) {
        str.getClass();
        str2.getClass();
        ((v0k) this.d).R4((String) this.c, str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00b6 A[Catch: all -> 0x00b7, TRY_ENTER, TryCatch #3 {all -> 0x00b7, blocks: (B:60:0x00b6, B:63:0x00b9, B:64:0x00d1), top: B:72:0x00b4 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b9 A[Catch: all -> 0x00b7, TryCatch #3 {all -> 0x00b7, blocks: (B:60:0x00b6, B:63:0x00b9, B:64:0x00d1), top: B:72:0x00b4 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x00b9, please report this as an issue */
    @Override // defpackage.pfu
    public ofu a(String str) {
        FileChannel fileChannel;
        FileChannel fileChannel2;
        str.getClass();
        xut xutVar = (xut) this.d;
        if (!str.equals(":memory:")) {
            str = xutVar.c.a.getDatabasePath(str).getAbsolutePath();
            str.getClass();
        }
        boolean z = true;
        uza uzaVar = new uza(str, (xutVar.a || xutVar.b || str.equals(":memory:")) ? false : true);
        ReentrantLock reentrantLock = uzaVar.a;
        reentrantLock.lock();
        tab tabVar = uzaVar.b;
        if (tabVar != null) {
            try {
                tabVar.F();
            } catch (Throwable th) {
                th = th;
                z = false;
                try {
                    if (z) {
                        throw th;
                    }
                    throw new IllegalStateException("Unable to open database '" + str + "'. Was a proper path / name used in Room's database builder?", th);
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            }
        }
        try {
            try {
                if (xutVar.b) {
                    throw new IllegalStateException("Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?");
                }
                ofu ofuVarA = ((pfu) this.c).a(str);
                if (xutVar.a) {
                    xut.a(ofuVarA);
                    if (xutVar.c.g == avt.WRITE_AHEAD_LOGGING) {
                        p2j.K(ofuVarA, "PRAGMA synchronous = NORMAL");
                    } else {
                        p2j.K(ofuVarA, "PRAGMA synchronous = FULL");
                    }
                    xutVar.d.d(ofuVarA);
                } else {
                    try {
                        xutVar.b = true;
                        xutVar.b(ofuVarA);
                        xutVar.b = false;
                    } catch (Throwable th3) {
                        xutVar.b = false;
                        throw th3;
                    }
                }
                if (tabVar != null && (fileChannel2 = (FileChannel) tabVar.c) != null) {
                    try {
                        fileChannel2.close();
                        tabVar.c = null;
                    } catch (Throwable th4) {
                        tabVar.c = null;
                        throw th4;
                    }
                }
                reentrantLock.unlock();
                return ofuVarA;
            } catch (Throwable th5) {
                th = th5;
                if (z) {
                    throw th;
                }
                throw new IllegalStateException("Unable to open database '" + str + "'. Was a proper path / name used in Room's database builder?", th);
            }
        } catch (Throwable th6) {
            if (tabVar != null && (fileChannel = (FileChannel) tabVar.c) != null) {
                try {
                    fileChannel.close();
                } finally {
                    tabVar.c = null;
                }
            }
            throw th6;
        }
    }

    public dr2 c() {
        return new dr2((ct2) this.c, (uf5) this.d);
    }

    public void d(Object obj, String str) {
        HashMap map = (HashMap) this.c;
        obj.getClass();
        map.put(str, obj);
        ((ArrayList) this.d).remove(str);
    }

    public void e(List list, Function2 function2) {
        list.getClass();
        ln1.f0((to6) ((v2y) this.d).getValue(), null, null, new u6c(list, function2, null), 3);
    }

    public qi9 f() {
        switch (this.b) {
            case 20:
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
                pl1VarA.g(EditProfileFragment.class, (dz7) this.d);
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
                pl1VarA2.g(TrackingSaveTrailSelectionListFragment.class, (dz7) this.d);
                return new qi9(pl1VarA2.d(true));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object g(long j, hr10 hr10Var, yk6 yk6Var) {
        m56 m56Var;
        Object fctVar;
        if (yk6Var instanceof m56) {
            m56Var = (m56) yk6Var;
            int i = m56Var.j;
            if ((i & Level.ALL_INT) != 0) {
                m56Var.j = i - Level.ALL_INT;
            } else {
                m56Var = new m56(this, yk6Var);
            }
        } else {
            m56Var = new m56(this, yk6Var);
        }
        Object objI = m56Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = m56Var.j;
        try {
            if (i2 == 0) {
                hzg.W(objI);
                ect ectVar = gct.c;
                cdo cdoVar = (cdo) this.c;
                m56Var.j = 1;
                objI = cdoVar.i(j, hr10Var, m56Var);
                if (objI == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objI);
            }
            fctVar = ((g36) objI).b;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            return new j56(thB);
        }
        Object domain$default = s06.toDomain$default((uz5) fctVar, null, 1, null);
        hzg.W(domain$default);
        return new k56((mr10) domain$default);
    }

    public int h() {
        return super/*android.widget.TextView*/.getAutoSizeMaxTextSize();
    }

    @Override // defpackage.cm9
    public void i(String str) {
        ((v0k) this.d).l0((String) this.c, str);
    }

    @Override // defpackage.pfu
    public boolean j() {
        return ((pfu) this.c).j();
    }

    @Override // defpackage.rat
    public oaa k(bbo bboVar) {
        return oaa.TRANSFORMED;
    }

    @Override // defpackage.lk60
    public Object l(String str) {
        Object objO;
        Context context = (Context) this.c;
        if (context != null && kf60.W(context)) {
            try {
                try {
                    m330 m330Var = new m330((byte) 23, false);
                    m330Var.c = this;
                    m330Var.d = str;
                    try {
                        objO = m330Var.o();
                    } catch (SecurityException unused) {
                        long jClearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            objO = m330Var.o();
                        } finally {
                            Binder.restoreCallingIdentity(jClearCallingIdentity);
                        }
                    }
                    return (String) objO;
                } catch (SecurityException e2) {
                    e = e2;
                    Log.e("GservicesLoader", "Unable to read GServices for: " + str, e);
                    return null;
                }
            } catch (IllegalStateException e3) {
                e = e3;
                Log.e("GservicesLoader", "Unable to read GServices for: " + str, e);
                return null;
            } catch (NullPointerException e4) {
                e = e4;
                Log.e("GservicesLoader", "Unable to read GServices for: " + str, e);
                return null;
            }
        }
        return null;
    }

    public int m() {
        return super/*android.widget.TextView*/.getAutoSizeMinTextSize();
    }

    public int n() {
        return super/*android.widget.TextView*/.getAutoSizeStepGranularity();
    }

    public int[] o() {
        return super/*android.widget.TextView*/.getAutoSizeTextAvailableSizes();
    }

    @Override // defpackage.t5e
    public void onSuccess(Object obj) {
        ((bz3) this.d).r.remove((o84) this.c);
        int iOrdinal = ((bz3) this.d).f.ordinal();
        if (iOrdinal != 1 && iOrdinal != 5) {
            if (iOrdinal != 6 && (iOrdinal != 7 || ((bz3) this.d).m == 0)) {
                return;
            } else {
                ((bz3) this.d).u("Camera reopen required. Checking if the current camera can be closed safely.", null);
            }
        }
        if (((bz3) this.d).r.isEmpty()) {
            bz3 bz3Var = (bz3) this.d;
            if (bz3Var.l != null) {
                bz3Var.u("closing camera", null);
                ((bz3) this.d).l.close();
                ((bz3) this.d).l = null;
            }
        }
    }

    public int p() {
        return super/*android.widget.TextView*/.getAutoSizeTextType();
    }

    @Override // defpackage.uaa
    public boolean q(Object obj, File file, bbo bboVar) {
        return ((kc3) this.d).q(new yc3((xc3) this.c, ((BitmapDrawable) ((iat) obj).get()).getBitmap()), file, bboVar);
    }

    public TextClassifier r() {
        return super/*android.widget.TextView*/.getTextClassifier();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object s(b40 b40Var, yk6 yk6Var) {
        s0a s0aVar;
        int i;
        if (yk6Var instanceof s0a) {
            s0aVar = (s0a) yk6Var;
            int i2 = s0aVar.k;
            if ((i2 & Level.ALL_INT) != 0) {
                s0aVar.k = i2 - Level.ALL_INT;
            } else {
                s0aVar = new s0a(this, yk6Var);
            }
        } else {
            s0aVar = new s0a(this, yk6Var);
        }
        Object objB = s0aVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = s0aVar.k;
        boolean z = false;
        if (i3 == 0) {
            hzg.W(objB);
            s9 s9Var = (s9) this.d;
            s9Var.getClass();
            ws10 ws10Var = s9Var.a.k;
            ws10Var.getClass();
            wq10 user = b40Var.getUser();
            int i4 = (!Intrinsics.f(b40Var.getPresentationType(), b40.PRESENTATION_TYPE_MAP) || (b40Var.originalMapIdIsNotSet() && ws10Var.r(user != null ? user.getRemoteId() : 0L))) ? 0 : 1;
            qf4 qf4Var = (qf4) this.c;
            s0aVar.h = i4;
            s0aVar.k = 1;
            objB = qf4Var.a.b(ggc.TrailDistance3D, s0aVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
            i = i4;
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = s0aVar.h;
            hzg.W(objB);
        }
        boolean zBooleanValue = ((Boolean) objB).booleanValue();
        if (i != 0 && zBooleanValue) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // defpackage.p61
    public void t(Object obj) {
        switch (this.b) {
            case 20:
                EditProfileActivity editProfileActivity = (EditProfileActivity) obj;
                p28 p28Var = (p28) this.c;
                editProfileActivity.h = (ast) p28Var.n6.get();
                editProfileActivity.k = (ofy) p28Var.c3.get();
                editProfileActivity.l = (ConnectivityManager) p28Var.W2.get();
                editProfileActivity.m = (s0o) p28Var.N3.get();
                editProfileActivity.n = f();
                break;
            case 21:
                ProUpgradeActivity proUpgradeActivity = (ProUpgradeActivity) obj;
                p28 p28Var2 = (p28) this.c;
                proUpgradeActivity.c = (hz0) p28Var2.T2.get();
                proUpgradeActivity.d = new el5((hz0) p28Var2.T2.get());
                proUpgradeActivity.e = (jar) p28Var2.H9.get();
                p28Var2.W0();
                proUpgradeActivity.f = p28Var2.N();
                proUpgradeActivity.g = (zup) ((dor) this.d).get();
                break;
            case 22:
                TrackingSaveTrailSelectionListActivity trackingSaveTrailSelectionListActivity = (TrackingSaveTrailSelectionListActivity) obj;
                p28 p28Var3 = (p28) this.c;
                trackingSaveTrailSelectionListActivity.h = (ast) p28Var3.n6.get();
                trackingSaveTrailSelectionListActivity.k = (ofy) p28Var3.c3.get();
                trackingSaveTrailSelectionListActivity.l = (ConnectivityManager) p28Var3.W2.get();
                trackingSaveTrailSelectionListActivity.m = (s0o) p28Var3.N3.get();
                trackingSaveTrailSelectionListActivity.n = f();
                break;
            default:
                PrivateContentsInListModalDialog privateContentsInListModalDialog = (PrivateContentsInListModalDialog) obj;
                pl1 pl1VarA = xfg.a(11);
                z28 z28Var = (z28) this.d;
                pl1VarA.g(g5q.class, z28Var.C);
                pl1VarA.g(ihs.class, z28Var.F);
                pl1VarA.g(iet.class, z28Var.G);
                pl1VarA.g(mgt.class, z28Var.H);
                pl1VarA.g(art.class, z28Var.I);
                pl1VarA.g(net.class, z28Var.K);
                pl1VarA.g(xcp.class, z28Var.L);
                pl1VarA.g(b9y.class, z28Var.R);
                pl1VarA.g(gw4.class, z28Var.T);
                pl1VarA.g(b020.class, z28Var.Z);
                pl1VarA.g(bw4.class, z28Var.G1);
                privateContentsInListModalDialog.s = new el20(pl1VarA.d(true));
                privateContentsInListModalDialog.t = new xcj((hz0) ((p28) this.c).T2.get(), (byte) 0);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public Object u(String str, String str2, String str3, yk6 yk6Var) {
        vw5 vw5Var;
        Object objC;
        Object fctVar;
        k9h k9hVar;
        k9h k9hVar2;
        k9h k9hVar3;
        if (yk6Var instanceof vw5) {
            vw5Var = (vw5) yk6Var;
            int i = vw5Var.j;
            if ((i & Level.ALL_INT) != 0) {
                vw5Var.j = i - Level.ALL_INT;
            } else {
                vw5Var = new vw5(this, yk6Var);
            }
        } else {
            vw5Var = new vw5(this, yk6Var);
        }
        vw5 vw5Var2 = vw5Var;
        Object obj = vw5Var2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vw5Var2.j;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.d;
            ww5 ww5Var = new ww5(this, str, str2, str3, null, (byte) 0);
            vw5Var2.j = 1;
            objC = yzaVar.c(ww5Var, vw5Var2);
            if (objC == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objC = ((gct) obj).b;
        }
        Throwable thB = gct.b(objC);
        if (thB == null) {
            return tw5.a;
        }
        boolean z = thB instanceof ExecuteNetworkCall$ResponseFailureException;
        qw5 qw5Var = qw5.a;
        if (!z) {
            return qw5Var;
        }
        try {
            String str4 = ((ExecuteNetworkCall$ResponseFailureException) thB).d;
            if (str4 != null) {
                t8h t8hVar = u8h.d;
                t8hVar.getClass();
                k9h k9hVar4 = (k9h) t8hVar.b(o9h.a, str4);
                if (k9hVar4 == null || (k9hVar = (k9h) l9h.g(k9hVar4).get("errors")) == null || (k9hVar2 = (k9h) CollectionsKt.firstOrNull(l9h.f(k9hVar))) == null || (k9hVar3 = (k9h) l9h.g(k9hVar2).get("code")) == null) {
                    fctVar = null;
                } else {
                    fctVar = l9h.h(k9hVar3).k();
                }
            } else {
                fctVar = null;
            }
        } catch (Throwable th) {
            ect ectVar = gct.c;
            fctVar = new fct(th);
        }
        String str5 = (String) (fctVar instanceof fct ? null : fctVar);
        if (Intrinsics.f(str5, "membership_details_invalid")) {
            return rw5.a;
        }
        return Intrinsics.f(str5, "membership_in_use_by_other_user") ? sw5.a : qw5Var;
    }

    /* JADX WARN: Code duplicated, block: B:167:0x01e2 A[EDGE_INSN: B:167:0x01e2->B:95:0x01e2 BREAK  A[LOOP:1: B:22:0x0082->B:91:0x01cf], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x011d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0120  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:91:0x01cf A[LOOP:1: B:22:0x0082->B:91:0x01cf, LOOP_END] */
    public Object v(hk8 hk8Var, yk6 yk6Var) {
        pj8 pj8Var;
        jj8 jj8Var;
        Iterator it;
        Set set;
        Object next;
        String name;
        hk8 hk8Var2;
        Pair pair;
        Pair pair2;
        Pair pair3;
        boolean z;
        boolean zIsEmpty;
        boolean zO;
        Throwable th;
        Object fctVar;
        hk8 hk8Var3 = hk8Var;
        ofy ofyVar = (ofy) this.c;
        if (yk6Var instanceof pj8) {
            pj8Var = (pj8) yk6Var;
            int i = pj8Var.m;
            if ((i & Level.ALL_INT) != 0) {
                pj8Var.m = i - Level.ALL_INT;
            } else {
                pj8Var = new pj8(this, yk6Var);
            }
        } else {
            pj8Var = new pj8(this, yk6Var);
        }
        Object objA = pj8Var.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = pj8Var.m;
        Set set2 = null;
        if (i2 == 0) {
            hzg.W(objA);
            tfj.b(ofyVar.a(), "DeepLinkParser2", "Parsing deeplink: " + hk8Var3, null, 12);
            Iterator it2 = ((List) this.d).iterator();
            while (it2.hasNext()) {
                oj8 oj8Var = (oj8) it2.next();
                Iterator it3 = oj8Var.c().iterator();
                while (true) {
                    boolean zHasNext = it3.hasNext();
                    jj8Var = jj8.a;
                    if (!zHasNext) {
                        it = it2;
                        set = set2;
                        next = set;
                        break;
                    }
                    next = it3.next();
                    set = set2;
                    xi8 xi8Var = (xi8) next;
                    List list = yi8.a;
                    xi8Var.getClass();
                    hk8Var3.getClass();
                    if (xi8Var instanceof vi8) {
                        z = hk8Var3 instanceof fk8;
                    } else {
                        if (!(xi8Var instanceof wi8)) {
                            k530.a();
                            return set;
                        }
                        z = hk8Var3 instanceof gk8;
                    }
                    if (z) {
                        els elsVar = new els();
                        it = it2;
                        elsVar.b = StringsKt__StringsKt.split$default(StringsKt.Z(StringsKt.Y("/", hk8Var3.getPath()), "/"), new String[]{"/"}, false, 0, 6, null);
                        Iterator it4 = xi8Var.b().iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                zIsEmpty = ((List) elsVar.b).isEmpty();
                                break;
                            }
                            mj8 mj8Var = (mj8) it4.next();
                            if (mj8Var instanceof cj8) {
                                zO = ((cj8) mj8Var).a.equals(yi8.a(elsVar));
                            } else if (mj8Var instanceof dj8) {
                                String strA = yi8.a(elsVar);
                                if (strA != null && strA.length() > 0) {
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 >= strA.length()) {
                                            zO = true;
                                        } else if (Character.isDigit(strA.charAt(i3))) {
                                            i3++;
                                        }
                                    }
                                }
                                zO = false;
                            } else if (mj8Var instanceof ej8) {
                                String strA2 = yi8.a(elsVar);
                                if (strA2 == null || strA2.length() <= 0) {
                                    zO = false;
                                } else {
                                    zO = true;
                                }
                            } else if (Intrinsics.f(mj8Var, gj8.a)) {
                                zO = CollectionsKt.O(yi8.a(elsVar), yi8.a);
                            } else if (mj8Var instanceof hj8) {
                                zO = CollectionsKt.O(yi8.a(elsVar), ((hj8) mj8Var).b);
                            } else if (Intrinsics.f(mj8Var, kj8.a) || Intrinsics.f(mj8Var, ij8.a) || Intrinsics.f(mj8Var, fj8.a)) {
                                List listF0 = CollectionsKt.F0(3, (Iterable) elsVar.b);
                                elsVar.b = CollectionsKt.Q(3, (Iterable) elsVar.b);
                                if (listF0.size() == 3) {
                                    zO = true;
                                } else {
                                    zO = false;
                                }
                            } else if (Intrinsics.f(mj8Var, lj8.a)) {
                                zO = CollectionsKt.O(yi8.a(elsVar), yi8.b);
                            } else {
                                if (!Intrinsics.f(mj8Var, jj8Var)) {
                                    k530.a();
                                    return set;
                                }
                                zO = CollectionsKt.O(yi8.a(elsVar), yi8.c);
                            }
                            if (!zO) {
                            }
                        }
                        if (zIsEmpty) {
                            break;
                        }
                        set2 = set;
                        it2 = it;
                    } else {
                        it = it2;
                    }
                    zIsEmpty = false;
                    if (zIsEmpty) {
                        break;
                        break;
                    }
                    set2 = set;
                    it2 = it;
                }
                xi8 xi8Var2 = (xi8) next;
                name = oj8Var.getName();
                if (xi8Var2 != null) {
                    tfj.b(ofyVar.a(), "DeepLinkParser2", "Found matching strategy: ".concat(name), set, 12);
                    Map params = hk8Var3.getParams();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : params.entrySet()) {
                        if (oj8Var.getParameters().keySet().contains(entry.getKey())) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    List list2 = yi8.a;
                    List listSplit$default = StringsKt__StringsKt.split$default(StringsKt.Z(StringsKt.Y("/", hk8Var3.getPath()), "/"), new String[]{"/"}, false, 0, 6, null);
                    List<mj8> listB = xi8Var2.b();
                    ArrayList arrayList = new ArrayList();
                    for (mj8 mj8Var2 : listB) {
                        if ((mj8Var2 instanceof dj8) || (mj8Var2 instanceof ej8) || (mj8Var2 instanceof hj8)) {
                            pair = null;
                            String str = (String) CollectionsKt.firstOrNull(listSplit$default);
                            listSplit$default = CollectionsKt.Q(1, listSplit$default);
                            pair2 = str != null ? new Pair(((vrp) mj8Var2).getKey(), str) : pair;
                        } else {
                            if (mj8Var2 instanceof kj8) {
                                List list3 = listSplit$default;
                                String strB0 = CollectionsKt.b0(CollectionsKt.F0(3, list3), "/", null, null, null, 62);
                                listSplit$default = CollectionsKt.Q(3, list3);
                                pair3 = new Pair("<trail_slug>", strB0);
                            } else if (mj8Var2 instanceof ij8) {
                                List list4 = listSplit$default;
                                String strB1 = CollectionsKt.b0(CollectionsKt.F0(3, list4), "/", null, null, null, 62);
                                listSplit$default = CollectionsKt.Q(3, list4);
                                pair3 = new Pair("<park_slug>", strB1);
                            } else if (mj8Var2 instanceof fj8) {
                                List list5 = listSplit$default;
                                String strB2 = CollectionsKt.b0(CollectionsKt.F0(3, list5), "/", null, null, null, 62);
                                listSplit$default = CollectionsKt.Q(3, list5);
                                pair3 = new Pair("<guide_slug>", strB2);
                            } else {
                                if (!(mj8Var2 instanceof cj8) && !(mj8Var2 instanceof gj8) && !(mj8Var2 instanceof lj8) && !Intrinsics.f(mj8Var2, jj8Var)) {
                                    k530.a();
                                    return null;
                                }
                                pair = null;
                                listSplit$default = CollectionsKt.Q(1, listSplit$default);
                            }
                            pair2 = pair3;
                        }
                        if (pair2 != null) {
                            arrayList.add(pair2);
                        }
                    }
                    ji8 ji8Var = new ji8(xi8Var2, sjk.l(arrayList), linkedHashMap, hk8Var3);
                    try {
                        ect ectVar = gct.c;
                        pj8Var.h = hk8Var3;
                        pj8Var.i = name;
                        pj8Var.j = hk8Var3;
                        pj8Var.m = 1;
                        objA = oj8Var.a(ji8Var, pj8Var);
                        if (objA == vo6Var) {
                            return vo6Var;
                        }
                        hk8Var2 = hk8Var3;
                    } catch (Throwable th2) {
                        th = th2;
                        ect ectVar2 = gct.c;
                        fctVar = new fct(th);
                    }
                } else {
                    set2 = set;
                    it2 = it;
                }
            }
            return new wj8(hk8Var3);
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hk8Var2 = pj8Var.j;
        String str2 = pj8Var.i;
        hk8 hk8Var4 = pj8Var.h;
        try {
            hzg.W(objA);
            name = str2;
            hk8Var3 = hk8Var4;
        } catch (Throwable th3) {
            th = th3;
            name = str2;
            hk8Var3 = hk8Var4;
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        fctVar = new vj8(hk8Var2, (rol) objA);
        ect ectVar4 = gct.c;
        Throwable thB = gct.b(fctVar);
        if (thB == null) {
            return fctVar;
        }
        tfj.k(ofyVar.a(), "DeepLinkParser2", "Error building Nav Stack in " + name + ". Cannot process deep link " + hk8Var3, thB, null, null, 24);
        return new rj8(hk8Var3);
    }

    public void w(int i, int i2, int i3, int i4) {
        super/*android.widget.TextView*/.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
    }

    public void x(int[] iArr, int i) {
        super/*android.widget.TextView*/.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
    }

    public void y(int i) {
        super/*android.widget.TextView*/.setAutoSizeTextTypeWithDefaults(i);
    }

    public void z(int i) {
        super/*android.widget.TextView*/.setFirstBaselineToTopHeight(i);
    }

    @Override // defpackage.t5e
    public void onFailure(Throwable th) {
    }

    public void b(int i, float f2) {
    }

    public /* synthetic */ zk60(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    public zk60(qf4 qf4Var, s9 s9Var) {
        this.b = (byte) 28;
        s9Var.getClass();
        this.c = qf4Var;
        this.d = s9Var;
    }

    public zk60(we weVar, q0b q0bVar) {
        this.b = (byte) 2;
        weVar.getClass();
        this.c = weVar;
        this.d = q0bVar;
    }

    public zk60(nu50 nu50Var, ofy ofyVar) {
        this.b = (byte) 19;
        ofyVar.getClass();
        this.c = nu50Var;
        this.d = ofyVar;
    }

    public zk60(qca qcaVar, yza yzaVar) {
        this.b = (byte) 15;
        qcaVar.getClass();
        yzaVar.getClass();
        this.c = qcaVar;
        this.d = yzaVar;
    }

    public zk60(ofy ofyVar, cgg cggVar) {
        this.b = (byte) 24;
        ofyVar.getClass();
        cggVar.getClass();
        this.c = ofyVar;
        this.d = CollectionsKt.B0(cggVar, new ms7((byte) 2));
    }

    public zk60(ofy ofyVar, p7o p7oVar) {
        this.b = (byte) 26;
        ofyVar.getClass();
        p7oVar.getClass();
        this.c = ofyVar;
        this.d = p7oVar;
    }

    public zk60(v2y v2yVar, w5r w5rVar, xxg xxgVar, t7a t7aVar, cr4 cr4Var) {
        this.b = (byte) 10;
        t7aVar.getClass();
        this.c = t7aVar;
        this.d = new uy2(v2yVar, w5rVar, xxgVar, cr4Var, 100, 32);
    }

    public zk60(Context context, byte b) {
        this.b = b;
        switch (b) {
            case 13:
                context.getClass();
                this.c = context;
                break;
            default:
                this.c = context;
                am60 am60Var = new am60(null);
                this.d = am60Var;
                context.getContentResolver().registerContentObserver(w960.a, true, am60Var);
                break;
        }
    }

    public zk60(a54 a54Var) {
        this.b = (byte) 12;
        this.c = a54Var;
        mgl mglVar = new mgl();
        this.d = mglVar;
        mglVar.i(new yq2(u44.CLOSED, null));
    }

    public zk60(xut xutVar, pfu pfuVar) {
        this.b = (byte) 8;
        pfuVar.getClass();
        this.d = xutVar;
        this.c = pfuVar;
    }

    public zk60(MediaCodec.CryptoInfo cryptoInfo) {
        this.b = (byte) 18;
        this.c = cryptoInfo;
        this.d = new MediaCodec.CryptoInfo.Pattern(0, 0);
    }

    public zk60(String str, v0k v0kVar) {
        this.b = (byte) 6;
        v0kVar.getClass();
        this.c = str;
        this.d = v0kVar;
    }

    public zk60(ns8 ns8Var) {
        this.b = (byte) 25;
        this.d = ns8Var;
    }

    public zk60(bz3 bz3Var, o84 o84Var) {
        this.b = (byte) 11;
        this.d = bz3Var;
        this.c = o84Var;
    }

    public zk60(AppCompatTextView appCompatTextView) {
        this.b = (byte) 4;
        this.d = appCompatTextView;
        this.c = appCompatTextView;
    }

    public zk60(p28 p28Var, byte b) {
        this.b = b;
        switch (b) {
            case 21:
                this.c = p28Var;
                this.d = gdw.a(new yx7(p28Var, (byte) 3));
                break;
            case 22:
                this.c = p28Var;
                this.d = new dz7(p28Var, this, (byte) 8);
                break;
            default:
                this.c = p28Var;
                this.d = new dz7(p28Var, this, (byte) 0);
                break;
        }
    }
}
