package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.RemoteException;
import android.view.Choreographer;
import androidx.media3.exoplayer.source.UnrecognizedInputFormatException;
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
import com.alltrails.alltrails.ui.connections.ConnectionsListOverflowFragment;
import com.alltrails.alltrails.ui.dialog.AttributeSelectionDialog;
import com.alltrails.alltrails.ui.dialog.ChoosePhotoTypeDialog;
import com.alltrails.alltrails.ui.dialog.ErrorDialog;
import com.alltrails.alltrails.ui.dialog.ItemSelectionDialog;
import com.alltrails.alltrails.ui.gdpremailsignup.GdprEmailSignupFragment;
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
import com.alltrails.memories.ui.interop.ShareMemoriesFragment;
import com.alltrails.navigator.liveshare.ui.LiveShareIntroScreen;
import com.alltrails.onboarding.ui.education.PlusEducationHubActivity;
import com.alltrails.onboarding.ui.welcome.PlusWelcomeActivity;
import com.alltrails.onboarding.ui.welcome.PlusWelcomeFragment;
import com.alltrails.outdoor.lens.ui.OutdoorLensActivity;
import com.alltrails.parks.download.alert.UiAlertParkDownloadStartedSnackbarFragment;
import com.alltrails.parks.download.ui.education.navigation.ParkDownloadEducationFragment;
import com.alltrails.report.conditions.ui.ReportConditionsActivity;
import com.alltrails.shared.custom.route.gallery.ui.CustomRoutePhotoTourActivity;
import com.alltrails.shared.offline.ui.smartdownloads.SmartDownloadActivity;
import com.bumptech.glide.Registry$NoModelLoaderAvailableException;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzbxr;
import io.embrace.android.embracesdk.internal.config.instrumented.OtelLimitsConfigImpl;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.InstrumentedConfig;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.OtelLimitsConfig;
import io.netty.handler.codec.http.HttpConstants;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pl40 implements d5n, aj6, p61, abt {
    public static zo40 f;
    public static pl40 h;
    public final /* synthetic */ byte b;
    public final Object c;
    public Object d;
    public Object e;
    public static final egc g = new egc();
    public static final ob10 i = new ob10(2);

    public pl40(byte b) {
        this.b = b;
        switch (b) {
            case 11:
                y9a y9aVar = y9a.b;
                mgl mglVar = new mgl(y9aVar);
                i5n i5nVar = new i5n();
                byte b2 = 2;
                i5nVar.l(mglVar, new wfd(i5nVar, b2));
                this.c = i5nVar;
                mgl mglVar2 = new mgl(y9aVar);
                i5n i5nVar2 = new i5n();
                i5nVar2.l(mglVar2, new wfd(i5nVar2, b2));
                this.d = i5nVar2;
                this.e = new mgl(Boolean.FALSE);
                break;
            default:
                this.c = new iyu((byte) 3);
                this.d = al6.O(e1j.f);
                this.e = new h9();
                break;
        }
    }

    public void A(h40 h40Var, n40 n40Var) {
        Object value;
        Object value2;
        String str;
        String str2;
        h40Var.getClass();
        e6x e6xVar = (e6x) this.d;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, f99.a));
        jg9 jg9VarB = ((pn3) this.c).b(h40Var.a, n40Var);
        do {
            value2 = e6xVar.getValue();
            str = jg9VarB.b;
            str2 = jg9VarB.c;
        } while (!e6xVar.k(value2, new g99(8, str, str2, str2, false)));
    }

    public Object B(Function1 function1) {
        Object objInvoke;
        synchronized (((iyu) this.c)) {
            objInvoke = function1.invoke((h9) this.e);
            ((e6x) this.d).m(null, ((h9) this.e).b());
        }
        return objInvoke;
    }

    public void C(ktr ktrVar) {
        zo40 zo40Var;
        zo40 zo40Var2;
        ngn ngnVar;
        zzm zzmVarF1;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Context context = (Context) this.c;
        synchronized (pl40.class) {
            try {
                zo40Var = f;
                if (zo40Var == null) {
                    n640 n640Var = ua40.f.b;
                    oi40 oi40Var = new oi40();
                    n640Var.getClass();
                    zo40Var = (zo40) new fv30(context, oi40Var).d(context, false);
                    f = zo40Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zo40Var == null) {
            ktrVar.a("Internal Error, query info generator is null.");
            return;
        }
        Context context2 = (Context) this.c;
        nz3 nz3Var = (nz3) this.e;
        ngn ngnVar2 = new ngn(context2);
        if (nz3Var == null) {
            zo40Var2 = zo40Var;
            ngnVar = ngnVar2;
            zzmVarF1 = new zzm(8, -1L, new Bundle(), -1, new ArrayList(), false, -1, false, null, null, null, null, new Bundle(), new Bundle(), new ArrayList(), null, null, false, null, -1, null, new ArrayList(), 60000, null, x6t.DEFAULT.getValue(), jCurrentTimeMillis);
        } else {
            zo40Var2 = zo40Var;
            ngnVar = ngnVar2;
            nz3Var.d = jCurrentTimeMillis;
            zzmVarF1 = w2l.f1((Context) this.c, (nz3) this.e);
        }
        try {
            zo40Var2.I3(ngnVar, new zzbxr(null, ((jo) this.d).name(), null, zzmVarF1, 0, null), new ol40(ktrVar));
        } catch (RemoteException unused) {
            ktrVar.a("Internal Error.");
        }
    }

    public synchronized void a(Class cls, Class cls2, v6l v6lVar) {
        sel selVar = new sel(cls, cls2, v6lVar);
        ArrayList arrayList = (ArrayList) this.c;
        arrayList.add(arrayList.size(), selVar);
    }

    public synchronized u6l b(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) this.c).iterator();
            boolean z = false;
            while (true) {
                boolean z2 = true;
                if (!it.hasNext()) {
                    break;
                }
                sel selVar = (sel) it.next();
                if (((HashSet) this.d).contains(selVar)) {
                    z = true;
                } else {
                    if (!selVar.a.isAssignableFrom(cls) || !selVar.b.isAssignableFrom(cls2)) {
                        z2 = false;
                    }
                    if (z2) {
                        ((HashSet) this.d).add(selVar);
                        arrayList.add(selVar.c.a(this));
                        ((HashSet) this.d).remove(selVar);
                    }
                }
            }
            if (arrayList.size() > 1) {
                return new x62(arrayList, (ko40) this.e, (byte) 2);
            }
            if (arrayList.size() == 1) {
                return (u6l) arrayList.get(0);
            }
            if (z) {
                return i;
            }
            throw new Registry$NoModelLoaderAvailableException("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        } catch (Throwable th) {
            ((HashSet) this.d).clear();
            throw th;
        }
    }

    public synchronized ArrayList c(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (sel selVar : (ArrayList) this.c) {
                if (!((HashSet) this.d).contains(selVar) && selVar.a.isAssignableFrom(cls)) {
                    ((HashSet) this.d).add(selVar);
                    arrayList.add(selVar.c.a(this));
                    ((HashSet) this.d).remove(selVar);
                }
            }
        } catch (Throwable th) {
            ((HashSet) this.d).clear();
            throw th;
        }
        return arrayList;
    }

    @Override // defpackage.aj6
    public qi6 d() {
        return ((ugg) this.d).i();
    }

    public w7a e(String str, long j, boolean z, Map map) {
        str.getClass();
        map.getClass();
        return new w7a(z(str, z), y(map, z, Integer.valueOf(((OtelLimitsConfig) this.c).getMaxEventAttributeCount())), TimeUnit.MILLISECONDS.toNanos(j));
    }

    public qi9 f() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 17:
                pl1 pl1VarA = xfg.a(91);
                p28 p28Var = (p28) obj;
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
                pl1VarA.g(ParkDownloadEducationFragment.class, (vy7) this.d);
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
                pl1VarA2.g(ShareMemoriesFragment.class, (vy7) this.d);
                return new qi9(pl1VarA2.d(true));
        }
    }

    @Override // defpackage.abt
    public iat g(iat iatVar, bbo bboVar) {
        Drawable drawable = (Drawable) iatVar.get();
        if (drawable instanceof BitmapDrawable) {
            return ((gsv) this.d).g(yc3.b((xc3) this.c, ((BitmapDrawable) drawable).getBitmap()), bboVar);
        }
        if (drawable instanceof oze) {
            return ((fv5) this.e).g(iatVar, bboVar);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0073  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
    
        if (r11 == r2) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a0, code lost:
    
        if (((defpackage.cmw) r0).a(r7, r1) == r2) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a2, code lost:
    
        return r2;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00a0 -> B:27:0x00a3). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object h(defpackage.yk6 r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.c
            slw r0 = (defpackage.slw) r0
            boolean r1 = r11 instanceof defpackage.dv8
            if (r1 == 0) goto L17
            r1 = r11
            dv8 r1 = (defpackage.dv8) r1
            int r2 = r1.l
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.l = r2
            goto L1c
        L17:
            dv8 r1 = new dv8
            r1.<init>(r10, r11)
        L1c:
            java.lang.Object r11 = r1.j
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            int r3 = r1.l
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L3d
            if (r3 == r5) goto L39
            if (r3 != r4) goto L33
            ykw r3 = r1.i
            java.util.Iterator r5 = r1.h
            defpackage.hzg.W(r11)
            goto La3
        L33:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            return r6
        L39:
            defpackage.hzg.W(r11)
            goto L55
        L3d:
            defpackage.hzg.W(r11)
            r1.l = r5
            r11 = r0
            cmw r11 = (defpackage.cmw) r11
            io6 r3 = r11.b
            sno r5 = new sno
            r7 = 23
            r5.<init>(r11, r6, r7)
            java.lang.Object r11 = defpackage.ln1.K0(r3, r5, r1)
            if (r11 != r2) goto L55
            goto La2
        L55:
            java.util.List r11 = (java.util.List) r11
            int r3 = r11.size()
            r5 = 5
            if (r3 <= r5) goto Lb8
            int r3 = r11.size()
            java.util.List r11 = r11.subList(r5, r3)
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
            r5 = r11
        L6d:
            boolean r11 = r5.hasNext()
            if (r11 == 0) goto Lb8
            java.lang.Object r11 = r5.next()
            r3 = r11
            ykw r3 = (defpackage.ykw) r3
            java.lang.Object r11 = r10.d
            tfj r11 = (defpackage.tfj) r11
            long r7 = r3.a
            java.lang.String r7 = defpackage.v30.d(r7)
            java.lang.String r8 = "Deleting excess smart download for "
            java.lang.String r7 = r8.concat(r7)
            r8 = 12
            java.lang.String r9 = "DeleteExcessSmartDownloadsIfNecessaryUseCase"
            defpackage.tfj.i(r11, r9, r7, r6, r8)
            long r7 = r3.a
            r1.h = r5
            r1.i = r3
            r1.l = r4
            r11 = r0
            cmw r11 = (defpackage.cmw) r11
            java.lang.Object r11 = r11.a(r7, r1)
            if (r11 != r2) goto La3
        La2:
            return r2
        La3:
            kotlin.Unit r11 = kotlin.Unit.a
            java.lang.Object r11 = r10.e
            hz0 r11 = (defpackage.hz0) r11
            klw r7 = new klw
            long r8 = r3.a
            r7.<init>(r8)
            sy0 r3 = defpackage.gsv.B(r7)
            r11.b(r3)
            goto L6d
        Lb8:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pl40.h(yk6):java.lang.Object");
    }

    @Override // defpackage.d5n
    public void i(m4n m4nVar, int i2) {
        if (m4nVar instanceof d0a) {
            d0a d0aVar = (d0a) m4nVar;
            if (((jwa) this.e).a((d0a) this.c, d0aVar)) {
                ((g0a) this.d).add(d0aVar);
            }
        }
    }

    public void j(mr4 mr4Var) {
        ln1.f0(mr4Var, null, null, new gw(this, null, HttpConstants.CR), 3);
    }

    @Override // defpackage.aj6
    public ej6 k() {
        return new gj6("embrace-span-key");
    }

    public long l() {
        ym8 ym8Var = (ym8) this.e;
        if (ym8Var != null) {
            return ym8Var.e;
        }
        return -1L;
    }

    public synchronized ArrayList m(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (sel selVar : (ArrayList) this.c) {
            if (!arrayList.contains(selVar.b) && selVar.a.isAssignableFrom(cls)) {
                arrayList.add(selVar.b);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    public void n(d98 d98Var, Uri uri, Map map, long j, long j2, tir tirVar) throws UnrecognizedInputFormatException {
        c7c c7cVar;
        ym8 ym8Var = new ym8(d98Var, j, j2);
        this.e = ym8Var;
        if (((c7c) this.d) != null) {
            return;
        }
        c7c[] c7cVarArrA = ((f7c) this.c).a(uri, map);
        nfg nfgVarT = sfg.t(c7cVarArrA.length);
        boolean z = true;
        if (c7cVarArrA.length == 1) {
            c7cVar = c7cVarArrA[0];
            this.d = c7cVar;
        } else {
            for (c7c c7cVar2 : c7cVarArrA) {
                try {
                    if (c7cVar2.b(ym8Var)) {
                        this.d = c7cVar2;
                        ym8Var.g = 0;
                        break;
                    }
                    nfgVarT.d(c7cVar2.e());
                    boolean z2 = ((c7c) this.d) != null || ym8Var.e == j;
                    ln1.F(z2);
                    ym8Var.g = 0;
                } catch (EOFException unused) {
                    if (((c7c) this.d) != null || ym8Var.e == j) {
                    }
                } catch (Throwable th) {
                    if (((c7c) this.d) == null && ym8Var.e != j) {
                        z = false;
                    }
                    ln1.F(z);
                    ym8Var.g = 0;
                    throw th;
                }
                ln1.F(z2);
                ym8Var.g = 0;
            }
            c7c c7cVar3 = (c7c) this.d;
            if (c7cVar3 == null) {
                String str = "None of the available extractors (" + new y660(", ").c(cn1.s0(sfg.v(c7cVarArrA), new r82((byte) 24))) + ") could read the stream.";
                uri.getClass();
                throw new UnrecognizedInputFormatException(str, nfgVarT.g());
            }
            c7cVar = c7cVar3;
        }
        c7cVar.f(tirVar);
    }

    public Object o(to6 to6Var, String str, String str2, String str3, yk6 yk6Var) {
        ((hm2) ((pxm) this.d).b).b();
        Object objA = ((ri2) this.c).a(to6Var, new aha.a(str3, str2, str), yk6Var);
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        if (objA != vo6Var) {
            objA = Unit.a;
        }
        return objA == vo6Var ? objA : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public Object p(yk6 yk6Var) {
        fh9 fh9Var;
        Object objC;
        if (yk6Var instanceof fh9) {
            fh9Var = (fh9) yk6Var;
            int i2 = fh9Var.k;
            if ((i2 & Level.ALL_INT) != 0) {
                fh9Var.k = i2 - Level.ALL_INT;
            } else {
                fh9Var = new fh9(this, yk6Var);
            }
        } else {
            fh9Var = new fh9(this, yk6Var);
        }
        Object obj = fh9Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = fh9Var.k;
        byte b = 2;
        Long l = null;
        Object[] objArr = 0;
        if (i3 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.d;
            hp2 hp2Var = new hp2((Object) this, (Continuation) (objArr == true ? 1 : 0), (byte) 4);
            fh9Var.k = 1;
            objC = yzaVar.c(hp2Var, fh9Var);
            if (objC != vo6Var) {
            }
            return vo6Var;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Object obj2 = fh9Var.h;
            hzg.W(obj);
            return obj2;
        }
        hzg.W(obj);
        objC = ((gct) obj).b;
        ect ectVar = gct.c;
        if (!(objC instanceof fct)) {
            tf10 tf10Var = (tf10) this.e;
            fh9Var.h = objC;
            fh9Var.k = 2;
            tf10Var.getClass();
            Object objC2 = tf10Var.c(new i8a(l, b), fh9Var);
            if (objC2 != vo6Var) {
                objC2 = Unit.a;
            }
            if (objC2 == vo6Var) {
                return vo6Var;
            }
        }
        return objC;
    }

    public boolean q() {
        Float f2;
        jy2 jy2Var = (jy2) this.e;
        return (jy2Var == null || (f2 = jy2Var.a) == null) ? ((EnabledFeatureConfig) this.d).isBackgroundActivityCaptureEnabled() : ((xp30) this.c).C(f2.floatValue());
    }

    public Boolean r() {
        return (Boolean) this.e;
    }

    @Override // defpackage.aj6
    public qi6 root() {
        return (cj6) ((v2y) this.e).getValue();
    }

    public Boolean s() {
        return (Boolean) this.c;
    }

    @Override // defpackage.p61
    public void t(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 16:
                GdprEmailSignupFragment gdprEmailSignupFragment = (GdprEmailSignupFragment) obj;
                zz7 zz7Var = (zz7) this.d;
                gdprEmailSignupFragment.b = zz7Var.b();
                pl1 pl1VarA = xfg.a(21);
                pl1VarA.g(g5q.class, zz7Var.y);
                pl1VarA.g(ihs.class, zz7Var.B);
                pl1VarA.g(iet.class, zz7Var.C);
                pl1VarA.g(mgt.class, zz7Var.D);
                pl1VarA.g(art.class, zz7Var.E);
                pl1VarA.g(net.class, zz7Var.G);
                pl1VarA.g(xcp.class, zz7Var.H);
                pl1VarA.g(b9y.class, zz7Var.N);
                pl1VarA.g(gyi.class, zz7Var.R);
                pl1VarA.g(g0k.class, zz7Var.T);
                pl1VarA.g(dms.class, zz7Var.V);
                pl1VarA.g(hxf.class, zz7Var.W);
                pl1VarA.g(f7k.class, zz7Var.i1);
                pl1VarA.g(vzf.class, zz7Var.B1);
                pl1VarA.g(q3c.class, zz7Var.R1);
                pl1VarA.g(gxj.class, zz7Var.Y1);
                pl1VarA.g(xdo.class, zz7Var.Z1);
                pl1VarA.g(ekb.class, zz7Var.a2);
                pl1VarA.g(tmw.class, zz7Var.b2);
                pl1VarA.g(m230.class, zz7Var.c2);
                pl1VarA.g(yge.class, (yx7) this.e);
                gdprEmailSignupFragment.f = new el20(pl1VarA.d(true));
                break;
            case 17:
                ParkDownloadEducationActivity parkDownloadEducationActivity = (ParkDownloadEducationActivity) obj;
                p28 p28Var = (p28) obj2;
                parkDownloadEducationActivity.h = (ast) p28Var.n6.get();
                parkDownloadEducationActivity.k = (ofy) p28Var.c3.get();
                parkDownloadEducationActivity.l = (ConnectivityManager) p28Var.W2.get();
                parkDownloadEducationActivity.m = (s0o) p28Var.N3.get();
                parkDownloadEducationActivity.n = f();
                parkDownloadEducationActivity.q = (oap) ((dor) this.e).get();
                parkDownloadEducationActivity.r = il9.a(p28Var.S8);
                break;
            case 18:
                ReportIssueActivity reportIssueActivity = (ReportIssueActivity) obj;
                p28 p28Var2 = (p28) obj2;
                reportIssueActivity.h = (ast) p28Var2.n6.get();
                reportIssueActivity.k = (ofy) p28Var2.c3.get();
                reportIssueActivity.l = (ConnectivityManager) p28Var2.W2.get();
                reportIssueActivity.m = (s0o) p28Var2.N3.get();
                reportIssueActivity.n = p28Var2.N();
                reportIssueActivity.q = (aqu) ((dor) this.e).get();
                break;
            case 19:
                ShareMemoriesActivity shareMemoriesActivity = (ShareMemoriesActivity) obj;
                p28 p28Var3 = (p28) obj2;
                shareMemoriesActivity.h = (ast) p28Var3.n6.get();
                shareMemoriesActivity.k = (ofy) p28Var3.c3.get();
                shareMemoriesActivity.l = (ConnectivityManager) p28Var3.W2.get();
                shareMemoriesActivity.m = (s0o) p28Var3.N3.get();
                shareMemoriesActivity.n = f();
                break;
            case 20:
                ConnectionsListOverflowFragment connectionsListOverflowFragment = (ConnectionsListOverflowFragment) obj;
                qy7 qy7Var = (qy7) this.d;
                connectionsListOverflowFragment.b = qy7Var.b();
                p28 p28Var4 = (p28) obj2;
                pl1 pl1VarA2 = xfg.a(12);
                pl1VarA2.g(g5q.class, qy7Var.L);
                pl1VarA2.g(ihs.class, qy7Var.O);
                pl1VarA2.g(iet.class, qy7Var.P);
                pl1VarA2.g(mgt.class, qy7Var.Q);
                pl1VarA2.g(art.class, qy7Var.R);
                pl1VarA2.g(net.class, qy7Var.T);
                pl1VarA2.g(xcp.class, qy7Var.U);
                pl1VarA2.g(b9y.class, qy7Var.i1);
                pl1VarA2.g(dms.class, qy7Var.z1);
                pl1VarA2.g(c55.class, qy7Var.A1);
                pl1VarA2.g(p5j.class, qy7Var.F1);
                pl1VarA2.g(o46.class, (yx7) this.e);
                connectionsListOverflowFragment.f = new el20(pl1VarA2.d(true));
                break;
            default:
                pl1 pl1VarA3 = xfg.a(16);
                e28 e28Var = (e28) this.d;
                pl1VarA3.g(g5q.class, e28Var.H);
                pl1VarA3.g(ihs.class, e28Var.K);
                pl1VarA3.g(iet.class, e28Var.L);
                pl1VarA3.g(mgt.class, e28Var.M);
                pl1VarA3.g(art.class, e28Var.N);
                pl1VarA3.g(net.class, e28Var.P);
                pl1VarA3.g(xcp.class, e28Var.Q);
                pl1VarA3.g(b9y.class, e28Var.W);
                pl1VarA3.g(btu.class, e28Var.X);
                pl1VarA3.g(imi.class, e28Var.E1);
                pl1VarA3.g(usf.class, e28Var.I1);
                pl1VarA3.g(osu.class, e28Var.K1);
                pl1VarA3.g(epu.class, e28Var.L1);
                pl1VarA3.g(dms.class, e28Var.N1);
                pl1VarA3.g(fs6.class, e28Var.O1);
                pl1VarA3.g(bw4.class, (g28) this.e);
                ((CollaboratorsDrawerFragment) obj).r = new el20(pl1VarA3.d(true));
                break;
        }
    }

    public synchronized ArrayList v() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            sel selVar = (sel) it.next();
            if (selVar.a.isAssignableFrom(q0f.class) && selVar.b.isAssignableFrom(InputStream.class)) {
                it.remove();
                arrayList.add(selVar.c);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e6, code lost:
    
        if (r9.k((android.net.Uri) r10, r12, r14, r0) == r1) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object w(android.graphics.Bitmap r10, java.io.File r11, java.lang.String r12, android.graphics.Bitmap r13, defpackage.jwc r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pl40.w(android.graphics.Bitmap, java.io.File, java.lang.String, android.graphics.Bitmap, jwc, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public Pair x(String str, String str2, boolean z) {
        g8a g8aVar = (g8a) this.e;
        str.getClass();
        str2.getClass();
        OtelLimitsConfig otelLimitsConfig = (OtelLimitsConfig) this.c;
        int maxInternalAttributeKeyLength = z ? otelLimitsConfig.getMaxInternalAttributeKeyLength() : otelLimitsConfig.getMaxCustomAttributeKeyLength();
        int maxInternalAttributeValueLength = z ? otelLimitsConfig.getMaxInternalAttributeValueLength() : otelLimitsConfig.getMaxCustomAttributeValueLength();
        String strConcat = str.length() <= maxInternalAttributeKeyLength ? str : sdx.J(maxInternalAttributeKeyLength - 3, str).concat("...");
        if (!strConcat.equals(str)) {
            g8aVar.c("span_attribute_key", vq1.TRUNCATE_STRING);
        }
        String strConcat2 = (!v6a.a.contains(str) && str2.length() > maxInternalAttributeValueLength) ? sdx.J(maxInternalAttributeValueLength - 3, str2).concat("...") : str2;
        if (!strConcat2.equals(str2)) {
            g8aVar.c("span_attribute_value", vq1.TRUNCATE_STRING);
        }
        return new Pair(strConcat, strConcat2);
    }

    public Map y(Map map, boolean z, Integer num) {
        OtelLimitsConfig otelLimitsConfig = (OtelLimitsConfig) this.c;
        map.getClass();
        int iIntValue = num != null ? num.intValue() : z ? otelLimitsConfig.getMaxSystemAttributeCount() : otelLimitsConfig.getMaxCustomAttributeCount();
        int maxInternalAttributeKeyLength = z ? otelLimitsConfig.getMaxInternalAttributeKeyLength() : otelLimitsConfig.getMaxCustomAttributeKeyLength();
        int maxInternalAttributeValueLength = z ? otelLimitsConfig.getMaxInternalAttributeValueLength() : otelLimitsConfig.getMaxCustomAttributeValueLength();
        if (!z && ((Boolean) ((Function0) this.d).invoke()).booleanValue()) {
            return map;
        }
        g8a g8aVar = (g8a) this.e;
        List listF0 = CollectionsKt.F0(iIntValue, map.entrySet());
        if (listF0.size() < map.entrySet().size()) {
            g8aVar.c("span_attribute", vq1.TRUNCATE_ATTRIBUTES);
        }
        List<Map.Entry> list = listF0;
        int iA = rjk.a(jz4.q(10, list));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Map.Entry entry : list) {
            String strConcat = (String) entry.getKey();
            strConcat.getClass();
            if (strConcat.length() > maxInternalAttributeKeyLength) {
                strConcat = sdx.J(maxInternalAttributeKeyLength - 3, strConcat).concat("...");
            }
            if (!strConcat.equals(entry.getKey())) {
                g8aVar.c("span_attribute_key", vq1.TRUNCATE_STRING);
            }
            String str = (String) entry.getKey();
            String strConcat2 = (String) entry.getValue();
            Set set = v6a.a;
            str.getClass();
            if (!v6a.a.contains(str)) {
                strConcat2.getClass();
                if (strConcat2.length() > maxInternalAttributeValueLength) {
                    strConcat2 = sdx.J(maxInternalAttributeValueLength - 3, strConcat2).concat("...");
                }
            }
            if (!Intrinsics.f(strConcat2, entry.getValue())) {
                g8aVar.c("span_attribute_value", vq1.TRUNCATE_STRING);
            }
            linkedHashMap.put(strConcat, strConcat2);
        }
        return linkedHashMap;
    }

    public String z(String str, boolean z) {
        str.getClass();
        OtelLimitsConfig otelLimitsConfig = (OtelLimitsConfig) this.c;
        int maxInternalNameLength = z ? otelLimitsConfig.getMaxInternalNameLength() : otelLimitsConfig.getMaxNameLength();
        String strConcat = str.length() <= maxInternalNameLength ? str : sdx.J(maxInternalNameLength - 3, str).concat("...");
        if (!strConcat.equals(str)) {
            ((g8a) this.e).c("span_name", vq1.TRUNCATE_STRING);
        }
        return strConcat;
    }

    @Override // defpackage.d5n
    public void u(m4n m4nVar, int i2) {
    }

    public pl40(Context context, VersionInfoParcel versionInfoParcel) {
        this.b = HttpConstants.CR;
        this.c = context;
        this.d = context.getPackageName();
        this.e = versionInfoParcel.b;
    }

    public pl40(yca ycaVar, yza yzaVar, tf10 tf10Var) {
        this.b = (byte) 25;
        ycaVar.getClass();
        yzaVar.getClass();
        tf10Var.getClass();
        this.c = ycaVar;
        this.d = yzaVar;
        this.e = tf10Var;
    }

    public pl40(slw slwVar, tfj tfjVar, hz0 hz0Var) {
        this.b = (byte) 24;
        slwVar.getClass();
        tfjVar.getClass();
        hz0Var.getClass();
        this.c = slwVar;
        this.d = tfjVar;
        this.e = hz0Var;
    }

    public pl40(quw quwVar, sxn sxnVar) {
        this.b = (byte) 12;
        this.c = quwVar;
        final byte b = 0;
        this.d = (ugg) sxnVar.invoke(new Function0(this) { // from class: bj6
            public final /* synthetic */ pl40 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                pl40 pl40Var = this.c;
                switch (b2) {
                    case 0:
                        return (cj6) ((v2y) pl40Var.e).getValue();
                    default:
                        ugg uggVar = (ugg) pl40Var.d;
                        quw quwVar2 = (quw) pl40Var.c;
                        aaa aaaVar = aaa.b;
                        aaaVar.getClass();
                        return new cj6(uggVar, quwVar2, aaaVar);
                }
            }
        });
        final byte b2 = 1;
        this.e = myh.b(new Function0(this) { // from class: bj6
            public final /* synthetic */ pl40 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                pl40 pl40Var = this.c;
                switch (b3) {
                    case 0:
                        return (cj6) ((v2y) pl40Var.e).getValue();
                    default:
                        ugg uggVar = (ugg) pl40Var.d;
                        quw quwVar2 = (quw) pl40Var.c;
                        aaa aaaVar = aaa.b;
                        aaaVar.getClass();
                        return new cj6(uggVar, quwVar2, aaaVar);
                }
            }
        });
    }

    public pl40(xp30 xp30Var, InstrumentedConfig instrumentedConfig, mys mysVar) {
        this.b = (byte) 7;
        xp30Var.getClass();
        instrumentedConfig.getClass();
        this.c = xp30Var;
        this.d = instrumentedConfig.getEnabledFeatures();
        this.e = mysVar != null ? mysVar.n : null;
    }

    public pl40(c9o c9oVar, g8a g8aVar) {
        this.b = (byte) 22;
        OtelLimitsConfigImpl otelLimitsConfigImpl = OtelLimitsConfigImpl.INSTANCE;
        otelLimitsConfigImpl.getClass();
        this.c = otelLimitsConfigImpl;
        this.d = c9oVar;
        this.e = g8aVar;
    }

    public pl40(Context context) {
        this.b = (byte) 27;
        Object systemService = context.getSystemService("power");
        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        if (powerManager != null) {
            this.c = Boolean.valueOf(powerManager.isPowerSaveMode());
            this.d = Boolean.valueOf(powerManager.isIgnoringBatteryOptimizations(context.getPackageName()));
            this.e = Boolean.valueOf(powerManager.isDeviceIdleMode());
        } else {
            this.c = null;
            this.d = null;
            this.e = null;
        }
    }

    public pl40(pn3 pn3Var) {
        this.b = (byte) 14;
        this.c = pn3Var;
        e6x e6xVarO = al6.O(f99.a);
        this.d = e6xVarO;
        this.e = oo3.s(e6xVarO);
    }

    public pl40(g7 g7Var, z340 z340Var) {
        this.b = (byte) 1;
        g7Var.getClass();
        this.c = g7Var;
        this.d = z340Var;
    }

    public pl40(pxm pxmVar) {
        this.b = (byte) 15;
        this.c = pxmVar;
        e6x e6xVarO = al6.O(new nr7(0, cpf.a));
        this.d = e6xVarO;
        this.e = oo3.s(e6xVarO);
    }

    public pl40(n640 n640Var, qf4 qf4Var) {
        this.b = (byte) 9;
        this.c = n640Var;
        this.d = qf4Var;
        this.e = al6.O(wf4.a);
    }

    public pl40(fx7 fx7Var, juo juoVar, o8v o8vVar) {
        this.b = (byte) 29;
        fx7Var.getClass();
        juoVar.getClass();
        this.c = fx7Var;
        this.d = juoVar;
        this.e = o8vVar;
    }

    public pl40(ko40 ko40Var) {
        this.b = (byte) 2;
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = ko40Var;
    }

    public /* synthetic */ pl40(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public pl40(f7c f7cVar) {
        this.b = (byte) 8;
        this.c = f7cVar;
    }

    public pl40(ri2 ri2Var, pxm pxmVar) {
        this.b = (byte) 4;
        this.c = ri2Var;
        this.d = pxmVar;
        this.e = ri2Var.e;
    }

    public pl40(nd2[] nd2VarArr) {
        this.b = (byte) 23;
        nbw nbwVar = new nbw();
        nbwVar.m = 0;
        nbwVar.o = 0;
        nbwVar.p = 0;
        byte[] bArr = va20.b;
        nbwVar.n = bArr;
        nbwVar.q = bArr;
        esw eswVar = new esw();
        eswVar.b = 1.0f;
        eswVar.c = 1.0f;
        ld2 ld2Var = ld2.e;
        eswVar.d = ld2Var;
        eswVar.e = ld2Var;
        eswVar.f = ld2Var;
        eswVar.g = ld2Var;
        ByteBuffer byteBuffer = nd2.a;
        eswVar.j = byteBuffer;
        eswVar.k = byteBuffer;
        nd2[] nd2VarArr2 = new nd2[nd2VarArr.length + 2];
        this.c = nd2VarArr2;
        System.arraycopy(nd2VarArr, 0, nd2VarArr2, 0, nd2VarArr.length);
        this.d = nbwVar;
        this.e = eswVar;
        nd2VarArr2[nd2VarArr.length] = nbwVar;
        nd2VarArr2[nd2VarArr.length + 1] = eswVar;
    }

    public pl40(mpd mpdVar) {
        this.b = (byte) 5;
        this.c = mpdVar;
        this.d = Choreographer.getInstance();
        this.e = new ke1(this, (byte) 0);
    }

    public pl40(p28 p28Var, qy7 qy7Var) {
        this.b = (byte) 20;
        this.c = p28Var;
        this.d = qy7Var;
        this.e = new yx7(p28Var, (byte) 8);
    }

    public pl40(p28 p28Var, zz7 zz7Var) {
        this.b = (byte) 16;
        this.c = p28Var;
        this.d = zz7Var;
        this.e = new yx7(p28Var, (byte) 2);
    }

    public pl40(p28 p28Var, pw5 pw5Var) {
        this.b = (byte) 17;
        this.c = p28Var;
        byte b = 1;
        this.d = new vy7(p28Var, this, 0, b);
        this.e = il9.b(new vy7(p28Var, this, b, b));
    }

    public pl40(p28 p28Var, e28 e28Var) {
        this.b = (byte) 21;
        this.c = p28Var;
        this.d = e28Var;
        this.e = new g28(p28Var, e28Var, this, (byte) 3);
    }

    public pl40(p28 p28Var, kmu kmuVar) {
        this.b = (byte) 19;
        this.c = p28Var;
        byte b = 4;
        this.d = new vy7(p28Var, this, 0, b);
        this.e = il9.b(new vy7(p28Var, this, 1, b));
    }

    public pl40(p28 p28Var) {
        this.b = (byte) 18;
        this.c = p28Var;
        byte b = 3;
        this.d = gdw.a(new vy7(p28Var, this, 1, b));
        this.e = gdw.a(new vy7(p28Var, this, 0, b));
    }
}
