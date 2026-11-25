package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.location.Location;
import android.media.AudioTrack;
import android.media.metrics.LogSessionId;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Rational;
import android.view.ActionMode;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.ListView;
import androidx.camera.core.CameraControl$OperationCanceledException;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.b;
import androidx.fragment.app.f;
import androidx.fragment.app.f0;
import androidx.media3.common.a;
import com.braze.events.FeedUpdatedEvent;
import com.braze.ui.BrazeFeedFragment;
import com.braze.ui.inappmessage.views.InAppMessageImmersiveBaseView;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.login.CustomTabLoginMethodHandler;
import com.facebook.login.LoginClient;
import com.facebook.login.NativeAppLoginMethodHandler;
import com.google.firebase.perf.session.gauges.GaugeManager;
import com.mapbox.common.location.AndroidDeviceLocationProvider;
import com.mapbox.common.location.BaseDeviceLocationProvider;
import com.mapbox.common.location.GetLocationCallback;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h1 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ h1(lng lngVar, iw3 iw3Var, Throwable th) {
        this.b = (byte) 11;
        this.d = lngVar;
        this.e = iw3Var;
        this.c = th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [fmd, jy3] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        i34 i34Var;
        xqi cameraState;
        Rational rational;
        final long jW;
        long jD;
        h0b h0bVar;
        Long l;
        byte b = 1;
        Object obj = null;
        Long l2 = null;
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) this.c;
                i1 i1Var = (i1) this.d;
                List list = (List) this.e;
                if (th != null) {
                    i1Var.b.onError(th);
                    return;
                } else {
                    i1Var.b.a(list);
                    return;
                }
            case 1:
                AndroidDeviceLocationProvider.getLastLocation$lambda$2((BaseDeviceLocationProvider.LocationCancelable) this.c, (GetLocationCallback) this.d, (Location) this.e);
                return;
            case 2:
                r91 r91Var = (r91) this.c;
                p91 p91Var = (p91) this.d;
                q91 q91Var = (q91) this.e;
                ActionMode actionModeStartActionMode = r91Var.a.startActionMode(new ucd(p91Var), 1);
                Intrinsics.f(r91Var.h, actionModeStartActionMode);
                if (actionModeStartActionMode == null) {
                    q91Var.close();
                    return;
                }
                return;
            case 3:
                vd2 vd2Var = (vd2) this.c;
                a aVar = (a) this.d;
                ci8 ci8Var = (ci8) this.e;
                g2b g2bVar = vd2Var.b;
                String str = va20.a;
                cl8 cl8Var = g2bVar.b.s;
                fz0 fz0VarN = cl8Var.N();
                cl8Var.O(fz0VarN, 1009, new zk8(fz0VarN, aVar, ci8Var, b));
                return;
            case 4:
                AudioTrack audioTrack = (AudioTrack) this.c;
                Handler handler = (Handler) this.d;
                q7c q7cVar = (q7c) this.e;
                byte b2 = 12;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new a7(q7cVar, b2));
                    }
                    synchronized (ge2.p) {
                        try {
                            int i = ge2.r - 1;
                            ge2.r = i;
                            if (i == 0) {
                                ScheduledExecutorService scheduledExecutorService = ge2.q;
                                scheduledExecutorService.getClass();
                                scheduledExecutorService.shutdown();
                                ge2.q = null;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                    return;
                } catch (Throwable th3) {
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new a7(q7cVar, b2));
                    }
                    synchronized (ge2.p) {
                        try {
                            int i2 = ge2.r - 1;
                            ge2.r = i2;
                            if (i2 == 0) {
                                ScheduledExecutorService scheduledExecutorService2 = ge2.q;
                                scheduledExecutorService2.getClass();
                                scheduledExecutorService2.shutdown();
                                ge2.q = null;
                            }
                            throw th3;
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
            case 5:
                ((BrazeFeedFragment) this.c).lambda$onViewCreated$2((FeedUpdatedEvent) this.d, (ListView) this.e);
                return;
            case 6:
                ky3 ky3Var = (ky3) this.c;
                Executor executor = (Executor) this.d;
                p14 p14Var = (p14) this.e;
                hy3 hy3Var = ky3Var.B;
                ((HashSet) hy3Var.b).add(p14Var);
                ((ArrayMap) hy3Var.c).put(p14Var, executor);
                return;
            case 7:
                sz3 sz3Var = (sz3) this.c;
                AtomicReference atomicReference = (AtomicReference) this.d;
                tw3 tw3Var = (tw3) this.e;
                chj.D("Camera2CapturePipeline", "ScreenFlashTask#preCapture: invoking applyScreenFlashUi");
                sz3Var.d.a(System.currentTimeMillis() + 3000, (qz3) atomicReference.get());
                tw3Var.a(null);
                return;
            case 8:
                ArrayList arrayList = (ArrayList) this.c;
                nzn nznVar = (nzn) this.d;
                String str2 = (String) this.e;
                try {
                    for (Object obj2 : arrayList) {
                        if (Intrinsics.f(((i34) obj2).c(), str2)) {
                            obj = obj2;
                            i34Var = (i34) obj;
                            if (i34Var != null || (cameraState = i34Var.getCameraState()) == null) {
                                return;
                            }
                            cameraState.j(nznVar);
                            return;
                        }
                    }
                    i34Var = (i34) obj;
                    if (i34Var != null) {
                        return;
                    } else {
                        return;
                    }
                } catch (IllegalArgumentException unused) {
                    return;
                }
            case 9:
                CustomTabLoginMethodHandler customTabLoginMethodHandler = (CustomTabLoginMethodHandler) this.c;
                LoginClient.Request request = (LoginClient.Request) this.d;
                Bundle bundle = (Bundle) this.e;
                boolean z = CustomTabLoginMethodHandler.j;
                try {
                    customTabLoginMethodHandler.k(request, bundle);
                    customTabLoginMethodHandler.p(request, bundle, null);
                    return;
                } catch (FacebookException e) {
                    customTabLoginMethodHandler.p(request, null, e);
                    return;
                }
            case 10:
                lng lngVar = (lng) this.c;
                iw3 iw3Var = (iw3) this.d;
                lbt lbtVar = (lbt) this.e;
                tl8 tl8Var = (tl8) lngVar.d;
                if (tl8Var.c.M0()) {
                    iw3Var.u(tl8Var, new IOException("Canceled"));
                    return;
                } else {
                    iw3Var.d(tl8Var, lbtVar);
                    return;
                }
            case 11:
                ((iw3) this.e).u((tl8) ((lng) this.d).d, (Throwable) this.c);
                return;
            case 12:
                ViewGroup viewGroup = (ViewGroup) this.c;
                View view = (View) this.d;
                b bVar = (b) this.e;
                viewGroup.getClass();
                viewGroup.endViewTransition(view);
                bVar.c.a.c(bVar);
                return;
            case 13:
                f0 f0Var = (f0) this.c;
                f0 f0Var2 = (f0) this.d;
                f fVar = (f) this.e;
                Fragment fragment = f0Var.c;
                Fragment fragment2 = f0Var2.c;
                boolean z2 = fVar.o;
                szd szdVar = nzd.a;
                if (z2) {
                    fragment2.getEnterTransitionCallback();
                    return;
                } else {
                    fragment.getEnterTransitionCallback();
                    return;
                }
            case 14:
                gr8 gr8Var = (gr8) this.c;
                Runnable runnable = (Runnable) this.d;
                Runnable runnable2 = (Runnable) this.e;
                if (gr8Var.k) {
                    runnable.run();
                    return;
                } else {
                    runnable2.run();
                    return;
                }
            case 15:
                su9 su9Var = (su9) this.c;
                Runnable runnable3 = (Runnable) this.d;
                Runnable runnable4 = (Runnable) this.e;
                if (su9Var.g) {
                    runnable3.run();
                    return;
                } else {
                    runnable4.run();
                    return;
                }
            case 16:
                Context context = (Context) this.c;
                m2b m2bVar = (m2b) this.d;
                tiq tiqVar = (tiq) this.e;
                sqk sqkVarS = sqk.S(context);
                if (sqkVarS == null) {
                    sm30.I("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                cl8 cl8Var2 = m2bVar.s;
                cl8Var2.getClass();
                cl8Var2.g.a(sqkVarS);
                LogSessionId logSessionIdU = sqkVarS.U();
                synchronized (tiqVar) {
                    sb6 sb6Var = tiqVar.b;
                    sb6Var.getClass();
                    sb6Var.i(logSessionIdU);
                }
                return;
            case 17:
                final jmd jmdVar = (jmd) this.c;
                tw3 tw3Var2 = (tw3) this.d;
                emd emdVar = (emd) this.e;
                if (!jmdVar.d) {
                    tw3Var2.b(new CameraControl$OperationCanceledException("Camera is not active."));
                    return;
                }
                Rect rectP = jmdVar.a.i.d.p();
                if (jmdVar.e != null) {
                    rational = jmdVar.e;
                } else {
                    Rect rectP2 = jmdVar.a.i.d.p();
                    rational = new Rational(rectP2.width(), rectP2.height());
                }
                List list2 = emdVar.b;
                Integer num = (Integer) jmdVar.a.e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
                List listD = jmdVar.d(list2, num == null ? 0 : num.intValue(), rational, rectP, 1);
                List list3 = emdVar.c;
                Integer num2 = (Integer) jmdVar.a.e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AE);
                List listD2 = jmdVar.d(list3, num2 == null ? 0 : num2.intValue(), rational, rectP, 2);
                List list4 = emdVar.d;
                Integer num3 = (Integer) jmdVar.a.e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AWB);
                List listD3 = jmdVar.d(list4, num3 == null ? 0 : num3.intValue(), rational, rectP, 4);
                if (listD.isEmpty() && listD2.isEmpty() && listD3.isEmpty()) {
                    tw3Var2.b(new IllegalArgumentException("None of the specified AF/AE/AWB MeteringPoints is supported on this camera."));
                    return;
                }
                ((HashSet) jmdVar.a.b.b).remove(jmdVar.n);
                tw3 tw3Var3 = jmdVar.r;
                if (tw3Var3 != null) {
                    tw3Var3.b(new CameraControl$OperationCanceledException("Cancelled by another startFocusAndMetering()"));
                    jmdVar.r = null;
                }
                ((HashSet) jmdVar.a.b.b).remove(null);
                ScheduledFuture scheduledFuture = jmdVar.i;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                    jmdVar.i = null;
                }
                jmdVar.r = tw3Var2;
                MeteringRectangle[] meteringRectangleArr = jmd.u;
                MeteringRectangle[] meteringRectangleArr2 = (MeteringRectangle[]) listD.toArray(meteringRectangleArr);
                MeteringRectangle[] meteringRectangleArr3 = (MeteringRectangle[]) listD2.toArray(meteringRectangleArr);
                MeteringRectangle[] meteringRectangleArr4 = (MeteringRectangle[]) listD3.toArray(meteringRectangleArr);
                dif difVar = jmdVar.c;
                ky3 ky3Var2 = jmdVar.a;
                ((HashSet) ky3Var2.b.b).remove(jmdVar.n);
                ScheduledFuture scheduledFuture2 = jmdVar.i;
                if (scheduledFuture2 != null) {
                    scheduledFuture2.cancel(true);
                    jmdVar.i = null;
                }
                ScheduledFuture scheduledFuture3 = jmdVar.j;
                if (scheduledFuture3 != null) {
                    scheduledFuture3.cancel(true);
                    jmdVar.j = null;
                }
                jmdVar.o = meteringRectangleArr2;
                jmdVar.p = meteringRectangleArr3;
                jmdVar.q = meteringRectangleArr4;
                if (meteringRectangleArr2.length > 0) {
                    jmdVar.g = true;
                    jmdVar.l = false;
                    jW = ky3Var2.w();
                    jmdVar.g(true);
                } else {
                    jmdVar.g = false;
                    jmdVar.l = true;
                    jW = ky3Var2.w();
                }
                jmdVar.h = 0;
                final boolean z3 = ky3Var2.p(1) == 1;
                ?? r6 = new jy3() { // from class: fmd
                    @Override // defpackage.jy3
                    public final boolean a(TotalCaptureResult totalCaptureResult) {
                        jmd jmdVar2 = jmdVar;
                        jmdVar2.getClass();
                        Integer num4 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
                        if (jmdVar2.o.length > 0) {
                            if (!z3 || num4 == null) {
                                jmdVar2.l = true;
                            } else if (jmdVar2.h.intValue() == 3 && (num4.intValue() == 4 || num4.intValue() == 5)) {
                                jmdVar2.l = true;
                            }
                        }
                        if (!jmdVar2.l || !ky3.s(totalCaptureResult, jW)) {
                            if (!jmdVar2.h.equals(num4) && num4 != null) {
                                jmdVar2.h = num4;
                            }
                            return false;
                        }
                        ScheduledFuture scheduledFuture4 = jmdVar2.j;
                        if (scheduledFuture4 != null) {
                            scheduledFuture4.cancel(true);
                            jmdVar2.j = null;
                        }
                        tw3 tw3Var4 = jmdVar2.r;
                        if (tw3Var4 != null) {
                            tw3Var4.a(new nv5());
                            jmdVar2.r = null;
                        }
                        return true;
                    }
                };
                jmdVar.n = r6;
                ky3Var2.k(r6);
                long j = jmdVar.k + 1;
                jmdVar.k = j;
                gmd gmdVar = new gmd(jmdVar, j, null == true ? 1 : 0);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                jmdVar.j = difVar.schedule(gmdVar, 5000L, timeUnit);
                long j2 = emdVar.a;
                if (j2 > 0) {
                    jmdVar.i = difVar.schedule(new gmd(jmdVar, j, b), j2, timeUnit);
                    return;
                }
                return;
            case 18:
                ((GaugeManager) this.c).lambda$startCollectingGauges$2((String) this.d, (aq1) this.e);
                return;
            case 19:
                oy2.P((ImageView) this.c, (File) this.d, null, null, (Function0) this.e, 14);
                return;
            case 20:
                tlf tlfVar = (tlf) this.c;
                String str3 = (String) this.d;
                n7g n7gVar = (n7g) this.e;
                tlfVar.b.getSharedPreferences("PermissionTokenManager.healthdata", 0).edit().putString("token", str3).commit();
                try {
                    n7gVar.getClass();
                    Parcel parcelObtain = Parcel.obtain();
                    try {
                        parcelObtain.writeInterfaceToken("androidx.health.platform.client.impl.sdkservice.ISetPermissionTokenCallback");
                        n7gVar.b.transact(1, parcelObtain, null, 1);
                        return;
                    } finally {
                        parcelObtain.recycle();
                    }
                } catch (RemoteException e2) {
                    Log.e("tlf", "HealthDataSdkService#setPermissionToken failed: " + e2.getMessage());
                    return;
                }
            case 21:
                ((dbg) this.c).G((Executor) this.d, (bbg) this.e);
                return;
            case 22:
                InAppMessageImmersiveBaseView.m85setLargerCloseButtonClickArea$lambda5((View) this.c, (InAppMessageImmersiveBaseView) this.d, (ViewParent) this.e);
                return;
            case 23:
                stg stgVar = (stg) this.c;
                try {
                    g98 g98VarB = ((rtg) this.d).b((qtg) this.e);
                    if (g98VarB != null) {
                        stgVar.c.add(g98VarB);
                        e98 e98Var = g98VarB.a;
                        if (e98Var != null) {
                            e98Var.f();
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Throwable th5) {
                    ((zxg) stgVar.b).c(twg.d, th5);
                    return;
                }
            case 24:
                xqk xqkVar = (xqk) this.c;
                nfg nfgVar = (nfg) this.d;
                ark arkVar = (ark) this.e;
                cl8 cl8Var3 = (cl8) xqkVar.j;
                cqs cqsVarG = nfgVar.g();
                k3l k3lVar = cl8Var3.e;
                zhq zhqVar = cl8Var3.h;
                zhqVar.getClass();
                k3lVar.d = sfg.u(cqsVarG);
                if (!cqsVarG.isEmpty()) {
                    k3lVar.g = (ark) cqsVarG.get(0);
                    arkVar.getClass();
                    k3lVar.h = arkVar;
                }
                if (((ark) k3lVar.f) == null) {
                    k3lVar.f = k3l.h(zhqVar, (sfg) k3lVar.d, (ark) k3lVar.g, (suy) k3lVar.c);
                }
                k3lVar.L(((m2b) zhqVar).l());
                return;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                NativeAppLoginMethodHandler nativeAppLoginMethodHandler = (NativeAppLoginMethodHandler) this.c;
                LoginClient.Request request2 = (LoginClient.Request) this.d;
                Bundle bundle2 = (Bundle) this.e;
                try {
                    nativeAppLoginMethodHandler.k(request2, bundle2);
                    nativeAppLoginMethodHandler.s(request2, bundle2);
                    return;
                } catch (FacebookServiceException e3) {
                    FacebookRequestError facebookRequestError = e3.b;
                    nativeAppLoginMethodHandler.p(request2, facebookRequestError.e, facebookRequestError.a(), String.valueOf(facebookRequestError.c));
                    return;
                } catch (FacebookException e4) {
                    nativeAppLoginMethodHandler.p(request2, null, e4.getMessage(), null);
                    return;
                }
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((ijq) this.c).a((SurfaceView) this.d, (vke) this.e);
                return;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ayh ayhVar = (ayh) this.c;
                iy3 iy3Var = (iy3) this.d;
                lpi lpiVar = (lpi) this.e;
                Log.d("RequestMonitor", "RequestListener " + iy3Var + " done " + ayhVar);
                ayhVar.b.remove(lpiVar);
                return;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                hwu hwuVar = (hwu) this.c;
                ebx ebxVar = (ebx) this.d;
                i0b i0bVar = (i0b) this.e;
                boolean z4 = i0bVar.a;
                cr4 cr4Var = hwuVar.f;
                ConcurrentHashMap concurrentHashMap = hwuVar.l;
                zt9 zt9Var = hwuVar.i;
                if (hwu.a(i0bVar)) {
                    hwuVar.e(((AtomicLong) zt9Var.d).get());
                } else if (!(i0bVar instanceof d0b) && !(i0bVar instanceof e0b)) {
                    AtomicInteger atomicInteger = (AtomicInteger) zt9Var.g;
                    if (atomicInteger.get() > 0) {
                        atomicInteger.set(0);
                    }
                }
                if (hwu.a(i0bVar) || (i0bVar instanceof d0b)) {
                    zt9Var.getClass();
                    ((Set) zt9Var.f).add(ebxVar);
                } else if (z4) {
                    gwu gwuVar = (gwu) concurrentHashMap.get(ebxVar);
                    int i3 = gwuVar != null ? gwuVar.a : 0;
                    if (!(i0bVar instanceof h0b) || (l = (h0bVar = (h0b) i0bVar).d) == null) {
                        jD = (((long) (1 << i3)) * AbstractTrafficShapingHandler.DEFAULT_MAX_TIME) + cr4Var.d();
                    } else {
                        long jLongValue = l.longValue() + cr4Var.d();
                        hwuVar.h.put(h0bVar.c, Long.valueOf(jLongValue));
                        jD = jLongValue + 1;
                    }
                    concurrentHashMap.put(ebxVar, new gwu(i3 + 1, jD));
                } else {
                    concurrentHashMap.remove(ebxVar);
                    hwuVar.k.add(ebxVar);
                    ((uy2) hwuVar.b.d).d(ebxVar, new ngr(hwuVar, ebxVar, (byte) 25));
                }
                if (!z4) {
                    hwuVar.n.remove(ebxVar.d);
                }
                hwuVar.c();
                Iterator it = concurrentHashMap.values().iterator();
                if (it.hasNext()) {
                    Long lValueOf = Long.valueOf(((gwu) it.next()).b);
                    while (true) {
                        l2 = lValueOf;
                        while (true) {
                            if (it.hasNext()) {
                                lValueOf = Long.valueOf(((gwu) it.next()).b);
                                if (l2.compareTo(lValueOf) > 0) {
                                }
                            }
                        }
                    }
                }
                if (l2 != null) {
                    hwuVar.e(Math.max(l2.longValue(), ((AtomicLong) zt9Var.d).get()));
                }
                hwuVar.j.remove(ebxVar);
                return;
            default:
                euw euwVar = (euw) this.c;
                cr4 cr4Var2 = (cr4) this.d;
                xxg xxgVar = (xxg) this.e;
                try {
                    euwVar.y(cr4Var2.d());
                    return;
                } catch (Throwable th6) {
                    ((zxg) xxgVar).c(nxg.d, th6);
                    return;
                }
        }
    }

    public /* synthetic */ h1(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
