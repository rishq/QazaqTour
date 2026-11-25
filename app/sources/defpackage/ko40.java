package defpackage;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.media.AudioAttributes;
import android.media.RingtoneManager;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import androidx.core.graphics.drawable.IconCompat;
import androidx.fragment.app.q;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import com.alltrails.alltrails.BasePhotoUploadFragment;
import com.alltrails.alltrails.StartActivity;
import com.alltrails.alltrails.apiclient.IAllTrailsMapCreationService;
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
import com.alltrails.alltrails.ui.contentlist.collablists.invite.InviteInformationModalDialog;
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
import com.alltrails.alltrails.ui.map.util.MapPhotoUploadMenuFragment;
import com.alltrails.alltrails.ui.map.util.mapcontrols.MapControlsFragment;
import com.alltrails.alltrails.ui.memories.ShareMemoriesActivity;
import com.alltrails.alltrails.ui.navigator.NavigatorActivity;
import com.alltrails.alltrails.ui.navigator.listselection.ListSelectionFragment;
import com.alltrails.alltrails.ui.observations.ObservationsActivity;
import com.alltrails.alltrails.ui.parkdownloadeducation.ParkDownloadEducationActivity;
import com.alltrails.alltrails.ui.parks.ParkActivity;
import com.alltrails.alltrails.ui.parks.ParkDetailsActivity;
import com.alltrails.alltrails.ui.passport.StampBookActivity;
import com.alltrails.alltrails.ui.photo.PhotoGalleryActivity;
import com.alltrails.alltrails.ui.photo.TrackDetailsPhotoFragment;
import com.alltrails.alltrails.ui.photo.TrailPhotoEditActivity;
import com.alltrails.alltrails.ui.photo.TrailPhotoEditFragment;
import com.alltrails.alltrails.ui.photo.UserPhotoFragment;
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
import com.alltrails.ar.finder.ui.ArFinderPermissionFragment;
import com.alltrails.braze.AllTrailsBrazeMessagingService;
import com.alltrails.byot.ui.CustomRouteEditorActivity;
import com.alltrails.cmty.collab.lists.ui.decisiondrawer.CollabListDecisionDrawerFragment;
import com.alltrails.crop.recording.ui.CropRecordingActivity;
import com.alltrails.custom.route.details.ui.CustomRouteDetailsActivity;
import com.alltrails.feature.subscription.mgmt.ui.SubscriptionManagementActivity;
import com.alltrails.feature.sunset.UpgradeRequiredActivity;
import com.alltrails.feature.trip.assistant.ui.TripAssistantActivity;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$AlphaAlltrails;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$AlphaMostpaths;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$Invalid;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$Other;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$Production;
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
import com.alltrails.shared.custom.route.gallery.ui.CustomRoutePhotoTourActivity;
import com.alltrails.shared.offline.ui.smartdownloads.SmartDownloadActivity;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessagingService;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.InstrumentedConfig;
import io.netty.handler.codec.http.HttpConstants;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.TimeZone;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ko40 implements vrr, xa3, p61, rvq {
    public static ko40 f;
    public static final kr6 g = new kr6();
    public static final String[] h = {"lookup", "display_name", "mimetype", "data1"};
    public static final String[] i = {"data1", "display_name"};
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;
    public Object e;

    public ko40(String str, List list) {
        this.b = (byte) 21;
        pe8 pe8Var = wc8.a;
        list.getClass();
        pe8Var.getClass();
        this.c = pe8Var;
        this.d = StringsKt.T(str) ? "unknown" : str;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            str2 = StringsKt.T(str2) ? null : str2;
            String strQ = str2 != null ? c.q(str2, ".", "_", false) : null;
            if (strQ != null) {
                arrayList.add(strQ);
            }
        }
        this.e = arrayList;
    }

    public static r1a B(int i2, tfg tfgVar) {
        int i3 = 0;
        int size = 0;
        for (Object obj : tfgVar.b) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                iz4.p();
                throw null;
            }
            tfg tfgVar2 = (tfg) obj;
            int i5 = i2 - size;
            if (i5 <= iz4.i(tfgVar2)) {
                return new r1a(i3, i5);
            }
            size += tfgVar2.b.size();
            i3 = i4;
        }
        return new r1a(tfgVar.size() - 1, iz4.i((List) CollectionsKt.d0(tfgVar)));
    }

    public static String H(String str, String str2) {
        if (str2 == null || StringsKt.T(str2)) {
            return null;
        }
        if (Intrinsics.f(str, "vnd.android.cursor.item/phone_v2")) {
            return "tel:".concat(str2);
        }
        if (Intrinsics.f(str, "vnd.android.cursor.item/email_v2")) {
            return "mailto:".concat(str2);
        }
        return null;
    }

    public static synchronized ko40 K(Context context) {
        try {
            ko40 ko40Var = f;
            if (ko40Var != null) {
                return ko40Var;
            }
            Context applicationContext = context.getApplicationContext();
            xa40.a(applicationContext);
            g470 g470Var = g470.A;
            mp60 mp60VarD = g470Var.g.d();
            mp60VarD.p(applicationContext);
            applicationContext.getClass();
            ko40 ko40Var2 = new ko40(applicationContext, mp60VarD, g470Var.w);
            f = ko40Var2;
            go40 go40Var = (go40) ((rl60) ko40Var2.c).g();
            SharedPreferences sharedPreferences = go40Var.b;
            sharedPreferences.registerOnSharedPreferenceChangeListener(go40Var);
            go40Var.onSharedPreferenceChanged(sharedPreferences, "gad_has_consent_for_cookies");
            qa40 qa40Var = xa40.C0;
            qb40 qb40Var = qb40.d;
            if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                go40Var.onSharedPreferenceChanged(sharedPreferences, "IABTCF_TCString");
            } else {
                go40Var.onSharedPreferenceChanged(sharedPreferences, "IABTCF_PurposeConsents");
            }
            uo40 uo40Var = (uo40) ((rl60) f.e).g();
            if (((Boolean) qb40Var.c.a(xa40.v0)).booleanValue()) {
                HashMap mapI = m170.I((String) qb40Var.c.a(xa40.w0));
                Iterator it = mapI.keySet().iterator();
                while (it.hasNext()) {
                    uo40Var.a((String) it.next());
                }
                so40 so40Var = new so40(uo40Var, mapI);
                synchronized (uo40Var) {
                    uo40Var.b.add(so40Var);
                }
            }
            return f;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static tfg d(tfg tfgVar, n3l n3lVar) {
        oai oaiVar;
        if (n3lVar != null) {
            int iV = ta20.V(n3lVar.a, tfgVar);
            mx8 mx8Var = zfx.a;
            oaiVar = new oai(iV, new rai(jy8.d, py8.d, 1.0f));
        } else {
            oaiVar = null;
        }
        return isg.c0(iz4.k(oaiVar));
    }

    public static final void f() {
        if (((Boolean) new oy5(0, g, kr6.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 24).invoke()).booleanValue()) {
            return;
        }
        String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + CoreConstants.DOT;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public static final void g() {
        if (((Boolean) new oy5(0, g, kr6.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 25).invoke()).booleanValue()) {
            return;
        }
        String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + CoreConstants.DOT;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public static final void h() {
        if (((Boolean) new oy5(0, g, kr6.class, "isNotMainThread", "isNotMainThread()Z", 0, (byte) 26).invoke()).booleanValue()) {
            return;
        }
        String str = "Must not be called on a main thread, was called on " + Thread.currentThread().getName() + CoreConstants.DOT;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public static LinkedHashMap i(ymm ymmVar, tfg tfgVar) {
        List listC;
        ArrayList arrayListR = jz4.r(tfgVar);
        List<xmm> list = ymmVar.a;
        ArrayList arrayList = new ArrayList();
        for (xmm xmmVar : list) {
            int iV = ta20.V(xmmVar.e.b, arrayListR);
            int iV2 = ta20.V(xmmVar.f.b, arrayListR);
            r1a r1aVarB = B(iV, tfgVar);
            int i2 = r1aVarB.b;
            int i3 = r1aVarB.a;
            r1a r1aVarB2 = B(iV2, tfgVar);
            int i4 = r1aVarB2.b;
            int i5 = r1aVarB2.a;
            tmm tmmVar = xmmVar.b;
            if (i3 == i5) {
                listC = a.c(new Pair(Integer.valueOf(i3), new z2a(i2, i4, tb20.N(tmmVar))));
            } else {
                m0a m0aVarN = tb20.N(tmmVar);
                IntRange intRange = new IntRange(i3, i5, 1);
                ArrayList arrayList2 = new ArrayList(jz4.q(10, intRange));
                Iterator it = intRange.iterator();
                while (((oug) it).d) {
                    int iNextInt = ((hug) it).nextInt();
                    arrayList2.add(new Pair(Integer.valueOf(iNextInt), new z2a(iNextInt == i3 ? i2 : 0, iNextInt == i5 ? i4 : iz4.i((List) tfgVar.b.get(iNextInt)), m0aVarN)));
                }
                listC = arrayList2;
            }
            oz4.w(arrayList, listC);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : arrayList) {
            Integer numValueOf = Integer.valueOf(((Number) ((Pair) obj).b).intValue());
            Object arrayList3 = linkedHashMap.get(numValueOf);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList3);
            }
            ((List) arrayList3).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(rjk.a(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            List list2 = (List) entry.getValue();
            ArrayList arrayList4 = new ArrayList(jz4.q(10, list2));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList4.add((z2a) ((Pair) it2.next()).c);
            }
            linkedHashMap2.put(key, new b3a(isg.c0(arrayList4)));
        }
        return linkedHashMap2;
    }

    public static tfg z(List list, n3l n3lVar) {
        Integer numValueOf;
        int iNextIndex;
        if (n3lVar != null) {
            double d = n3lVar.a;
            ListIterator listIterator = list.listIterator(list.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                }
                t2a t2aVar = (t2a) CollectionsKt.firstOrNull(((mai) listIterator.previous()).a);
                if (t2aVar != null && Double.compare(d, t2aVar.a) >= 0) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            if (iNextIndex < 0) {
                iNextIndex = 0;
            }
            numValueOf = Integer.valueOf(iNextIndex);
        } else {
            numValueOf = null;
        }
        boolean z = list.size() > 1;
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        int i2 = 0;
        for (Object obj : list2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                iz4.p();
                throw null;
            }
            mai maiVar = (mai) obj;
            tfg tfgVarC0 = isg.c0(CollectionsKt.s0(z ? a.c(new oai(0, null)) : y9a.b, (numValueOf != null && i2 == numValueOf.intValue()) ? d(maiVar.a, n3lVar) : y9a.b));
            tfg tfgVar = maiVar.a;
            iai iaiVar = maiVar.b;
            tfg tfgVar2 = maiVar.c;
            lai laiVar = maiVar.e;
            tfgVar.getClass();
            tfgVar2.getClass();
            laiVar.getClass();
            arrayList.add(new mai(tfgVar, iaiVar, tfgVar2, tfgVarC0, laiVar));
            i2 = i3;
        }
        return isg.c0(arrayList);
    }

    public void C(nxy nxyVar) {
        this.e = nxyVar;
    }

    public void D(String str) {
        this.c = str;
    }

    public void E(long j) {
        this.d = Long.valueOf(j);
    }

    public void F(Activity activity, u61 u61Var) {
        if (((Boolean) ((v2y) this.e).getValue()).booleanValue()) {
            WeakHashMap weakHashMap = mvd.a;
            va0 va0Var = (va0) this.c;
            y61 y61Var = new y61(2, va0Var, va0.class, "track", "track(Ljava/lang/String;Ljava/util/Map;Lcom/amplitude/core/events/EventOptions;)Lcom/amplitude/core/Amplitude;", 8, (byte) 5);
            zgj zgjVarF = va0Var.f();
            zgjVarF.getClass();
            q qVar = activity instanceof q ? (q) activity : null;
            if (qVar == null) {
                zgjVarF.debug("Activity is not a FragmentActivity");
                return;
            }
            sv2 sv2Var = new sv2(y61Var, zgjVarF, u61Var);
            qVar.getSupportFragmentManager().c0(sv2Var, true);
            WeakHashMap weakHashMap2 = mvd.a;
            Object arrayList = weakHashMap2.get(qVar);
            if (arrayList == null) {
                arrayList = new ArrayList();
                weakHashMap2.put(qVar, arrayList);
            }
            ((List) arrayList).add(sv2Var);
        }
    }

    public void G(Activity activity) {
        if (((Boolean) ((v2y) this.e).getValue()).booleanValue()) {
            WeakHashMap weakHashMap = mvd.a;
            zgj zgjVarF = ((va0) this.c).f();
            zgjVarF.getClass();
            q qVar = activity instanceof q ? (q) activity : null;
            if (qVar == null) {
                zgjVarF.debug("Activity is not a FragmentActivity");
                return;
            }
            List list = (List) mvd.a.remove(qVar);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    qVar.getSupportFragmentManager().q0((sv2) it.next());
                }
            }
        }
    }

    public void I(Activity activity) {
        activity.getClass();
        Intent intent = activity.getIntent();
        if (intent != null) {
            Uri referrer = activity.getReferrer();
            String string = referrer != null ? referrer.toString() : null;
            Uri data = intent.getData();
            if (data != null) {
                String string2 = data.toString();
                string2.getClass();
                va0.r((va0) this.c, "[Amplitude] Deep Link Opened", sjk.e(new Pair("[Amplitude] Link URL", string2), new Pair("[Amplitude] Link Referrer", string)), 4);
            }
        }
    }

    public void J(Activity activity) {
        va0 va0Var = (va0) this.c;
        try {
            va0.r(va0Var, "[Amplitude] Screen Viewed", rjk.b(new Pair("[Amplitude] Screen Name", nn1.y(activity))), 4);
        } catch (Exception e) {
            va0Var.f().error("Failed to track screen viewed event: " + e);
        }
    }

    @Override // defpackage.vrr
    public void M(yqr yqrVar) {
        yqrVar.getClass();
        ea2 ea2Var = (ea2) this.c;
        ea2Var.b.h = null;
        dgn dgnVar = ea2Var.c;
        String strZ = s39.z("Restore_Purchase_Success");
        ws10 ws10Var = ((s9) dgnVar.c).a.k;
        ws10Var.getClass();
        String strValueOf = String.valueOf(ws10Var.p());
        HashMap map = new HashMap();
        String strK = fbu.k("user_id", map, strValueOf, strZ);
        HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
        String str = yqrVar.c;
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put(s39.z("product_id"), str);
        String strZ2 = s39.z(strK);
        HashMap map3 = map2.isEmpty() ? null : new HashMap(map2);
        String str2 = yqrVar.a;
        if (map3 == null) {
            map3 = new HashMap();
        }
        map3.put(s39.z("transaction_id"), str2);
        uq50.e0(new s39(strZ2, map3).V("transaction_date", hyg.d(yqrVar.d, TimeZone.getTimeZone("GMT")).toString()));
        q2j.S("SuccessfulUpgrade");
        ((Function0) this.d).invoke();
    }

    @Override // defpackage.rvq
    public boolean a(Object obj) {
        if (obj instanceof g9c) {
            ((g9c) obj).b().a = true;
        }
        ((h9c) this.d).b(obj);
        return ((tvq) this.e).a(obj);
    }

    @Override // defpackage.rvq
    public Object acquire() {
        Object objAcquire = ((tvq) this.e).acquire();
        if (objAcquire == null) {
            objAcquire = ((f9c) this.c).e();
            if (Log.isLoggable("FactoryPools", 2)) {
                Log.v("FactoryPools", "Created new " + objAcquire.getClass());
            }
        }
        if (objAcquire instanceof g9c) {
            ((g9c) objAcquire).b().a = false;
        }
        return objAcquire;
    }

    @Override // defpackage.xa3
    public void b(db3 db3Var) {
        db3Var.getClass();
        d74 d74Var = (d74) this.c;
        if (d74Var.u()) {
            return;
        }
        int i2 = db3Var.a;
        if (i2 == 0) {
            ((Function1) this.d).invoke(jwo.j(i2, "Billing setup success: ", db3Var.c, " (code: ", ")"));
            ect ectVar = gct.c;
            d74Var.resumeWith(new gct(Unit.a));
        } else {
            Exception exc = new Exception(jwo.j(db3Var.a, "Billing setup failure: ", db3Var.c, " (code ", ")"));
            ect ectVar2 = gct.c;
            d74Var.resumeWith(new gct(new fct(exc)));
        }
    }

    @Override // defpackage.xa3
    public void c() {
        Function1 function1 = (Function1) this.d;
        d74 d74Var = (d74) this.c;
        if (d74Var.u()) {
            return;
        }
        ((Function0) this.e).invoke();
        Exception exc = new Exception("BillingClient disconnected");
        try {
            ect ectVar = gct.c;
            d74Var.resumeWith(new gct(new fct(exc)));
        } catch (IllegalStateException e) {
            function1.invoke("The coroutine is already completed: " + e);
        } finally {
            function1.invoke("BillingClient disconnected");
        }
    }

    public ov2 e() {
        if ("".isEmpty()) {
            return new ov2((String) this.c, ((Long) this.d).longValue(), (nxy) this.e);
        }
        k530.f("Missing required properties:".concat(""));
        return null;
    }

    public qi9 j() {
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
        pl1VarA.g(UserPhotoFragment.class, (vy7) this.d);
        pl1VarA.g(TrackDetailsPhotoFragment.class, (vy7) this.e);
        return new qi9(pl1VarA.d(true));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object k(Uri uri, String str, jwc jwcVar, yk6 yk6Var) {
        sm6 sm6Var;
        if (yk6Var instanceof sm6) {
            sm6Var = (sm6) yk6Var;
            int i2 = sm6Var.j;
            if ((i2 & Level.ALL_INT) != 0) {
                sm6Var.j = i2 - Level.ALL_INT;
            } else {
                sm6Var = new sm6(this, yk6Var);
            }
        } else {
            sm6Var = new sm6(this, yk6Var);
        }
        Object objK0 = sm6Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = sm6Var.j;
        try {
            if (i3 == 0) {
                hzg.W(objK0);
                ect ectVar = gct.c;
                io6 io6Var = (io6) this.e;
                tm6 tm6Var = new tm6(uri, this, str, jwcVar, null);
                sm6Var.j = 1;
                objK0 = ln1.K0(io6Var, tm6Var, sm6Var);
                if (objK0 == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i3 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objK0);
            }
            ect ectVar2 = gct.c;
            return objK0;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            return new fct(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x025c  */
    /* JADX WARN: Code duplicated, block: B:101:0x0279  */
    /* JADX WARN: Code duplicated, block: B:104:0x0287  */
    /* JADX WARN: Code duplicated, block: B:105:0x0295  */
    /* JADX WARN: Code duplicated, block: B:107:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:110:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:111:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:113:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:114:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:116:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:119:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:120:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:123:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:129:0x0312  */
    /* JADX WARN: Code duplicated, block: B:133:0x0321  */
    /* JADX WARN: Code duplicated, block: B:137:0x033a  */
    /* JADX WARN: Code duplicated, block: B:138:0x033c  */
    /* JADX WARN: Code duplicated, block: B:140:0x036a  */
    /* JADX WARN: Code duplicated, block: B:146:0x0399  */
    /* JADX WARN: Code duplicated, block: B:151:0x03af  */
    /* JADX WARN: Code duplicated, block: B:153:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:156:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:159:0x03df  */
    /* JADX WARN: Code duplicated, block: B:160:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:166:0x0407  */
    /* JADX WARN: Code duplicated, block: B:169:0x0415  */
    /* JADX WARN: Code duplicated, block: B:170:0x0417  */
    /* JADX WARN: Code duplicated, block: B:176:0x0441  */
    /* JADX WARN: Code duplicated, block: B:179:0x044f  */
    /* JADX WARN: Code duplicated, block: B:180:0x0451  */
    /* JADX WARN: Code duplicated, block: B:182:0x0457  */
    /* JADX WARN: Code duplicated, block: B:184:0x0470  */
    /* JADX WARN: Code duplicated, block: B:187:0x047c  */
    /* JADX WARN: Code duplicated, block: B:190:0x048d  */
    /* JADX WARN: Code duplicated, block: B:193:0x0497  */
    /* JADX WARN: Code duplicated, block: B:197:0x04af  */
    /* JADX WARN: Code duplicated, block: B:201:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:204:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:207:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:211:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:216:0x051d  */
    /* JADX WARN: Code duplicated, block: B:217:0x0520 A[Catch: ExecutionException -> 0x0534, TimeoutException -> 0x0536, InterruptedException -> 0x053f, TryCatch #8 {InterruptedException -> 0x053f, ExecutionException -> 0x0534, TimeoutException -> 0x0536, blocks: (B:214:0x0504, B:218:0x0528, B:217:0x0520), top: B:243:0x0504 }] */
    /* JADX WARN: Code duplicated, block: B:227:0x056b  */
    /* JADX WARN: Code duplicated, block: B:231:0x037a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x03a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x0504 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0128  */
    /* JADX WARN: Code duplicated, block: B:51:0x012f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0135  */
    /* JADX WARN: Code duplicated, block: B:55:0x0142  */
    /* JADX WARN: Code duplicated, block: B:57:0x0154  */
    /* JADX WARN: Code duplicated, block: B:58:0x015c  */
    /* JADX WARN: Code duplicated, block: B:88:0x021a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0227  */
    /* JADX WARN: Code duplicated, block: B:92:0x0229  */
    /* JADX WARN: Code duplicated, block: B:97:0x0254  */
    /* JADX WARN: Instruction removed from duplicated block: B:182:0x0457, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:211:0x04ee, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v166 */
    /* JADX WARN: Type inference failed for: r0v167 */
    /* JADX WARN: Type inference failed for: r0v168 */
    /* JADX WARN: Type inference failed for: r0v169 */
    /* JADX WARN: Type inference failed for: r0v87 */
    /* JADX WARN: Type inference failed for: r0v88, types: [int] */
    public boolean l() {
        ibg ibgVar;
        Bundle bundle;
        int identifier;
        String strZ;
        Uri defaultUri;
        String strZ2;
        String strZ3;
        Uri uri;
        Intent launchIntentForPackage;
        Bundle bundle2;
        PendingIntent activity;
        PendingIntent broadcast;
        String strZ4;
        Integer numValueOf;
        String strZ5;
        Integer numQ;
        Integer numQ2;
        Integer numQ3;
        Long lW;
        long[] jArrA;
        int[] iArrT;
        boolean zN;
        ?? r0;
        ?? r1;
        Notification notification;
        String strZ6;
        Bitmap bitmap;
        IconCompat iconCompat;
        boolean z;
        int i2;
        int i3;
        int i4;
        int identifier2;
        String string;
        int i5 = 1;
        if (((hpk) this.e).n("gcm.n.noui")) {
            return true;
        }
        FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.d;
        if (!((KeyguardManager) firebaseMessagingService.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            int iMyPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) firebaseMessagingService.getSystemService(ggz.ACTIVITY)).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.pid == iMyPid) {
                        if (runningAppProcessInfo.importance != 100) {
                            break;
                        }
                        return false;
                    }
                }
            }
        }
        String strZ7 = ((hpk) this.e).z("gcm.n.image");
        if (TextUtils.isEmpty(strZ7)) {
            ibgVar = null;
        } else {
            try {
                ibgVar = new ibg(new URL(strZ7));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + strZ7);
                ibgVar = null;
            }
        }
        if (ibgVar != null) {
            ExecutorService executorService = (ExecutorService) this.c;
            hey heyVar = new hey();
            ibgVar.c = executorService.submit(new om8(ibgVar, heyVar, (byte) 25));
            ibgVar.d = heyVar.a;
        }
        FirebaseMessagingService firebaseMessagingService2 = (FirebaseMessagingService) this.d;
        hpk hpkVar = (hpk) this.e;
        AtomicInteger atomicInteger = n45.a;
        try {
            ApplicationInfo applicationInfo = firebaseMessagingService2.getPackageManager().getApplicationInfo(firebaseMessagingService2.getPackageName(), 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                bundle = Bundle.EMPTY;
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("FirebaseMessaging", "Couldn't get own application info: " + e);
        }
        Bundle bundle3 = bundle;
        String strZ8 = hpkVar.z("gcm.n.android_channel_id");
        try {
            if (firebaseMessagingService2.getPackageManager().getApplicationInfo(firebaseMessagingService2.getPackageName(), 0).targetSdkVersion < 26) {
                strZ8 = null;
            } else {
                NotificationManager notificationManager = (NotificationManager) firebaseMessagingService2.getSystemService(NotificationManager.class);
                if (TextUtils.isEmpty(strZ8)) {
                    strZ8 = bundle3.getString("com.google.firebase.messaging.default_notification_channel_id");
                    if (!TextUtils.isEmpty(strZ8)) {
                        Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                    } else if (notificationManager.getNotificationChannel(strZ8) == null) {
                        Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                    }
                    strZ8 = "fcm_fallback_notification_channel";
                    if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                        identifier2 = firebaseMessagingService2.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", firebaseMessagingService2.getPackageName());
                        if (identifier2 == 0) {
                            Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                            string = "Misc";
                        } else {
                            string = firebaseMessagingService2.getString(identifier2);
                        }
                        notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", string, 3));
                    }
                } else if (notificationManager.getNotificationChannel(strZ8) == null) {
                    Log.w("FirebaseMessaging", "Notification Channel requested (" + strZ8 + ") has not been created by the app. Manifest configuration, or default, value will be used.");
                    strZ8 = bundle3.getString("com.google.firebase.messaging.default_notification_channel_id");
                    if (!TextUtils.isEmpty(strZ8)) {
                        Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                    } else if (notificationManager.getNotificationChannel(strZ8) == null) {
                        Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                    }
                    strZ8 = "fcm_fallback_notification_channel";
                    if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                        identifier2 = firebaseMessagingService2.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", firebaseMessagingService2.getPackageName());
                        if (identifier2 == 0) {
                            Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                            string = "Misc";
                        } else {
                            string = firebaseMessagingService2.getString(identifier2);
                        }
                        notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", string, 3));
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused2) {
        }
        AtomicInteger atomicInteger2 = n45.a;
        String packageName = firebaseMessagingService2.getPackageName();
        Resources resources = firebaseMessagingService2.getResources();
        PackageManager packageManager = firebaseMessagingService2.getPackageManager();
        d8n d8nVar = new d8n(firebaseMessagingService2, strZ8);
        String strX = hpkVar.x(resources, packageName, "gcm.n.title");
        if (!TextUtils.isEmpty(strX)) {
            d8nVar.k(strX);
        }
        String strX2 = hpkVar.x(resources, packageName, "gcm.n.body");
        if (!TextUtils.isEmpty(strX2)) {
            d8nVar.j(strX2);
            c8n c8nVar = new c8n();
            c8nVar.a = d8n.e(strX2);
            d8nVar.x(c8nVar);
        }
        String strZ9 = hpkVar.z("gcm.n.icon");
        if (!TextUtils.isEmpty(strZ9)) {
            identifier = resources.getIdentifier(strZ9, "drawable", packageName);
            if (identifier == 0 && (identifier = resources.getIdentifier(strZ9, "mipmap", packageName)) == 0) {
                Log.w("FirebaseMessaging", "Icon resource " + strZ9 + " not found. Notification will use default icon.");
            } else {
                i5 = 1;
            }
            d8nVar.G.icon = identifier;
            strZ = hpkVar.z("gcm.n.sound2");
            if (TextUtils.isEmpty(strZ)) {
                strZ = hpkVar.z("gcm.n.sound");
            }
            if (TextUtils.isEmpty(strZ)) {
                defaultUri = null;
            } else if (!"default".equals(strZ) || resources.getIdentifier(strZ, "raw", packageName) == 0) {
                defaultUri = RingtoneManager.getDefaultUri(2);
            } else {
                defaultUri = Uri.parse("android.resource://" + packageName + "/raw/" + strZ);
            }
            if (defaultUri != null) {
                Notification notification2 = d8nVar.G;
                notification2.sound = defaultUri;
                notification2.audioStreamType = -1;
                notification2.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
            }
            strZ2 = hpkVar.z("gcm.n.click_action");
            if (TextUtils.isEmpty(strZ2)) {
                strZ3 = hpkVar.z("gcm.n.link_android");
                if (TextUtils.isEmpty(strZ3)) {
                    strZ3 = hpkVar.z("gcm.n.link");
                }
                if (TextUtils.isEmpty(strZ3)) {
                    uri = null;
                } else {
                    uri = Uri.parse(strZ3);
                }
                if (uri != null) {
                    launchIntentForPackage = new Intent("android.intent.action.VIEW");
                    launchIntentForPackage.setPackage(packageName);
                    launchIntentForPackage.setData(uri);
                } else {
                    launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
                    if (launchIntentForPackage == null) {
                        Log.w("FirebaseMessaging", "No activity found to launch app");
                    }
                }
            } else {
                launchIntentForPackage = new Intent(strZ2);
                launchIntentForPackage.setPackage(packageName);
                launchIntentForPackage.setFlags(268435456);
            }
            if (launchIntentForPackage == null) {
                activity = null;
            } else {
                launchIntentForPackage.addFlags(67108864);
                Bundle bundle4 = (Bundle) hpkVar.c;
                bundle2 = new Bundle(bundle4);
                for (String str : bundle4.keySet()) {
                    if (str.startsWith("google.c.") || str.startsWith("gcm.n.") || str.startsWith("gcm.notification.")) {
                        bundle2.remove(str);
                    }
                }
                launchIntentForPackage.putExtras(bundle2);
                if (hpkVar.n("google.c.a.e")) {
                    launchIntentForPackage.putExtra("gcm.n.analytics_data", hpkVar.G());
                }
                activity = PendingIntent.getActivity(firebaseMessagingService2, atomicInteger2.incrementAndGet(), launchIntentForPackage, 1140850688);
            }
            d8nVar.h = activity;
            if (hpkVar.n("google.c.a.e")) {
                broadcast = PendingIntent.getBroadcast(firebaseMessagingService2, atomicInteger2.incrementAndGet(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(firebaseMessagingService2.getPackageName()).putExtra("wrapped_intent", new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(hpkVar.G())), 1140850688);
            } else {
                broadcast = null;
            }
            if (broadcast != null) {
                d8nVar.G.deleteIntent = broadcast;
            }
            strZ4 = hpkVar.z("gcm.n.color");
            if (TextUtils.isEmpty(strZ4)) {
                i4 = bundle3.getInt("com.google.firebase.messaging.default_notification_color", 0);
                if (i4 != 0) {
                    numValueOf = Integer.valueOf(firebaseMessagingService2.getColor(i4));
                } else {
                    numValueOf = null;
                }
            } else {
                try {
                    numValueOf = Integer.valueOf(Color.parseColor(strZ4));
                } catch (IllegalArgumentException unused3) {
                    Log.w("FirebaseMessaging", "Color is invalid: " + strZ4 + ". Notification will use default color.");
                    i4 = bundle3.getInt("com.google.firebase.messaging.default_notification_color", 0);
                    if (i4 != 0) {
                        try {
                            numValueOf = Integer.valueOf(firebaseMessagingService2.getColor(i4));
                        } catch (Resources.NotFoundException unused4) {
                            Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
                            numValueOf = null;
                        }
                    } else {
                        numValueOf = null;
                    }
                }
            }
            if (numValueOf != null) {
                d8nVar.x = numValueOf.intValue();
            }
            d8nVar.f(!hpkVar.n("gcm.n.sticky"));
            d8nVar.u = hpkVar.n("gcm.n.local_only");
            strZ5 = hpkVar.z("gcm.n.ticker");
            if (strZ5 != null) {
                d8nVar.y(strZ5);
            }
            numQ = hpkVar.q("gcm.n.notification_priority");
            if (numQ == null) {
                numQ = null;
            } else if (numQ.intValue() >= -2 || numQ.intValue() > 2) {
                Log.w("FirebaseMessaging", "notificationPriority is invalid " + numQ + ". Skipping setting notificationPriority.");
                numQ = null;
            }
            if (numQ != null) {
                d8nVar.k = numQ.intValue();
            }
            numQ2 = hpkVar.q("gcm.n.visibility");
            if (numQ2 == null) {
                numQ2 = null;
            } else if (numQ2.intValue() >= -1 || numQ2.intValue() > i5) {
                Log.w("NotificationParams", "visibility is invalid: " + numQ2 + ". Skipping setting visibility.");
                numQ2 = null;
            }
            if (numQ2 != null) {
                d8nVar.y = numQ2.intValue();
            }
            numQ3 = hpkVar.q("gcm.n.notification_count");
            if (numQ3 != null) {
                numQ3 = null;
            } else if (numQ3.intValue() < 0) {
                Log.w("FirebaseMessaging", "notificationCount is invalid: " + numQ3 + ". Skipping setting notificationCount.");
                numQ3 = null;
            }
            if (numQ3 != null) {
                d8nVar.j = numQ3.intValue();
            }
            lW = hpkVar.w();
            if (lW != null) {
                d8nVar.l = true;
                d8nVar.G.when = lW.longValue();
            }
            jArrA = hpkVar.A();
            if (jArrA != null) {
                d8nVar.G.vibrate = jArrA;
            }
            iArrT = hpkVar.t();
            if (iArrT != null) {
                int i6 = iArrT[0];
                i2 = iArrT[1];
                int i7 = iArrT[2];
                Notification notification3 = d8nVar.G;
                notification3.ledARGB = i6;
                notification3.ledOnMS = i2;
                notification3.ledOffMS = i7;
                if (i2 != 0 || i7 == 0) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
                notification3.flags = i3 | ((-2) & notification3.flags);
            }
            zN = hpkVar.n("gcm.n.default_sound");
            r0 = zN;
            if (hpkVar.n("gcm.n.default_vibrate_timings")) {
                r0 = (zN ? 1 : 0) | 2;
            }
            r1 = r0;
            if (hpkVar.n("gcm.n.default_light_settings")) {
                r1 = (r0 == true ? 1 : 0) | 4;
            }
            notification = d8nVar.G;
            notification.defaults = r1;
            if ((r1 & 4) != 0) {
                notification.flags |= 1;
            }
            strZ6 = hpkVar.z("gcm.n.tag");
            if (TextUtils.isEmpty(strZ6)) {
                strZ6 = "FCM-Notification:" + SystemClock.uptimeMillis();
            }
            String str2 = strZ6;
            if (ibgVar != null) {
                try {
                    w470 w470Var = ibgVar.d;
                    cn1.x(w470Var);
                    bitmap = (Bitmap) Tasks.a(w470Var, 5L, TimeUnit.SECONDS);
                    d8nVar.o(bitmap);
                    b8n b8nVar = new b8n();
                    if (bitmap == null) {
                        iconCompat = null;
                        z = true;
                    } else {
                        z = true;
                        iconCompat = new IconCompat(1);
                        iconCompat.b = bitmap;
                    }
                    b8nVar.a = iconCompat;
                    b8nVar.b = null;
                    b8nVar.c = z;
                    d8nVar.x(b8nVar);
                } catch (InterruptedException unused5) {
                    Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                    ibgVar.close();
                    Thread.currentThread().interrupt();
                } catch (ExecutionException e2) {
                    Log.w("FirebaseMessaging", "Failed to download image: " + e2.getCause());
                } catch (TimeoutException unused6) {
                    Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                    ibgVar.close();
                }
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Showing notification");
            }
            ((NotificationManager) ((FirebaseMessagingService) this.d).getSystemService("notification")).notify(str2, 0, d8nVar.c());
            return true;
        }
        int i8 = bundle3.getInt("com.google.firebase.messaging.default_notification_icon", 0);
        if (i8 == 0) {
            try {
                i8 = packageManager.getApplicationInfo(packageName, 0).icon;
            } catch (PackageManager.NameNotFoundException e3) {
                Log.w("FirebaseMessaging", "Couldn't get own application info: " + e3);
            }
        }
        identifier = i8 != 0 ? i8 : 17301651;
        d8nVar.G.icon = identifier;
        strZ = hpkVar.z("gcm.n.sound2");
        if (TextUtils.isEmpty(strZ)) {
            strZ = hpkVar.z("gcm.n.sound");
        }
        if (TextUtils.isEmpty(strZ)) {
            defaultUri = null;
        } else if ("default".equals(strZ)) {
            defaultUri = RingtoneManager.getDefaultUri(2);
        } else {
            defaultUri = RingtoneManager.getDefaultUri(2);
        }
        if (defaultUri != null) {
            Notification notification4 = d8nVar.G;
            notification4.sound = defaultUri;
            notification4.audioStreamType = -1;
            notification4.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
        }
        strZ2 = hpkVar.z("gcm.n.click_action");
        if (TextUtils.isEmpty(strZ2)) {
            launchIntentForPackage = new Intent(strZ2);
            launchIntentForPackage.setPackage(packageName);
            launchIntentForPackage.setFlags(268435456);
        } else {
            strZ3 = hpkVar.z("gcm.n.link_android");
            if (TextUtils.isEmpty(strZ3)) {
                strZ3 = hpkVar.z("gcm.n.link");
            }
            if (TextUtils.isEmpty(strZ3)) {
                uri = Uri.parse(strZ3);
            } else {
                uri = null;
            }
            if (uri != null) {
                launchIntentForPackage = new Intent("android.intent.action.VIEW");
                launchIntentForPackage.setPackage(packageName);
                launchIntentForPackage.setData(uri);
            } else {
                launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
                if (launchIntentForPackage == null) {
                    Log.w("FirebaseMessaging", "No activity found to launch app");
                }
            }
        }
        if (launchIntentForPackage == null) {
            activity = null;
        } else {
            launchIntentForPackage.addFlags(67108864);
            Bundle bundle5 = (Bundle) hpkVar.c;
            bundle2 = new Bundle(bundle5);
            while (r14.hasNext()) {
                if (str.startsWith("google.c.")) {
                    bundle2.remove(str);
                } else {
                    bundle2.remove(str);
                }
            }
            launchIntentForPackage.putExtras(bundle2);
            if (hpkVar.n("google.c.a.e")) {
                launchIntentForPackage.putExtra("gcm.n.analytics_data", hpkVar.G());
            }
            activity = PendingIntent.getActivity(firebaseMessagingService2, atomicInteger2.incrementAndGet(), launchIntentForPackage, 1140850688);
        }
        d8nVar.h = activity;
        if (hpkVar.n("google.c.a.e")) {
            broadcast = null;
        } else {
            broadcast = PendingIntent.getBroadcast(firebaseMessagingService2, atomicInteger2.incrementAndGet(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(firebaseMessagingService2.getPackageName()).putExtra("wrapped_intent", new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(hpkVar.G())), 1140850688);
        }
        if (broadcast != null) {
            d8nVar.G.deleteIntent = broadcast;
        }
        strZ4 = hpkVar.z("gcm.n.color");
        if (TextUtils.isEmpty(strZ4)) {
            numValueOf = Integer.valueOf(Color.parseColor(strZ4));
        } else {
            i4 = bundle3.getInt("com.google.firebase.messaging.default_notification_color", 0);
            if (i4 != 0) {
                numValueOf = Integer.valueOf(firebaseMessagingService2.getColor(i4));
            } else {
                numValueOf = null;
            }
        }
        if (numValueOf != null) {
            d8nVar.x = numValueOf.intValue();
        }
        d8nVar.f(!hpkVar.n("gcm.n.sticky"));
        d8nVar.u = hpkVar.n("gcm.n.local_only");
        strZ5 = hpkVar.z("gcm.n.ticker");
        if (strZ5 != null) {
            d8nVar.y(strZ5);
        }
        numQ = hpkVar.q("gcm.n.notification_priority");
        if (numQ == null) {
            if (numQ.intValue() >= -2) {
            }
            Log.w("FirebaseMessaging", "notificationPriority is invalid " + numQ + ". Skipping setting notificationPriority.");
            numQ = null;
        } else {
            numQ = null;
        }
        if (numQ != null) {
            d8nVar.k = numQ.intValue();
        }
        numQ2 = hpkVar.q("gcm.n.visibility");
        if (numQ2 == null) {
            if (numQ2.intValue() >= -1) {
            }
            Log.w("NotificationParams", "visibility is invalid: " + numQ2 + ". Skipping setting visibility.");
            numQ2 = null;
        } else {
            numQ2 = null;
        }
        if (numQ2 != null) {
            d8nVar.y = numQ2.intValue();
        }
        numQ3 = hpkVar.q("gcm.n.notification_count");
        if (numQ3 != null) {
            numQ3 = null;
        } else if (numQ3.intValue() < 0) {
            Log.w("FirebaseMessaging", "notificationCount is invalid: " + numQ3 + ". Skipping setting notificationCount.");
            numQ3 = null;
        }
        if (numQ3 != null) {
            d8nVar.j = numQ3.intValue();
        }
        lW = hpkVar.w();
        if (lW != null) {
            d8nVar.l = true;
            d8nVar.G.when = lW.longValue();
        }
        jArrA = hpkVar.A();
        if (jArrA != null) {
            d8nVar.G.vibrate = jArrA;
        }
        iArrT = hpkVar.t();
        if (iArrT != null) {
            int i9 = iArrT[0];
            i2 = iArrT[1];
            int i10 = iArrT[2];
            Notification notification5 = d8nVar.G;
            notification5.ledARGB = i9;
            notification5.ledOnMS = i2;
            notification5.ledOffMS = i10;
            if (i2 != 0) {
                i3 = 0;
            } else {
                i3 = 0;
            }
            notification5.flags = i3 | ((-2) & notification5.flags);
        }
        zN = hpkVar.n("gcm.n.default_sound");
        r0 = zN;
        if (hpkVar.n("gcm.n.default_vibrate_timings")) {
            r0 = (zN ? 1 : 0) | 2;
        }
        r1 = r0;
        if (hpkVar.n("gcm.n.default_light_settings")) {
            r1 = (r0 == true ? 1 : 0) | 4;
        }
        notification = d8nVar.G;
        notification.defaults = r1;
        if ((r1 & 4) != 0) {
            notification.flags |= 1;
        }
        strZ6 = hpkVar.z("gcm.n.tag");
        if (TextUtils.isEmpty(strZ6)) {
            strZ6 = "FCM-Notification:" + SystemClock.uptimeMillis();
        }
        String str3 = strZ6;
        if (ibgVar != null) {
            w470 w470Var2 = ibgVar.d;
            cn1.x(w470Var2);
            bitmap = (Bitmap) Tasks.a(w470Var2, 5L, TimeUnit.SECONDS);
            d8nVar.o(bitmap);
            b8n b8nVar2 = new b8n();
            if (bitmap == null) {
                iconCompat = null;
                z = true;
            } else {
                z = true;
                iconCompat = new IconCompat(1);
                iconCompat.b = bitmap;
            }
            b8nVar2.a = iconCompat;
            b8nVar2.b = null;
            b8nVar2.c = z;
            d8nVar.x(b8nVar2);
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Showing notification");
        }
        ((NotificationManager) ((FirebaseMessagingService) this.d).getSystemService("notification")).notify(str3, 0, d8nVar.c());
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object m(yk6 yk6Var) {
        s1a s1aVar;
        if (yk6Var instanceof s1a) {
            s1aVar = (s1a) yk6Var;
            int i2 = s1aVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                s1aVar.j = i2 - Level.ALL_INT;
            } else {
                s1aVar = new s1a(this, yk6Var);
            }
        } else {
            s1aVar = new s1a(this, yk6Var);
        }
        Object objB = s1aVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = s1aVar.j;
        if (i3 == 0) {
            hzg.W(objB);
            wv wvVar = (wv) this.e;
            s1aVar.j = 1;
            objB = wvVar.a.b(ggc.CustomRouteMultiSegmentStart, s1aVar);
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
        return ((Boolean) objB).booleanValue() ? n1a.h : o1a.i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object n(long j, yk6 yk6Var) {
        urc urcVar;
        Object objA;
        fb20 fb20Var;
        if (yk6Var instanceof urc) {
            urcVar = (urc) yk6Var;
            int i2 = urcVar.k;
            if ((i2 & Level.ALL_INT) != 0) {
                urcVar.k = i2 - Level.ALL_INT;
            } else {
                urcVar = new urc(this, yk6Var);
            }
        } else {
            urcVar = new urc(this, yk6Var);
        }
        Object obj = urcVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = urcVar.k;
        if (i3 == 0) {
            hzg.W(obj);
            fb20 fb20Var2 = fb20.m;
            yza yzaVar = (yza) this.c;
            vrc vrcVar = new vrc(this, j, null);
            wrc wrcVar = new wrc(2, null);
            urcVar.h = fb20Var2;
            urcVar.k = 1;
            objA = yzaVar.a(vrcVar, wrcVar, urcVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
            fb20Var = fb20Var2;
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fb20Var = urcVar.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB != null) {
            tfj.k(((ofy) this.e).a(), "FetchParkPageFromNetworkUseCase", "Error fetching park page data", thB, null, null, 24);
        }
        fb20Var.getClass();
        return fb20.D(objA);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0092, code lost:
    
        if (defpackage.p45.o(r13, defpackage.k6l.SINGLE, r0) == r1) goto L38;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x00b4, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object o(defpackage.h50 r12, defpackage.yk6 r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ko40.o(h50, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004f  */
    public Object p(to6 to6Var, la laVar, yk6 yk6Var) {
        String str;
        ((hm2) ((pxm) this.d).b).b();
        ij2 ij2Var = (ij2) this.c;
        String str2 = laVar.a;
        pg2 pg2Var = laVar.b;
        String str3 = laVar.c;
        String str4 = laVar.d;
        String str5 = laVar.e;
        Double d = laVar.f;
        Double d2 = laVar.g;
        Boolean bool = laVar.h;
        String str6 = laVar.i;
        Boolean bool2 = laVar.j;
        com.alltrails.greylock.infra.environment.a aVarC = ri1.a.c();
        if (Intrinsics.f(aVarC, NetworkEnvironment$AlphaAlltrails.INSTANCE) || Intrinsics.f(aVarC, NetworkEnvironment$AlphaMostpaths.INSTANCE)) {
            str = "1uVTEMqJXNO1ycCqSNk6EYRiPtrme925F7DFntRPfMA";
        } else if (Intrinsics.f(aVarC, NetworkEnvironment$Production.INSTANCE)) {
            str = "UUyjIKRMwm9dKsgSX9dILJo74EfxEEGHjLInD5uOP1Y";
        } else if (aVarC instanceof NetworkEnvironment$Other) {
            str = "1uVTEMqJXNO1ycCqSNk6EYRiPtrme925F7DFntRPfMA";
        } else {
            if (!Intrinsics.f(aVarC, NetworkEnvironment$Invalid.INSTANCE)) {
                k530.a();
                return null;
            }
            str = "";
        }
        Object objA = ij2Var.a(to6Var, new vga.a(str, new vga.a.C0098a(str2, pg2Var.a, str3, str4, str5, d, d2, bool, str6, bool2, pg2Var.b)), yk6Var);
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        if (objA != vo6Var) {
            objA = Unit.a;
        }
        return objA == vo6Var ? objA : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00e7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00fc, code lost:
    
        if (r3 == r6) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r22v1, types: [java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object q(defpackage.p1a r24, defpackage.quq r25, defpackage.yk6 r26) {
        /*
            Method dump skipped, instruction units count: 552
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ko40.q(p1a, quq, yk6):java.lang.Object");
    }

    @Override // defpackage.vrr
    public void r(sqr sqrVar) {
        ea2 ea2Var = (ea2) this.c;
        ea2Var.b.h = null;
        dgn dgnVar = ea2Var.c;
        if (sqrVar instanceof lqr) {
            q2j.S("AccountCollision");
        } else if (sqrVar instanceof nqr) {
            q2j.S("ErrorUpgradingToPro");
        } else if (!(sqrVar instanceof pqr)) {
            if (sqrVar instanceof rqr) {
                String str = ((rqr) sqrVar).b;
                tfj.i(((ofy) dgnVar.d).a(), "RestorePurchaseLogger", "fatal error: ".concat(str), null, 12);
                String strZ = s39.z("RestorePurchaseLoggerFatalError");
                HashMap map = new HashMap();
                r01.d(fbu.k("errorMessage", map, str, strZ), map.isEmpty() ? null : new HashMap(map));
            } else if (sqrVar instanceof qqr) {
                q2j.S("NoNewPurchase");
            }
        }
        ((Function1) this.e).invoke(sqrVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object s(Integer num, yk6 yk6Var) {
        psc pscVar;
        if (yk6Var instanceof psc) {
            pscVar = (psc) yk6Var;
            int i2 = pscVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                pscVar.j = i2 - Level.ALL_INT;
            } else {
                pscVar = new psc(this, yk6Var);
            }
        } else {
            pscVar = new psc(this, yk6Var);
        }
        Object objA = pscVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = pscVar.j;
        msc mscVar = msc.a;
        if (i3 == 0) {
            hzg.W(objA);
            if (((aa) this.e).a()) {
                i4s i4sVar = (i4s) this.c;
                pscVar.j = 1;
                objA = i4sVar.a(num, pscVar);
                if (objA == vo6Var) {
                    return vo6Var;
                }
            }
            return mscVar;
        }
        if (i3 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objA);
        g4s g4sVar = (g4s) objA;
        if (g4sVar instanceof f4s) {
            p4s p4sVar = ((f4s) g4sVar).a;
            boolean zIsEmpty = p4sVar.b.isEmpty();
            String str = p4sVar.a;
            return zIsEmpty ? new lsc(str) : new nsc(str, p4sVar.b);
        }
        if (g4sVar instanceof d4s) {
            tfj.h((tfj) this.d, "FetchRecentTrailsUseCaseImpl", "Failed to fetch recent trails", ((d4s) g4sVar).a, null, null, 24);
            return mscVar;
        }
        if (!Intrinsics.f(g4sVar, e4s.a)) {
            k530.a();
            return null;
        }
        return mscVar;
    }

    @Override // defpackage.p61
    public void t(Object obj) {
        switch (this.b) {
            case 14:
                ArFinderPermissionFragment arFinderPermissionFragment = (ArFinderPermissionFragment) obj;
                j18 j18Var = (j18) this.d;
                dagger.android.support.a.a(arFinderPermissionFragment, j18Var.d());
                pl1 pl1VarA = xfg.a(16);
                pl1VarA.g(g5q.class, j18Var.k);
                pl1VarA.g(ihs.class, j18Var.n);
                pl1VarA.g(iet.class, j18Var.o);
                pl1VarA.g(mgt.class, j18Var.p);
                pl1VarA.g(art.class, j18Var.q);
                pl1VarA.g(net.class, j18Var.s);
                pl1VarA.g(xcp.class, j18Var.t);
                pl1VarA.g(b9y.class, j18Var.z);
                pl1VarA.g(htn.class, j18Var.H);
                pl1VarA.g(ky1.class, j18Var.W);
                pl1VarA.g(emn.class, j18Var.Z);
                pl1VarA.g(wpn.class, j18Var.i1);
                pl1VarA.g(jrn.class, j18Var.y1);
                pl1VarA.g(geo.class, j18Var.z1);
                pl1VarA.g(cph.class, j18Var.A1);
                pl1VarA.g(cv1.class, (yx7) this.e);
                arFinderPermissionFragment.viewModelFactory = new el20(pl1VarA.d(true));
                arFinderPermissionFragment.telemetry = (ofy) ((p28) this.c).c3.get();
                break;
            case 15:
                ListSelectionFragment listSelectionFragment = (ListSelectionFragment) obj;
                pl1 pl1VarA2 = xfg.a(20);
                y08 y08Var = (y08) this.d;
                pl1VarA2.g(g5q.class, y08Var.F);
                pl1VarA2.g(ihs.class, y08Var.I);
                pl1VarA2.g(iet.class, y08Var.J);
                pl1VarA2.g(mgt.class, y08Var.K);
                pl1VarA2.g(art.class, y08Var.L);
                pl1VarA2.g(net.class, y08Var.N);
                pl1VarA2.g(xcp.class, y08Var.O);
                pl1VarA2.g(b9y.class, y08Var.U);
                pl1VarA2.g(gyi.class, y08Var.Y);
                pl1VarA2.g(g0k.class, y08Var.i1);
                pl1VarA2.g(f7k.class, y08Var.B1);
                pl1VarA2.g(zum.class, y08Var.C1);
                pl1VarA2.g(lg4.class, y08Var.X1);
                pl1VarA2.g(s7f.class, y08Var.a2);
                pl1VarA2.g(gxj.class, y08Var.f2);
                pl1VarA2.g(aum.class, y08Var.J2);
                pl1VarA2.g(blv.class, y08Var.L2);
                pl1VarA2.g(vjv.class, y08Var.M2);
                pl1VarA2.g(nz5.class, y08Var.N2);
                pl1VarA2.g(eni.class, (dz7) this.e);
                listSelectionFragment.b = new el20(pl1VarA2.d(true));
                p28 p28Var = (p28) this.c;
                listSelectionFragment.c = (hm2) p28Var.U2.get();
                listSelectionFragment.d = (ene) p28Var.u4.get();
                break;
            case 16:
                PhotoGalleryActivity photoGalleryActivity = (PhotoGalleryActivity) obj;
                p28 p28Var2 = (p28) this.c;
                photoGalleryActivity.h = (ast) p28Var2.n6.get();
                photoGalleryActivity.k = (ofy) p28Var2.c3.get();
                photoGalleryActivity.l = (ConnectivityManager) p28Var2.W2.get();
                photoGalleryActivity.m = (s0o) p28Var2.N3.get();
                photoGalleryActivity.n = j();
                break;
            case 17:
                SavedAreasFragment savedAreasFragment = (SavedAreasFragment) obj;
                e28 e28Var = (e28) this.d;
                dagger.android.support.a.a(savedAreasFragment, e28Var.f());
                pl1 pl1VarA3 = xfg.a(16);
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
                pl1VarA3.g(uku.class, (g28) this.e);
                savedAreasFragment.viewModelFactory = new el20(pl1VarA3.d(true));
                savedAreasFragment.telemetry = (ofy) ((p28) this.c).c3.get();
                savedAreasFragment.c = (gku) e28Var.f2.get();
                savedAreasFragment.d = (j4y) e28Var.Q1.get();
                break;
            case 18:
                TrackRecorderService trackRecorderService = (TrackRecorderService) obj;
                p28 p28Var3 = (p28) this.c;
                trackRecorderService.f = (g0r) p28Var3.A2.get();
                trackRecorderService.g = p28Var3.P1();
                trackRecorderService.h = (qim) p28Var3.rc.get();
                trackRecorderService.i = (t28) ((dor) this.d).get();
                trackRecorderService.j = (u28) ((dor) this.e).get();
                trackRecorderService.k = (yif) p28Var3.y7.get();
                Context context = p28Var3.c.b;
                hn hnVar = (hn) p28Var3.P6.get();
                n030 n030VarL = p28Var3.L();
                io6 io6Var = (io6) p28Var3.l3.get();
                x7s x7sVar = (x7s) p28Var3.hc.get();
                euw euwVar = new euw((io6) p28Var3.l3.get(), (x7s) p28Var3.hc.get(), p28Var3.J1(), (wpq) p28Var3.Q4.get());
                io6Var.getClass();
                x7sVar.getClass();
                tnt tntVar = new tnt();
                tntVar.b = io6Var;
                tntVar.c = x7sVar;
                tntVar.d = euwVar;
                trackRecorderService.l = new sd10(context, hnVar, n030VarL, tntVar, new mlq((hz0) p28Var3.T2.get()));
                trackRecorderService.m = (tfj) p28Var3.D2.get();
                trackRecorderService.n = (qaj) p28Var3.T6.get();
                trackRecorderService.o = new euw((qdz) p28Var3.R7.get(), p28Var3.P1(), (ofy) p28Var3.c3.get(), (io6) p28Var3.M2.get());
                trackRecorderService.p = new mum((ozq) p28Var3.u3.get());
                trackRecorderService.q = (xzn) p28Var3.pc.get();
                trackRecorderService.r = (pcz) p28Var3.Q7.get();
                trackRecorderService.s = (io6) p28Var3.l3.get();
                break;
            case 19:
                InviteInformationModalDialog inviteInformationModalDialog = (InviteInformationModalDialog) obj;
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
                inviteInformationModalDialog.s = new el20(pl1VarA4.d(true));
                inviteInformationModalDialog.t = new xcj((hz0) ((p28) this.c).T2.get(), (byte) 0);
                break;
            default:
                pl1 pl1VarA5 = xfg.a(16);
                e28 e28Var3 = (e28) this.d;
                pl1VarA5.g(g5q.class, e28Var3.H);
                pl1VarA5.g(ihs.class, e28Var3.K);
                pl1VarA5.g(iet.class, e28Var3.L);
                pl1VarA5.g(mgt.class, e28Var3.M);
                pl1VarA5.g(art.class, e28Var3.N);
                pl1VarA5.g(net.class, e28Var3.P);
                pl1VarA5.g(xcp.class, e28Var3.Q);
                pl1VarA5.g(b9y.class, e28Var3.W);
                pl1VarA5.g(btu.class, e28Var3.X);
                pl1VarA5.g(imi.class, e28Var3.E1);
                pl1VarA5.g(usf.class, e28Var3.I1);
                pl1VarA5.g(osu.class, e28Var3.K1);
                pl1VarA5.g(epu.class, e28Var3.L1);
                pl1VarA5.g(dms.class, e28Var3.N1);
                pl1VarA5.g(fs6.class, e28Var3.O1);
                pl1VarA5.g(bw4.class, (g28) this.e);
                ((CollabListDecisionDrawerFragment) obj).r = new el20(pl1VarA5.d(true));
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object u(String str, yk6 yk6Var) {
        xrc xrcVar;
        Object obj;
        fb20 fb20Var;
        if (yk6Var instanceof xrc) {
            xrcVar = (xrc) yk6Var;
            int i2 = xrcVar.k;
            if ((i2 & Level.ALL_INT) != 0) {
                xrcVar.k = i2 - Level.ALL_INT;
            } else {
                xrcVar = new xrc(this, yk6Var);
            }
        } else {
            xrcVar = new xrc(this, yk6Var);
        }
        Object obj2 = xrcVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = xrcVar.k;
        if (i3 == 0) {
            hzg.W(obj2);
            fb20 fb20Var2 = fb20.m;
            yza yzaVar = (yza) this.c;
            yrc yrcVar = new yrc(this, str, null);
            zrc zrcVar = new zrc(2, null);
            xrcVar.h = fb20Var2;
            xrcVar.k = 1;
            Object objA = yzaVar.a(yrcVar, zrcVar, xrcVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
            obj = objA;
            fb20Var = fb20Var2;
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fb20Var = xrcVar.h;
            hzg.W(obj2);
            obj = ((gct) obj2).b;
        }
        Throwable thB = gct.b(obj);
        if (thB != null) {
            tfj.k(((ofy) this.e).a(), "FetchParkPageFromNetworkUseCase", "Error fetching park page data by slug", thB, null, null, 24);
        }
        fb20Var.getClass();
        return fb20.D(obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a5, code lost:
    
        if (r12 == r2) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object x(android.graphics.Bitmap r9, android.graphics.Bitmap r10, java.io.File r11, defpackage.yk6 r12) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ko40.x(android.graphics.Bitmap, android.graphics.Bitmap, java.io.File, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object y(p1a p1aVar, n3l n3lVar, yk6 yk6Var) {
        t1a t1aVar;
        ko40 ko40Var;
        n3l n3lVar2;
        if (yk6Var instanceof t1a) {
            t1aVar = (t1a) yk6Var;
            int i2 = t1aVar.l;
            if ((i2 & Level.ALL_INT) != 0) {
                t1aVar.l = i2 - Level.ALL_INT;
            } else {
                t1aVar = new t1a(this, yk6Var);
            }
        } else {
            t1aVar = new t1a(this, yk6Var);
        }
        Object objM = t1aVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = t1aVar.l;
        if (i3 == 0) {
            hzg.W(objM);
            if (p1aVar != null) {
                if (p1aVar instanceof n1a) {
                    n1a n1aVar = (n1a) p1aVar;
                    return n1a.e(n1aVar, null, n3lVar, z(n1aVar.c, n3lVar), 1);
                }
                if (p1aVar instanceof o1a) {
                    o1a o1aVar = (o1a) p1aVar;
                    return o1a.e(o1aVar, null, n3lVar, null, null, d(o1aVar.c, n3lVar), 13);
                }
                if (p1aVar instanceof m1a) {
                    t1aVar.h = n3lVar;
                    t1aVar.i = this;
                    t1aVar.l = 1;
                    objM = m(t1aVar);
                    if (objM != vo6Var) {
                        ko40Var = this;
                        n3lVar2 = n3lVar;
                    }
                }
            }
            k530.a();
            return null;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                hzg.W(objM);
                return objM;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ko40Var = t1aVar.i;
        n3lVar2 = t1aVar.h;
        hzg.W(objM);
        t1aVar.h = null;
        t1aVar.i = null;
        t1aVar.l = 2;
        Object objY = ko40Var.y((p1a) objM, n3lVar2, t1aVar);
        return objY == vo6Var ? vo6Var : objY;
    }

    public ko40(Context context, mp60 mp60Var, qo40 qo40Var) {
        this.b = (byte) 0;
        tl60 tl60VarA = tl60.a(context);
        tl60 tl60VarA2 = tl60.a(mp60Var);
        this.c = rl60.b(new ho40(tl60VarA, tl60VarA2, (byte) 0));
        tl60 tl60VarA3 = tl60.a(vl8.a);
        byte b = 1;
        rl60 rl60VarB = rl60.b(new bi40((wl60) tl60VarA3, (wl60) tl60VarA2, (wl60) tl60.a(qo40Var), b));
        this.d = rl60VarB;
        this.e = rl60.b(new ho40(tl60VarA, new jo40(rl60VarB, tl60VarA3), b));
    }

    public /* synthetic */ ko40(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public ko40(i4s i4sVar, tfj tfjVar, aa aaVar) {
        this.b = (byte) 28;
        tfjVar.getClass();
        this.c = i4sVar;
        this.d = tfjVar;
        this.e = aaVar;
    }

    public ko40(yza yzaVar, mpv mpvVar, ofy ofyVar) {
        this.b = (byte) 27;
        yzaVar.getClass();
        mpvVar.getClass();
        ofyVar.getClass();
        this.c = yzaVar;
        this.d = mpvVar;
        this.e = ofyVar;
    }

    public ko40(MenuItem menuItem) {
        this.b = (byte) 12;
        this.c = menuItem;
        View actionView = menuItem.getActionView();
        actionView.getClass();
        Continuation continuation = null;
        this.d = a930.p(new qs00((SearchView) actionView, continuation, (byte) 28));
        this.e = a930.p(new l26(this, continuation, (byte) 5));
    }

    public ko40(xp30 xp30Var, InstrumentedConfig instrumentedConfig, mys mysVar) {
        this.b = (byte) 5;
        xp30Var.getClass();
        instrumentedConfig.getClass();
        this.c = xp30Var;
        this.d = instrumentedConfig.getEnabledFeatures();
        this.e = mysVar != null ? mysVar.m : null;
    }

    public ko40(IAllTrailsMapCreationService iAllTrailsMapCreationService, sfk sfkVar, tfj tfjVar) {
        this.b = (byte) 23;
        iAllTrailsMapCreationService.getClass();
        sfkVar.getClass();
        tfjVar.getClass();
        this.c = iAllTrailsMapCreationService;
        this.d = sfkVar;
        this.e = tfjVar;
    }

    public ko40(va0 va0Var) {
        this.b = (byte) 22;
        va0Var.getClass();
        this.c = va0Var;
        this.d = myh.b(new nm8(this, (byte) 1));
        this.e = myh.b(new nm8(this, (byte) 0));
    }

    public ko40(Context context, ft3 ft3Var, io6 io6Var) {
        this.b = HttpConstants.CR;
        context.getClass();
        ft3Var.getClass();
        io6Var.getClass();
        this.c = context;
        this.d = ft3Var;
        this.e = io6Var;
    }

    public ko40(Context context, s9 s9Var, io6 io6Var) {
        this.b = (byte) 2;
        s9Var.getClass();
        io6Var.getClass();
        this.c = s9Var;
        this.d = io6Var;
        this.e = context.getContentResolver();
    }

    public ko40(ExecutorService executorService, ExecutorService executorService2) {
        this.b = (byte) 1;
        executorService.getClass();
        executorService2.getClass();
        this.c = new jr6(executorService);
        this.d = new jr6(executorService);
        Tasks.d(null);
        this.e = new jr6(executorService2);
    }

    public ko40(n030 n030Var, w2a w2aVar, wv wvVar) {
        this.b = (byte) 25;
        w2aVar.getClass();
        this.c = n030Var;
        this.d = w2aVar;
        this.e = wvVar;
    }

    public ko40(FirebaseMessagingService firebaseMessagingService, hpk hpkVar, ExecutorService executorService) {
        this.b = (byte) 24;
        this.c = executorService;
        this.d = firebaseMessagingService;
        this.e = hpkVar;
    }

    public ko40(jwa jwaVar) {
        this.b = (byte) 11;
        this.c = null;
        this.d = null;
        this.e = jwaVar;
    }

    public ko40(tvq tvqVar, f9c f9cVar, h9c h9cVar) {
        this.b = (byte) 26;
        this.e = tvqVar;
        this.c = f9cVar;
        this.d = h9cVar;
    }

    public ko40(th2 th2Var, pxm pxmVar) {
        this.b = (byte) 3;
        this.c = th2Var;
        this.d = pxmVar;
        this.e = th2Var.e;
    }

    public ko40(ij2 ij2Var, pxm pxmVar) {
        this.b = (byte) 4;
        this.c = ij2Var;
        this.d = pxmVar;
        this.e = ij2Var.e;
    }

    public ko40(i550 i550Var) {
        this.b = (byte) 9;
        this.e = i550Var;
        this.d = new AtomicBoolean(false);
        this.c = ((bz3) i550Var.d).e.schedule(new wy3(this, (byte) 0), 2000L, TimeUnit.MILLISECONDS);
    }

    public ko40(p28 p28Var, y08 y08Var) {
        this.b = (byte) 15;
        this.c = p28Var;
        this.d = y08Var;
        this.e = new dz7(p28Var, this, (byte) 3);
    }

    public ko40(p28 p28Var, byte b) {
        this.b = b;
        switch (b) {
            case 18:
                this.c = p28Var;
                byte b2 = 5;
                this.d = gdw.a(new vy7(p28Var, this, 0, b2));
                this.e = gdw.a(new vy7(p28Var, this, 1, b2));
                break;
            default:
                this.c = p28Var;
                byte b3 = 2;
                this.d = new vy7(p28Var, this, 0, b3);
                this.e = new vy7(p28Var, this, 1, b3);
                break;
        }
    }

    public ko40(p28 p28Var, e28 e28Var, byte b) {
        this.b = b;
        switch (b) {
            case 19:
                this.c = p28Var;
                this.d = e28Var;
                this.e = new g28(p28Var, e28Var, this, (byte) 1);
                break;
            case 20:
                this.c = p28Var;
                this.d = e28Var;
                this.e = new g28(p28Var, e28Var, this, (byte) 4);
                break;
            default:
                this.c = p28Var;
                this.d = e28Var;
                this.e = new g28(p28Var, e28Var, this, (byte) 0);
                break;
        }
    }

    public ko40(p28 p28Var, j18 j18Var) {
        this.b = (byte) 14;
        this.c = p28Var;
        this.d = j18Var;
        this.e = new yx7(this, (byte) 9);
    }
}
