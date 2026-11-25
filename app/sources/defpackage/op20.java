package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Window;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class op20 implements Application.ActivityLifecycleCallbacks {
    public final old b;
    public final gj c;
    public final Handler d;
    public final m0e e;
    public final WeakHashMap f;
    public final Set g;

    public op20(old oldVar, gj gjVar, Handler handler, m0e m0eVar) {
        m0eVar.getClass();
        this.b = oldVar;
        this.c = gjVar;
        this.d = handler;
        this.e = m0eVar;
        this.f = new WeakHashMap();
        Set setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        setNewSetFromMap.getClass();
        this.g = setNewSetFromMap;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            gj gjVar = this.c;
            String localClassName = activity.getLocalClassName();
            localClassName.getClass();
            boolean z = true;
            boolean z2 = bundle != null;
            if (!gjVar.b && !z2) {
                z = false;
            }
            gjVar.b = false;
            if (z) {
                return;
            }
            old oldVar = (old) gjVar.c;
            oldVar.a.y().post(new kld(oldVar, localClassName, jUptimeMillis, (byte) 1));
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        sp20 sp20Var;
        activity.getClass();
        try {
            old oldVar = this.b;
            oldVar.a.y().post(oldVar.j);
            Window window = activity.getWindow();
            if (window == null || (sp20Var = (sp20) this.f.remove(window)) == null) {
                return;
            }
            window.removeOnFrameMetricsAvailableListener(sp20Var);
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        activity.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            Window window = activity.getWindow();
            if (window == null) {
                return;
            }
            boolean zAdd = this.g.add(window);
            old oldVar = this.b;
            if (zAdd) {
                Window.Callback callback = window.getCallback();
                callback.getClass();
                window.setCallback(new xp20(callback, oldVar));
            }
            WeakHashMap weakHashMap = this.f;
            if (!weakHashMap.containsKey(window)) {
                sp20 sp20Var = new sp20(oldVar, this.e);
                weakHashMap.put(window, sp20Var);
                window.addOnFrameMetricsAvailableListener(sp20Var, this.d);
            }
            xp30 xp30Var = oldVar.a;
            xp30Var.y().post(oldVar.j);
            gj gjVar = this.c;
            String localClassName = activity.getLocalClassName();
            localClassName.getClass();
            old oldVar2 = (old) gjVar.c;
            xp30 xp30Var2 = oldVar2.a;
            xp30Var2.y().post(new kld(oldVar2, localClassName, jUptimeMillis, (byte) 0));
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
        bundle.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
    }
}
