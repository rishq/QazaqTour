package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.Timer;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ni implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ byte b;

    public /* synthetic */ ni(byte b) {
        this.b = b;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        byte b = this.b;
        activity.getClass();
        switch (b) {
            case 0:
                ug5 ug5Var = ahj.d;
                ug5.p(ohj.APP_EVENTS, oi.a, "onActivityCreated");
                oi.b.execute(new n((byte) 1));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        byte b = this.b;
        activity.getClass();
        switch (b) {
            case 0:
                ug5 ug5Var = ahj.d;
                ug5.p(ohj.APP_EVENTS, oi.a, "onActivityDestroyed");
                us4 us4Var = us4.a;
                Set set = qp6.a;
                if (!set.contains(us4.class)) {
                    try {
                        xs4 xs4VarW = xs4.h.w();
                        if (!set.contains(xs4VarW)) {
                            try {
                                ((HashMap) xs4VarW.c).remove(Integer.valueOf(activity.hashCode()));
                            } catch (Throwable th) {
                                qp6.a(xs4VarW, th);
                            }
                        }
                    } catch (Throwable th2) {
                        qp6.a(us4.class, th2);
                        return;
                    }
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0080 A[Catch: all -> 0x008b, TryCatch #1 {all -> 0x008b, blocks: (B:11:0x003d, B:14:0x0046, B:35:0x0080, B:38:0x0085, B:17:0x0054, B:34:0x007d, B:20:0x005b, B:23:0x0066, B:27:0x006e, B:26:0x006b, B:32:0x0075), top: B:45:0x003d, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0084  */
    /* JADX WARN: Code duplicated, block: B:38:0x0085 A[Catch: all -> 0x008b, TRY_LEAVE, TryCatch #1 {all -> 0x008b, blocks: (B:11:0x003d, B:14:0x0046, B:35:0x0080, B:38:0x0085, B:17:0x0054, B:34:0x007d, B:20:0x005b, B:23:0x0066, B:27:0x006e, B:26:0x006b, B:32:0x0075), top: B:45:0x003d, inners: #0 }] */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        SensorManager sensorManager;
        byte b = this.b;
        activity.getClass();
        switch (b) {
            case 0:
                ug5 ug5Var = ahj.d;
                ohj ohjVar = ohj.APP_EVENTS;
                String str = oi.a;
                ug5.p(ohjVar, str, "onActivityPaused");
                AtomicInteger atomicInteger = oi.e;
                byte b2 = 0;
                if (atomicInteger.decrementAndGet() < 0) {
                    atomicInteger.set(0);
                    Log.w(str, "Unexpected activity pause without a matching activity resume. Logging data may be incorrect. Make sure you call activateApp from your Application's onCreate method");
                }
                oi.a();
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strJ = bb20.J(activity);
                us4 us4Var = us4.a;
                Set set = qp6.a;
                if (!set.contains(us4.class)) {
                    try {
                        if (us4.f.get()) {
                            xs4.h.w().x(activity);
                            pk20 pk20Var = us4.d;
                            if (pk20Var == null || set.contains(pk20Var)) {
                                sensorManager = us4.c;
                                if (sensorManager != null) {
                                    sensorManager.unregisterListener(us4.b);
                                    break;
                                }
                            } else {
                                try {
                                    if (((Activity) pk20Var.b.get()) != null) {
                                        try {
                                            Timer timer = pk20Var.c;
                                            if (timer != null) {
                                                timer.cancel();
                                            }
                                            pk20Var.c = null;
                                        } catch (Exception e) {
                                            Log.e(pk20.e, "Error unscheduling indexing job", e);
                                        }
                                        sensorManager = us4.c;
                                        if (sensorManager != null) {
                                            sensorManager.unregisterListener(us4.b);
                                            break;
                                        }
                                        break;
                                    } else {
                                        sensorManager = us4.c;
                                        if (sensorManager != null) {
                                            sensorManager.unregisterListener(us4.b);
                                            break;
                                        }
                                    }
                                } catch (Throwable th) {
                                    qp6.a(pk20Var, th);
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        qp6.a(us4.class, th2);
                    }
                }
                oi.b.execute(new mi(jCurrentTimeMillis, strJ, b2));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        byte b = this.b;
        activity.getClass();
        switch (b) {
            case 0:
                ug5 ug5Var = ahj.d;
                ug5.p(ohj.APP_EVENTS, oi.a, "onActivityResumed");
                oi.k = new WeakReference(activity);
                oi.e.incrementAndGet();
                oi.a();
                long jCurrentTimeMillis = System.currentTimeMillis();
                oi.i = jCurrentTimeMillis;
                String strJ = bb20.J(activity);
                qk20 qk20Var = us4.b;
                us4 us4Var = us4.a;
                Set set = qp6.a;
                if (!set.contains(us4.class)) {
                    try {
                        if (us4.f.get()) {
                            xs4.h.w().a(activity);
                            Context applicationContext = activity.getApplicationContext();
                            String strB = y8c.b();
                            xuc xucVarB = avc.b(strB);
                            if (Intrinsics.f(xucVarB == null ? null : Boolean.valueOf(xucVarB.g), Boolean.TRUE)) {
                                SensorManager sensorManager = (SensorManager) applicationContext.getSystemService("sensor");
                                if (sensorManager != null) {
                                    us4.c = sensorManager;
                                    Sensor defaultSensor = sensorManager.getDefaultSensor(1);
                                    pk20 pk20Var = new pk20(activity);
                                    us4.d = pk20Var;
                                    e30 e30Var = new e30((Object) xucVarB, (Object) strB, (byte) 6);
                                    if (!set.contains(qk20Var)) {
                                        try {
                                            qk20Var.a = e30Var;
                                        } catch (Throwable th) {
                                            qp6.a(qk20Var, th);
                                        }
                                    }
                                    sensorManager.registerListener(qk20Var, defaultSensor, 2);
                                    if (xucVarB != null && xucVarB.g) {
                                        pk20Var.c();
                                    }
                                    break;
                                }
                            } else {
                                set.contains(us4Var);
                            }
                            qp6.a.contains(us4Var);
                            break;
                        }
                    } catch (Throwable th2) {
                        qp6.a(us4.class, th2);
                    }
                }
                s2l s2lVar = s2l.b;
                if (!qp6.a.contains(s2l.class)) {
                    try {
                        if (s2l.c) {
                            CopyOnWriteArraySet copyOnWriteArraySet = z2l.d;
                            if (!new HashSet(z2l.a()).isEmpty()) {
                                HashMap map = c3l.f;
                                iyi.K(activity);
                                break;
                            }
                        }
                    } catch (Exception unused) {
                    } catch (Throwable th3) {
                        qp6.a(s2l.class, th3);
                    }
                }
                apx.d(activity);
                ihg.b();
                oi.b.execute(new li(jCurrentTimeMillis, activity.getApplicationContext(), strJ));
                break;
            default:
                try {
                    y8c.c().execute(new n((byte) 11));
                } catch (Exception unused2) {
                    return;
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        byte b = this.b;
        activity.getClass();
        bundle.getClass();
        switch (b) {
            case 0:
                ug5 ug5Var = ahj.d;
                ug5.p(ohj.APP_EVENTS, oi.a, "onActivitySaveInstanceState");
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        byte b = this.b;
        activity.getClass();
        switch (b) {
            case 0:
                oi.j++;
                ug5 ug5Var = ahj.d;
                ug5.p(ohj.APP_EVENTS, oi.a, "onActivityStarted");
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        byte b = this.b;
        activity.getClass();
        switch (b) {
            case 0:
                ug5 ug5Var = ahj.d;
                ug5.p(ohj.APP_EVENTS, oi.a, "onActivityStopped");
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = ao1.c;
                an1 an1Var = fn1.a;
                if (!qp6.a.contains(fn1.class)) {
                    try {
                        fn1.b.execute(new n((byte) 5));
                    } catch (Throwable th) {
                        qp6.a(fn1.class, th);
                    }
                }
                oi.j--;
                break;
            default:
                try {
                    if (Intrinsics.f(bhg.c, Boolean.TRUE) && Intrinsics.f(activity.getLocalClassName(), "com.android.billingclient.api.ProxyBillingActivity")) {
                        y8c.c().execute(new n((byte) 10));
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
        }
    }
}
