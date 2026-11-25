package defpackage;

import android.content.Context;
import android.location.Location;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.BasePhotoUploadFragment;
import com.qazaqtour.qazaqtour.StartActivity;
import com.qazaqtour.invalid.localmunity.feed.singlepost.SingleCommunityFeedPostActivity;
import com.qazaqtour.invalid.localmunity.page.CommunityActivity;
import com.qazaqtour.invalid.localponent.ConfirmationDialogFragment;
import com.qazaqtour.invalid.localponent.ProgressDialogFragment;
import com.qazaqtour.qazaqtour.track.recorder.LiveShareNotificationService;
import com.qazaqtour.qazaqtour.track.service.TrackRecorderService;
import com.qazaqtour.qazaqtour.ui.FullscreenActivity;
import com.qazaqtour.qazaqtour.ui.activityMap.ActivityMapActivity;
import com.qazaqtour.qazaqtour.ui.ads.InterstitialAdActivity;
import com.qazaqtour.qazaqtour.ui.areas.AreaTrailListActivity;
import com.qazaqtour.qazaqtour.ui.authentication.AuthActivity;
import com.qazaqtour.qazaqtour.ui.authentication.authbottomsheet.AuthBottomSheetFragment;
import com.qazaqtour.qazaqtour.ui.connections.ConnectionsListOverflowFragment;
import com.qazaqtour.qazaqtour.ui.contentlist.collablists.privacy.PrivateContentsInListModalDialog;
import com.qazaqtour.qazaqtour.ui.dialog.AttributeSelectionDialog;
import com.qazaqtour.qazaqtour.ui.dialog.ChoosePhotoTypeDialog;
import com.qazaqtour.qazaqtour.ui.dialog.ErrorDialog;
import com.qazaqtour.qazaqtour.ui.dialog.ItemSelectionDialog;
import com.qazaqtour.qazaqtour.ui.guides.GuideActivity;
import com.qazaqtour.qazaqtour.ui.guides.GuidesLandingPageActivity;
import com.qazaqtour.qazaqtour.ui.hiketogether.HikeTogetherEventActivity;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageActivity;
import com.qazaqtour.qazaqtour.ui.list.createactivity.CreateListActivity;
import com.qazaqtour.qazaqtour.ui.list.createactivity.CreateListFragment;
import com.qazaqtour.qazaqtour.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogFragment;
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
import com.qazaqtour.qazaqtour.ui.record.liveshare.LiveShareSettingsFragment;
import com.qazaqtour.qazaqtour.ui.record.telemetry.RecordingTelemetryFragment;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailActivity;
import com.qazaqtour.qazaqtour.ui.recordingdetail.edit.RecordingEditActivity;
import com.qazaqtour.qazaqtour.ui.recordingdetail.splits.SplitsBottomSheetFragment;
import com.qazaqtour.qazaqtour.ui.recordingshare.RecordingShareActivity;
import com.qazaqtour.qazaqtour.ui.recordingshare.RecordingShareFragment;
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
import com.qazaqtour.qazaqtour.ui.user.editprofile.EditProfileActivity;
import com.qazaqtour.qazaqtour.ui.user.profile.ProfileActivity;
import com.qazaqtour.qazaqtour.ui.user.stats.v2.UserStatsV2Activity;
import com.qazaqtour.qazaqtour.ui.util.LocationPromptFragment;
import com.qazaqtour.qazaqtour.ui.waypoints.bottomsheet.WaypointListBottomSheetFragment;
import com.qazaqtour.qazaqtour.util.debugdrawer.ToolboxActivity;
import com.qazaqtour.qazaqtour.util.network.NetworkDisconnectedException;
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
import com.qazaqtour.model.filter.Filter;
import com.qazaqtour.navigator.liveshare.ui.LiveShareIntroScreen;
import com.qazaqtour.onboarding.ui.education.PlusEducationHubActivity;
import com.qazaqtour.onboarding.ui.welcome.PlusWelcomeActivity;
import com.qazaqtour.onboarding.ui.welcome.PlusWelcomeFragment;
import com.qazaqtour.outdoor.lens.ui.OutdoorLensActivity;
import com.qazaqtour.parks.download.alert.UiAlertParkDownloadStartedSnackbarFragment;
import com.qazaqtour.report.conditions.ui.ReportConditionsActivity;
import com.qazaqtour.saved.parks.ui.sort.SavedParksSortFragment;
import com.qazaqtour.shared.custom.route.gallery.ui.CustomRoutePhotoTourActivity;
import com.qazaqtour.shared.offline.ui.smartdownloads.SmartDownloadActivity;
import dagger.android.support.a;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.InstrumentedConfig;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Currency;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mq50 implements p61, iyo {
    public static mq50 f;
    public static final tsg g = new tsg(0, -9223372036854775807L);
    public static final tsg h = new tsg(2, -9223372036854775807L);
    public static final tsg i = new tsg(3, -9223372036854775807L);
    public static final tsg j = new tsg(2, -9223372036854775807L);
    public static final tsg k = new tsg(3, -9223372036854775807L);
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;
    public Object e;

    public mq50(String str, String str2, InstrumentedConfig instrumentedConfig, int i2) {
        this.b = (byte) 11;
        str.getClass();
        instrumentedConfig.getClass();
        this.c = str;
        String appId = instrumentedConfig.getProject().getAppId();
        if (appId == null) {
            k530.f("Required value was null.");
            throw null;
        }
        this.d = appId;
        String config = instrumentedConfig.getBaseUrls().getConfig();
        config = config == null ? d6e.B("https://a-", appId, ".config.emb-api.com") : config;
        String strH = rr4.h(i2, ".0.0");
        lba lbaVar = lba.CONFIG;
        String strQ = u.q(rr4.w("?appId=", appId, "&osVersion=", strH, "&appVersion="), str2, "&deviceId=", str);
        StringBuilder sbW = rr4.w(config, "/", lbaVar.getVersion(), "/", lbaVar.getPath());
        sbW.append(strQ);
        this.e = sbW.toString();
    }

    public static mq50 G(Context context) {
        synchronized (mq50.class) {
            try {
                mq50 mq50Var = f;
                if (mq50Var != null) {
                    return mq50Var;
                }
                Context applicationContext = context.getApplicationContext();
                long jLongValue = ((Long) dc40.b.e()).longValue();
                h150 h150VarAsInterface = null;
                if (jLongValue > 0 && jLongValue <= 250505301) {
                    try {
                        h150VarAsInterface = s050.asInterface((IBinder) applicationContext.getClassLoader().loadClass("com.google.android.gms.ads.internal.client.LiteSdkInfo").getConstructor(Context.class).newInstance(applicationContext));
                    } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                        zvz.U("Failed to retrieve lite SDK info.", e);
                    }
                }
                mq50 mq50Var2 = new mq50(applicationContext, h150VarAsInterface);
                f = mq50Var2;
                return mq50Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void A(g30 g30Var) {
        tiq tiqVar = (tiq) ((HashMap) this.c).remove(g30Var);
        tiqVar.getClass();
        po8 po8Var = (po8) ((qo8) this.e).o.get(tiqVar);
        if (po8Var != null) {
            synchronized (po8Var) {
                po8Var.d--;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object B(String str, yk6 yk6Var) {
        iy4 iy4Var;
        Object objA;
        if (yk6Var instanceof iy4) {
            iy4Var = (iy4) yk6Var;
            int i2 = iy4Var.k;
            if ((i2 & Level.ALL_INT) != 0) {
                iy4Var.k = i2 - Level.ALL_INT;
            } else {
                iy4Var = new iy4(this, yk6Var);
            }
        } else {
            iy4Var = new iy4(this, yk6Var);
        }
        Object obj = iy4Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = iy4Var.k;
        Continuation continuation = null;
        if (i3 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.d;
            g60 g60Var = new g60(this, str, continuation, (byte) 7);
            jy4 jy4Var = jy4.b;
            iy4Var.h = str;
            iy4Var.k = 1;
            objA = yzaVar.a(g60Var, jy4Var, iy4Var);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = iy4Var.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new cy4((ax4) objA);
        }
        if (thB instanceof NetworkDisconnectedException) {
            return ay4.a;
        }
        tfj.k(((ofy) this.e).a(), "CollaboratorsRepository", rr4.l("Failed to patch collaborator removel, URL suffix ", str), thB, null, null, 24);
        return zx4.a;
    }

    @Override // defpackage.iyo
    public u7f C(Object obj) {
        bnc bncVar = (bnc) obj;
        bncVar.getClass();
        u7f u7fVarA = ((flc) this.c).a(bncVar.a, bncVar.b, bncVar.c, (d7o) this.d, (k4o) this.e);
        b8v b8vVar = new b8v();
        b8vVar.x(iz4.l(u7fVarA), false);
        return b8vVar;
    }

    public void D(x1j x1jVar, v1j v1jVar, int i2) {
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        this.e = null;
        w1j w1jVar = new w1j(this, looperMyLooper, x1jVar, v1jVar, i2, SystemClock.elapsedRealtime());
        ln1.F(((w1j) this.d) == null);
        this.d = w1jVar;
        w1jVar.b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object E(long j2, yk6 yk6Var) {
        rn3 rn3Var;
        long j3;
        fn9 fn9Var;
        if (yk6Var instanceof rn3) {
            rn3Var = (rn3) yk6Var;
            int i2 = rn3Var.m;
            if ((i2 & Level.ALL_INT) != 0) {
                rn3Var.m = i2 - Level.ALL_INT;
            } else {
                rn3Var = new rn3(this, yk6Var);
            }
        } else {
            rn3Var = new rn3(this, yk6Var);
        }
        Object obj = rn3Var.k;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i3 = rn3Var.m;
        byte b = 1;
        if (i3 == 0) {
            hzg.W(obj);
            fn9 fn9Var2 = fn9.a;
            rn3Var.j = fn9Var2;
            rn3Var.h = j2;
            rn3Var.i = j2;
            rn3Var.m = 1;
            Object objN = n(j2, rn3Var);
            if (objN == obj2) {
                return obj2;
            }
            j3 = j2;
            fn9Var = fn9Var2;
            obj = objN;
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j4 = rn3Var.i;
            long j5 = rn3Var.h;
            fn9 fn9Var3 = rn3Var.j;
            hzg.W(obj);
            j3 = j4;
            fn9Var = fn9Var3;
            j2 = j5;
        }
        ntk ntkVar = (ntk) obj;
        dc8 dc8Var = (dc8) this.e;
        long[] jArr = {j2};
        dc8Var.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM table_park WHERE _canonicalParkId IN (");
        p45.l(1, sb);
        sb.append(")");
        e8h e8hVar = (e8h) CollectionsKt.firstOrNull((List) khg.x0(dc8Var.a, true, true, new qb8(sb.toString(), jArr, dc8Var, b)));
        return new i9p(j3, fn9Var, ntkVar, e8hVar != null ? e8hVar.c.size() : 0L);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public Object F(long j2, long j3, yk6 yk6Var) {
        ky4 ky4Var;
        Object objC;
        if (yk6Var instanceof ky4) {
            ky4Var = (ky4) yk6Var;
            int i2 = ky4Var.j;
            if ((i2 & Level.ALL_INT) != 0) {
                ky4Var.j = i2 - Level.ALL_INT;
            } else {
                ky4Var = new ky4(this, yk6Var);
            }
        } else {
            ky4Var = new ky4(this, yk6Var);
        }
        ky4 ky4Var2 = ky4Var;
        Object obj = ky4Var2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = ky4Var2.j;
        if (i3 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.d;
            ly4 ly4Var = new ly4(this, j2, j3, null, (byte) 0);
            ky4Var2.j = 1;
            objC = yzaVar.c(ly4Var, ky4Var2);
            if (objC == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objC = ((gct) obj).b;
        }
        Throwable thB = gct.b(objC);
        if (thB == null) {
            return fy4.a;
        }
        tfj.h(((ofy) this.e).a(), "CollaboratorsRepository", "problem transferring list ownership", thB, null, null, 24);
        return ey4.a;
    }

    public void H(ui40 ui40Var) {
        ui40 adapterCreator;
        AtomicReference atomicReference = (AtomicReference) this.e;
        if (!((Boolean) dc40.a.e()).booleanValue()) {
            while (!atomicReference.compareAndSet(null, ui40Var)) {
                if (atomicReference.get() != null && atomicReference.get() != null) {
                    return;
                }
            }
            return;
        }
        h150 h150Var = (h150) this.d;
        if (h150Var == null) {
            adapterCreator = null;
        } else {
            try {
                adapterCreator = h150Var.getAdapterCreator();
            } catch (RemoteException unused) {
                adapterCreator = null;
            }
        }
        if (adapterCreator == null) {
            adapterCreator = ui40Var;
        }
        while (!atomicReference.compareAndSet(null, adapterCreator)) {
            if (atomicReference.get() != null && atomicReference.get() != null) {
                return;
            }
        }
    }

    public void a() {
        w1j w1jVar = (w1j) this.d;
        w1jVar.getClass();
        w1jVar.a(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(String str, yk6 yk6Var) {
        y24 y24Var;
        if (yk6Var instanceof y24) {
            y24Var = (y24) yk6Var;
            int i2 = y24Var.k;
            if ((i2 & Level.ALL_INT) != 0) {
                y24Var.k = i2 - Level.ALL_INT;
            } else {
                y24Var = new y24(this, yk6Var);
            }
        } else {
            y24Var = new y24(this, yk6Var);
        }
        Object objL = y24Var.i;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i3 = y24Var.k;
        if (i3 == 0) {
            hzg.W(objL);
            y24Var.h = str;
            y24Var.k = 1;
            objL = l(str, y24Var);
            if (objL == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = y24Var.h;
            hzg.W(objL);
        }
        File file = (File) objL;
        if (file != null) {
            w7.d((Context) this.c, file);
        } else {
            y.h("CameraFileManager", "File not found for copying to MediaStore: " + str);
        }
        return Unit.a;
    }

    public Object c(lwx lwxVar) {
        return ln1.K0((io6) this.d, new or(this, null, (byte) 10), lwxVar);
    }

    public qi9 d() {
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
        pl1VarA.g(CreateListFragment.class, (vy7) this.d);
        pl1VarA.g(CollabListActionModalDialogFragment.class, (vy7) this.e);
        return new qi9(pl1VarA.d(true));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        if (y(r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object e(defpackage.yk6 r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof defpackage.g91
            if (r0 == 0) goto L13
            r0 = r6
            g91 r0 = (defpackage.g91) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            g91 r0 = new g91
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2a
            defpackage.hzg.W(r6)
            goto L4a
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r5)
            r5 = 0
            return r5
        L31:
            defpackage.hzg.W(r6)
            goto L41
        L35:
            defpackage.hzg.W(r6)
            r0.j = r4
            java.lang.Object r6 = r5.w(r0)
            if (r6 != r1) goto L41
            goto L49
        L41:
            r0.j = r3
            java.lang.Object r5 = r5.y(r0)
            if (r5 != r1) goto L4a
        L49:
            return r1
        L4a:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq50.e(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object f(Filter filter, yk6 yk6Var) {
        vj9 vj9Var;
        int iIntValue;
        Object objM;
        Filter filter2;
        spe speVar;
        Filter filter3 = filter;
        if (yk6Var instanceof vj9) {
            vj9Var = (vj9) yk6Var;
            int i2 = vj9Var.l;
            if ((i2 & Level.ALL_INT) != 0) {
                vj9Var.l = i2 - Level.ALL_INT;
            } else {
                vj9Var = new vj9(this, yk6Var);
            }
        } else {
            vj9Var = new vj9(this, yk6Var);
        }
        Object objS = vj9Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = vj9Var.l;
        if (i3 == 0) {
            hzg.W(objS);
            Integer distanceAway = filter3.getDistanceAway();
            if (distanceAway == null) {
                return filter3;
            }
            iIntValue = distanceAway.intValue();
            gaj gajVar = (gaj) this.c;
            io6 io6Var = (io6) this.e;
            gajVar.getClass();
            io6Var.getClass();
            wn7 wn7Var = new wn7(p45.G(cn1.i(new vf3(iaj.Q(gajVar.a.b(), gajVar.b, "DistanceAwayIsochroneFetcherImpl"), (byte) 5)), io6Var), (byte) 16);
            vj9Var.h = filter3;
            vj9Var.i = iIntValue;
            vj9Var.l = 1;
            objM = cn3.M(wn7Var, vj9Var);
            if (objM != vo6Var) {
            }
            return vo6Var;
        }
        if (i3 == 1) {
            int i4 = vj9Var.i;
            Filter filter4 = vj9Var.h;
            hzg.W(objS);
            iIntValue = i4;
            filter3 = filter4;
            objM = objS;
        } else {
            if (i3 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Filter filter5 = vj9Var.h;
            hzg.W(objS);
            filter2 = filter5;
        }
        speVar = (spe) objS;
        if (speVar != null) {
            if (speVar instanceof rpe) {
                return Filter.copy$default(filter2, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, ((rpe) speVar).a, false, false, 29360127, null);
            }
            if (speVar instanceof qpe) {
                return filter2;
            }
        }
        k530.a();
        return null;
        vj9Var.h = filter3;
        vj9Var.i = iIntValue;
        vj9Var.l = 2;
        objS = ((rt60) this.d).s(iIntValue, (Location) objM, vj9Var);
        if (objS != vo6Var) {
            filter2 = filter3;
            speVar = (spe) objS;
            if (speVar != null) {
                if (speVar instanceof rpe) {
                    return Filter.copy$default(filter2, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, ((rpe) speVar).a, false, false, 29360127, null);
                }
                if (speVar instanceof qpe) {
                    return filter2;
                }
            }
            k530.a();
            return null;
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v5, types: [y9a] */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v1, types: [y9a] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    public Object g(ywb ywbVar, yk6 yk6Var) {
        wwb wwbVar;
        Object objB;
        ?? arrayList;
        ?? arrayList2;
        ewb ewbVar;
        if (yk6Var instanceof wwb) {
            wwbVar = (wwb) yk6Var;
            int i2 = wwbVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                wwbVar.j = i2 - Level.ALL_INT;
            } else {
                wwbVar = new wwb(this, yk6Var);
            }
        } else {
            wwbVar = new wwb(this, yk6Var);
        }
        Object obj = wwbVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = wwbVar.j;
        Continuation continuation = null;
        if (i3 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.d;
            g60 g60Var = new g60(this, ywbVar, continuation, (byte) 18);
            wwbVar.j = 1;
            objB = yzaVar.b(g60Var, wwbVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objB = ((gct) obj).b;
        }
        Throwable thB = gct.b(objB);
        if (thB != null) {
            boolean z = thB instanceof NetworkDisconnectedException;
            if (!z) {
                tfj.h((tfj) this.e, "ExploreSuggestionsRepository", "Failed to fetch suggestions", thB, null, null, 24);
            }
            return z ? twb.a : new swb(thB);
        }
        oyb oybVar = (oyb) objB;
        tfj tfjVar = (tfj) this.e;
        oybVar.getClass();
        tfjVar.getClass();
        List list = oybVar.a;
        if (list != null) {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                pwb pwbVarK = uwm.K((myb) it.next(), tfjVar);
                if (pwbVarK != null) {
                    arrayList.add(pwbVarK);
                }
            }
        } else {
            arrayList = y9a.b;
        }
        List<iyb> list2 = oybVar.b;
        if (list2 != null) {
            arrayList2 = new ArrayList();
            for (iyb iybVar : list2) {
                String str = iybVar.a;
                String str2 = iybVar.b;
                List list3 = iybVar.c;
                if (str == null || str2 == null || list3 == null) {
                    ewbVar = null;
                } else {
                    List<String> list4 = list3;
                    ArrayList arrayList3 = new ArrayList(jz4.q(10, list4));
                    for (String str3 : list4) {
                        str3.getClass();
                        arrayList3.add(new dwb(str3));
                    }
                    ewbVar = new ewb(str, str2, arrayList3);
                }
                if (ewbVar != null) {
                    arrayList2.add(ewbVar);
                }
            }
        } else {
            arrayList2 = y9a.b;
        }
        return new uwb(new qwb(arrayList, arrayList2));
    }

    @Override // defpackage.iyo
    public boolean h() {
        return false;
    }

    public float i(ms3 ms3Var) {
        HashMap map = (HashMap) this.c;
        HashMap map2 = (HashMap) this.d;
        if (!(ms3Var instanceof ss3)) {
            if (ms3Var instanceof os3) {
                return ((os3) ms3Var).k();
            }
            return 0.0f;
        }
        String strF = ((ss3) ms3Var).f();
        if (map2.containsKey(strF)) {
            return ((p86) map2.get(strF)).value();
        }
        if (map.containsKey(strF)) {
            return ((Integer) map.get(strF)).floatValue();
        }
        return 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object j(long j2, yk6 yk6Var) {
        hy4 hy4Var;
        mq50 mq50Var;
        Object objA;
        if (yk6Var instanceof hy4) {
            hy4Var = (hy4) yk6Var;
            int i2 = hy4Var.j;
            if ((i2 & Level.ALL_INT) != 0) {
                hy4Var.j = i2 - Level.ALL_INT;
            } else {
                hy4Var = new hy4(this, yk6Var);
            }
        } else {
            hy4Var = new hy4(this, yk6Var);
        }
        Object obj = hy4Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = hy4Var.j;
        if (i3 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.d;
            Continuation continuation = null;
            mq50Var = this;
            ii1 ii1Var = new ii1(mq50Var, j2, continuation, (byte) 4);
            tr1 tr1Var = new tr1(2, continuation, (byte) 8);
            hy4Var.j = 1;
            objA = yzaVar.a(ii1Var, tr1Var, hy4Var);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
            mq50Var = this;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new cy4((ax4) objA);
        }
        tfj.h(((ofy) mq50Var.e).a(), "CollaboratorsRepository", "Problem fetching collaborators", thB, null, null, 24);
        return ((thB instanceof NetworkDisconnectedException) || (thB instanceof TimeoutCancellationException)) ? ay4.a : zx4.a;
    }

    public Currency k() {
        return (Currency) this.d;
    }

    public Object l(String str, yk6 yk6Var) {
        return ln1.K0((io6) this.d, new fl(this, str, null, (byte) 16), yk6Var);
    }

    public Bundle m() {
        return (Bundle) this.e;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object n(long j2, yk6 yk6Var) {
        qn3 qn3Var;
        Object objA;
        if (yk6Var instanceof qn3) {
            qn3Var = (qn3) yk6Var;
            int i2 = qn3Var.j;
            if ((i2 & Level.ALL_INT) != 0) {
                qn3Var.j = i2 - Level.ALL_INT;
            } else {
                qn3Var = new qn3(this, yk6Var);
            }
        } else {
            qn3Var = new qn3(this, yk6Var);
        }
        Object obj = qn3Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = qn3Var.j;
        if (i3 == 0) {
            hzg.W(obj);
            icp icpVar = (icp) this.d;
            qn3Var.j = 1;
            objA = icpVar.a(j2, qn3Var);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        ect ectVar = gct.c;
        fcp fcpVar = (fcp) (objA instanceof fct ? null : objA);
        return fcpVar != null ? new es3(fcpVar.a).c() : new ntk(0.0d);
    }

    public BigDecimal o() {
        return (BigDecimal) this.c;
    }

    public ycd p() {
        return j740.v(ut3.g0(((of8) this.c).a.b(q4m.b, Boolean.FALSE), ((zif) ((yif) this.d)).a(oee.b), ((r110) this.e).o, new ja0(4, null, (byte) 1)));
    }

    public Object q(long j2, bhp bhpVar, yk6 yk6Var) {
        uip uipVar;
        bhpVar.getClass();
        switch (rip.a[bhpVar.ordinal()]) {
            case 1:
                uipVar = sip.a;
                break;
            case 2:
                uipVar = tip.a;
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                ea20.h("park section ", bhpVar, " does not have photo query parameters set");
                return null;
            default:
                k530.a();
                return null;
        }
        return r(j2, uipVar.a(), 20, yk6Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public Object r(long j2, String str, int i2, yk6 yk6Var) {
        csc cscVar;
        Object objA;
        fb20 fb20Var;
        if (yk6Var instanceof csc) {
            cscVar = (csc) yk6Var;
            int i3 = cscVar.k;
            if ((i3 & Level.ALL_INT) != 0) {
                cscVar.k = i3 - Level.ALL_INT;
            } else {
                cscVar = new csc(this, yk6Var);
            }
        } else {
            cscVar = new csc(this, yk6Var);
        }
        Object obj = cscVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i4 = cscVar.k;
        if (i4 == 0) {
            hzg.W(obj);
            fb20 fb20Var2 = fb20.m;
            yza yzaVar = (yza) this.d;
            dsc dscVar = new dsc(this, j2, str, i2, null);
            esc escVar = new esc(2, null);
            cscVar.h = fb20Var2;
            cscVar.k = 1;
            objA = yzaVar.a(dscVar, escVar, cscVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
            fb20Var = fb20Var2;
        } else {
            if (i4 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fb20Var = cscVar.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB != null) {
            tfj.k(((ofy) this.e).a(), "FetchParkPhotosSectionFromNetworkUseCase", "Error fetching park photos", thB, null, null, 24);
        }
        fb20Var.getClass();
        return fb20.E(objA);
    }

    @Override // defpackage.iyo
    public Object s(u7f u7fVar, Object obj) {
        bnc bncVar = (bnc) obj;
        bncVar.getClass();
        b8v b8vVar = u7fVar instanceof b8v ? (b8v) u7fVar : null;
        if (b8vVar != null) {
            b8vVar.x(iz4.l(((flc) this.c).a(bncVar.a, bncVar.b, bncVar.c, (d7o) this.d, (k4o) this.e)), true);
        }
        return Unit.a;
    }

    @Override // defpackage.p61
    public void t(Object obj) {
        switch (this.b) {
            case 16:
                CreateListActivity createListActivity = (CreateListActivity) obj;
                p28 p28Var = (p28) this.c;
                createListActivity.h = (ast) p28Var.n6.get();
                createListActivity.k = (ofy) p28Var.c3.get();
                createListActivity.l = (ConnectivityManager) p28Var.W2.get();
                createListActivity.m = (s0o) p28Var.N3.get();
                createListActivity.n = d();
                break;
            case 17:
                LiveShareSettingsFragment liveShareSettingsFragment = (LiveShareSettingsFragment) obj;
                y08 y08Var = (y08) this.d;
                a.a(liveShareSettingsFragment, y08Var.e());
                pl1 pl1VarA = xfg.a(20);
                pl1VarA.g(g5q.class, y08Var.F);
                pl1VarA.g(ihs.class, y08Var.I);
                pl1VarA.g(iet.class, y08Var.J);
                pl1VarA.g(mgt.class, y08Var.K);
                pl1VarA.g(art.class, y08Var.L);
                pl1VarA.g(net.class, y08Var.N);
                pl1VarA.g(xcp.class, y08Var.O);
                pl1VarA.g(b9y.class, y08Var.U);
                pl1VarA.g(gyi.class, y08Var.Y);
                pl1VarA.g(g0k.class, y08Var.i1);
                pl1VarA.g(f7k.class, y08Var.B1);
                pl1VarA.g(zum.class, y08Var.C1);
                pl1VarA.g(lg4.class, y08Var.X1);
                pl1VarA.g(s7f.class, y08Var.a2);
                pl1VarA.g(gxj.class, y08Var.f2);
                pl1VarA.g(aum.class, y08Var.J2);
                pl1VarA.g(blv.class, y08Var.L2);
                pl1VarA.g(vjv.class, y08Var.M2);
                pl1VarA.g(nz5.class, y08Var.N2);
                pl1VarA.g(rwi.class, (dz7) this.e);
                liveShareSettingsFragment.viewModelFactory = new el20(pl1VarA.d(true));
                p28 p28Var2 = (p28) this.c;
                liveShareSettingsFragment.telemetry = (ofy) p28Var2.c3.get();
                break;
            case 18:
                RecordingShareFragment recordingShareFragment = (RecordingShareFragment) obj;
                recordingShareFragment.b = ((i550) this.e).g();
                p28 p28Var3 = (p28) this.d;
                recordingShareFragment.f = (p5w) p28Var3.O9.get();
                recordingShareFragment.g = (sfk) p28Var3.E5.get();
                recordingShareFragment.h = (hm2) p28Var3.U2.get();
                recordingShareFragment.i = (t8k) p28Var3.Z3.get();
                recordingShareFragment.j = (k8r) p28Var3.b6.get();
                recordingShareFragment.k = (hz0) p28Var3.T2.get();
                RecordingShareFragment recordingShareFragment2 = (RecordingShareFragment) this.c;
                j4d j4dVar = (j4d) p28Var3.N2.get();
                j4dVar.getClass();
                Context contextRequireContext = recordingShareFragment2.requireContext();
                contextRequireContext.getClass();
                recordingShareFragment.l = new ijc(contextRequireContext, j4dVar);
                break;
            case 19:
                pl1 pl1VarA2 = xfg.a(16);
                e28 e28Var = (e28) this.c;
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
                pl1VarA2.g(mnu.class, (rz7) this.e);
                ((SavedParksSortFragment) obj).s = new el20(pl1VarA2.d(true));
                break;
            case 20:
                ConnectionsListOverflowFragment connectionsListOverflowFragment = (ConnectionsListOverflowFragment) obj;
                q18 q18Var = (q18) this.d;
                connectionsListOverflowFragment.b = q18Var.b();
                p28 p28Var4 = (p28) this.c;
                pl1 pl1VarA3 = xfg.a(11);
                pl1VarA3.g(g5q.class, q18Var.P);
                pl1VarA3.g(ihs.class, q18Var.S);
                pl1VarA3.g(iet.class, q18Var.T);
                pl1VarA3.g(mgt.class, q18Var.U);
                pl1VarA3.g(art.class, q18Var.V);
                pl1VarA3.g(net.class, q18Var.X);
                pl1VarA3.g(xcp.class, q18Var.Y);
                pl1VarA3.g(b9y.class, q18Var.B1);
                pl1VarA3.g(dms.class, q18Var.D1);
                pl1VarA3.g(mcr.class, q18Var.E1);
                pl1VarA3.g(o46.class, (yx7) this.e);
                connectionsListOverflowFragment.f = new el20(pl1VarA3.d(true));
                break;
            default:
                PrivateContentsInListModalDialog privateContentsInListModalDialog = (PrivateContentsInListModalDialog) obj;
                pl1 pl1VarA4 = xfg.a(16);
                e28 e28Var2 = (e28) this.d;
                pl1VarA4.g(g5q.class, e28Var2.H);
                pl1VarA4.g(ihs.class, e28Var2.K);
                pl1VarA4.g(iet.class, e28Var2.L);
                pl1VarA4.g(mgt.class, e28Var2.M);
                pl1VarA4.g(art.class, e28Var2.N);
                pl1VarA4.g(net.class, e28Var2.P);
                pl1VarA4.g(xcp.class, e28Var2.Q);
                pl1VarA4.g(b9y.class, e28Var2.W);
                pl1VarA4.g(btu.class, e28Var2.X);
                pl1VarA4.g(imi.class, e28Var2.E1);
                pl1VarA4.g(usf.class, e28Var2.I1);
                pl1VarA4.g(osu.class, e28Var2.K1);
                pl1VarA4.g(epu.class, e28Var2.L1);
                pl1VarA4.g(dms.class, e28Var2.N1);
                pl1VarA4.g(fs6.class, e28Var2.O1);
                pl1VarA4.g(bw4.class, (g28) this.e);
                privateContentsInListModalDialog.s = new el20(pl1VarA4.d(true));
                privateContentsInListModalDialog.t = new xcj((hz0) ((p28) this.c).T2.get(), (byte) 0);
                break;
        }
    }

    public Object u(long j2, nn9 nn9Var, boolean z, boolean z2, lwx lwxVar) {
        j9p j9pVar = j9p.a;
        if (z2) {
            if ((nn9Var instanceof fn9) && !z) {
                tfj.b(((ofy) this.c).a(), "BuildParkDownloadUseCase", d6e.j(j2, "Park ", " was deleted before worker prune"), null, 12);
                return j9pVar;
            }
            if (nn9Var != null) {
                if (!(nn9Var instanceof fn9)) {
                    return new i9p(j2, nn9Var, new ntk(0.0d), 0L);
                }
                Object objE = E(j2, lwxVar);
                return objE == vo6.COROUTINE_SUSPENDED ? objE : (i9p) objE;
            }
            if (z) {
                Object objE2 = E(j2, lwxVar);
                return objE2 == vo6.COROUTINE_SUSPENDED ? objE2 : (k9p) objE2;
            }
        }
        return j9pVar;
    }

    public boolean v() {
        return ((w1j) this.d) != null;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f0 A[Catch: all -> 0x0036, CancellationException -> 0x0216, TRY_LEAVE, TryCatch #6 {CancellationException -> 0x0216, all -> 0x0036, blocks: (B:14:0x0031, B:73:0x01e7, B:61:0x0142, B:63:0x0148, B:48:0x00ea, B:50:0x00f0, B:68:0x017e, B:69:0x017f, B:42:0x00a8, B:44:0x00ae, B:47:0x00d1, B:70:0x01ba, B:28:0x0060, B:31:0x0066, B:38:0x0080, B:40:0x008e, B:41:0x00a2, B:34:0x006d, B:59:0x0139, B:67:0x017d, B:21:0x004f, B:55:0x0126, B:51:0x00f7), top: B:88:0x0027, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x011d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0148 A[Catch: all -> 0x0036, CancellationException -> 0x0216, TRY_LEAVE, TryCatch #6 {CancellationException -> 0x0216, all -> 0x0036, blocks: (B:14:0x0031, B:73:0x01e7, B:61:0x0142, B:63:0x0148, B:48:0x00ea, B:50:0x00f0, B:68:0x017e, B:69:0x017f, B:42:0x00a8, B:44:0x00ae, B:47:0x00d1, B:70:0x01ba, B:28:0x0060, B:31:0x0066, B:38:0x0080, B:40:0x008e, B:41:0x00a2, B:34:0x006d, B:59:0x0139, B:67:0x017d, B:21:0x004f, B:55:0x0126, B:51:0x00f7), top: B:88:0x0027, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x011d -> B:55:0x0126). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0140 -> B:56:0x012a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object w(defpackage.yk6 r18) {
        /*
            Method dump skipped, instruction units count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq50.w(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a0 A[Catch: all -> 0x003c, CancellationException -> 0x0112, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x0112, all -> 0x003c, blocks: (B:13:0x0037, B:50:0x00e1, B:39:0x009a, B:41:0x00a0, B:47:0x00c2, B:46:0x00c1, B:27:0x0055, B:30:0x0063), top: B:61:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c2 A[Catch: all -> 0x003c, CancellationException -> 0x0112, PHI: r11 r12
  0x00c2: PHI (r11v6 'this' mq50) = (r11v12 'this' mq50), (r11v0 'this' mq50 A[IMMUTABLE_TYPE, THIS]) binds: [B:40:0x009e, B:31:0x0067] A[DONT_GENERATE, DONT_INLINE]
  0x00c2: PHI (r12v2 cax) = (r12v3 cax), (r12v0 cax) binds: [B:40:0x009e, B:31:0x0067] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {CancellationException -> 0x0112, all -> 0x003c, blocks: (B:13:0x0037, B:50:0x00e1, B:39:0x009a, B:41:0x00a0, B:47:0x00c2, B:46:0x00c1, B:27:0x0055, B:30:0x0063), top: B:61:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00de, code lost:
    
        if (kotlin.Unit.a == r5) goto L49;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x00a0, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object x(defpackage.cax r12, defpackage.yk6 r13) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq50.x(cax, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    /* JADX WARN: Code duplicated, block: B:28:0x006c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0078  */
    /* JADX WARN: Code duplicated, block: B:34:0x0084  */
    /* JADX WARN: Code duplicated, block: B:37:0x0090  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0099, code lost:
    
        if (x(r5, r0) == r1) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object y(defpackage.yk6 r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof defpackage.j91
            if (r0 == 0) goto L13
            r0 = r5
            j91 r0 = (defpackage.j91) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            j91 r0 = new j91
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            switch(r2) {
                case 0: goto L45;
                case 1: goto L41;
                case 2: goto L3d;
                case 3: goto L39;
                case 4: goto L35;
                case 5: goto L31;
                case 6: goto L2d;
                case 7: goto L28;
                default: goto L21;
            }
        L21:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r4)
            r4 = 0
            return r4
        L28:
            defpackage.hzg.W(r5)
            goto L9c
        L2d:
            defpackage.hzg.W(r5)
            goto L90
        L31:
            defpackage.hzg.W(r5)
            goto L84
        L35:
            defpackage.hzg.W(r5)
            goto L78
        L39:
            defpackage.hzg.W(r5)
            goto L6c
        L3d:
            defpackage.hzg.W(r5)
            goto L60
        L41:
            defpackage.hzg.W(r5)
            goto L54
        L45:
            defpackage.hzg.W(r5)
            cax r5 = defpackage.cax.PREVIOUS_SESSION_ID
            r2 = 1
            r0.j = r2
            java.lang.Object r5 = r4.x(r5, r0)
            if (r5 != r1) goto L54
            goto L9b
        L54:
            cax r5 = defpackage.cax.LAST_EVENT_TIME
            r2 = 2
            r0.j = r2
            java.lang.Object r5 = r4.x(r5, r0)
            if (r5 != r1) goto L60
            goto L9b
        L60:
            cax r5 = defpackage.cax.LAST_EVENT_ID
            r2 = 3
            r0.j = r2
            java.lang.Object r5 = r4.x(r5, r0)
            if (r5 != r1) goto L6c
            goto L9b
        L6c:
            cax r5 = defpackage.cax.OPT_OUT
            r2 = 4
            r0.j = r2
            java.lang.Object r5 = r4.x(r5, r0)
            if (r5 != r1) goto L78
            goto L9b
        L78:
            cax r5 = defpackage.cax.Events
            r2 = 5
            r0.j = r2
            java.lang.Object r5 = r4.x(r5, r0)
            if (r5 != r1) goto L84
            goto L9b
        L84:
            cax r5 = defpackage.cax.APP_VERSION
            r2 = 6
            r0.j = r2
            java.lang.Object r5 = r4.x(r5, r0)
            if (r5 != r1) goto L90
            goto L9b
        L90:
            cax r5 = defpackage.cax.APP_BUILD
            r2 = 7
            r0.j = r2
            java.lang.Object r4 = r4.x(r5, r0)
            if (r4 != r1) goto L9c
        L9b:
            return r1
        L9c:
            kotlin.Unit r4 = kotlin.Unit.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq50.y(yk6):java.lang.Object");
    }

    public void z(a2j a2jVar) {
        exs exsVar = (exs) this.c;
        w1j w1jVar = (w1j) this.d;
        if (w1jVar != null) {
            w1jVar.a(true);
        }
        if (a2jVar != null) {
            exsVar.execute(new vd(a2jVar, (byte) 15));
        }
        ((ktg) exsVar.d).accept(exsVar.c);
    }

    public /* synthetic */ mq50(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public mq50() {
        this.b = (byte) 2;
        int i2 = vi50.a;
        this.c = new exs(Executors.newSingleThreadExecutor(new ud((byte) 3)), new y060((byte) 12), (byte) 2);
    }

    public mq50(Context context, h150 h150Var) {
        this.b = (byte) 0;
        this.e = new AtomicReference();
        this.c = context;
        this.d = h150Var;
    }

    public /* synthetic */ mq50(byte b) {
        this.b = b;
    }

    public mq50(l91 l91Var, l91 l91Var2, zgj zgjVar) {
        this.b = (byte) 4;
        l91Var.getClass();
        zgjVar.getClass();
        this.c = l91Var;
        this.d = l91Var2;
        this.e = zgjVar;
    }

    public mq50(of8 of8Var, yif yifVar, r110 r110Var) {
        this.b = (byte) 6;
        yifVar.getClass();
        r110Var.getClass();
        this.c = of8Var;
        this.d = yifVar;
        this.e = r110Var;
    }

    public mq50(ofy ofyVar, icp icpVar, dc8 dc8Var) {
        this.b = (byte) 8;
        ofyVar.getClass();
        dc8Var.getClass();
        this.c = ofyVar;
        this.d = icpVar;
        this.e = dc8Var;
    }

    public mq50(yza yzaVar, mpv mpvVar, ofy ofyVar) {
        this.b = (byte) 29;
        mpvVar.getClass();
        yzaVar.getClass();
        ofyVar.getClass();
        this.c = mpvVar;
        this.d = yzaVar;
        this.e = ofyVar;
    }

    public mq50(hz0 hz0Var, to6 to6Var, tb60 tb60Var, i27 i27Var) {
        this.b = (byte) 5;
        this.c = hz0Var;
        this.d = tb60Var;
        this.e = oo3.U(new a9(i27Var.a(), this, (byte) 7), to6Var, i5w.b, fs1.g);
    }

    public mq50(mda mdaVar, yza yzaVar, tfj tfjVar) {
        this.b = (byte) 27;
        mdaVar.getClass();
        yzaVar.getClass();
        tfjVar.getClass();
        this.c = mdaVar;
        this.d = yzaVar;
        this.e = tfjVar;
    }

    public mq50(gaj gajVar, rt60 rt60Var, io6 io6Var) {
        this.b = (byte) 25;
        gajVar.getClass();
        io6Var.getClass();
        this.c = gajVar;
        this.d = rt60Var;
        this.e = io6Var;
    }

    public mq50(Context context, io6 io6Var) {
        this.b = (byte) 9;
        io6Var.getClass();
        this.c = context;
        this.d = io6Var;
        this.e = myh.b(new in3(this, (byte) 3));
    }

    public mq50(ow4 ow4Var, yza yzaVar, ofy ofyVar) {
        this.b = (byte) 10;
        ow4Var.getClass();
        yzaVar.getClass();
        ofyVar.getClass();
        this.c = ow4Var;
        this.d = yzaVar;
        this.e = ofyVar;
    }

    public mq50(wvh wvhVar, hn3 hn3Var, pn3 pn3Var) {
        this.b = (byte) 14;
        wvhVar.getClass();
        this.c = hn3Var;
        this.d = pn3Var;
        this.e = myh.b(new p37(wvhVar, (byte) 1));
    }

    public mq50(hz0 hz0Var, io6 io6Var) {
        this.b = (byte) 15;
        hz0Var.getClass();
        io6Var.getClass();
        this.c = hz0Var;
        this.d = io6Var;
        this.e = al6.J(ln1.f());
    }

    public mq50(fi2 fi2Var, pxm pxmVar) {
        this.b = (byte) 3;
        this.c = fi2Var;
        this.d = pxmVar;
        this.e = fi2Var.e;
    }

    public mq50(vsy vsyVar, hm2 hm2Var, ya30 ya30Var) {
        this.b = HttpConstants.CR;
        vsyVar.getClass();
        hm2Var.getClass();
        ya30Var.getClass();
        this.c = vsyVar;
        this.d = hm2Var;
        this.e = ya30Var;
    }

    public mq50(BigDecimal bigDecimal, Currency currency, Bundle bundle) {
        this.b = (byte) 7;
        currency.getClass();
        this.c = bigDecimal;
        this.d = currency;
        this.e = bundle;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public mq50(String str) {
        this.b = (byte) 1;
        String strConcat = "ExoPlayer:Loader:".concat(str);
        String str2 = va20.a;
        this(new exs(Executors.newSingleThreadExecutor(new pa20(strConcat)), new ktg((byte) 16), (byte) 0));
    }

    public mq50(exs exsVar) {
        this.b = (byte) 1;
        this.c = exsVar;
    }

    public mq50(zna znaVar, tfw tfwVar, koa koaVar) {
        this.b = (byte) 26;
        this.e = znaVar;
        this.d = tfwVar;
        this.c = koaVar;
    }

    public mq50(qo8 qo8Var, tiq tiqVar) {
        this.b = (byte) 24;
        this.e = qo8Var;
        this.c = new HashMap();
        this.d = tiqVar;
    }

    public mq50(p28 p28Var) {
        this.b = (byte) 16;
        this.c = p28Var;
        byte b = 0;
        this.d = new vy7(p28Var, this, 0, b);
        this.e = new vy7(p28Var, this, 1, b);
    }

    public mq50(p28 p28Var, y08 y08Var) {
        this.b = (byte) 17;
        this.c = p28Var;
        this.d = y08Var;
        this.e = new dz7(p28Var, y08Var, (byte) 4);
    }

    public mq50(p28 p28Var, q18 q18Var) {
        this.b = (byte) 20;
        this.c = p28Var;
        this.d = q18Var;
        this.e = new yx7(p28Var, (byte) 7);
    }

    public mq50(p28 p28Var, i550 i550Var, sx5 sx5Var, RecordingShareFragment recordingShareFragment) {
        this.b = (byte) 18;
        this.d = p28Var;
        this.e = i550Var;
        this.c = recordingShareFragment;
    }

    public mq50(p28 p28Var, e28 e28Var, byte b) {
        this.b = b;
        switch (b) {
            case 21:
                this.c = p28Var;
                this.d = e28Var;
                this.e = new g28(p28Var, e28Var, this, (byte) 2);
                break;
            default:
                this.c = e28Var;
                this.d = gdw.a(new rz7(p28Var, e28Var, this, 1, (byte) 2));
                this.e = new rz7(p28Var, e28Var, this, 0, (byte) 2);
                break;
        }
    }
}
