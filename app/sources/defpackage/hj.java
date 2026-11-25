package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hj implements Application.ActivityLifecycleCallbacks, mbr {
    public final cr4 b;
    public final hsk c;
    public final qwl d;
    public final boolean e;

    public hj(cr4 cr4Var, hsk hskVar, qwl qwlVar) {
        qwlVar.getClass();
        this.b = cr4Var;
        this.c = hskVar;
        this.d = qwlVar;
        this.e = Build.VERSION.SDK_INT >= 29;
    }

    public final void a(Activity activity) {
        long jD = this.b.d();
        activity.getClass();
        String localClassName = activity.getLocalClassName();
        localClassName.getClass();
        this.c.invoke(new rul(localClassName, System.identityHashCode(activity), jD));
        qwl qwlVar = this.d;
        qwlVar.getClass();
        qwlVar.b.a(activity, null);
    }

    @Override // defpackage.mbr
    public final void c() {
        this.c.invoke(new tul("Backgrounded", 0, this.b.d()));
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
        if (this.e) {
            return;
        }
        long jD = this.b.d();
        String localClassName = activity.getLocalClassName();
        localClassName.getClass();
        this.c.invoke(new qul(localClassName, System.identityHashCode(activity), jD));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostPaused(Activity activity) {
        activity.getClass();
        if (this.e) {
            long jD = this.b.d();
            String localClassName = activity.getLocalClassName();
            localClassName.getClass();
            this.c.invoke(new qul(localClassName, System.identityHashCode(activity), jD));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreResumed(Activity activity) {
        activity.getClass();
        if (this.e) {
            a(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreStarted(Activity activity) {
        activity.getClass();
        if (this.e) {
            long jD = this.b.d();
            String localClassName = activity.getLocalClassName();
            localClassName.getClass();
            this.c.invoke(new sul(localClassName, System.identityHashCode(activity), jD));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        activity.getClass();
        if (this.e) {
            return;
        }
        a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
        bundle.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        activity.getClass();
        if (this.e) {
            return;
        }
        long jD = this.b.d();
        String localClassName = activity.getLocalClassName();
        localClassName.getClass();
        this.c.invoke(new sul(localClassName, System.identityHashCode(activity), jD));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
    }

    @Override // defpackage.mbr
    public final void b() {
    }
}
