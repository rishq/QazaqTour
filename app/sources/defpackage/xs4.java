package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.os.Looper;
import androidx.camera.core.internal.CameraUseCaseAdapter$CameraException;
import androidx.media3.exoplayer.hls.HlsMediaSource$Factory;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.BasePhotoUploadFragment;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.StartActivity;
import com.qazaqtour.invalid.localmunity.connections.connectionrequestspage.ConnectionRequestsFragment;
import com.qazaqtour.invalid.localmunity.connections.friendsuggestionspage.FriendSuggestionsFragment;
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
import com.qazaqtour.qazaqtour.ui.trail.recordings.TrailDetailsRecordingListFragment;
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
import com.qazaqtour.braze.QazaqTourBrazeMessagingService;
import com.qazaqtour.byot.ui.CustomRouteEditorActivity;
import com.qazaqtour.crop.recording.ui.CropRecordingActivity;
import com.qazaqtour.custom.route.details.ui.CustomRouteDetailsActivity;
import com.qazaqtour.feature.subscription.mgmt.ui.SubscriptionManagementActivity;
import com.qazaqtour.feature.sunset.UpgradeRequiredActivity;
import com.qazaqtour.feature.trip.assistant.ui.TripAssistantActivity;
import com.qazaqtour.growth.plus.upsell.ui.modular.ModularUpsellFragment;
import com.qazaqtour.growth.plus.upsell.ui.modular.ProUpgradeActivity;
import com.qazaqtour.infra.map.area.download.AreaDownloadWorker;
import com.qazaqtour.infra.wear.datalayer.QazaqTourWearableListenerService;
import com.qazaqtour.inspiration.content.ui.InspirationalContentActivity;
import com.qazaqtour.map.data.service.MapLayerDownloadService;
import com.qazaqtour.navigator.liveshare.ui.LiveShareIntroScreen;
import com.qazaqtour.onboarding.ui.education.PlusEducationHubActivity;
import com.qazaqtour.onboarding.ui.welcome.PlusWelcomeActivity;
import com.qazaqtour.onboarding.ui.welcome.PlusWelcomeFragment;
import com.qazaqtour.outdoor.lens.ui.OutdoorLensActivity;
import com.qazaqtour.parks.download.alert.UiAlertParkDownloadStartedSnackbarFragment;
import com.qazaqtour.report.conditions.ui.ReportConditionsActivity;
import com.qazaqtour.shared.custom.route.gallery.ui.CustomRoutePhotoTourActivity;
import com.qazaqtour.shared.offline.ui.smartdownloads.SmartDownloadActivity;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.AppsFlyerLib;
import com.braze.Braze;
import com.facebook.FacebookException;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.reflect.GenericDeclaration;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.b;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xs4 implements AppsFlyerConversionListener, llh, p61, bn9 {
    public static xs4 i;
    public static xs4 k;
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public static final e3o h = new e3o(28);
    public static final Object j = new Object();
    public static final w700 l = new w700(false, false, false, true);

    public xs4(byte b) {
        this.b = b;
        switch (b) {
            case 1:
                this.d = new Object();
                this.c = new HashMap();
                this.e = new HashMap();
                this.f = new ArrayDeque();
                break;
            case 9:
                this.d = new Object();
                this.f = new a92(0);
                this.g = new ygl();
                this.c = new ygl();
                break;
            case 16:
                float f = 1.0f;
                if ((63 & 2) != 0) {
                    f = 0.0f;
                }
                e6x e6xVarO = al6.O(new ll7(0.0f, f, (63 & 4) == 0 ? 1.0f : 0.0f, 0, 0.0f, null));
                this.d = e6xVarO;
                this.e = oo3.s(e6xVarO);
                e6x e6xVarO2 = al6.O(f7w.Hidden);
                this.f = e6xVarO2;
                this.g = e6xVarO2;
                this.c = j740.v(new ku5(e6xVarO2, (byte) 15));
                break;
            default:
                this.d = new Handler(Looper.getMainLooper());
                Set setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
                setNewSetFromMap.getClass();
                this.e = setNewSetFromMap;
                this.f = new LinkedHashSet();
                this.g = new HashSet();
                this.c = new HashMap();
                break;
        }
    }

    public void A(l8i l8iVar) {
        synchronized (this.d) {
            try {
                if (q(l8iVar)) {
                    if (((ArrayDeque) this.f).isEmpty()) {
                        ((ArrayDeque) this.f).push(l8iVar);
                    } else {
                        ly3 ly3Var = (ly3) this.g;
                        if (ly3Var == null || ly3Var.b() != 2) {
                            l8i l8iVar2 = (l8i) ((ArrayDeque) this.f).peek();
                            if (!l8iVar.equals(l8iVar2)) {
                                L(l8iVar2);
                                ((ArrayDeque) this.f).remove(l8iVar);
                                ((ArrayDeque) this.f).push(l8iVar);
                            }
                        }
                    }
                    Q(l8iVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.llh
    public void B(ckl cklVar, Object obj) {
        ((ov9) this.d).B(cklVar, obj);
    }

    public void C(ov2 ov2Var) {
        this.g = ov2Var;
    }

    public void D(String str) {
        this.e = str;
    }

    @Override // defpackage.llh
    public mlh E(ckl cklVar) {
        return ((ov9) this.d).E(cklVar);
    }

    @Override // defpackage.llh
    public llh F(jn4 jn4Var, ckl cklVar) {
        return ((ov9) this.d).F(jn4Var, cklVar);
    }

    public void G(l8i l8iVar) {
        synchronized (this.d) {
            try {
                ((ArrayDeque) this.f).remove(l8iVar);
                L(l8iVar);
                if (!((ArrayDeque) this.f).isEmpty()) {
                    Q((l8i) ((ArrayDeque) this.f).peek());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void H(String str) {
        this.f = str;
    }

    public void I(lsg lsgVar) {
        this.c = lsgVar;
    }

    public void K(String str) {
        this.d = str;
    }

    public void L(l8i l8iVar) {
        synchronized (this.d) {
            try {
                t7i t7iVarK = k(l8iVar);
                if (t7iVarK == null) {
                    return;
                }
                Iterator it = ((Set) ((HashMap) this.e).get(t7iVarK)).iterator();
                while (it.hasNext()) {
                    r7i r7iVar = (r7i) ((HashMap) this.c).get((wt2) it.next());
                    r7iVar.getClass();
                    r7iVar.p();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Object M(boolean z, Continuation continuation) {
        plw plwVar = (plw) this.e;
        plwVar.b.setValue(plwVar, plw.c[0], Boolean.valueOf(z));
        if (z) {
            return Unit.a;
        }
        cmw cmwVar = (cmw) ((slw) this.g);
        Object objK0 = ln1.K0(cmwVar.b, new k3v(cmwVar, null, (byte) 15), (lwx) continuation);
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        if (objK0 != vo6Var) {
            objK0 = Unit.a;
        }
        return objK0 == vo6Var ? objK0 : Unit.a;
    }

    @Override // defpackage.bn9
    public g1s M2(mr4 mr4Var, t4x t4xVar) {
        plw plwVar = (plw) this.e;
        ozq ozqVar = plwVar.a;
        Boolean bool = (Boolean) plwVar.b.getValue(plwVar, plw.c[0]);
        bool.booleanValue();
        ycd ycdVarB = ozqVar.b(qlw.b, bool);
        czj czjVar = (czj) this.d;
        return oo3.U(ut3.f0(ycdVarB, czjVar.a.b(bzj.b, (String) czjVar.b.getValue(czjVar, czj.c[0])), ((zif) ((yif) this.c)).a(afe.b), ((tq1) this.f).a.a(ggc.SmartDownloads), new k95(5, null, (byte) 1)), mr4Var, t4xVar, new zm9(7, (Boolean) null, (Boolean) null));
    }

    public void N(HashSet hashSet) {
        Set setKeySet = hashSet;
        synchronized (this.d) {
            if (hashSet == null) {
                try {
                    setKeySet = ((HashMap) this.c).keySet();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                r7i r7iVar = (r7i) ((HashMap) this.c).get((wt2) it.next());
                if (r7iVar != null) {
                    synchronized (r7iVar.b) {
                        i54 i54Var = r7iVar.d;
                        i54Var.z((ArrayList) i54Var.w());
                        r7iVar.f = null;
                    }
                    G(r7iVar.i());
                }
            }
        }
    }

    public void O(r7i r7iVar) {
        synchronized (this.d) {
            try {
                l8i l8iVarI = r7iVar.i();
                wt2 wt2Var = new wt2(System.identityHashCode(l8iVarI), r7iVar.d.e);
                ((HashMap) this.c).remove(wt2Var);
                HashSet hashSet = new HashSet();
                for (t7i t7iVar : ((HashMap) this.e).keySet()) {
                    if (l8iVarI.equals(t7iVar.c)) {
                        Set set = (Set) ((HashMap) this.e).get(t7iVar);
                        set.remove(wt2Var);
                        if (set.isEmpty()) {
                            hashSet.add(t7iVar.c);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    P((l8i) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void P(l8i l8iVar) {
        synchronized (this.d) {
            try {
                t7i t7iVarK = k(l8iVar);
                if (t7iVarK == null) {
                    return;
                }
                G(l8iVar);
                Iterator it = ((Set) ((HashMap) this.e).get(t7iVarK)).iterator();
                while (it.hasNext()) {
                    ((HashMap) this.c).remove((wt2) it.next());
                }
                ((HashMap) this.e).remove(t7iVarK);
                t7iVarK.c.getLifecycle().c(t7iVarK);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void Q(l8i l8iVar) {
        synchronized (this.d) {
            try {
                Iterator it = ((Set) ((HashMap) this.e).get(k(l8iVar))).iterator();
                while (it.hasNext()) {
                    r7i r7iVar = (r7i) ((HashMap) this.c).get((wt2) it.next());
                    r7iVar.getClass();
                    if (!r7iVar.j().isEmpty()) {
                        r7iVar.q();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(Activity activity) {
        Set set = qp6.a;
        if (set.contains(this)) {
            return;
        }
        try {
            if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                throw new FacebookException("Can't add activity to CodelessMatcher on non-UI thread");
            }
            ((Set) this.e).add(activity);
            ((HashSet) this.g).clear();
            HashSet hashSet = (HashSet) ((HashMap) this.c).get(Integer.valueOf(activity.hashCode()));
            if (hashSet != null) {
                this.g = hashSet;
            }
            if (set.contains(this)) {
                return;
            }
            try {
                if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                    u();
                } else {
                    ((Handler) this.d).post(new a7(this, (byte) 26));
                }
            } catch (Throwable th) {
                qp6.a(this, th);
            }
        } catch (Throwable th2) {
            qp6.a(this, th2);
        }
    }

    public f74 b(lx2 lx2Var, Function0 function0) {
        int i2;
        int i3;
        int i4;
        cls clsVar = new cls();
        clsVar.b = -1;
        synchronized (this.d) {
            Throwable th = (Throwable) this.e;
            if (th != null) {
                lx2Var.b(th);
                return e3o.d;
            }
            a92 a92Var = (a92) this.f;
            do {
                i2 = a92Var.get();
                i3 = i2 + 1;
            } while (!a92Var.compareAndSet(i2, i3));
            boolean z = (134217727 & i3) == 1;
            clsVar.b = (i3 >>> 27) & 15;
            ((ygl) this.g).a(lx2Var);
            if (z) {
                try {
                    function0.invoke();
                } catch (Throwable th2) {
                    synchronized (this.d) {
                        try {
                            if (((Throwable) this.e) == null) {
                                this.e = th2;
                                ygl yglVar = (ygl) this.g;
                                Object[] objArr = yglVar.a;
                                int i5 = yglVar.b;
                                for (int i6 = 0; i6 < i5; i6++) {
                                    ((lx2) objArr[i6]).b(th2);
                                }
                                ((ygl) this.g).d();
                                a92 a92Var2 = (a92) this.f;
                                do {
                                    i4 = a92Var2.get();
                                } while (!a92Var2.compareAndSet(i4, ((((i4 >>> 27) & 15) + 1) & 15) << 27));
                                Unit unit = Unit.a;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            }
            return new unm(new ga(lx2Var, this, clsVar, (byte) 8));
        }
    }

    public void c(r7i r7iVar, ov9 ov9Var, ly3 ly3Var) {
        synchronized (this.d) {
            try {
                oo3.x(!((List) ov9Var.g).isEmpty());
                this.g = ly3Var;
                l8i l8iVarI = r7iVar.i();
                t7i t7iVarK = k(l8iVarI);
                if (t7iVarK == null) {
                    return;
                }
                Set set = (Set) ((HashMap) this.e).get(t7iVarK);
                ly3 ly3Var2 = (ly3) this.g;
                if (ly3Var2 == null || ly3Var2.b() != 2) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        r7i r7iVar2 = (r7i) ((HashMap) this.c).get((wt2) it.next());
                        r7iVar2.getClass();
                        if (!r7iVar2.equals(r7iVar) && !r7iVar2.j().isEmpty()) {
                            synchronized (r7iVar2.b) {
                            }
                            throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner. Please unbind first.");
                        }
                    }
                }
                try {
                    r7iVar.c(ov9Var);
                    if (l8iVarI.getLifecycle().b().isAtLeast(k7i.STARTED)) {
                        A(l8iVarI);
                    }
                } catch (CameraUseCaseAdapter$CameraException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public qt2 d() {
        return new qt2((String) this.d, (String) this.e, (String) this.f, (ov2) this.g, (lsg) this.c);
    }

    public vu2 e() {
        String strConcat = ((bt8) this.d) == null ? " surface" : "";
        if (((List) this.e) == null) {
            strConcat = strConcat.concat(" sharedSurfaces");
        }
        if (((Integer) this.f) == null) {
            strConcat = strConcat.concat(" mirrorMode");
        }
        if (((Integer) this.g) == null) {
            strConcat = strConcat.concat(" surfaceGroupId");
        }
        if (((cx9) this.c) == null) {
            strConcat = strConcat.concat(" dynamicRange");
        }
        if (strConcat.isEmpty()) {
            return new vu2((bt8) this.d, (List) this.e, ((Integer) this.f).intValue(), ((Integer) this.g).intValue(), (cx9) this.c);
        }
        k530.f("Missing required properties:".concat(strConcat));
        return null;
    }

    public r7i f(l8i l8iVar, i54 i54Var) {
        synchronized (this.d) {
            try {
                oo3.w("LifecycleCamera already exists for the given LifecycleOwner and set of cameras", ((HashMap) this.c).get(new wt2(System.identityHashCode(l8iVar), i54Var.e)) == null);
                r7i r7iVar = new r7i(l8iVar, i54Var);
                if (((ArrayList) i54Var.w()).isEmpty()) {
                    r7iVar.p();
                }
                if (l8iVar.getLifecycle().b() == k7i.DESTROYED) {
                    return r7iVar;
                }
                v(r7iVar);
                return r7iVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public qi9 g() {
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
        pl1VarA.g(TrailDetailsRecordingListFragment.class, (e08) this.f);
        pl1VarA.g(SaveToListBottomSheetFragment.class, (e08) this.g);
        return new qi9(pl1VarA.d(true));
    }

    public void h(Function1 function1) {
        int i2;
        synchronized (this.d) {
            try {
                ygl yglVar = (ygl) this.g;
                this.g = (ygl) this.c;
                this.c = yglVar;
                a92 a92Var = (a92) this.f;
                do {
                    i2 = a92Var.get();
                } while (!a92Var.compareAndSet(i2, ((((i2 >>> 27) & 15) + 1) & 15) << 27));
                int i3 = yglVar.b;
                for (int i4 = 0; i4 < i3; i4++) {
                    function1.invoke(yglVar.g(i4));
                }
                yglVar.d();
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object i(long j2, yk6 yk6Var) {
        z700 z700Var;
        pfj pfjVar = pfj.a;
        ofy ofyVar = (ofy) this.c;
        if (yk6Var instanceof z700) {
            z700Var = (z700) yk6Var;
            int i2 = z700Var.j;
            if ((i2 & Level.ALL_INT) != 0) {
                z700Var.j = i2 - Level.ALL_INT;
            } else {
                z700Var = new z700(this, yk6Var);
            }
        } else {
            z700Var = new z700(this, yk6Var);
        }
        Object objA = z700Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = z700Var.j;
        if (i3 == 0) {
            hzg.W(objA);
            ebe ebeVar = (ebe) this.d;
            z700Var.j = 1;
            objA = ebeVar.a(j2, z700Var);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        w700 w700Var = (w700) objA;
        if (!w700Var.a && !w700Var.b && !w700Var.c && !w700Var.d) {
            tfj.h(ofyVar.a(), "TrailGalleryTabsFlow", "getGalleryTabs: No available gallery section, using fallback tabs instead.", null, null, luv.b(pfjVar), 12);
            return l;
        }
        tfj.h(ofyVar.a(), "TrailGalleryTabsFlow", "getGalleryTabs: Gallery sections available: " + w700Var, null, null, luv.b(pfjVar), 12);
        return w700Var;
    }

    public boolean j() {
        return (((a92) this.f).get() & 134217727) > 0;
    }

    public t7i k(l8i l8iVar) {
        synchronized (this.d) {
            try {
                for (t7i t7iVar : ((HashMap) this.e).keySet()) {
                    if (l8iVar.equals(t7iVar.c)) {
                        return t7iVar;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.llh
    public void l() {
        ((ov9) this.e).l();
        ov9 ov9Var = (ov9) this.f;
        ((HashMap) ov9Var.c).put((ckl) this.g, new xg1((hg1) CollectionsKt.x0((ArrayList) this.c)));
    }

    @Override // defpackage.llh
    public void m(ckl cklVar, mn4 mn4Var) {
        ((ov9) this.d).m(cklVar, mn4Var);
    }

    public pen n() {
        Context context = (Context) this.e;
        String string = context.getString(R.string.feed_no_service_null_state_title);
        int i2 = SyslogConstants.LOG_CLOCK;
        return new pen(R.drawable.illustration_denali_tent, string, sh5.p(context, R.string.feed_no_service_null_state_message, string), (String) null, 0.0f, 0.0f, i2);
    }

    /* JADX WARN: Code duplicated, block: B:169:0x0474  */
    /* JADX WARN: Code duplicated, block: B:183:0x04df  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b2  */
    public Object o(sne sneVar, lwx lwxVar) {
        Object objA;
        String str;
        int i2;
        Object fctVar;
        uoy uoyVarE;
        apy apyVar;
        q77 q77Var;
        Pair pair;
        Pair pair2;
        hf1 hf1Var;
        boolean z;
        cpy cpyVarE;
        woy woyVar;
        String str2;
        Double dF;
        Double dF2;
        xs4 xs4Var = this;
        sne sneVar2 = sneVar;
        rne rneVar = sneVar2 instanceof rne ? (rne) sneVar2 : null;
        xs4Var.f = rneVar != null ? rneVar.a : null;
        e6x e6xVar = (e6x) xs4Var.g;
        while (true) {
            Object value = e6xVar.getValue();
            if (sneVar2 == null) {
                break;
            }
            if (!(sneVar2 instanceof rne)) {
                if (!(sneVar2 instanceof qne)) {
                    break;
                }
                objA = mr5.a(((qne) sneVar2).a);
            } else {
                s77 s77Var = (s77) xs4Var.d;
                v2y v2yVar = s77Var.g;
                boolean zIsConnected = ((s0o) xs4Var.e).isConnected();
                d40 d40Var = ((rne) sneVar2).a;
                h40 h40Var = d40Var.b;
                mpd mpdVar = s77Var.e;
                bpy bpyVar = new bpy(mpdVar.u(d40Var) ? R.string.custom_routes_edit_route : R.string.trail_details_button_text_customize_route);
                ArrayList arrayList = new ArrayList();
                vu vuVar = s77Var.c;
                k40 k40Var = d40Var.c;
                apy apyVar2 = null;
                ArrayList arrayList2 = d40Var.j;
                c50 c50Var = d40Var.i;
                c40 c40Var = d40Var.a;
                ArrayList arrayList3 = d40Var.g;
                String strA = vuVar.a(k40Var != null ? k40Var.a : null);
                arrayList.add(new s87(new apy(c40Var.b), new apy(strA == null ? "" : strA), bpyVar, mpdVar.u(d40Var)));
                apy apyVar3 = new apy(CollectionsKt.b0(iz4.j(c50Var != null ? c50Var.d : null, c50Var != null ? c50Var.e : null), ServerSentEventKt.SPACE, null, null, null, 62));
                mpd mpdVar2 = s77Var.b;
                if (c50Var != null) {
                    ri1 ri1Var = ri1.a;
                    Application application = (Application) mpdVar2.c;
                    ri1Var.getClass();
                    str = new oeg(ri1.a(application), d6e.j(c50Var.c, "v3/profile_photos/", "/image"), ieg.c, null, null, false, null, true, false, null, null, null, null, null, null, 65400).p;
                } else {
                    str = null;
                }
                n40 n40Var = d40Var.d;
                String str3 = n40Var.b;
                int i3 = 0;
                if (str3 == null && (str3 = n40Var.a) == null) {
                    uoyVarE = null;
                    i2 = 1;
                } else {
                    try {
                        ect ectVar = gct.c;
                        i2 = 1;
                        try {
                            fctVar = ZonedDateTime.parse(str3).withZoneSameInstant(ZoneId.systemDefault());
                        } catch (Throwable th) {
                            th = th;
                            ect ectVar2 = gct.c;
                            fctVar = new fct(th);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        i2 = 1;
                    }
                    Throwable thB = gct.b(fctVar);
                    if (thB == null) {
                        ZonedDateTime zonedDateTime = (ZonedDateTime) fctVar;
                        String str4 = zonedDateTime.format(s77.h);
                        apy apyVarG = yjx.g(str4, str4);
                        String str5 = zonedDateTime.format(s77.i);
                        str5.getClass();
                        String lowerCase = str5.toLowerCase(Locale.ROOT);
                        apy apyVarG2 = yjx.g(lowerCase, lowerCase);
                        cpy[] cpyVarArr = new cpy[2];
                        cpyVarArr[0] = apyVarG;
                        cpyVarArr[i2] = apyVarG2;
                        uoyVarE = dpy.e(R.string.updated_at_date_and_time, cpyVarArr);
                    } else {
                        tfj.k(s77Var.a.a(), "CustomRouteDetailsContentViewStateFactory", "Error while trying parse date ".concat(str3), thB, null, null, 24);
                        uoyVarE = null;
                    }
                }
                arrayList.add(new t87(apyVar3, str, uoyVarE, mpdVar.u(d40Var)));
                a50 a50Var = d40Var.h;
                t40 t40Var = a50Var.d;
                r40 r40Var = a50Var.b;
                String str6 = c40Var.a;
                if (str6 == null) {
                    apyVar = null;
                } else {
                    if (StringsKt.T(str6)) {
                        str6 = null;
                    }
                    if (str6 != null) {
                        apyVar = new apy(str6);
                    } else {
                        apyVar = null;
                    }
                }
                vok vokVar = (vok) v2yVar.getValue();
                int[] iArr = r77.a;
                int i4 = iArr[vokVar.ordinal()];
                if (i4 == i2) {
                    q77Var = new q77(r40Var != null ? ec10.b(n3l.i(r40Var.a)) : null, t40Var != null ? ec10.c(t40Var.a) : null);
                } else {
                    if (i4 != 2) {
                        k530.a();
                        return null;
                    }
                    q77Var = new q77(r40Var != null ? ec10.b(n3l.j(r40Var.a)) : null, t40Var != null ? ec10.c(n3l.h(t40Var.a)) : null);
                }
                int i5 = iArr[((vok) v2yVar.getValue()).ordinal()];
                if (i5 == 1) {
                    pair = new Pair(new bpy(R.string.distance_kilometers_unit_only_ultra_short), new bpy(R.string.elevation_meters_unit_only_ultra_short));
                } else {
                    if (i5 != 2) {
                        k530.a();
                        return null;
                    }
                    pair = new Pair(new bpy(R.string.distance_miles_unit_only_ultra_short), new bpy(R.string.elevation_feet_unit_only_ultra_short));
                }
                bpy bpyVar2 = (bpy) pair.b;
                bpy bpyVar3 = (bpy) pair.c;
                int i6 = iArr[((vok) v2yVar.getValue()).ordinal()];
                if (i6 == 1) {
                    pair2 = new Pair(new bpy(R.string.stats_graph_type_distance_kilometers), new bpy(R.string.stats_graph_type_elevation_meters));
                } else {
                    if (i6 != 2) {
                        k530.a();
                        return null;
                    }
                    pair2 = new Pair(new bpy(R.string.stats_graph_type_distance_miles), new bpy(R.string.stats_graph_type_elevation_feet));
                }
                bpy bpyVar4 = (bpy) pair2.b;
                bpy bpyVar5 = (bpy) pair2.c;
                v40 v40Var = a50Var.f;
                if (v40Var != null) {
                    String str7 = v40Var.a;
                    String str8 = v40Var.b;
                    double dDoubleValue = (((str8 == null || (dF = b.f(str8)) == null) ? 0.0d : dF.doubleValue()) / 60.0d) + ((str7 == null || (dF2 = b.f(str7)) == null) ? 0.0d : dF2.doubleValue());
                    if (dDoubleValue <= 0.0d) {
                        str2 = "—";
                    } else if (dDoubleValue < 1.0d) {
                        str2 = "<1";
                    } else if (dDoubleValue > 24.0d) {
                        str2 = "24+";
                    } else {
                        if (dDoubleValue > 12.0d) {
                            str2 = "12+";
                        } else {
                            Regex regex = vua.a;
                            str2 = ((int) Math.floor(dDoubleValue)) + "–" + ((int) Math.ceil(dDoubleValue));
                        }
                        hf1Var = new hf1(str2, new ef1(R.string.styled_stat_time_hr_with_space_label));
                    }
                    hf1Var = new hf1(str2, new ef1(R.string.styled_stat_time_hr_with_space_label));
                } else {
                    n77 n77Var = n77Var;
                    h40Var = h40Var;
                    hf1Var = null;
                }
                ArrayList arrayList4 = new ArrayList();
                String str9 = q77Var.a;
                if (str9 != null) {
                    arrayList4.add(new x89(w89.Length, new bpy(R.string.stats_distance), new u89(new apy(str9), bpyVar2, bpyVar4)));
                }
                String str10 = q77Var.b;
                if (str10 != null) {
                    arrayList4.add(new x89(w89.ElevationGain, new bpy(R.string.elevation_gain_label_ultra_short), new u89(new apy(str10), bpyVar3, bpyVar5)));
                }
                if (hf1Var != null) {
                    arrayList4.add(new x89(w89.TimeToComplete, new bpy(R.string.estimated_time_label_short), new s89(hf1Var)));
                }
                s77Var.d.getClass();
                int size = arrayList3.size();
                arrayList4.add(new x89(w89.SegmentCount, new bpy(size == 1 ? R.string.stats_segment : R.string.stats_segments), new u89(dpy.f(String.valueOf(size)), apyVar2, 6)));
                arrayList.add(new p87(apyVar, new i99(isg.c0(arrayList4))));
                arrayList.add(new o87(isg.H(new k87(bpyVar), new m87(), l87.a)));
                h40 h40Var2 = h40Var;
                arrayList.add(new r87(h40Var2));
                if (arrayList3.size() > 1) {
                    ArrayList arrayList5 = arrayList3;
                    ArrayList arrayList6 = new ArrayList(jz4.q(10, arrayList5));
                    Iterator it = arrayList5.iterator();
                    int i7 = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i8 = i7 + 1;
                        if (i7 < 0) {
                            iz4.p();
                            throw null;
                        }
                        p40 p40Var = (p40) next;
                        long j2 = p40Var.i;
                        String str11 = p40Var.d;
                        vbv vbvVar = wbv.Companion;
                        if (str11 == null) {
                            str11 = null;
                        }
                        vbvVar.getClass();
                        wbv wbvVarC = vbv.c(str11);
                        ufx ufxVarE0 = wbvVarC != null ? x9j.e0(wbvVarC) : x9j.e0(vbv.a(i7, null));
                        String str12 = p40Var.h;
                        if (str12 == null) {
                            cpy[] cpyVarArr2 = new cpy[1];
                            cpyVarArr2[i3] = dpy.f(String.valueOf(i8));
                            cpyVarE = dpy.e(R.string.custom_route_segment_label, cpyVarArr2);
                        } else {
                            if (StringsKt.T(str12)) {
                                str12 = null;
                            }
                            if (str12 != null) {
                                cpyVarE = new apy(str12);
                            } else {
                                cpy[] cpyVarArr3 = new cpy[1];
                                cpyVarArr3[i3] = dpy.f(String.valueOf(i8));
                                cpyVarE = dpy.e(R.string.custom_route_segment_label, cpyVarArr3);
                            }
                        }
                        cpy cpyVar = cpyVarE;
                        e40 e40Var = p40Var.e;
                        dgn dgnVar = s77Var.f;
                        hdv hdvVarH = e40Var != null ? dgnVar.h(e40Var.b, e40Var.c, e40Var.d, null, null) : dgnVar.h(0.0d, 0.0d, 0.0d, "0", ((Context) dgnVar.c).getString(R.string.time_hours_unit_only_ultra_short));
                        String str13 = p40Var.a;
                        if (str13 == null) {
                            woyVar = null;
                        } else {
                            if (StringsKt.T(str13)) {
                                str13 = null;
                            }
                            if (str13 != null) {
                                woyVar = new woy(str13);
                            } else {
                                woyVar = null;
                            }
                        }
                        arrayList6.add(new mcv(j2, ufxVarE0, cpyVar, hdvVarH, woyVar, isg.H(new ubv[i3]), false, p40Var.b, (i7 >= arrayList5.size() + (-1) || !p40Var.c) ? gcv.NONE : gcv.LINKED));
                        i7 = i8;
                        arrayList5 = arrayList5;
                        it = it;
                        i3 = 0;
                    }
                    arrayList.add(new q87(isg.c0(arrayList6)));
                }
                if (arrayList2.isEmpty()) {
                    z = false;
                } else {
                    tfg tfgVarO = fti.O(arrayList2);
                    z = false;
                    arrayList.add(new u87(new nv20(tfgVarO, false)));
                }
                sneVar2 = sneVar;
                objA = new n77(h40Var2, isg.c0(arrayList), zIsConnected, z);
            }
            e6x e6xVar2 = e6xVar;
            if (e6xVar2.k(value, objA)) {
                return Unit.a;
            }
            e6xVar = e6xVar2;
            xs4Var = this;
        }
        k530.a();
        return null;
    }

    @Override // com.appsflyer.AppsFlyerConversionListener
    public void onAppOpenAttribution(Map map) {
        tfj.b((tfj) this.g, "AppsFlyerInitializerImpl", fbu.l("onAppOpenAttribution: ", map), null, 12);
    }

    @Override // com.appsflyer.AppsFlyerConversionListener
    public void onAttributionFailure(String str) {
        tfj.b((tfj) this.g, "AppsFlyerInitializerImpl", rr4.l("onAttributionFailure: ", str), null, 12);
    }

    @Override // com.appsflyer.AppsFlyerConversionListener
    public void onConversionDataFail(String str) {
        tfj.b((tfj) this.g, "AppsFlyerInitializerImpl", rr4.l("onConversionDataFail: ", str), null, 12);
    }

    @Override // com.appsflyer.AppsFlyerConversionListener
    public void onConversionDataSuccess(Map map) {
        tfj.b((tfj) this.g, "AppsFlyerInitializerImpl", fbu.l("onConversionDataSuccess: ", map), null, 12);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
    
        if (r0.c(r6, r1) == r8) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        if (r0.a(r1) == r8) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object p(defpackage.f3x r7, defpackage.yk6 r8) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f
            xs4 r0 = (defpackage.xs4) r0
            java.lang.Object r0 = r0.g
            s12 r0 = (defpackage.s12) r0
            boolean r1 = r8 instanceof defpackage.f02
            if (r1 == 0) goto L1b
            r1 = r8
            f02 r1 = (defpackage.f02) r1
            int r2 = r1.j
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L1b
            int r2 = r2 - r3
            r1.j = r2
            goto L20
        L1b:
            f02 r1 = new f02
            r1.<init>(r6, r8)
        L20:
            java.lang.Object r6 = r1.h
            vo6 r8 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r1.j
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3d
            if (r2 == r5) goto L39
            if (r2 != r4) goto L33
            defpackage.hzg.W(r6)
            goto L61
        L33:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L39:
            defpackage.hzg.W(r6)
            goto L62
        L3d:
            defpackage.hzg.W(r6)
            if (r7 == 0) goto L71
            boolean r6 = r7 instanceof defpackage.e3x
            if (r6 == 0) goto L54
            e3x r7 = (defpackage.e3x) r7
            int r6 = r7.a
            float r6 = (float) r6
            r1.j = r5
            java.lang.Object r6 = r0.c(r6, r1)
            if (r6 != r8) goto L62
            goto L60
        L54:
            boolean r6 = r7 instanceof defpackage.c3x
            if (r6 == 0) goto L67
            r1.j = r4
            java.lang.Object r6 = r0.a(r1)
            if (r6 != r8) goto L61
        L60:
            return r8
        L61:
            r5 = 0
        L62:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r5)
            return r6
        L67:
            boolean r6 = r7 instanceof defpackage.d3x
            if (r6 == 0) goto L71
            java.lang.String r6 = "Park map tile download failed"
            defpackage.k530.f(r6)
            return r3
        L71:
            defpackage.k530.a()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xs4.p(f3x, yk6):java.lang.Object");
    }

    public boolean q(l8i l8iVar) {
        synchronized (this.d) {
            try {
                t7i t7iVarK = k(l8iVar);
                if (t7iVarK == null) {
                    return false;
                }
                Iterator it = ((Set) ((HashMap) this.e).get(t7iVarK)).iterator();
                while (it.hasNext()) {
                    r7i r7iVar = (r7i) ((HashMap) this.c).get((wt2) it.next());
                    r7iVar.getClass();
                    if (!r7iVar.j().isEmpty()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r(Context context) {
        tfj tfjVar = (tfj) this.g;
        context.getClass();
        nn3.Companion.getClass();
        if (b0f.k(mn3.a(), nn3.Prod, nn3.QA)) {
            hm2 hm2Var = (hm2) this.e;
            Continuation continuation = null;
            try {
                AppsFlyerLib.getInstance().setOneLinkCustomDomain("invalid.local.inv");
                AppsFlyerLib.getInstance().init(r7v.a, this, context.getApplicationContext());
                HashMap map = new HashMap();
                map.put("customData", Braze.INSTANCE.getInstance(((xk3) ((wk3) this.d)).a).getDeviceId());
                AppsFlyerLib.getInstance().setAdditionalData(map);
                AppsFlyerLib.getInstance().setCustomerUserId(String.valueOf(hm2Var.k.p()));
                AppsFlyerLib.getInstance().start(context.getApplicationContext());
                this.c = AppsFlyerLib.getInstance().getAppsFlyerUID(context.getApplicationContext());
                AppsFlyerLib.getInstance().subscribeForDeepLink((rr1) this.f);
                byte b = 2;
                ced cedVar = new ced((e1s) hm2Var.c.d, new tr1(b, continuation, (byte) 0), b);
                pi9 pi9Var = pi9.a;
                yn8 yn8Var = yn8.b;
                uq50.O(p45.G(cedVar, yn8Var), al6.J(yn8Var));
            } catch (Exception e) {
                tfj.k(tfjVar, "AppsFlyerInitializerImpl", "Unable to start attribution service", e, null, null, 24);
            }
            String str = (String) this.c;
            r01.c = str;
            if (str != null) {
                r01.a.b("AppsFlyerId", str);
            }
            tfj.b(tfjVar, "AppsFlyerInitializerImpl", rr4.l("AppsFlyerId: ", (String) this.c), null, 12);
        }
    }

    public zrx s(int i2) {
        zrx mp8Var;
        HashMap map = (HashMap) this.c;
        zrx zrxVar = (zrx) map.get(Integer.valueOf(i2));
        if (zrxVar != null) {
            return zrxVar;
        }
        final dm8 dm8Var = (dm8) this.f;
        dm8Var.getClass();
        final byte b = 0;
        if (i2 != 0) {
            final byte b2 = 1;
            if (i2 != 1) {
                final byte b3 = 2;
                if (i2 != 2) {
                    final byte b4 = 3;
                    if (i2 == 3) {
                        mp8Var = new mp8(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(zqk.class), b);
                    } else {
                        if (i2 != 4) {
                            k530.l(fbu.f(i2, "Unrecognized contentType: "));
                            return null;
                        }
                        mp8Var = new zrx() { // from class: lp8
                            @Override // defpackage.zrx
                            public final Object get() {
                                byte b5 = b4;
                                a98 a98Var = dm8Var;
                                Object obj = this;
                                switch (b5) {
                                    case 0:
                                        return np8.e((Class) obj, a98Var);
                                    case 1:
                                        return np8.e((Class) obj, a98Var);
                                    case 2:
                                        return np8.e((Class) obj, a98Var);
                                    default:
                                        return new vir(a98Var, (zm8) ((xs4) obj).d);
                                }
                            }
                        };
                    }
                } else {
                    final Class clsAsSubclass = HlsMediaSource$Factory.class.asSubclass(zqk.class);
                    mp8Var = new zrx() { // from class: lp8
                        @Override // defpackage.zrx
                        public final Object get() {
                            byte b5 = b3;
                            a98 a98Var = dm8Var;
                            Object obj = clsAsSubclass;
                            switch (b5) {
                                case 0:
                                    return np8.e((Class) obj, a98Var);
                                case 1:
                                    return np8.e((Class) obj, a98Var);
                                case 2:
                                    return np8.e((Class) obj, a98Var);
                                default:
                                    return new vir(a98Var, (zm8) ((xs4) obj).d);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration genericDeclarationAsSubclass = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(zqk.class);
                mp8Var = new zrx() { // from class: lp8
                    @Override // defpackage.zrx
                    public final Object get() {
                        byte b5 = b2;
                        a98 a98Var = dm8Var;
                        Object obj = genericDeclarationAsSubclass;
                        switch (b5) {
                            case 0:
                                return np8.e((Class) obj, a98Var);
                            case 1:
                                return np8.e((Class) obj, a98Var);
                            case 2:
                                return np8.e((Class) obj, a98Var);
                            default:
                                return new vir(a98Var, (zm8) ((xs4) obj).d);
                        }
                    }
                };
            }
        } else {
            final GenericDeclaration genericDeclarationAsSubclass2 = Class.forName("androidx.media3.exoplayer.dash.DashMediaSource$Factory").asSubclass(zqk.class);
            mp8Var = new zrx() { // from class: lp8
                @Override // defpackage.zrx
                public final Object get() {
                    byte b5 = b;
                    a98 a98Var = dm8Var;
                    Object obj = genericDeclarationAsSubclass2;
                    switch (b5) {
                        case 0:
                            return np8.e((Class) obj, a98Var);
                        case 1:
                            return np8.e((Class) obj, a98Var);
                        case 2:
                            return np8.e((Class) obj, a98Var);
                        default:
                            return new vir(a98Var, (zm8) ((xs4) obj).d);
                    }
                }
            };
        }
        map.put(Integer.valueOf(i2), mp8Var);
        return mp8Var;
    }

    @Override // defpackage.p61
    public void t(Object obj) {
        switch (this.b) {
            case 17:
                RecordingExtendedListActivity recordingExtendedListActivity = (RecordingExtendedListActivity) obj;
                p28 p28Var = (p28) this.e;
                recordingExtendedListActivity.h = (ast) p28Var.n6.get();
                recordingExtendedListActivity.k = (ofy) p28Var.c3.get();
                recordingExtendedListActivity.l = (ConnectivityManager) p28Var.W2.get();
                recordingExtendedListActivity.m = (s0o) p28Var.N3.get();
                recordingExtendedListActivity.n = g();
                break;
            case 18:
                ConnectionRequestsFragment connectionRequestsFragment = (ConnectionRequestsFragment) obj;
                q18 q18Var = (q18) this.e;
                connectionRequestsFragment.b = q18Var.b();
                p28 p28Var2 = (p28) this.d;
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
                pl1VarA.g(q26.class, (k28) this.g);
                connectionRequestsFragment.f = new el20(pl1VarA.d(true));
                connectionRequestsFragment.g = (wic) p28Var2.Ia.get();
                connectionRequestsFragment.h = (b06) ((dor) this.c).get();
                break;
            case 19:
                ConnectionRequestsFragment connectionRequestsFragment2 = (ConnectionRequestsFragment) obj;
                qy7 qy7Var = (qy7) this.e;
                connectionRequestsFragment2.b = qy7Var.b();
                p28 p28Var3 = (p28) this.d;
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
                pl1VarA2.g(q26.class, (k28) this.g);
                connectionRequestsFragment2.f = new el20(pl1VarA2.d(true));
                connectionRequestsFragment2.g = (wic) p28Var3.Ia.get();
                connectionRequestsFragment2.h = (b06) ((dor) this.c).get();
                break;
            case 20:
                FriendSuggestionsFragment friendSuggestionsFragment = (FriendSuggestionsFragment) obj;
                q18 q18Var2 = (q18) this.e;
                friendSuggestionsFragment.b = q18Var2.b();
                p28 p28Var4 = (p28) this.d;
                pl1 pl1VarA3 = xfg.a(11);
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
                pl1VarA3.g(n1e.class, (k28) this.g);
                friendSuggestionsFragment.f = new el20(pl1VarA3.d(true));
                friendSuggestionsFragment.g = (wic) p28Var4.Ia.get();
                friendSuggestionsFragment.h = (b06) ((dor) this.c).get();
                break;
            case 21:
                FriendSuggestionsFragment friendSuggestionsFragment2 = (FriendSuggestionsFragment) obj;
                qy7 qy7Var2 = (qy7) this.e;
                friendSuggestionsFragment2.b = qy7Var2.b();
                p28 p28Var5 = (p28) this.d;
                pl1 pl1VarA4 = xfg.a(12);
                pl1VarA4.g(g5q.class, qy7Var2.L);
                pl1VarA4.g(ihs.class, qy7Var2.O);
                pl1VarA4.g(iet.class, qy7Var2.P);
                pl1VarA4.g(mgt.class, qy7Var2.Q);
                pl1VarA4.g(art.class, qy7Var2.R);
                pl1VarA4.g(net.class, qy7Var2.T);
                pl1VarA4.g(xcp.class, qy7Var2.U);
                pl1VarA4.g(b9y.class, qy7Var2.i1);
                pl1VarA4.g(dms.class, qy7Var2.z1);
                pl1VarA4.g(c55.class, qy7Var2.A1);
                pl1VarA4.g(p5j.class, qy7Var2.F1);
                pl1VarA4.g(n1e.class, (k28) this.g);
                friendSuggestionsFragment2.f = new el20(pl1VarA4.d(true));
                friendSuggestionsFragment2.g = (wic) p28Var5.Ia.get();
                friendSuggestionsFragment2.h = (b06) ((dor) this.c).get();
                break;
            case 22:
                SaveToListBottomSheetFragment saveToListBottomSheetFragment = (SaveToListBottomSheetFragment) obj;
                pl1 pl1VarA5 = xfg.a(11);
                z28 z28Var = (z28) this.f;
                pl1VarA5.g(g5q.class, z28Var.C);
                pl1VarA5.g(ihs.class, z28Var.F);
                pl1VarA5.g(iet.class, z28Var.G);
                pl1VarA5.g(mgt.class, z28Var.H);
                pl1VarA5.g(art.class, z28Var.I);
                pl1VarA5.g(net.class, z28Var.K);
                pl1VarA5.g(xcp.class, z28Var.L);
                pl1VarA5.g(b9y.class, z28Var.R);
                pl1VarA5.g(gw4.class, z28Var.T);
                pl1VarA5.g(b020.class, z28Var.Z);
                pl1VarA5.g(bju.class, (rz7) this.g);
                saveToListBottomSheetFragment.s = new el20(pl1VarA5.d(true));
                p28 p28Var6 = (p28) this.e;
                p28Var6.o2();
                pk5 pk5Var = (pk5) this.d;
                saveToListBottomSheetFragment.v = gzs.b(pk5Var, (mk1) z28Var.H1.get(), gzs.a(pk5Var, (hm2) p28Var6.k3.get(), (mk1) z28Var.H1.get(), (u8h) p28Var6.p4.get()), new w9t(p28Var6.f2(), p28Var6.g2(), z28Var.h()), gzs.h(pk5Var, (o220) p28Var6.da.get(), (p120) p28Var6.h3.get()), (to6) p28Var6.L2.get(), (baw) p28Var6.S8.get());
                saveToListBottomSheetFragment.w = (tfj) p28Var6.D2.get();
                saveToListBottomSheetFragment.x = new xcj((hz0) p28Var6.T2.get(), (byte) 0);
                saveToListBottomSheetFragment.y = (ys00) ((dor) this.c).get();
                break;
            case 23:
                SaveToListBottomSheetFragment saveToListBottomSheetFragment2 = (SaveToListBottomSheetFragment) obj;
                pl1 pl1VarA6 = xfg.a(12);
                qy7 qy7Var3 = (qy7) this.f;
                pl1VarA6.g(g5q.class, qy7Var3.L);
                pl1VarA6.g(ihs.class, qy7Var3.O);
                pl1VarA6.g(iet.class, qy7Var3.P);
                pl1VarA6.g(mgt.class, qy7Var3.Q);
                pl1VarA6.g(art.class, qy7Var3.R);
                pl1VarA6.g(net.class, qy7Var3.T);
                pl1VarA6.g(xcp.class, qy7Var3.U);
                pl1VarA6.g(b9y.class, qy7Var3.i1);
                pl1VarA6.g(dms.class, qy7Var3.z1);
                pl1VarA6.g(c55.class, qy7Var3.A1);
                pl1VarA6.g(p5j.class, qy7Var3.F1);
                pl1VarA6.g(bju.class, (vy7) this.g);
                saveToListBottomSheetFragment2.s = new el20(pl1VarA6.d(true));
                p28 p28Var7 = (p28) this.e;
                p28Var7.o2();
                pk5 pk5Var2 = (pk5) this.d;
                saveToListBottomSheetFragment2.v = gzs.b(pk5Var2, (mk1) qy7Var3.I1.get(), gzs.a(pk5Var2, (hm2) p28Var7.k3.get(), (mk1) qy7Var3.I1.get(), (u8h) p28Var7.p4.get()), new w9t(p28Var7.f2(), p28Var7.g2(), new swf((ti00) p28Var7.r5.get())), gzs.h(pk5Var2, (o220) p28Var7.da.get(), (p120) p28Var7.h3.get()), (to6) p28Var7.L2.get(), (baw) p28Var7.S8.get());
                saveToListBottomSheetFragment2.w = (tfj) p28Var7.D2.get();
                saveToListBottomSheetFragment2.x = new xcj((hz0) p28Var7.T2.get(), (byte) 0);
                saveToListBottomSheetFragment2.y = (ys00) ((dor) this.c).get();
                break;
            case 24:
                SaveToListBottomSheetFragment saveToListBottomSheetFragment3 = (SaveToListBottomSheetFragment) obj;
                pl1 pl1VarA7 = xfg.a(21);
                zz7 zz7Var = (zz7) this.f;
                pl1VarA7.g(g5q.class, zz7Var.y);
                pl1VarA7.g(ihs.class, zz7Var.B);
                pl1VarA7.g(iet.class, zz7Var.C);
                pl1VarA7.g(mgt.class, zz7Var.D);
                pl1VarA7.g(art.class, zz7Var.E);
                pl1VarA7.g(net.class, zz7Var.G);
                pl1VarA7.g(xcp.class, zz7Var.H);
                pl1VarA7.g(b9y.class, zz7Var.N);
                pl1VarA7.g(gyi.class, zz7Var.R);
                pl1VarA7.g(g0k.class, zz7Var.T);
                pl1VarA7.g(dms.class, zz7Var.V);
                pl1VarA7.g(hxf.class, zz7Var.W);
                pl1VarA7.g(f7k.class, zz7Var.i1);
                pl1VarA7.g(vzf.class, zz7Var.B1);
                pl1VarA7.g(q3c.class, zz7Var.R1);
                pl1VarA7.g(gxj.class, zz7Var.Y1);
                pl1VarA7.g(xdo.class, zz7Var.Z1);
                pl1VarA7.g(ekb.class, zz7Var.a2);
                pl1VarA7.g(tmw.class, zz7Var.b2);
                pl1VarA7.g(m230.class, zz7Var.c2);
                pl1VarA7.g(bju.class, (rz7) this.g);
                saveToListBottomSheetFragment3.s = new el20(pl1VarA7.d(true));
                p28 p28Var8 = (p28) this.e;
                p28Var8.o2();
                pk5 pk5Var3 = (pk5) this.d;
                saveToListBottomSheetFragment3.v = gzs.b(pk5Var3, (mk1) zz7Var.m2.get(), gzs.a(pk5Var3, (hm2) p28Var8.k3.get(), (mk1) zz7Var.m2.get(), (u8h) p28Var8.p4.get()), new w9t(p28Var8.f2(), p28Var8.g2(), new swf((ti00) p28Var8.r5.get())), gzs.h(pk5Var3, (o220) p28Var8.da.get(), (p120) p28Var8.h3.get()), (to6) p28Var8.L2.get(), (baw) p28Var8.S8.get());
                saveToListBottomSheetFragment3.w = (tfj) p28Var8.D2.get();
                saveToListBottomSheetFragment3.x = new xcj((hz0) p28Var8.T2.get(), (byte) 0);
                saveToListBottomSheetFragment3.y = (ys00) ((dor) this.c).get();
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                SaveToListBottomSheetFragment saveToListBottomSheetFragment4 = (SaveToListBottomSheetFragment) obj;
                pl1 pl1VarA8 = xfg.a(20);
                y08 y08Var = (y08) this.f;
                pl1VarA8.g(g5q.class, y08Var.F);
                pl1VarA8.g(ihs.class, y08Var.I);
                pl1VarA8.g(iet.class, y08Var.J);
                pl1VarA8.g(mgt.class, y08Var.K);
                pl1VarA8.g(art.class, y08Var.L);
                pl1VarA8.g(net.class, y08Var.N);
                pl1VarA8.g(xcp.class, y08Var.O);
                pl1VarA8.g(b9y.class, y08Var.U);
                pl1VarA8.g(gyi.class, y08Var.Y);
                pl1VarA8.g(g0k.class, y08Var.i1);
                pl1VarA8.g(f7k.class, y08Var.B1);
                pl1VarA8.g(zum.class, y08Var.C1);
                pl1VarA8.g(lg4.class, y08Var.X1);
                pl1VarA8.g(s7f.class, y08Var.a2);
                pl1VarA8.g(gxj.class, y08Var.f2);
                pl1VarA8.g(aum.class, y08Var.J2);
                pl1VarA8.g(blv.class, y08Var.L2);
                pl1VarA8.g(vjv.class, y08Var.M2);
                pl1VarA8.g(nz5.class, y08Var.N2);
                pl1VarA8.g(bju.class, (vy7) this.g);
                saveToListBottomSheetFragment4.s = new el20(pl1VarA8.d(true));
                p28 p28Var9 = (p28) this.e;
                p28Var9.o2();
                pk5 pk5Var4 = (pk5) this.d;
                saveToListBottomSheetFragment4.v = gzs.b(pk5Var4, (mk1) y08Var.d3.get(), gzs.a(pk5Var4, (hm2) p28Var9.k3.get(), (mk1) y08Var.d3.get(), (u8h) p28Var9.p4.get()), new w9t(p28Var9.f2(), p28Var9.g2(), new swf((ti00) p28Var9.r5.get())), gzs.h(pk5Var4, (o220) p28Var9.da.get(), (p120) p28Var9.h3.get()), (to6) p28Var9.L2.get(), (baw) p28Var9.S8.get());
                saveToListBottomSheetFragment4.w = (tfj) p28Var9.D2.get();
                saveToListBottomSheetFragment4.x = new xcj((hz0) p28Var9.T2.get(), (byte) 0);
                saveToListBottomSheetFragment4.y = (ys00) ((dor) this.c).get();
                break;
            default:
                SaveToListBottomSheetFragment saveToListBottomSheetFragment5 = (SaveToListBottomSheetFragment) obj;
                pl1 pl1VarA9 = xfg.a(11);
                q18 q18Var3 = (q18) this.f;
                pl1VarA9.g(g5q.class, q18Var3.P);
                pl1VarA9.g(ihs.class, q18Var3.S);
                pl1VarA9.g(iet.class, q18Var3.T);
                pl1VarA9.g(mgt.class, q18Var3.U);
                pl1VarA9.g(art.class, q18Var3.V);
                pl1VarA9.g(net.class, q18Var3.X);
                pl1VarA9.g(xcp.class, q18Var3.Y);
                pl1VarA9.g(b9y.class, q18Var3.B1);
                pl1VarA9.g(dms.class, q18Var3.D1);
                pl1VarA9.g(mcr.class, q18Var3.E1);
                pl1VarA9.g(bju.class, (vy7) this.g);
                saveToListBottomSheetFragment5.s = new el20(pl1VarA9.d(true));
                p28 p28Var10 = (p28) this.e;
                p28Var10.o2();
                pk5 pk5Var5 = (pk5) this.d;
                saveToListBottomSheetFragment5.v = gzs.b(pk5Var5, (mk1) q18Var3.R1.get(), gzs.a(pk5Var5, (hm2) p28Var10.k3.get(), (mk1) q18Var3.R1.get(), (u8h) p28Var10.p4.get()), new w9t(p28Var10.f2(), p28Var10.g2(), new swf((ti00) p28Var10.r5.get())), gzs.h(pk5Var5, (o220) p28Var10.da.get(), (p120) p28Var10.h3.get()), (to6) p28Var10.L2.get(), (baw) p28Var10.S8.get());
                saveToListBottomSheetFragment5.w = (tfj) p28Var10.D2.get();
                saveToListBottomSheetFragment5.x = new xcj((hz0) p28Var10.T2.get(), (byte) 0);
                saveToListBottomSheetFragment5.y = (ys00) ((dor) this.c).get();
                break;
        }
    }

    public void u() {
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            for (Activity activity : (Set) this.e) {
                if (activity != null) {
                    ((LinkedHashSet) this.f).add(new ws4(ln1.X(activity), (Handler) this.d, (HashSet) this.g, activity.getClass().getSimpleName()));
                }
            }
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }

    public void v(r7i r7iVar) {
        synchronized (this.d) {
            try {
                l8i l8iVarI = r7iVar.i();
                wt2 wt2Var = new wt2(System.identityHashCode(l8iVarI), r7iVar.d.e);
                t7i t7iVarK = k(l8iVarI);
                Set hashSet = t7iVarK != null ? (Set) ((HashMap) this.e).get(t7iVarK) : new HashSet();
                hashSet.add(wt2Var);
                ((HashMap) this.c).put(wt2Var, r7iVar);
                if (t7iVarK == null) {
                    t7i t7iVar = new t7i(l8iVarI, this);
                    ((HashMap) this.e).put(t7iVar, hashSet);
                    l8iVarI.getLifecycle().a(t7iVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.llh
    public void w(ckl cklVar, jn4 jn4Var, ckl cklVar2) {
        ((ov9) this.d).w(cklVar, jn4Var, cklVar2);
    }

    public void x(Activity activity) {
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                throw new FacebookException("Can't remove activity from CodelessMatcher on non-UI thread");
            }
            ((Set) this.e).remove(activity);
            ((LinkedHashSet) this.f).clear();
            ((HashMap) this.c).put(Integer.valueOf(activity.hashCode()), (HashSet) ((HashSet) this.g).clone());
            ((HashSet) this.g).clear();
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00be, code lost:
    
        if (r11 == r1) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d1, code lost:
    
        if (r11 == r1) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e7, code lost:
    
        if (r10.invoke(r3, r0) == r1) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object y(defpackage.yk6 r11) {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xs4.y(yk6):java.lang.Object");
    }

    public void z(f7w f7wVar) {
        e6x e6xVar = (e6x) this.d;
        while (true) {
            Object value = e6xVar.getValue();
            f7w f7wVar2 = f7wVar;
            if (e6xVar.k(value, ll7.a((ll7) value, 0.0f, 0.0f, 0.0f, 0, 0.0f, f7wVar2, 31))) {
                return;
            } else {
                f7wVar = f7wVar2;
            }
        }
    }

    public xs4(ea6 ea6Var, w7i w7iVar, Context context) {
        this.b = (byte) 14;
        ea6Var.getClass();
        context.getClass();
        this.d = ea6Var;
        this.e = context;
        g1s g1sVar = ea6Var.d.d;
        t4x t4xVarA = i5w.a(2);
        byte b = 16;
        qz qzVar = new qz(g1sVar, b);
        c6x c6xVar = g1sVar.b;
        this.f = oo3.U(qzVar, w7iVar, t4xVarA, Integer.valueOf(doy.c(((fa6) c6xVar.getValue()).b)));
        this.g = oo3.U(new qz(g1sVar, (byte) 17), w7iVar, i5w.a(2), Integer.valueOf(doy.c(!((fa6) c6xVar.getValue()).b)));
        this.c = oo3.U(new a9(g1sVar, this, b), w7iVar, i5w.a(2), ((fa6) c6xVar.getValue()).b ? n() : null);
    }

    public xs4(fa faVar, yza yzaVar, vca vcaVar, ofy ofyVar, to6 to6Var) {
        this.b = (byte) 28;
        faVar.getClass();
        yzaVar.getClass();
        vcaVar.getClass();
        ofyVar.getClass();
        to6Var.getClass();
        this.d = faVar;
        this.e = yzaVar;
        this.f = vcaVar;
        this.g = ofyVar;
        this.c = to6Var;
    }

    public xs4(g3x g3xVar, io6 io6Var, xs4 xs4Var, AreaDownloadWorker areaDownloadWorker, ofy ofyVar) {
        this.b = (byte) 5;
        g3xVar.getClass();
        io6Var.getClass();
        this.d = g3xVar;
        this.e = io6Var;
        this.f = xs4Var;
        this.g = areaDownloadWorker;
        this.c = ofyVar;
    }

    public xs4(AreaDownloadWorker areaDownloadWorker, tfj tfjVar, jv1 jv1Var) {
        this.b = (byte) 6;
        tfjVar.getClass();
        this.d = areaDownloadWorker;
        this.e = tfjVar;
        this.f = jv1Var;
        s12 s12Var = new s12();
        s12Var.b = this;
        s12Var.c = uq50.f();
        this.g = s12Var;
        this.c = new uc50(this);
    }

    public xs4(czj czjVar, plw plwVar, tq1 tq1Var, slw slwVar, yif yifVar) {
        this.b = (byte) 29;
        slwVar.getClass();
        yifVar.getClass();
        this.d = czjVar;
        this.e = plwVar;
        this.f = tq1Var;
        this.g = slwVar;
        this.c = yifVar;
    }

    public xs4(ib1 ib1Var, ib1 ib1Var2, jb1 jb1Var, jb1 jb1Var2, ib1 ib1Var3) {
        this.b = (byte) 3;
        this.d = ib1Var;
        this.e = ib1Var2;
        this.f = jb1Var;
        this.g = jb1Var2;
        this.c = ib1Var3;
    }

    public xs4(ebe ebeVar, io6 io6Var, c800 c800Var, z8w z8wVar, ofy ofyVar) {
        this.b = (byte) 2;
        ebeVar.getClass();
        io6Var.getClass();
        c800Var.getClass();
        z8wVar.getClass();
        ofyVar.getClass();
        this.d = ebeVar;
        this.e = io6Var;
        this.f = c800Var;
        this.g = z8wVar;
        this.c = ofyVar;
    }

    public xs4(wk3 wk3Var, hm2 hm2Var, rr1 rr1Var, tfj tfjVar) {
        this.b = (byte) 4;
        this.d = wk3Var;
        this.e = hm2Var;
        this.f = rr1Var;
        this.g = tfjVar;
    }

    public xs4(s77 s77Var, mr5 mr5Var, s0o s0oVar) {
        this.b = (byte) 15;
        s0oVar.getClass();
        this.d = s77Var;
        this.e = s0oVar;
        e6x e6xVarO = al6.O(m77.a);
        this.g = e6xVarO;
        this.c = oo3.s(e6xVarO);
    }

    public xs4(ycd ycdVar, mr4 mr4Var) {
        this.b = (byte) 12;
        ycdVar.getClass();
        byte b = 4;
        this.d = new t040((byte) 4);
        m4w m4wVarB = cn1.b(1, Integer.MAX_VALUE, im3.SUSPEND);
        this.e = m4wVarB;
        Continuation continuation = null;
        this.f = new whx(m4wVarB, new ia(this, continuation, b));
        y1x y1xVarF0 = ln1.f0(mr4Var, null, yo6.LAZY, new le3((Object) ycdVar, (Object) this, continuation, (byte) 5), 1);
        y1xVarF0.m(new w1(this, (byte) 28));
        this.g = y1xVarF0;
        this.c = new cgu(new le3(this, continuation, b));
    }

    public /* synthetic */ xs4(byte b, boolean z) {
        this.b = b;
    }

    public xs4(ov9 ov9Var, ov9 ov9Var2, ckl cklVar, ArrayList arrayList) {
        this.b = (byte) 11;
        this.e = ov9Var;
        this.f = ov9Var2;
        this.g = cklVar;
        this.c = arrayList;
        this.d = ov9Var;
    }

    public xs4(eor eorVar, eor eorVar2, eor eorVar3, z85 z85Var, hn hnVar) {
        this.b = HttpConstants.CR;
        eorVar.getClass();
        eorVar2.getClass();
        eorVar3.getClass();
        z85Var.getClass();
        hnVar.getClass();
        this.d = eorVar;
        this.e = eorVar2;
        this.f = eorVar3;
        this.g = z85Var;
        this.c = hnVar;
    }

    public xs4(nnx nnxVar, apy apyVar, nnx nnxVar2, boolean z, int i2) {
        uoy uoyVarE;
        uoy uoyVarE2;
        this.b = (byte) 10;
        nnxVar.getClass();
        nnxVar2.getClass();
        uoy uoyVarE3 = dpy.e(R.string.retention_discount_headline, apyVar);
        zoy zoyVar = null;
        if (nnxVar2.equals(mnx.INSTANCE)) {
            if (z) {
                uoyVarE = dpy.e(R.string.retention_discount_body_trial_ending_plus, apyVar);
            } else {
                uoyVarE = dpy.e(R.string.retention_discount_body_active_sub_ending_plus, apyVar);
            }
        } else {
            if (!nnxVar2.equals(lnx.INSTANCE)) {
                k530.a();
                throw null;
            }
            if (z) {
                uoyVarE = dpy.e(R.string.retention_discount_body_trial_ending_peak, apyVar);
            } else {
                uoyVarE = dpy.e(R.string.retention_discount_body_active_sub_ending_peak, apyVar);
            }
        }
        zoy zoyVarI = dpy.i(z ? R.plurals.retention_discount_trial_ends_tout : R.plurals.retention_discount_plan_ends_tout, i2, dpy.f(String.valueOf(i2)));
        if (1 <= i2 && i2 < 31) {
            zoyVar = zoyVarI;
        }
        if (nnxVar.Z(nnxVar2) > 0) {
            uoyVarE2 = dpy.e(R.string.retention_discount_cta_downgrade, apyVar);
        } else if (z) {
            uoyVarE2 = dpy.e(R.string.retention_discount_cta_trial_ending, apyVar);
        } else {
            uoyVarE2 = dpy.e(R.string.retention_discount_cta_active_sub_ending, apyVar);
        }
        bpy bpyVar = new bpy(R.string.subscription_retention_discount_claim_discount_click_label);
        this.d = uoyVarE3;
        this.e = uoyVarE;
        this.f = zoyVar;
        this.g = uoyVarE2;
        this.c = bpyVar;
    }

    public xs4(zm8 zm8Var, ir5 ir5Var) {
        this.b = (byte) 27;
        this.d = zm8Var;
        this.g = ir5Var;
        this.c = new HashMap();
        this.e = new HashMap();
    }

    public xs4(p28 p28Var, qy7 qy7Var, pw5 pw5Var) {
        byte b = 21;
        this.b = (byte) 21;
        this.d = p28Var;
        this.e = qy7Var;
        this.f = gdw.a(new k28(p28Var, this, 1, b));
        this.g = new k28(p28Var, this, 0, b);
        this.c = il9.b(new k28(p28Var, this, 2, b));
    }

    public xs4(p28 p28Var, qy7 qy7Var, us5 us5Var) {
        byte b = 19;
        this.b = (byte) 19;
        this.d = p28Var;
        this.e = qy7Var;
        this.f = gdw.a(new k28(p28Var, this, 1, b));
        this.g = new k28(p28Var, this, 0, b);
        this.c = il9.b(new k28(p28Var, this, 2, b));
    }

    public xs4(p28 p28Var, qy7 qy7Var, pk5 pk5Var) {
        this.b = (byte) 23;
        this.e = p28Var;
        this.f = qy7Var;
        this.d = pk5Var;
        byte b = 10;
        this.g = new vy7(p28Var, this, 0, b);
        this.c = gdw.a(new vy7(p28Var, this, 1, b));
    }

    public xs4(p28 p28Var, zz7 zz7Var, pk5 pk5Var) {
        this.b = (byte) 24;
        this.e = p28Var;
        this.f = zz7Var;
        this.d = pk5Var;
        byte b = 6;
        this.g = new rz7(p28Var, zz7Var, this, 0, b);
        this.c = gdw.a(new rz7(p28Var, zz7Var, this, 1, b));
    }

    public xs4(p28 p28Var, y08 y08Var, pk5 pk5Var) {
        this.b = (byte) 25;
        this.e = p28Var;
        this.f = y08Var;
        this.d = pk5Var;
        byte b = 11;
        this.g = new vy7(p28Var, this, 0, b);
        this.c = gdw.a(new vy7(p28Var, this, 1, b));
    }

    public xs4(p28 p28Var, q18 q18Var, us5 us5Var) {
        byte b = 18;
        this.b = (byte) 18;
        this.d = p28Var;
        this.e = q18Var;
        this.f = gdw.a(new k28(p28Var, this, 1, b));
        this.g = new k28(p28Var, this, 0, b);
        this.c = il9.b(new k28(p28Var, this, 2, b));
    }

    public xs4(p28 p28Var, q18 q18Var, pw5 pw5Var) {
        byte b = 20;
        this.b = (byte) 20;
        this.d = p28Var;
        this.e = q18Var;
        this.f = gdw.a(new k28(p28Var, this, 1, b));
        this.g = new k28(p28Var, this, 0, b);
        this.c = il9.b(new k28(p28Var, this, 2, b));
    }

    public xs4(p28 p28Var, q18 q18Var, pk5 pk5Var) {
        this.b = (byte) 26;
        this.e = p28Var;
        this.f = q18Var;
        this.d = pk5Var;
        byte b = 12;
        this.g = new vy7(p28Var, this, 0, b);
        this.c = gdw.a(new vy7(p28Var, this, 1, b));
    }

    public xs4(p28 p28Var, ga6 ga6Var, RecordingExtendedListActivity recordingExtendedListActivity) {
        this.b = (byte) 17;
        this.e = p28Var;
        this.d = recordingExtendedListActivity;
        byte b = 20;
        this.f = new e08(p28Var, this, 0, b);
        this.g = new e08(p28Var, this, 1, b);
        this.c = il9.b(new e08(p28Var, this, 2, b));
    }

    public xs4(p28 p28Var, z28 z28Var, pk5 pk5Var) {
        this.b = (byte) 22;
        this.e = p28Var;
        this.f = z28Var;
        this.d = pk5Var;
        byte b = 3;
        this.g = new rz7(p28Var, z28Var, this, 0, b);
        this.c = gdw.a(new rz7(p28Var, z28Var, this, 1, b));
    }
}
