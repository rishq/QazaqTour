package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.TotalCaptureResult;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioRouting;
import android.os.Bundle;
import android.os.Handler;
import android.util.ArrayMap;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.Surface;
import androidx.activity.ComponentActivity;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.alltrails.informativealertdialog.InformativeAlertDialogFragment;
import com.google.firebase.perf.metrics.AppStartTrace;
import com.google.firebase.perf.util.Timer;
import com.mapbox.common.MovementInfo;
import com.mapbox.common.MovementModeObserver;
import com.mapbox.common.movement.AndroidMovementMonitor;
import io.ktor.http.ContentType;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s41 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ s41(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    private final void a() {
        n54 n54Var = (n54) this.c;
        tw3 tw3Var = (tw3) this.d;
        oy3 oy3Var = n54Var.g;
        ly3 ly3Var = oy3Var.b;
        synchronized (ly3Var.a) {
            ly3Var.c.clear();
            ly3Var.d.clear();
            ly3Var.f.clear();
            ly3Var.e.clear();
            ly3Var.g = false;
        }
        oy3Var.j.i();
        if (n54Var.f != null) {
            Executor executor = n54Var.d;
            if (executor instanceof w24) {
                w24 w24Var = (w24) executor;
                synchronized (w24Var.b) {
                    try {
                        if (!w24Var.c.isShutdown()) {
                            w24Var.c.shutdown();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            n54Var.f.quit();
        }
        tw3Var.a(null);
    }

    private final void b() {
        ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) this.c;
        lpi lpiVar = (lpi) this.d;
        lpiVar.getClass();
        synchronized (constraintTrackingWorker.g) {
            try {
                boolean z = constraintTrackingWorker.h;
                puv puvVar = constraintTrackingWorker.i;
                if (z) {
                    puvVar.getClass();
                    String str = t86.a;
                    puvVar.h(new npi());
                } else {
                    puvVar.j(lpiVar);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int size;
        ps00 ps00Var;
        byte b = 1;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (this.b) {
            case 0:
                t41.c((x41) this.c, (LongSparseArray) this.d);
                return;
            case 1:
                ((kcg) this.d).i((wgw) this.c);
                return;
            case 2:
                AndroidMovementMonitor.notifyObservers$lambda$2$lambda$1((MovementModeObserver) this.c, (MovementInfo) this.d);
                return;
            case 3:
                wk1 wk1Var = (wk1) this.c;
                try {
                    ((Runnable) this.d).run();
                    return;
                } finally {
                    wk1Var.a();
                }
            case 4:
                y6 y6Var = (y6) this.c;
                zm1 zm1Var = (zm1) this.d;
                if (qp6.a.contains(fn1.class)) {
                    return;
                }
                try {
                    y6Var.getClass();
                    an1 an1Var = fn1.a;
                    synchronized (an1Var) {
                        srv srvVarC = an1Var.c(y6Var);
                        if (srvVarC != null) {
                            srvVarC.a(zm1Var);
                            break;
                        }
                    }
                    ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = ao1.c;
                    if (eo1.w() != zn1.EXPLICIT_ONLY) {
                        an1 an1Var2 = fn1.a;
                        synchronized (an1Var2) {
                            i = 0;
                            for (srv srvVar : an1Var2.a.values()) {
                                synchronized (srvVar) {
                                    try {
                                        if (!qp6.a.contains(srvVar)) {
                                            try {
                                                size = srvVar.c.size();
                                            } catch (Throwable th) {
                                                qp6.a(srvVar, th);
                                                size = 0;
                                            }
                                        }
                                        size = 0;
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                i += size;
                            }
                        }
                        if (i > 100) {
                            fn1.d(ajd.EVENT_THRESHOLD);
                            return;
                        }
                    }
                    if (fn1.c == null) {
                        fn1.c = fn1.b.schedule(fn1.d, 15L, TimeUnit.SECONDS);
                        return;
                    }
                    return;
                } catch (Throwable th3) {
                    qp6.a(fn1.class, th3);
                    return;
                }
            case 5:
                y6 y6Var2 = (y6) this.c;
                srv srvVar2 = (srv) this.d;
                if (qp6.a.contains(fn1.class)) {
                    return;
                }
                try {
                    gn1.Q(y6Var2, srvVar2);
                    return;
                } catch (Throwable th4) {
                    qp6.a(fn1.class, th4);
                    return;
                }
            case 6:
                Integer num = (Integer) this.c;
                List list = (List) this.d;
                list.getClass();
                if (CollectionsKt.O(num, yn1.a) || !CollectionsKt.O(num, yn1.b)) {
                    return;
                }
                if (yn1.e >= 5) {
                    yn1.b().clear();
                    yn1.e = 0;
                    return;
                } else {
                    yn1.b().addAll(0, list);
                    yn1.e++;
                    return;
                }
            case 7:
                AppStartTrace appStartTrace = (AppStartTrace) this.c;
                gaz gazVar = (gaz) this.d;
                Timer timer = AppStartTrace.w;
                appStartTrace.c.c((jaz) gazVar.i(), aq1.FOREGROUND_BACKGROUND);
                return;
            case 8:
                Context context = (Context) this.c;
                wo5 wo5Var = (wo5) this.d;
                cd2.a = (AudioManager) context.getSystemService(ContentType.Audio.TYPE);
                wo5Var.c();
                return;
            case 9:
                vd2 vd2Var = (vd2) this.c;
                String str = (String) this.d;
                g2b g2bVar = vd2Var.b;
                String str2 = va20.a;
                cl8 cl8Var = g2bVar.b.s;
                fz0 fz0VarN = cl8Var.N();
                cl8Var.O(fz0VarN, 1012, new ok8(fz0VarN, str, objArr == true ? 1 : 0));
                return;
            case 10:
                vd2 vd2Var2 = (vd2) this.c;
                es4 es4Var = (es4) this.d;
                g2b g2bVar2 = vd2Var2.b;
                String str3 = va20.a;
                g2bVar2.b.F.u(es4Var);
                return;
            case 11:
                n640 n640Var = (n640) this.c;
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.d;
                if (((be2) n640Var.f) == null || (ps00Var = ((ie2) ((pxm) n640Var.d).b).h) == null || audioDeviceInfo.equals((AudioDeviceInfo) ps00Var.j)) {
                    return;
                }
                ps00Var.j = audioDeviceInfo;
                Context context2 = (Context) ps00Var.b;
                pc2 pc2Var = (pc2) ps00Var.k;
                List listF = ps00Var.f();
                cqs cqsVar = tc2.e;
                ps00Var.h(tc2.b(context2, context2.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), pc2Var, audioDeviceInfo, listF));
                return;
            case 12:
                n640 n640Var2 = (n640) this.c;
                AudioDeviceInfo routedDevice = ((AudioRouting) this.d).getRoutedDevice();
                if (routedDevice != null) {
                    ((Handler) n640Var2.e).post(new s41(n640Var2, routedDevice, (byte) 11));
                    return;
                }
                return;
            case 13:
                uy2 uy2Var = (uy2) this.c;
                Object objApply = ((c2b) this.d).apply(uy2Var.f);
                uy2Var.f = objApply;
                ty2 ty2Var = new ty2(uy2Var, objApply, b);
                n3y n3yVar = (n3y) uy2Var.c;
                if (n3yVar.a.getLooper().getThread().isAlive()) {
                    n3yVar.e(ty2Var);
                    return;
                }
                return;
            case 14:
                InformativeAlertDialogFragment informativeAlertDialogFragment = (InformativeAlertDialogFragment) this.c;
                String str4 = (String) this.d;
                try {
                    xkg xkgVar = xkg.DISMISS;
                    xkgVar.getClass();
                    Function1 function1 = informativeAlertDialogFragment.u;
                    if (function1 != null) {
                        function1.invoke(xkgVar);
                    }
                    informativeAlertDialogFragment.U();
                    return;
                } catch (IllegalStateException e) {
                    Log.e(str4, "unable to dismiss dialog", e);
                    return;
                }
            case 15:
                ky3 ky3Var = (ky3) this.c;
                p14 p14Var = (p14) this.d;
                hy3 hy3Var = ky3Var.B;
                ((HashSet) hy3Var.b).remove(p14Var);
                ((ArrayMap) hy3Var.c).remove(p14Var);
                return;
            case 16:
                iy3 iy3Var = (iy3) this.c;
                TotalCaptureResult totalCaptureResult = (TotalCaptureResult) this.d;
                HashSet hashSet = new HashSet();
                HashSet<jy3> hashSet2 = (HashSet) iy3Var.b;
                for (jy3 jy3Var : hashSet2) {
                    if (jy3Var.a(totalCaptureResult)) {
                        hashSet.add(jy3Var);
                    }
                }
                if (hashSet.isEmpty()) {
                    return;
                }
                hashSet2.removeAll(hashSet);
                return;
            case 17:
                Surface surface = (Surface) this.c;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.d;
                surface.release();
                surfaceTexture.release();
                return;
            case 18:
                bz3 bz3Var = (bz3) this.c;
                String str5 = (String) this.d;
                bz3Var.u("Use case " + str5 + " INACTIVE", null);
                LinkedHashMap linkedHashMap = (LinkedHashMap) bz3Var.b.d;
                if (linkedHashMap.containsKey(str5)) {
                    jq10 jq10Var = (jq10) linkedHashMap.get(str5);
                    jq10Var.f = false;
                    if (!jq10Var.e) {
                        linkedHashMap.remove(str5);
                    }
                }
                bz3Var.K();
                return;
            case 19:
                ((cqv) this.c).a((gqv) this.d, dqv.SESSION_ERROR_SURFACE_NEEDS_RESET);
                return;
            case 20:
                ((HashSet) ((ky3) this.c).b.b).remove((pz3) this.d);
                return;
            case 21:
                f04 f04Var = (f04) this.c;
                tw3 tw3Var = (tw3) this.d;
                try {
                    String[] strArrC = ((r34) f04Var.g).c();
                    strArrC.getClass();
                    ArrayList arrayList = new ArrayList(strArrC.length);
                    for (String str6 : strArrC) {
                        str6.getClass();
                        arrayList.add(new h34(iz4.l(str6), null));
                    }
                    Log.d("Camera2PresenceSrc", "[FetchData] Refreshed camera list: " + CollectionsKt.b0(arrayList, null, null, null, null, 63));
                    f04Var.k(arrayList, null);
                    tw3Var.a(arrayList);
                    return;
                } catch (CameraAccessExceptionCompat e2) {
                    Log.e("Camera2PresenceSrc", "[FetchData] Failed to get camera list for refresh.", e2);
                    CameraUnavailableException cameraUnavailableException = new CameraUnavailableException(e2);
                    f04Var.k(null, cameraUnavailableException);
                    tw3Var.b(cameraUnavailableException);
                    return;
                }
            case 22:
                ((k34) this.c).g().getCameraState().j((nzn) this.d);
                return;
            case 23:
                ((i34) this.c).getCameraState().f((j44) this.d);
                return;
            case 24:
                p44 p44Var = (p44) this.c;
                k34 k34Var = (k34) this.d;
                synchronized (p44Var.a) {
                    try {
                        p44Var.c.remove(k34Var);
                        if (p44Var.c.isEmpty()) {
                            p44Var.e.getClass();
                            p44Var.e.a(null);
                            p44Var.e = null;
                            p44Var.d = null;
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                    break;
                }
                return;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                a();
                return;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                String str7 = (String) this.c;
                Bundle bundle = (Bundle) this.d;
                if (qp6.a.contains(ss4.class)) {
                    return;
                }
                try {
                    str7.getClass();
                    new ao1(y8c.a(), (String) null).d(bundle, str7);
                    return;
                } catch (Throwable th6) {
                    qp6.a(ss4.class, th6);
                    return;
                }
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ComponentActivity componentActivity = (ComponentActivity) this.c;
                h4o h4oVar = (h4o) this.d;
                int i2 = ComponentActivity.b;
                componentActivity.getLifecycle().a(new zf5(h4oVar, componentActivity, objArr2 == true ? 1 : 0));
                return;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                b();
                return;
            default:
                ((aq6) this.c).a((dr5) this.d);
                return;
        }
    }
}
