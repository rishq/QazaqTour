package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ki implements Application.ActivityLifecycleCallbacks {
    public final tfj b;
    public final LinkedHashSet c;
    public WeakReference d;

    public ki(tfj tfjVar) {
        tfjVar.getClass();
        this.b = tfjVar;
        this.c = new LinkedHashSet();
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
        tfj.i(this.b, "ActivityLifecycleRegistry", "Active Activity pausing: " + activity, null, 12);
        new WeakReference(activity);
        this.d = null;
        for (izw izwVar : this.c) {
            izwVar.getClass();
            izwVar.a.f = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        activity.getClass();
        tfj.i(this.b, "ActivityLifecycleRegistry", "Active Activity resuming: " + activity, null, 12);
        WeakReference weakReference = new WeakReference(activity);
        this.d = weakReference;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((izw) it.next()).a(weakReference);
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
