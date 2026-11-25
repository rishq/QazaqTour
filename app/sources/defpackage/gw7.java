package defpackage;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.b;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.BasePhotoUploadFragment;
import com.alltrails.alltrails.R;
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
import com.alltrails.alltrails.ui.recordingdetail.edit.RecordingEditFragment;
import com.alltrails.alltrails.ui.recordingdetail.splits.SplitsBottomSheetFragment;
import com.alltrails.alltrails.ui.recordingshare.RecordingShareActivity;
import com.alltrails.alltrails.ui.referral.ReferralActivity;
import com.alltrails.alltrails.ui.referral.dashboard.ReferralDashboardFragment;
import com.alltrails.alltrails.ui.referral.howitworks.ReferralHowItWorksFragment;
import com.alltrails.alltrails.ui.referral.invite.ReferralInviteFragment;
import com.alltrails.alltrails.ui.report.issue.ReportIssueActivity;
import com.alltrails.alltrails.ui.reviews.RecentReviewsDialogFragment;
import com.alltrails.alltrails.ui.saved.SavedActivity;
import com.alltrails.alltrails.ui.settings.AllTrailsSettingsActivity;
import com.alltrails.alltrails.ui.settings.advanced.AdvancedSettingsFragment;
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
import com.alltrails.alltrails.ui.user.followlists.FollowListsFragment;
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
import com.alltrails.model.MapIdentifier;
import com.alltrails.navigator.liveshare.ui.LiveShareIntroScreen;
import com.alltrails.onboarding.ui.education.PlusEducationHubActivity;
import com.alltrails.onboarding.ui.welcome.PlusWelcomeActivity;
import com.alltrails.onboarding.ui.welcome.PlusWelcomeFragment;
import com.alltrails.outdoor.lens.ui.OutdoorLensActivity;
import com.alltrails.parks.download.alert.UiAlertParkDownloadStartedSnackbarFragment;
import com.alltrails.report.conditions.ui.ReportConditionsActivity;
import com.alltrails.saved.parks.ui.SavedParksFragment;
import com.alltrails.shared.custom.route.gallery.ui.CustomRoutePhotoTourActivity;
import com.alltrails.shared.offline.ui.smartdownloads.SmartDownloadActivity;
import dagger.android.support.a;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gw7 implements p61, jh9, taz, thy {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;

    /* JADX WARN: Code duplicated, block: B:11:0x006d  */
    /* JADX WARN: Code duplicated, block: B:23:0x008e  */
    public gw7(cr4 cr4Var, xxg xxgVar, ufy ufyVar, xs5 xs5Var, ilg ilgVar, b92 b92Var, hct hctVar) {
        d910 d910Var;
        boolean z;
        Boolean bool;
        Boolean bool2;
        this.b = (byte) 17;
        cr4Var.getClass();
        xxgVar.getClass();
        ufyVar.getClass();
        xs5Var.getClass();
        b92Var.getClass();
        this.c = new w4x(ufyVar, ilgVar);
        p37 p37Var = new p37(this, (byte) 5);
        bp2 bp2Var = ((zs5) xs5Var).j;
        ip1 ip1Var = new ip1(cr4Var, p37Var, ufyVar, hctVar, xxgVar, b92Var, bp2Var.c.isEndStartupWithAppReadyEnabled(), new par(cr4Var.d() - SystemClock.elapsedRealtime(), hctVar));
        this.d = ip1Var;
        EnabledFeatureConfig enabledFeatureConfig = bp2Var.c;
        mys mysVar = bp2Var.b;
        byte b = 1;
        Application.ActivityLifecycleCallbacks piVar = null;
        if (enabledFeatureConfig.isUiLoadTracingEnabled()) {
            if ((mysVar == null || (bool2 = mysVar.s) == null) ? true : bool2.booleanValue()) {
                d910Var = new d910(ufyVar, hctVar);
            } else {
                d910Var = null;
            }
        } else {
            d910Var = null;
        }
        this.e = d910Var;
        if (d910Var != null) {
            vr9 vr9VarW = psg.w(hctVar, xxgVar);
            if (bp2Var.c.isUiLoadTracingTraceAll()) {
                if ((mysVar == null || (bool = mysVar.s) == null) ? true : bool.booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            cr4Var.getClass();
            lp3 lp3Var = new lp3();
            lp3Var.c = d910Var;
            lp3Var.d = vr9VarW;
            lp3Var.b = z;
            lp3Var.e = cr4Var;
            lp3Var.f = new ConcurrentHashMap();
            piVar = hctVar.z(29) ? new pi(lp3Var) : new ji(lp3Var, b);
        }
        this.f = new x4x(ip1Var, piVar, psg.w(hctVar, xxgVar));
    }

    public static y1x e(gw7 gw7Var, to6 to6Var, hbd hbdVar) {
        gw7Var.getClass();
        to6Var.getClass();
        return ln1.f0(to6Var, null, null, new ibd(gw7Var, hbdVar, null, (byte) 0), 3);
    }

    public void A(Function1 function1) {
        synchronized (this.c) {
            function1.invoke((h7a) this.f);
        }
    }

    @Override // defpackage.thy
    public String G() {
        return thy.H((String) this.d, ((nnx) this.e).getSerializedName(), (String) this.f);
    }

    @Override // defpackage.jh9
    public void a(wgh wghVar, mq50 mq50Var) {
        lh9 lh9Var;
        String strQ = ((dgn) this.c).q(wghVar);
        i550 i550Var = (i550) this.e;
        synchronized (i550Var) {
            lh9Var = (lh9) ((HashMap) i550Var.c).get(strQ);
            if (lh9Var == null) {
                n030 n030Var = (n030) i550Var.d;
                synchronized (((ArrayDeque) n030Var.b)) {
                    lh9Var = (lh9) ((ArrayDeque) n030Var.b).poll();
                }
                if (lh9Var == null) {
                    lh9Var = new lh9();
                }
                ((HashMap) i550Var.c).put(strQ, lh9Var);
            }
            lh9Var.b++;
        }
        lh9Var.a.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strQ + " for for Key: " + wghVar);
            }
            try {
                xh9 xh9VarK = k();
                if (xh9VarK.g(strQ) == null) {
                    rc2 rc2VarE = xh9VarK.e(strQ);
                    if (rc2VarE == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: ".concat(strQ));
                    }
                    try {
                        if (((uaa) mq50Var.c).q(mq50Var.d, rc2VarE.h(), (bbo) mq50Var.e)) {
                            ((xh9) rc2VarE.e).b(rc2VarE, true);
                            rc2VarE.b = true;
                        }
                        if (!rc2VarE.b) {
                            try {
                                rc2VarE.d();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (Throwable th) {
                        if (!rc2VarE.b) {
                            try {
                                rc2VarE.d();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                }
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e);
                }
            }
            ((i550) this.e).w(strQ);
        } catch (Throwable th2) {
            ((i550) this.e).w(strQ);
            throw th2;
        }
    }

    @Override // defpackage.jh9
    public File b(wgh wghVar) {
        String strQ = ((dgn) this.c).q(wghVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strQ + " for for Key: " + wghVar);
        }
        try {
            xp30 xp30VarG = k().g(strQ);
            if (xp30VarG != null) {
                return ((File[]) xp30VarG.b)[0];
            }
            return null;
        } catch (IOException e) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e);
            return null;
        }
    }

    public qi9 c() {
        byte b = this.b;
        Object obj = this.d;
        switch (b) {
            case 5:
                pl1 pl1VarA = xfg.a(93);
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
                pl1VarA.g(ReferralInviteFragment.class, (e08) obj);
                pl1VarA.g(ReferralHowItWorksFragment.class, (e08) this.e);
                pl1VarA.g(ReferralDashboardFragment.class, (e08) this.f);
                return new qi9(pl1VarA.d(true));
            default:
                pl1 pl1VarA2 = xfg.a(91);
                p28 p28Var2 = (p28) obj;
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
                pl1VarA2.g(UserStatsV2Fragment.class, (vy7) this.e);
                return new qi9(pl1VarA2.d(true));
        }
    }

    @Override // defpackage.jh9
    public synchronized void clear() {
        try {
            try {
                xh9 xh9VarK = k();
                xh9VarK.close();
                sa20.a(xh9VarK.b);
                synchronized (this) {
                    this.f = null;
                }
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to clear disk cache or disk cache cleared externally", e);
                }
                synchronized (this) {
                    this.f = null;
                }
            }
        } catch (Throwable th) {
            synchronized (this) {
                this.f = null;
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0058, code lost:
    
        if (r8 == r2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0065, code lost:
    
        if (r8 == r2) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object d(defpackage.yk6 r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f
            ca8 r0 = (defpackage.ca8) r0
            boolean r1 = r8 instanceof defpackage.n98
            if (r1 == 0) goto L17
            r1 = r8
            n98 r1 = (defpackage.n98) r1
            int r2 = r1.j
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.j = r2
            goto L1c
        L17:
            n98 r1 = new n98
            r1.<init>(r7, r8)
        L1c:
            java.lang.Object r8 = r1.h
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            int r3 = r1.j
            r4 = 0
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L39
            if (r3 == r6) goto L35
            if (r3 != r5) goto L2f
            defpackage.hzg.W(r8)
            goto L5b
        L2f:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r4
        L35:
            defpackage.hzg.W(r8)
            goto L68
        L39:
            defpackage.hzg.W(r8)
            java.lang.Object r8 = r7.e
            java.util.List r8 = (java.util.List) r8
            if (r8 == 0) goto L5e
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L49
            goto L5e
        L49:
            rfw r8 = r0.c()
            q98 r3 = new q98
            r3.<init>(r0, r7, r4)
            r1.j = r5
            java.lang.Object r8 = r8.b(r3, r1)
            if (r8 != r2) goto L5b
            goto L67
        L5b:
            a68 r8 = (defpackage.a68) r8
            goto L6a
        L5e:
            r1.j = r6
            r7 = 0
            java.lang.Object r8 = r0.h(r7, r1)
            if (r8 != r2) goto L68
        L67:
            return r2
        L68:
            a68 r8 = (defpackage.a68) r8
        L6a:
            n030 r7 = r0.h
            r7.r(r8)
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw7.d(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public Object f(zh00 zh00Var, yk6 yk6Var) throws Exception {
        mqc mqcVar;
        ArrayList arrayListY;
        ofy ofyVar;
        ofy ofyVar2;
        caz cazVar;
        laz lazVar;
        ofy ofyVar3;
        ArrayList arrayList;
        ArrayList arrayList2;
        laz lazVar2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Object next;
        if (yk6Var instanceof mqc) {
            mqcVar = (mqc) yk6Var;
            int i = mqcVar.q;
            if ((i & Level.ALL_INT) != 0) {
                mqcVar.q = i - Level.ALL_INT;
            } else {
                mqcVar = new mqc(this, yk6Var);
            }
        } else {
            mqcVar = new mqc(this, yk6Var);
        }
        mqc mqcVar2 = mqcVar;
        Object obj = mqcVar2.o;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = mqcVar2.q;
        if (i2 == 0) {
            arrayListY = rr4.y(obj);
            ofy ofyVar4 = (ofy) this.c;
            caz cazVar2 = (caz) this.f;
            ofyVar4.f(cazVar2);
            try {
                lazVar = new laz(ofyVar4, cazVar2);
                dc8 dc8Var = (dc8) this.d;
                List list = zh00Var.d;
                ArrayList arrayList5 = new ArrayList(jz4.q(10, list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    try {
                        ofyVar3 = ofyVar4;
                        try {
                            arrayList5.add(new Long(((v30) it.next()).a));
                            ofyVar4 = ofyVar3;
                        } catch (Exception e) {
                            e = e;
                            cazVar = cazVar2;
                            ofyVar2 = ofyVar3;
                            ofyVar2.e(cazVar);
                            throw e;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        ofyVar3 = ofyVar4;
                        cazVar = cazVar2;
                        ofyVar2 = ofyVar3;
                        ofyVar2.e(cazVar);
                        throw e;
                    }
                }
                ofyVar3 = ofyVar4;
                try {
                    long[] jArrN0 = CollectionsKt.N0(arrayList5);
                    List listL = dc8Var.L(Arrays.copyOf(jArrN0, jArrN0.length));
                    ArrayList arrayList6 = new ArrayList(jz4.q(10, listL));
                    Iterator it2 = listL.iterator();
                    while (it2.hasNext()) {
                        arrayList6.add(zfj.U((i8h) it2.next(), lazVar));
                    }
                    List list2 = zh00Var.d;
                    ArrayList arrayList7 = new ArrayList();
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Iterator it4 = it3;
                        long j = ((v30) next2).a;
                        if (arrayList6.isEmpty()) {
                            arrayList4 = arrayList6;
                            arrayList7.add(next2);
                        } else {
                            Iterator it5 = arrayList6.iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    arrayList4 = arrayList6;
                                    if (!v30.b(((t60) it5.next()).f.b, j)) {
                                        arrayList6 = arrayList4;
                                    }
                                } else {
                                    arrayList4 = arrayList6;
                                    arrayList7.add(next2);
                                }
                            }
                        }
                        it3 = it4;
                        arrayList6 = arrayList4;
                    }
                    ArrayList<t60> arrayList8 = arrayList6;
                    lazVar.b(arrayList7.size() + " trails with no data in DatabaseContent.");
                    ArrayList arrayList9 = new ArrayList();
                    for (t60 t60Var : arrayList8) {
                        int i3 = f8w.b;
                        if (!f8w.a(t60Var.h, (kpc) zh00Var.c, zh00Var.f)) {
                            t60Var = null;
                        }
                        v30 v30Var = t60Var != null ? new v30(t60Var.f.b) : null;
                        if (v30Var != null) {
                            arrayList9.add(v30Var);
                        }
                    }
                    if (arrayList7.isEmpty() && arrayList9.isEmpty()) {
                        lazVar.b("All queried trails are all fresh in database, returning database trails.");
                        ArrayList arrayList10 = new ArrayList(jz4.q(10, arrayList8));
                        Iterator it6 = arrayList8.iterator();
                        while (it6.hasNext()) {
                            arrayList10.add(new ukz((t60) it6.next()));
                        }
                        arrayListY.addAll(arrayList10);
                        cazVar = cazVar2;
                        ofyVar2 = ofyVar3;
                    } else {
                        ArrayList arrayListS0 = CollectionsKt.s0(arrayList7, arrayList9);
                        lazVar.b(arrayListS0.size() + " trails are missing or stale, fetching from network.");
                        zt9 zt9Var = (zt9) this.e;
                        kpc kpcVar = (kpc) zh00Var.c;
                        oxe oxeVar = zh00Var.e;
                        mqcVar2.h = arrayListY;
                        ofyVar = ofyVar3;
                        try {
                            mqcVar2.i = ofyVar;
                            mqcVar2.j = cazVar2;
                            mqcVar2.k = lazVar;
                            mqcVar2.l = lazVar;
                            mqcVar2.m = arrayListS0;
                            mqcVar2.n = arrayList8;
                            mqcVar2.q = 1;
                            Object objG = zt9Var.g(lazVar, arrayListS0, kpcVar, oxeVar, mqcVar2);
                            if (objG == vo6Var) {
                                return vo6Var;
                            }
                            ofyVar2 = ofyVar;
                            arrayList = arrayListS0;
                            arrayList2 = arrayListY;
                            lazVar2 = lazVar;
                            lazVar = lazVar2;
                            cazVar = cazVar2;
                            obj = objG;
                            arrayList3 = arrayList8;
                        } catch (Exception e3) {
                            e = e3;
                            ofyVar2 = ofyVar;
                            cazVar = cazVar2;
                            ofyVar2.e(cazVar);
                            throw e;
                        }
                    }
                    lazVar.getClass();
                    ofyVar2.c(cazVar);
                    return arrayListY;
                } catch (Exception e4) {
                    e = e4;
                    ofyVar = ofyVar3;
                }
            } catch (Exception e5) {
                e = e5;
                ofyVar = ofyVar4;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList3 = mqcVar2.n;
            arrayList = mqcVar2.m;
            lazVar2 = mqcVar2.l;
            lazVar = mqcVar2.k;
            cazVar = mqcVar2.j;
            ofyVar2 = mqcVar2.i;
            arrayList2 = mqcVar2.h;
            try {
                hzg.W(obj);
            } catch (Exception e6) {
                e = e6;
                ofyVar2.e(cazVar);
                throw e;
            }
        }
        List list3 = (List) obj;
        ArrayList arrayList11 = new ArrayList();
        for (Object obj2 : list3) {
            if (obj2 instanceof wkz) {
                arrayList11.add(obj2);
            }
        }
        String str = "Successfully loaded " + arrayList11.size() + " trails.";
        lazVar2.getClass();
        lazVar2.b(str);
        arrayList2.addAll(arrayList11);
        ArrayList arrayList12 = new ArrayList();
        for (Object obj3 : arrayList) {
            long j2 = ((v30) obj3).a;
            List list4 = list3;
            if ((list4 instanceof Collection) && list4.isEmpty()) {
                arrayList3 = arrayList3;
                arrayList12.add(obj3);
            } else {
                Iterator it7 = list4.iterator();
                while (true) {
                    if (it7.hasNext()) {
                        t60 t60VarO = aij.O((xkz) it7.next());
                        v30 v30Var2 = t60VarO != null ? new v30(t60VarO.f.b) : null;
                        if (!(v30Var2 == null ? false : v30.b(v30Var2.a, j2))) {
                            arrayList3 = arrayList3;
                        }
                    } else {
                        arrayList3 = arrayList3;
                        arrayList12.add(obj3);
                    }
                }
            }
            arrayList3 = arrayList3;
        }
        ArrayList arrayList13 = arrayList3;
        ArrayList arrayList14 = new ArrayList(jz4.q(10, arrayList12));
        Iterator it8 = arrayList12.iterator();
        while (it8.hasNext()) {
            long j3 = ((v30) it8.next()).a;
            Iterator it9 = arrayList13.iterator();
            do {
                if (!it9.hasNext()) {
                    next = null;
                    break;
                }
                next = it9.next();
            } while (!v30.b(((t60) next).f.b, j3));
            t60 t60Var2 = (t60) next;
            arrayList14.add(t60Var2 != null ? new vkz(t60Var2) : new rkz("Unable to load trail for " + j3 + ServerSentEventKt.SPACE));
        }
        ArrayList arrayList15 = new ArrayList();
        for (Object obj4 : arrayList14) {
            if (obj4 instanceof wkz) {
                arrayList15.add(obj4);
            }
        }
        if (!arrayList15.isEmpty()) {
            lazVar2.b("Used " + arrayList15.size() + " stale trails as fallback.");
            arrayList2.addAll(arrayList15);
        }
        ArrayList arrayList16 = new ArrayList();
        for (Object obj5 : arrayList14) {
            if (obj5 instanceof tkz) {
                arrayList16.add(obj5);
            }
        }
        int size = arrayList16.size();
        if (size > 0) {
            tfj.h(lazVar2.d, "FetchAndWriteTrailsByCanonicalIds", "Unable to load data for " + size + " trails.", null, null, null, 28);
        }
        arrayListY = arrayList2;
        lazVar.getClass();
        ofyVar2.c(cazVar);
        return arrayListY;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object g(MapIdentifier mapIdentifier, yk6 yk6Var) {
        c2d c2dVar;
        MapIdentifier mapIdentifier2;
        a2d a2dVar;
        y1d y1dVar;
        Object objP;
        y1d y1dVar2;
        if (yk6Var instanceof c2d) {
            c2dVar = (c2d) yk6Var;
            int i = c2dVar.m;
            if ((i & Level.ALL_INT) != 0) {
                c2dVar.m = i - Level.ALL_INT;
            } else {
                c2dVar = new c2d(this, yk6Var);
            }
        } else {
            c2dVar = new c2d(this, yk6Var);
        }
        Object objN = c2dVar.k;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = c2dVar.m;
        if (i2 == 0) {
            hzg.W(objN);
            c2dVar.h = mapIdentifier;
            c2dVar.m = 1;
            objN = n(mapIdentifier, c2dVar);
            if (objN != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            mapIdentifier = c2dVar.h;
            hzg.W(objN);
        } else {
            if (i2 == 2) {
                a2dVar = c2dVar.i;
                mapIdentifier2 = c2dVar.h;
                hzg.W(objN);
                y1dVar = (y1d) objN;
                c2dVar.h = null;
                c2dVar.i = a2dVar;
                c2dVar.j = y1dVar;
                c2dVar.m = 3;
                objP = p(mapIdentifier2, c2dVar);
                if (objP != obj) {
                    objN = objP;
                    y1dVar2 = y1dVar;
                }
                return obj;
            }
            if (i2 != 3) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            y1dVar2 = c2dVar.j;
            a2dVar = c2dVar.i;
            hzg.W(objN);
        }
        return new b2d(a2dVar, y1dVar2, (z1d) objN);
        a2d a2dVar2 = (a2d) objN;
        c2dVar.h = mapIdentifier;
        c2dVar.i = a2dVar2;
        c2dVar.m = 2;
        Object objJ = j(mapIdentifier, c2dVar);
        if (objJ != obj) {
            mapIdentifier2 = mapIdentifier;
            a2dVar = a2dVar2;
            objN = objJ;
            y1dVar = (y1d) objN;
            c2dVar.h = null;
            c2dVar.i = a2dVar;
            c2dVar.j = y1dVar;
            c2dVar.m = 3;
            objP = p(mapIdentifier2, c2dVar);
            if (objP != obj) {
                objN = objP;
                y1dVar2 = y1dVar;
                return new b2d(a2dVar, y1dVar2, (z1d) objN);
            }
        }
        return obj;
    }

    @Override // defpackage.thy
    public String getName() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 22:
                break;
        }
        return (String) obj;
    }

    @Override // defpackage.taz
    public paz h(String str, String str2, String str3) {
        paz pazVar;
        str.getClass();
        si1 si1Var = new si1(str, str2, str3);
        paz pazVar2 = (paz) ((ConcurrentHashMap) this.f).get(si1Var);
        if (pazVar2 != null) {
            return pazVar2;
        }
        synchronized (((ConcurrentHashMap) this.f)) {
            pazVar = (paz) ((ConcurrentHashMap) this.f).get(si1Var);
            if (pazVar == null) {
                y8o y8oVar = (y8o) this.c;
                b4a b4aVar = new b4a(f6j.O(y8oVar.c(), str, str2, str3, 8), y8oVar, (l44) this.d, (xp30) this.e);
                ((ConcurrentHashMap) this.f).put(si1Var, b4aVar);
                pazVar = b4aVar;
            }
        }
        return pazVar;
    }

    public ep1 i() {
        return (ip1) this.d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object j(MapIdentifier mapIdentifier, yk6 yk6Var) {
        d2d d2dVar;
        Object next;
        if (yk6Var instanceof d2d) {
            d2dVar = (d2d) yk6Var;
            int i = d2dVar.j;
            if ((i & Level.ALL_INT) != 0) {
                d2dVar.j = i - Level.ALL_INT;
            } else {
                d2dVar = new d2d(this, yk6Var);
            }
        } else {
            d2dVar = new d2d(this, yk6Var);
        }
        Object objM = d2dVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = d2dVar.j;
        byte b = 1;
        if (i2 == 0) {
            hzg.W(objM);
            Long trailRemoteId = mapIdentifier.getTrailRemoteId();
            if (trailRemoteId != null) {
                long jLongValue = trailRemoteId.longValue();
                vhi vhiVar = (vhi) this.e;
                lc8 lc8Var = (lc8) vhiVar.d;
                ycd ycdVarG = p45.G(new f22(mwr.F(lc8Var.a, true, new String[]{"table_join_area_download_request_trails", "table_area_download_request"}, new ic8(jLongValue, lc8Var, (byte) 0)), vhiVar, b), (io6) vhiVar.f);
                d2dVar.j = 1;
                objM = cn3.M(ycdVarG, d2dVar);
                if (objM == vo6Var) {
                    return vo6Var;
                }
            }
            return null;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objM);
        Iterator it = ((Iterable) objM).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((l22) next).b.equals(fn9.a));
        l22 l22Var = (l22) next;
        tfj.i(((ofy) this.f).a(), "FindSourceOfDownloadUseCase", "getAreaDownloadInfo: " + l22Var, null, 12);
        if (l22Var != null) {
            k22 k22Var = l22Var.a;
            return new y1d(k22Var.a, k22Var.b);
        }
        return null;
    }

    public synchronized xh9 k() {
        xh9 xh9VarI;
        xh9VarI = (xh9) this.f;
        if (xh9VarI == null) {
            xh9VarI = xh9.i((File) this.d);
            this.f = xh9VarI;
        }
        return xh9VarI;
    }

    public hdj l() {
        return (hdj) this.f;
    }

    public String m() {
        return (String) this.d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object n(MapIdentifier mapIdentifier, yk6 yk6Var) {
        e2d e2dVar;
        nn9 nn9Var;
        if (yk6Var instanceof e2d) {
            e2dVar = (e2d) yk6Var;
            int i = e2dVar.j;
            if ((i & Level.ALL_INT) != 0) {
                e2dVar.j = i - Level.ALL_INT;
            } else {
                e2dVar = new e2d(this, yk6Var);
            }
        } else {
            e2dVar = new e2d(this, yk6Var);
        }
        Object objI = e2dVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = e2dVar.j;
        if (i2 == 0) {
            hzg.W(objI);
            Long trailRemoteId = mapIdentifier.getTrailRemoteId();
            if (trailRemoteId != null) {
                long jLongValue = trailRemoteId.longValue();
                ybp ybpVar = (ybp) this.d;
                e2dVar.j = 1;
                objI = ybpVar.i(jLongValue, e2dVar);
                if (objI == vo6Var) {
                    return vo6Var;
                }
            }
            return null;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objI);
        e60 e60Var = (e60) objI;
        if (e60Var != null && (nn9Var = e60Var.b.b) != null && ((nn9Var instanceof kn9) || (nn9Var instanceof in9) || (nn9Var instanceof fn9))) {
            d00 d00Var = e60Var.a;
            return new a2d(d00Var.a, d00Var.b);
        }
        return null;
    }

    public String o() {
        return (String) this.e;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object p(MapIdentifier mapIdentifier, yk6 yk6Var) {
        f2d f2dVar;
        Long l;
        if (yk6Var instanceof f2d) {
            f2dVar = (f2d) yk6Var;
            int i = f2dVar.j;
            if ((i & Level.ALL_INT) != 0) {
                f2dVar.j = i - Level.ALL_INT;
            } else {
                f2dVar = new f2d(this, yk6Var);
            }
        } else {
            f2dVar = new f2d(this, yk6Var);
        }
        Object objA = f2dVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = f2dVar.j;
        if (i2 == 0) {
            hzg.W(objA);
            dpe dpeVar = (dpe) this.c;
            f2dVar.j = 1;
            objA = dpeVar.a(mapIdentifier, f2dVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        List list = (List) objA;
        if (list.isEmpty() || (l = ((s0k) CollectionsKt.U(list)).l) == null) {
            return null;
        }
        return new z1d(new Long(l.longValue()));
    }

    public Enum q(Object obj, dgh dghVar) {
        dghVar.getClass();
        return (Enum) ((wra) this.e).get(((rvg) ((l6d) this.d).d(((Number) ((nfh) this.c).get(obj)).intValue())).getNumber());
    }

    public phm r() {
        p28 p28Var = (p28) this.d;
        return new phm(new wvp((hz0) p28Var.T2.get(), p28Var.g1(), new gwp((ozq) p28Var.u3.get()), new awp((ozq) p28Var.u3.get()), p28Var.a()), (io6) p28Var.M2.get());
    }

    public void s(String str) {
        Bundle bundle = new Bundle();
        synchronized (this.c) {
            try {
                try {
                    ((k6g) ((m6g) this.d)).i1((dw7) this.e, str, bundle);
                } catch (RemoteException unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.p61
    public void t(Object obj) {
        byte b = this.b;
        byte b2 = 9;
        Object obj2 = this.c;
        Object obj3 = this.d;
        switch (b) {
            case 1:
                AdvancedSettingsFragment advancedSettingsFragment = (AdvancedSettingsFragment) obj;
                p28 p28Var = (p28) obj2;
                advancedSettingsFragment.j = (s9) p28Var.V2.get();
                advancedSettingsFragment.k = new vu8(p28Var.W0(), (fa) p28Var.k7.get(), (hz0) p28Var.T2.get(), (vca) ((dor) obj3).get(), (to6) p28Var.L2.get(), (io6) p28Var.x8.get());
                advancedSettingsFragment.l = p28Var.x1();
                advancedSettingsFragment.m = (j6b) p28Var.r3.get();
                advancedSettingsFragment.n = (x92) p28Var.H3.get();
                advancedSettingsFragment.o = (i2h) p28Var.s3.get();
                advancedSettingsFragment.p = (ka) ((rx7) this.f).get();
                advancedSettingsFragment.q = (u9) ((rx7) this.e).get();
                advancedSettingsFragment.r = (hz0) p28Var.T2.get();
                break;
            case 2:
                AuthActivity authActivity = (AuthActivity) obj;
                p28 p28Var2 = (p28) obj2;
                authActivity.c = p28Var2.N();
                authActivity.d = (gy7) ((dor) this.f).get();
                authActivity.e = (xo1) p28Var2.J9.get();
                authActivity.f = (nj8) p28Var2.V8.get();
                authActivity.g = (sol) p28Var2.T8.get();
                break;
            case 3:
                FollowListsFragment followListsFragment = (FollowListsFragment) obj;
                q18 q18Var = (q18) obj3;
                followListsFragment.b = q18Var.b();
                p28 p28Var3 = (p28) obj2;
                followListsFragment.f = (ldr) q18Var.G.get();
                pl1 pl1VarA = xfg.a(11);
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
                pl1VarA.g(cpd.class, (rz7) this.f);
                followListsFragment.g = new el20(pl1VarA.d(true));
                break;
            case 4:
                RecordingEditFragment recordingEditFragment = (RecordingEditFragment) obj;
                hy7 hy7Var = (hy7) this.e;
                recordingEditFragment.b = hy7Var.a();
                p28 p28Var4 = (p28) obj3;
                recordingEditFragment.f = (pcz) p28Var4.Q7.get();
                recordingEditFragment.g = (g0r) p28Var4.A2.get();
                recordingEditFragment.h = hy7Var.d();
                r();
                recordingEditFragment.i = (t8k) p28Var4.Z3.get();
                recordingEditFragment.j = (RecordingEditActivity) hy7Var.t.get();
                recordingEditFragment.k = (RecordingEditActivity) hy7Var.u.get();
                recordingEditFragment.l = il9.a((dor) this.f);
                break;
            case 5:
                ReferralActivity referralActivity = (ReferralActivity) obj;
                p28 p28Var5 = (p28) obj2;
                referralActivity.h = (ast) p28Var5.n6.get();
                referralActivity.k = (ofy) p28Var5.c3.get();
                referralActivity.l = (ConnectivityManager) p28Var5.W2.get();
                referralActivity.m = (s0o) p28Var5.N3.get();
                referralActivity.n = c();
                break;
            case 6:
                SavedParksFragment savedParksFragment = (SavedParksFragment) obj;
                e28 e28Var = (e28) obj3;
                a.a(savedParksFragment, e28Var.f());
                pl1 pl1VarA2 = xfg.a(16);
                pl1VarA2.g(g5q.class, e28Var.H);
                pl1VarA2.g(ihs.class, e28Var.K);
                pl1VarA2.g(iet.class, e28Var.L);
                pl1VarA2.g(mgt.class, e28Var.M);
                pl1VarA2.g(art.class, e28Var.N);
                pl1VarA2.g(net.class, e28Var.P);
                pl1VarA2.g(xcp.class, e28Var.Q);
                pl1VarA2.g(b9y.class, e28Var.W);
                pl1VarA2.g(btu.class, e28Var.X);
                pl1VarA2.g(imi.class, e28Var.E1);
                pl1VarA2.g(usf.class, e28Var.I1);
                pl1VarA2.g(osu.class, e28Var.K1);
                pl1VarA2.g(epu.class, e28Var.L1);
                pl1VarA2.g(dms.class, e28Var.N1);
                pl1VarA2.g(fs6.class, e28Var.O1);
                pl1VarA2.g(mnu.class, (rz7) this.f);
                savedParksFragment.viewModelFactory = new el20(pl1VarA2.d(true));
                savedParksFragment.telemetry = (ofy) ((p28) obj2).c3.get();
                savedParksFragment.c = e28Var.k();
                savedParksFragment.d = (qmu) e28Var.e2.get();
                savedParksFragment.e = (j4y) e28Var.Q1.get();
                break;
            case 7:
                TrackingSaveTrailSelectionListFragment trackingSaveTrailSelectionListFragment = (TrackingSaveTrailSelectionListFragment) obj;
                trackingSaveTrailSelectionListFragment.b = ((zk60) this.e).f();
                p28 p28Var6 = (p28) obj3;
                trackingSaveTrailSelectionListFragment.j = (sfk) p28Var6.E5.get();
                trackingSaveTrailSelectionListFragment.k = (g0r) p28Var6.A2.get();
                trackingSaveTrailSelectionListFragment.l = p28Var6.X();
                trackingSaveTrailSelectionListFragment.m = (ffz) p28Var6.h3.get();
                TrackingSaveTrailSelectionListFragment trackingSaveTrailSelectionListFragment2 = (TrackingSaveTrailSelectionListFragment) obj2;
                hm2 hm2Var = (hm2) p28Var6.k3.get();
                hm2 hm2Var2 = (hm2) p28Var6.U2.get();
                sfk sfkVar = (sfk) p28Var6.E5.get();
                cgn cgnVar = (cgn) p28Var6.Y4.get();
                v1k v1kVar = (v1k) p28Var6.s5.get();
                j1k j1kVar = (j1k) p28Var6.f5.get();
                xi50 xi50Var = new xi50((ole) p28Var6.h3.get());
                hm2Var2.getClass();
                sfkVar.getClass();
                cgnVar.getClass();
                v1kVar.getClass();
                j1kVar.getClass();
                al5 al5Var = new al5();
                zyj zyjVar = new zyj(hm2Var2, sfkVar, cgnVar, v1kVar, j1kVar, al5Var, null, xi50Var);
                trackingSaveTrailSelectionListFragment2.getLifecycle().a(new gd6(zyjVar, al5Var, b2));
                gfz gfzVar = new gfz((Object) trackingSaveTrailSelectionListFragment2, (byte) 0);
                eyv eyvVar = (eyv) ((dor) this.f).get();
                mlw mlwVar = (mlw) p28Var6.H5.get();
                eyvVar.getClass();
                mlwVar.getClass();
                jb6 jb6Var = new jb6(zyjVar.l);
                fa4 fa4Var = vlf.e;
                Resources resources = trackingSaveTrailSelectionListFragment2.getResources();
                resources.getClass();
                Context contextRequireContext = trackingSaveTrailSelectionListFragment2.requireContext();
                contextRequireContext.getClass();
                un8 un8Var = new un8((Object) trackingSaveTrailSelectionListFragment2, (byte) 29);
                long jP = hm2Var.k.p();
                WeakReference weakReference = new WeakReference(fa4Var);
                Resources resources2 = trackingSaveTrailSelectionListFragment2.getResources();
                resources2.getClass();
                trackingSaveTrailSelectionListFragment.n = new xe6(resources, contextRequireContext, un8Var, jP, jb6Var, jb6Var, weakReference, gfzVar, new df6(resources2.getDimensionPixelOffset(R.dimen.space_16)), new a4n(), eyvVar, mlwVar);
                jpi jpiVar = (jpi) p28Var6.a6.get();
                hm2 hm2Var3 = (hm2) p28Var6.U2.get();
                jpiVar.getClass();
                hm2Var3.getClass();
                trackingSaveTrailSelectionListFragment.o = new a4y(jpiVar, hm2Var3);
                trackingSaveTrailSelectionListFragment.p = (ene) p28Var6.u4.get();
                break;
            case 8:
                UserStatsV2Activity userStatsV2Activity = (UserStatsV2Activity) obj;
                p28 p28Var7 = (p28) obj3;
                userStatsV2Activity.h = (ast) p28Var7.n6.get();
                userStatsV2Activity.k = (ofy) p28Var7.c3.get();
                userStatsV2Activity.l = (ConnectivityManager) p28Var7.W2.get();
                userStatsV2Activity.m = (s0o) p28Var7.N3.get();
                userStatsV2Activity.n = c();
                break;
            case 9:
                SaveToListBottomSheetFragment saveToListBottomSheetFragment = (SaveToListBottomSheetFragment) obj;
                pl1 pl1VarA3 = xfg.a(13);
                yy7 yy7Var = (yy7) obj3;
                pl1VarA3.g(g5q.class, (rx7) yy7Var.L);
                pl1VarA3.g(ihs.class, (rx7) yy7Var.M);
                pl1VarA3.g(iet.class, (rx7) yy7Var.N);
                pl1VarA3.g(mgt.class, (rx7) yy7Var.O);
                pl1VarA3.g(art.class, (rx7) yy7Var.P);
                pl1VarA3.g(net.class, (rx7) yy7Var.Q);
                pl1VarA3.g(xcp.class, (rx7) yy7Var.R);
                pl1VarA3.g(b9y.class, (rx7) yy7Var.S);
                pl1VarA3.g(blv.class, (rx7) yy7Var.T);
                pl1VarA3.g(vjv.class, (rx7) yy7Var.U);
                pl1VarA3.g(nz5.class, (rx7) yy7Var.V);
                pl1VarA3.g(fs6.class, (rx7) yy7Var.W);
                pl1VarA3.g(bju.class, (rz7) this.e);
                saveToListBottomSheetFragment.s = new el20(pl1VarA3.d(true));
                p28 p28Var8 = (p28) obj2;
                p28Var8.o2();
                pk5 pk5Var = yy7Var.c;
                CustomRouteDetailsActivity customRouteDetailsActivity = (CustomRouteDetailsActivity) yy7Var.F;
                cu cuVarA = gzs.a(pk5Var, (hm2) p28Var8.k3.get(), customRouteDetailsActivity, (u8h) p28Var8.p4.get());
                p28 p28Var9 = yy7Var.e;
                saveToListBottomSheetFragment.v = gzs.b(pk5Var, customRouteDetailsActivity, cuVarA, new w9t(p28Var9.f2(), p28Var9.g2(), new swf((ti00) p28Var9.r5.get())), gzs.h(yy7Var.c, (o220) p28Var8.da.get(), (p120) p28Var8.h3.get()), (to6) p28Var8.L2.get(), (baw) p28Var8.S8.get());
                saveToListBottomSheetFragment.w = (tfj) p28Var8.D2.get();
                saveToListBottomSheetFragment.x = new xcj((hz0) p28Var8.T2.get(), (byte) 0);
                saveToListBottomSheetFragment.y = (ys00) ((dor) this.f).get();
                break;
            case 10:
                SaveToListBottomSheetFragment saveToListBottomSheetFragment2 = (SaveToListBottomSheetFragment) obj;
                pl1 pl1VarA4 = xfg.a(9);
                d18 d18Var = (d18) obj3;
                pl1VarA4.g(g5q.class, (k28) d18Var.I);
                pl1VarA4.g(ihs.class, (k28) d18Var.J);
                pl1VarA4.g(iet.class, (k28) d18Var.K);
                pl1VarA4.g(mgt.class, (k28) d18Var.L);
                pl1VarA4.g(art.class, (k28) d18Var.M);
                pl1VarA4.g(net.class, (k28) d18Var.N);
                pl1VarA4.g(xcp.class, (k28) d18Var.O);
                pl1VarA4.g(b9y.class, (k28) d18Var.P);
                pl1VarA4.g(bju.class, (vy7) this.e);
                saveToListBottomSheetFragment2.s = new el20(pl1VarA4.d(true));
                p28 p28Var10 = (p28) obj2;
                p28Var10.o2();
                pk5 pk5Var2 = d18Var.c;
                TripAssistantActivity tripAssistantActivity = (TripAssistantActivity) d18Var.G;
                cu cuVarA2 = gzs.a(pk5Var2, (hm2) p28Var10.k3.get(), tripAssistantActivity, (u8h) p28Var10.p4.get());
                p28 p28Var11 = d18Var.d;
                saveToListBottomSheetFragment2.v = gzs.b(pk5Var2, tripAssistantActivity, cuVarA2, new w9t(p28Var11.f2(), p28Var11.g2(), new swf((ti00) p28Var11.r5.get())), gzs.h(d18Var.c, (o220) p28Var10.da.get(), (p120) p28Var10.h3.get()), (to6) p28Var10.L2.get(), (baw) p28Var10.S8.get());
                saveToListBottomSheetFragment2.w = (tfj) p28Var10.D2.get();
                saveToListBottomSheetFragment2.x = new xcj((hz0) p28Var10.T2.get(), (byte) 0);
                saveToListBottomSheetFragment2.y = (ys00) ((dor) this.f).get();
                break;
            case 11:
                SaveToListBottomSheetFragment saveToListBottomSheetFragment3 = (SaveToListBottomSheetFragment) obj;
                pl1 pl1VarA5 = xfg.a(10);
                sx7 sx7Var = (sx7) obj3;
                pl1VarA5.g(g5q.class, (rx7) sx7Var.H);
                pl1VarA5.g(ihs.class, (rx7) sx7Var.I);
                pl1VarA5.g(iet.class, (rx7) sx7Var.J);
                pl1VarA5.g(mgt.class, (rx7) sx7Var.K);
                pl1VarA5.g(art.class, (rx7) sx7Var.L);
                pl1VarA5.g(net.class, (rx7) sx7Var.M);
                pl1VarA5.g(xcp.class, (rx7) sx7Var.N);
                pl1VarA5.g(b9y.class, (rx7) sx7Var.O);
                pl1VarA5.g(g0k.class, (rx7) sx7Var.P);
                pl1VarA5.g(bju.class, (rz7) this.e);
                saveToListBottomSheetFragment3.s = new el20(pl1VarA5.d(true));
                p28 p28Var12 = (p28) obj2;
                p28Var12.o2();
                pk5 pk5Var3 = (pk5) sx7Var.c;
                mk1 mk1Var = (mk1) sx7Var.h.get();
                cu cuVarA3 = gzs.a(pk5Var3, (hm2) p28Var12.k3.get(), (mk1) sx7Var.h.get(), (u8h) p28Var12.p4.get());
                p28 p28Var13 = sx7Var.d;
                saveToListBottomSheetFragment3.v = gzs.b(pk5Var3, mk1Var, cuVarA3, new w9t(p28Var13.f2(), p28Var13.g2(), new swf((ti00) p28Var13.r5.get())), gzs.h((pk5) sx7Var.c, (o220) p28Var12.da.get(), (p120) p28Var12.h3.get()), (to6) p28Var12.L2.get(), (baw) p28Var12.S8.get());
                saveToListBottomSheetFragment3.w = (tfj) p28Var12.D2.get();
                saveToListBottomSheetFragment3.x = new xcj((hz0) p28Var12.T2.get(), (byte) 0);
                saveToListBottomSheetFragment3.y = (ys00) ((dor) this.f).get();
                break;
            case 12:
                SaveToListBottomSheetFragment saveToListBottomSheetFragment4 = (SaveToListBottomSheetFragment) obj;
                pl1 pl1VarA6 = xfg.a(9);
                c08 c08Var = (c08) obj3;
                pl1VarA6.g(g5q.class, c08Var.k);
                pl1VarA6.g(ihs.class, c08Var.n);
                pl1VarA6.g(iet.class, c08Var.o);
                pl1VarA6.g(mgt.class, c08Var.p);
                pl1VarA6.g(art.class, c08Var.q);
                pl1VarA6.g(net.class, c08Var.s);
                pl1VarA6.g(xcp.class, c08Var.t);
                pl1VarA6.g(b9y.class, c08Var.z);
                pl1VarA6.g(bju.class, (vy7) this.e);
                saveToListBottomSheetFragment4.s = new el20(pl1VarA6.d(true));
                p28 p28Var14 = (p28) obj2;
                p28Var14.o2();
                pk5 pk5Var4 = c08Var.d;
                mk1 mk1Var2 = (mk1) c08Var.C.get();
                cu cuVarA4 = gzs.a(pk5Var4, (hm2) p28Var14.k3.get(), (mk1) c08Var.C.get(), (u8h) p28Var14.p4.get());
                p28 p28Var15 = c08Var.e;
                saveToListBottomSheetFragment4.v = gzs.b(pk5Var4, mk1Var2, cuVarA4, new w9t(p28Var15.f2(), p28Var15.g2(), new swf((ti00) p28Var15.r5.get())), gzs.h(c08Var.d, (o220) p28Var14.da.get(), (p120) p28Var14.h3.get()), (to6) p28Var14.L2.get(), (baw) p28Var14.S8.get());
                saveToListBottomSheetFragment4.w = (tfj) p28Var14.D2.get();
                saveToListBottomSheetFragment4.x = new xcj((hz0) p28Var14.T2.get(), (byte) 0);
                saveToListBottomSheetFragment4.y = (ys00) ((dor) this.f).get();
                break;
            case 13:
                SaveToListBottomSheetFragment saveToListBottomSheetFragment5 = (SaveToListBottomSheetFragment) obj;
                pl1 pl1VarA7 = xfg.a(11);
                lx7 lx7Var = (lx7) obj3;
                pl1VarA7.g(g5q.class, lx7Var.o);
                pl1VarA7.g(ihs.class, lx7Var.r);
                pl1VarA7.g(iet.class, lx7Var.s);
                pl1VarA7.g(mgt.class, lx7Var.t);
                pl1VarA7.g(art.class, lx7Var.u);
                pl1VarA7.g(net.class, lx7Var.w);
                pl1VarA7.g(xcp.class, lx7Var.x);
                pl1VarA7.g(b9y.class, lx7Var.D);
                pl1VarA7.g(fs6.class, lx7Var.G);
                pl1VarA7.g(dms.class, lx7Var.I);
                pl1VarA7.g(bju.class, (vy7) this.e);
                saveToListBottomSheetFragment5.s = new el20(pl1VarA7.d(true));
                p28 p28Var16 = (p28) obj2;
                p28Var16.o2();
                pk5 pk5Var5 = lx7Var.b;
                ComponentActivity componentActivity = lx7Var.a;
                saveToListBottomSheetFragment5.v = gzs.b(pk5Var5, (mk1) componentActivity, gzs.a(pk5Var5, (hm2) p28Var16.k3.get(), (mk1) componentActivity, (u8h) p28Var16.p4.get()), lx7Var.e(), gzs.h(lx7Var.b, (o220) p28Var16.da.get(), (p120) p28Var16.h3.get()), (to6) p28Var16.L2.get(), (baw) p28Var16.S8.get());
                saveToListBottomSheetFragment5.w = (tfj) p28Var16.D2.get();
                saveToListBottomSheetFragment5.x = new xcj((hz0) p28Var16.T2.get(), (byte) 0);
                saveToListBottomSheetFragment5.y = (ys00) ((dor) this.f).get();
                break;
            case 14:
                SaveToListBottomSheetFragment saveToListBottomSheetFragment6 = (SaveToListBottomSheetFragment) obj;
                pl1 pl1VarA8 = xfg.a(12);
                m18 m18Var = (m18) obj3;
                pl1VarA8.g(g5q.class, m18Var.Y);
                pl1VarA8.g(ihs.class, m18Var.y1);
                pl1VarA8.g(iet.class, m18Var.z1);
                pl1VarA8.g(mgt.class, m18Var.A1);
                pl1VarA8.g(art.class, m18Var.B1);
                pl1VarA8.g(net.class, m18Var.D1);
                pl1VarA8.g(xcp.class, m18Var.E1);
                pl1VarA8.g(b9y.class, m18Var.K1);
                pl1VarA8.g(z9e.class, m18Var.L1);
                pl1VarA8.g(glp.class, m18Var.M1);
                pl1VarA8.g(b8z.class, m18Var.N1);
                pl1VarA8.g(bju.class, (rz7) this.e);
                saveToListBottomSheetFragment6.s = new el20(pl1VarA8.d(true));
                p28 p28Var17 = (p28) obj2;
                p28Var17.o2();
                pk5 pk5Var6 = m18Var.f;
                saveToListBottomSheetFragment6.v = gzs.b(pk5Var6, (mk1) m18Var.O1.get(), gzs.a(pk5Var6, (hm2) p28Var17.k3.get(), (mk1) m18Var.O1.get(), (u8h) p28Var17.p4.get()), m18Var.j(), gzs.h(m18Var.f, (o220) p28Var17.da.get(), (p120) p28Var17.h3.get()), (to6) p28Var17.L2.get(), (baw) p28Var17.S8.get());
                saveToListBottomSheetFragment6.w = (tfj) p28Var17.D2.get();
                saveToListBottomSheetFragment6.x = new xcj((hz0) p28Var17.T2.get(), (byte) 0);
                saveToListBottomSheetFragment6.y = (ys00) ((dor) this.f).get();
                break;
            case 15:
                SaveToListBottomSheetFragment saveToListBottomSheetFragment7 = (SaveToListBottomSheetFragment) obj;
                pl1 pl1VarA9 = xfg.a(10);
                w18 w18Var = (w18) obj3;
                pl1VarA9.g(g5q.class, w18Var.s);
                pl1VarA9.g(ihs.class, w18Var.v);
                pl1VarA9.g(iet.class, w18Var.w);
                pl1VarA9.g(mgt.class, w18Var.x);
                pl1VarA9.g(art.class, w18Var.y);
                pl1VarA9.g(net.class, w18Var.A);
                pl1VarA9.g(xcp.class, w18Var.B);
                pl1VarA9.g(b9y.class, w18Var.H);
                pl1VarA9.g(dfs.class, w18Var.V);
                pl1VarA9.g(bju.class, (vy7) this.e);
                saveToListBottomSheetFragment7.s = new el20(pl1VarA9.d(true));
                p28 p28Var18 = (p28) obj2;
                p28Var18.o2();
                pk5 pk5Var7 = w18Var.e;
                RecordingDetailActivity recordingDetailActivity = w18Var.d;
                cu cuVarA5 = gzs.a(pk5Var7, (hm2) p28Var18.k3.get(), recordingDetailActivity, (u8h) p28Var18.p4.get());
                p28 p28Var19 = w18Var.f;
                saveToListBottomSheetFragment7.v = gzs.b(pk5Var7, recordingDetailActivity, cuVarA5, new w9t(p28Var19.f2(), p28Var19.g2(), new swf((ti00) p28Var19.r5.get())), gzs.h(w18Var.e, (o220) p28Var18.da.get(), (p120) p28Var18.h3.get()), (to6) p28Var18.L2.get(), (baw) p28Var18.S8.get());
                saveToListBottomSheetFragment7.w = (tfj) p28Var18.D2.get();
                saveToListBottomSheetFragment7.x = new xcj((hz0) p28Var18.T2.get(), (byte) 0);
                saveToListBottomSheetFragment7.y = (ys00) ((dor) this.f).get();
                break;
            default:
                pl1 pl1VarA10 = xfg.a(11);
                z28 z28Var = (z28) obj3;
                pl1VarA10.g(g5q.class, z28Var.C);
                pl1VarA10.g(ihs.class, z28Var.F);
                pl1VarA10.g(iet.class, z28Var.G);
                pl1VarA10.g(mgt.class, z28Var.H);
                pl1VarA10.g(art.class, z28Var.I);
                pl1VarA10.g(net.class, z28Var.K);
                pl1VarA10.g(xcp.class, z28Var.L);
                pl1VarA10.g(b9y.class, z28Var.R);
                pl1VarA10.g(gw4.class, z28Var.T);
                pl1VarA10.g(b020.class, z28Var.Z);
                pl1VarA10.g(z6r.class, (vy7) this.f);
                ((PrivacyPreferenceChooserBottomSheetFragment) obj).r = new el20(pl1VarA10.d(true));
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object u(l7d l7dVar, yk6 yk6Var) {
        jbd jbdVar;
        oil oilVar;
        if (yk6Var instanceof jbd) {
            jbdVar = (jbd) yk6Var;
            int i = jbdVar.l;
            if ((i & Level.ALL_INT) != 0) {
                jbdVar.l = i - Level.ALL_INT;
            } else {
                jbdVar = new jbd(this, yk6Var);
            }
        } else {
            jbdVar = new jbd(this, yk6Var);
        }
        Object obj = jbdVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = jbdVar.l;
        if (i2 == 0) {
            hzg.W(obj);
            oilVar = (oil) this.f;
            jbdVar.h = l7dVar;
            jbdVar.i = oilVar;
            jbdVar.l = 1;
            if (oilVar.a(jbdVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oil oilVar2 = jbdVar.i;
            l7d l7dVar2 = jbdVar.h;
            hzg.W(obj);
            oilVar = oilVar2;
            l7dVar = l7dVar2;
        }
        try {
            ((ArrayList) this.e).add(l7dVar);
            return Unit.a;
        } finally {
            oilVar.c(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object v(yk6 yk6Var) throws Throwable {
        sdu sduVar;
        mil milVar;
        Throwable th;
        mil milVar2;
        ge5 ge5Var = (ge5) this.d;
        if (yk6Var instanceof sdu) {
            sduVar = (sdu) yk6Var;
            int i = sduVar.k;
            if ((i & Level.ALL_INT) != 0) {
                sduVar.k = i - Level.ALL_INT;
            } else {
                sduVar = new sdu(this, yk6Var);
            }
        } else {
            sduVar = new sdu(this, yk6Var);
        }
        Object obj = sduVar.i;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = sduVar.k;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                if (ge5Var.isCompleted()) {
                    return Unit.a;
                }
                milVar = (oil) this.c;
                sduVar.h = milVar;
                sduVar.k = 1;
                if (milVar.a(sduVar) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                milVar2 = sduVar.h;
                try {
                    hzg.W(obj);
                    Unit unit = Unit.a;
                    ge5Var.S(unit);
                    milVar2.c(null);
                    return unit;
                } catch (Throwable th2) {
                    th = th2;
                    milVar2.c(null);
                    throw th;
                }
            }
            mil milVar3 = sduVar.h;
            hzg.W(obj);
            milVar = milVar3;
            if (ge5Var.isCompleted()) {
                Unit unit2 = Unit.a;
                milVar.c(null);
                return unit2;
            }
            sduVar.h = milVar;
            sduVar.k = 2;
            if (d(sduVar) != obj2) {
                milVar2 = milVar;
                Unit unit3 = Unit.a;
                ge5Var.S(unit3);
                milVar2.c(null);
                return unit3;
            }
            return obj2;
        } catch (Throwable th3) {
            mil milVar4 = milVar;
            th = th3;
            milVar2 = milVar4;
            milVar2.c(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object w(to6 to6Var, yk6 yk6Var) {
        kbd kbdVar;
        to6 to6Var2;
        oil oilVar;
        if (yk6Var instanceof kbd) {
            kbdVar = (kbd) yk6Var;
            int i = kbdVar.l;
            if ((i & Level.ALL_INT) != 0) {
                kbdVar.l = i - Level.ALL_INT;
            } else {
                kbdVar = new kbd(this, yk6Var);
            }
        } else {
            kbdVar = new kbd(this, yk6Var);
        }
        Object obj = kbdVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = kbdVar.l;
        if (i2 == 0) {
            hzg.W(obj);
            oil oilVar2 = (oil) this.f;
            kbdVar.h = to6Var;
            kbdVar.i = oilVar2;
            kbdVar.l = 1;
            if (oilVar2.a(kbdVar) == vo6Var) {
                return vo6Var;
            }
            to6Var2 = to6Var;
            oilVar = oilVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oilVar = kbdVar.i;
            to6Var2 = kbdVar.h;
            hzg.W(obj);
        }
        try {
            Iterator it = ((ArrayList) this.e).iterator();
            while (it.hasNext()) {
                e(this, to6Var2, new ebd((l7d) it.next()));
            }
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            oilVar.c(null);
        }
    }

    public void x(Object obj, dgh dghVar, Enum r5) {
        dghVar.getClass();
        r5.getClass();
        nfh nfhVar = (nfh) this.c;
        c6d c6dVar = (c6d) ((ArrayList) this.f).get(r5.ordinal());
        int iIntValue = ((Number) nfhVar.get(obj)).intValue();
        int i = (1 << c6dVar.b) - 1;
        int i2 = c6dVar.a;
        nfhVar.set(obj, Integer.valueOf((iIntValue & (~(i << i2))) + (c6dVar.c << i2)));
    }

    public Object y(fil filVar, Function2 function2, yk6 yk6Var) {
        Object objA0 = al6.a0(new t36((Object) this, (Object) filVar, (Object) function2, (Continuation) null, (byte) 16), yk6Var);
        return objA0 == vo6.COROUTINE_SUSPENDED ? objA0 : Unit.a;
    }

    public ov9 z() {
        p28 p28Var = (p28) this.d;
        return kzw.i((hm2) p28Var.k3.get(), (yza) p28Var.y4.get(), (l720) p28Var.Za.get(), (v720) p28Var.ab.get(), (ofy) p28Var.c3.get(), (s9) p28Var.V2.get(), p28Var.D2());
    }

    public gw7(String str, String str2, String str3, hdj hdjVar) {
        this.b = (byte) 25;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = hdjVar;
    }

    public gw7(ofy ofyVar, dc8 dc8Var, zt9 zt9Var) {
        this.b = (byte) 27;
        ofyVar.getClass();
        dc8Var.getClass();
        this.c = ofyVar;
        this.d = dc8Var;
        this.e = zt9Var;
        daz dazVar = eaz.V0;
        Set setA0 = w52.a0(new nfy[]{s2l.u, w2l.t});
        dazVar.getClass();
        setA0.getClass();
        this.f = new caz("ManyTrailsWriter", setA0);
    }

    public gw7(ijc ijcVar, xs5 xs5Var, zt9 zt9Var) {
        this.b = (byte) 26;
        ijcVar.getClass();
        xs5Var.getClass();
        this.c = myh.b(new fhc(ijcVar, (byte) 0));
        this.d = myh.b(new p2a(ijcVar, xs5Var, (byte) 19));
        op6 op6Var = new op6(myh.b(new c8a(zt9Var, (byte) 2)));
        this.e = op6Var;
        this.f = new mqh(op6Var);
    }

    public gw7(dpe dpeVar, ybp ybpVar, vhi vhiVar, ofy ofyVar) {
        this.b = (byte) 28;
        dpeVar.getClass();
        ybpVar.getClass();
        ofyVar.getClass();
        this.c = dpeVar;
        this.d = ybpVar;
        this.e = vhiVar;
        this.f = ofyVar;
    }

    public gw7(y8o y8oVar, l44 l44Var, xp30 xp30Var) {
        this.b = (byte) 21;
        y8oVar.getClass();
        xp30Var.getClass();
        this.c = y8oVar;
        this.d = l44Var;
        this.e = xp30Var;
        this.f = new ConcurrentHashMap();
    }

    public gw7(p28 p28Var, tx7 tx7Var, lx7 lx7Var) {
        this.b = HttpConstants.CR;
        this.c = p28Var;
        this.d = lx7Var;
        byte b = 9;
        this.e = new vy7(p28Var, this, 0, b);
        this.f = gdw.a(new vy7(p28Var, this, 1, b));
    }

    public gw7(nfh nfhVar, l6d l6dVar, wra wraVar, ArrayList arrayList) {
        this.b = (byte) 24;
        l6dVar.getClass();
        wraVar.getClass();
        this.c = nfhVar;
        this.d = l6dVar;
        this.e = wraVar;
        this.f = arrayList;
    }

    public gw7(p6a p6aVar, String str, nnx nnxVar, String str2) {
        String str3;
        this.b = (byte) 22;
        this.d = str;
        this.e = nnxVar;
        this.f = str2;
        if (p6aVar != null) {
            if (p6aVar instanceof k6a) {
                str3 = "InlineBannerStandard";
            } else if (p6aVar instanceof l6a) {
                str3 = "InlineDisplayCompact";
            } else if (p6aVar instanceof i6a) {
                str3 = "FeatureScrimStandard";
            } else if (p6aVar instanceof j6a) {
                str3 = "GlobalBanner";
            }
            this.c = str3;
            return;
        }
        k530.a();
        throw null;
    }

    public gw7(File file) {
        this.b = (byte) 20;
        this.e = new i550((byte) 26);
        this.d = file;
        this.c = new dgn((byte) 12);
    }

    public gw7(m6g m6gVar, dw7 dw7Var, ComponentName componentName) {
        this.b = (byte) 0;
        this.c = new Object();
        this.d = m6gVar;
        this.e = dw7Var;
        this.f = componentName;
    }

    public gw7(yvq yvqVar) {
        this.b = (byte) 19;
        this.c = yvqVar;
        this.d = new fs8(this);
        this.e = new kil();
        this.f = b.d(Boolean.FALSE, vlf.t);
    }

    public gw7(byte b) {
        this.b = b;
        switch (b) {
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                m4w m4wVarC = cn1.c(0, 0, null, 7);
                this.c = m4wVarC;
                this.d = oo3.r(m4wVarC);
                this.e = new ArrayList();
                this.f = uq50.f();
                break;
            default:
                this.c = new Object();
                this.d = new LinkedHashMap();
                this.e = new LinkedHashMap();
                this.f = new h7a(this);
                break;
        }
    }

    public gw7(ca8 ca8Var, List list) {
        this.b = (byte) 18;
        list.getClass();
        this.f = ca8Var;
        this.c = uq50.f();
        this.d = cn3.d();
        this.e = CollectionsKt.M0(list);
    }

    public gw7(p28 p28Var, zk60 zk60Var, iyu iyuVar, TrackingSaveTrailSelectionListFragment trackingSaveTrailSelectionListFragment) {
        this.b = (byte) 7;
        this.d = p28Var;
        this.e = zk60Var;
        this.c = trackingSaveTrailSelectionListFragment;
        this.f = gdw.a(new yx7(p28Var, (byte) 5));
    }

    public gw7(p28 p28Var, byte b) {
        this.b = b;
        switch (b) {
            case 5:
                this.c = p28Var;
                byte b2 = 22;
                this.d = new e08(p28Var, this, 0, b2);
                this.e = new e08(p28Var, this, 1, b2);
                this.f = new e08(p28Var, this, 2, b2);
                break;
            default:
                this.c = p28Var;
                byte b3 = 5;
                this.d = new rx7(p28Var, this, 1, b3);
                this.e = gdw.a(new rx7(p28Var, this, 2, b3));
                this.f = gdw.a(new rx7(p28Var, this, 0, b3));
                break;
        }
    }

    public gw7(p28 p28Var, m18 m18Var) {
        this.b = (byte) 14;
        this.c = p28Var;
        this.d = m18Var;
        this.e = new rz7(p28Var, m18Var, this, 0, (byte) 7);
        this.f = gdw.a(new rz7(p28Var, m18Var, this, 1, (byte) 7));
    }

    public gw7(p28 p28Var, q18 q18Var) {
        this.b = (byte) 3;
        this.c = p28Var;
        this.d = q18Var;
        this.e = gdw.a(new rz7(p28Var, q18Var, this, 1, (byte) 0));
        this.f = new rz7(p28Var, q18Var, this, 0, (byte) 0);
    }

    public gw7(p28 p28Var, w18 w18Var) {
        this.b = (byte) 15;
        this.c = p28Var;
        this.d = w18Var;
        byte b = HttpConstants.CR;
        this.e = new vy7(p28Var, this, 0, b);
        this.f = gdw.a(new vy7(p28Var, this, 1, b));
    }

    public gw7(p28 p28Var, hy7 hy7Var, hw5 hw5Var, RecordingEditFragment recordingEditFragment) {
        this.b = (byte) 4;
        this.d = p28Var;
        this.e = hy7Var;
        this.c = recordingEditFragment;
        this.f = il9.b(new dz7(p28Var, this, (byte) 5));
    }

    public gw7(p28 p28Var, e28 e28Var) {
        this.b = (byte) 6;
        this.c = p28Var;
        this.d = e28Var;
        this.e = gdw.a(new rz7(p28Var, e28Var, this, 1, (byte) 1));
        this.f = new rz7(p28Var, e28Var, this, 0, (byte) 1);
    }

    public gw7(p28 p28Var, zx7 zx7Var) {
        this.b = (byte) 1;
        this.c = p28Var;
        byte b = 2;
        this.d = gdw.a(new rx7(p28Var, this, 0, b));
        this.e = new rx7(p28Var, this, 2, b);
        this.f = new rx7(p28Var, this, 1, b);
    }

    public gw7(p28 p28Var, z28 z28Var) {
        this.b = (byte) 16;
        this.c = p28Var;
        this.d = z28Var;
        byte b = 14;
        this.e = gdw.a(new vy7(p28Var, this, 1, b));
        this.f = new vy7(p28Var, this, 0, b);
    }

    public gw7(p28 p28Var, sju sjuVar, UserStatsV2Activity userStatsV2Activity) {
        this.b = (byte) 8;
        this.d = p28Var;
        this.c = userStatsV2Activity;
        byte b = 6;
        this.e = new vy7(p28Var, this, 0, b);
        this.f = il9.b(new vy7(p28Var, this, 1, b));
    }

    public gw7(p28 p28Var, yy7 yy7Var) {
        this.b = (byte) 9;
        this.c = p28Var;
        this.d = yy7Var;
        this.e = new rz7(p28Var, yy7Var, this, 0, (byte) 4);
        this.f = gdw.a(new rz7(p28Var, yy7Var, this, 1, (byte) 4));
    }

    public gw7(p28 p28Var, d18 d18Var) {
        this.b = (byte) 10;
        this.c = p28Var;
        this.d = d18Var;
        byte b = 7;
        this.e = new vy7(p28Var, this, 0, b);
        this.f = gdw.a(new vy7(p28Var, this, 1, b));
    }

    public gw7(p28 p28Var, sx7 sx7Var) {
        this.b = (byte) 11;
        this.c = p28Var;
        this.d = sx7Var;
        this.e = new rz7(p28Var, sx7Var, this, 0, (byte) 5);
        this.f = gdw.a(new rz7(p28Var, sx7Var, this, 1, (byte) 5));
    }

    public gw7(p28 p28Var, c08 c08Var) {
        this.b = (byte) 12;
        this.c = p28Var;
        this.d = c08Var;
        byte b = 8;
        this.e = new vy7(p28Var, this, 0, b);
        this.f = gdw.a(new vy7(p28Var, this, 1, b));
    }
}
