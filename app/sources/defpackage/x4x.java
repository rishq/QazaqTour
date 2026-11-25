package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class x4x implements Application.ActivityLifecycleCallbacks {
    public final ip1 b;
    public final Application.ActivityLifecycleCallbacks c;
    public final vr9 d;
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final AtomicBoolean f = new AtomicBoolean(false);
    public Integer g;

    public x4x(ip1 ip1Var, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks, vr9 vr9Var) {
        this.b = ip1Var;
        this.c = activityLifecycleCallbacks;
        this.d = vr9Var;
    }

    public final void a(Activity activity) {
        sfy sfyVarU;
        if (this.f.getAndSet(true)) {
            return;
        }
        Application application = activity.getApplication();
        ip1 ip1Var = this.b;
        ycv ycvVar = new ycv((Object) this, (Object) application, (byte) 16);
        long jD = ip1Var.b.d();
        ip1Var.s = Long.valueOf(jD);
        ip1Var.y = ycvVar;
        w4x w4xVar = (w4x) ((gw7) ip1Var.c.c).c;
        Long l = w4xVar != null ? w4xVar.c : null;
        w4x w4xVar2 = (w4x) ((gw7) ip1Var.c.c).c;
        Long l2 = w4xVar2 != null ? w4xVar2.d : null;
        if (l == null || l2 == null) {
            return;
        }
        b92 b92Var = ip1Var.g;
        Long l3 = ip1Var.q;
        b92Var.getClass();
        long jLongValue = l3 != null ? l3.longValue() : l2.longValue();
        AtomicReference atomicReference = b92Var.a;
        y4x y4xVar = jD - jLongValue <= 2000 ? y4x.COLD : y4x.WARM;
        while (!atomicReference.compareAndSet(null, y4xVar) && atomicReference.get() == null) {
        }
        if (((y4x) ip1Var.g.a.get()) != null) {
            if (ip1Var.e()) {
                if (ip1Var.e.z(24)) {
                    l = ip1Var.o;
                } else if (ip1Var.p != null) {
                    l = ip1Var.p;
                }
                sfyVarU = zti.U(ip1Var.d, "app-startup-cold", l != null ? l.longValue() : ip1Var.b.d(), null, null, 28);
            } else {
                sfyVarU = zti.U(ip1Var.d, "app-startup-warm", jD, null, null, 28);
            }
            auw auwVarA = sfyVarU.a.a();
            if (auwVarA == null || !auwVarA.isValid()) {
                ((zxg) ip1Var.f).c(mwg.d, new IllegalStateException("App startup trace could not be started"));
            } else {
                ip1Var.l.set(sfyVarU);
            }
        }
    }

    public final boolean b(Activity activity) {
        activity.getClass();
        if (activity.getClass().isAnnotationPresent(rag.class)) {
            return false;
        }
        Integer num = this.g;
        return num != null && num.intValue() == activity.hashCode();
    }

    public final boolean c(Activity activity) {
        if (b(activity)) {
            return true;
        }
        if (!activity.getClass().isAnnotationPresent(rag.class)) {
            this.g = Integer.valueOf(activity.hashCode());
        }
        return b(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        a(activity);
        if (c(activity)) {
            ip1 ip1Var = this.b;
            ip1Var.u = Long.valueOf(ip1Var.b.d());
            String localClassName = activity.getLocalClassName();
            localClassName.getClass();
            ycv ycvVar = new ycv((Object) this, (Object) localClassName, (byte) 15);
            vr9 vr9Var = this.d;
            if (vr9Var != null) {
                vr9Var.a(activity, new qtw((byte) 11), ycvVar);
            }
        }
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
    public final void onActivityPostCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (c(activity)) {
            this.b.b.d();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        a(activity);
        if (c(activity)) {
            ip1 ip1Var = this.b;
            ip1Var.t = Long.valueOf(ip1Var.b.d());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        activity.getClass();
        if (activity.getClass().isAnnotationPresent(rag.class)) {
            return;
        }
        ip1 ip1Var = this.b;
        String localClassName = activity.getLocalClassName();
        localClassName.getClass();
        long jD = ip1Var.b.d();
        ip1Var.r = localClassName;
        ip1Var.w = Long.valueOf(jD);
        if (ip1Var.n == gp1.RESUMED) {
            ip1Var.d(jD, true);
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
        if (b(activity)) {
            ip1 ip1Var = this.b;
            ip1Var.v = Long.valueOf(ip1Var.b.d());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
    }
}
