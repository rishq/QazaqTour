package defpackage;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mj implements z8i, Application.ActivityLifecycleCallbacks {
    public final Application b;
    public final Handler c;
    public final Object d;
    public int e;
    public boolean f;
    public volatile boolean g;
    public volatile obr h;
    public final a7 i;

    public mj(Application application, Context context) {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo;
        Activity activity;
        Object fctVar;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        Object obj;
        Handler handler = new Handler(Looper.getMainLooper());
        this.b = application;
        this.c = handler;
        this.d = new Object();
        boolean z = true;
        this.i = new a7(this, (byte) 1);
        Context baseContext = context;
        while (true) {
            runningAppProcessInfo = null;
            obj = null;
            runningAppProcessInfo = null;
            if (!(baseContext instanceof ContextWrapper)) {
                activity = null;
                break;
            } else {
                if (baseContext instanceof Activity) {
                    Activity activity2 = (Activity) baseContext;
                    activity = (Activity) ((activity2.isFinishing() || activity2.isDestroyed()) ? null : baseContext);
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
        }
        if (activity == null) {
            try {
                ect ectVar = gct.c;
                ActivityManager activityManager = context != null ? (ActivityManager) iaj.b0(context, ggz.ACTIVITY) : null;
                int iMyPid = Process.myPid();
                if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                    for (Object obj2 : runningAppProcesses) {
                        if (((ActivityManager.RunningAppProcessInfo) obj2).pid == iMyPid) {
                            obj = obj2;
                            break;
                        }
                    }
                    runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj;
                }
                fctVar = Boolean.valueOf(runningAppProcessInfo != null && runningAppProcessInfo.importance == 100);
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            Boolean bool = Boolean.FALSE;
            ect ectVar3 = gct.c;
            if (!((Boolean) (fctVar instanceof fct ? bool : fctVar)).booleanValue()) {
                z = false;
            }
        }
        this.g = z;
        this.f = this.g;
    }

    @Override // defpackage.z8i
    public final void a(obr obrVar) {
        this.h = obrVar;
        try {
            ect ectVar = gct.c;
            this.b.registerActivityLifecycleCallbacks(this);
            Unit unit = Unit.a;
        } catch (Throwable unused) {
            ect ectVar2 = gct.c;
        }
        if (this.g) {
            obrVar.b();
        }
    }

    @Override // defpackage.z8i
    public final lbr b() {
        return this.g ? lbr.FOREGROUND : lbr.BACKGROUND;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
        bundle.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        boolean z;
        obr obrVar;
        activity.getClass();
        this.c.removeCallbacks(this.i);
        synchronized (this.d) {
            this.e++;
            z = this.g;
            this.g = true;
        }
        if (z || (obrVar = this.h) == null) {
            return;
        }
        obrVar.b();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        boolean z;
        activity.getClass();
        synchronized (this.d) {
            try {
                int i = this.e;
                z = false;
                if (i > 0) {
                    this.e = i - 1;
                } else {
                    this.f = false;
                }
                if (this.g) {
                    if (this.e + (this.f ? 1 : 0) == 0) {
                        z = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            this.c.postDelayed(this.i, 700L);
        }
    }
}
