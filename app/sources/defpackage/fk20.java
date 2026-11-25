package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fk20 extends e98 implements Application.ActivityLifecycleCallbacks {
    public final Application i;
    public final LinkedHashMap j;

    public fk20(qtg qtgVar) {
        super(qtgVar, new t040(new qw(qtgVar, (byte) 26)), "view_data_source");
        this.i = qtgVar.f;
        this.j = new LinkedHashMap();
    }

    @Override // defpackage.e98
    public final void f() {
        this.i.registerActivityLifecycleCallbacks(this);
    }

    public final boolean g(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        synchronized (this.j) {
            sfy sfyVar = (sfy) this.j.remove(str);
            if (sfyVar != null) {
                baj.e0(sfyVar, null, 3);
                Unit unit = Unit.a;
            }
        }
        return true;
    }

    public final void h(String str, boolean z) {
        hvo.r(this, new usa(str, (byte) 8), new e43(this, str, z, HttpConstants.CR), 2);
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
        activity.getClass();
        String name = activity.getClass().getName();
        synchronized (this.j) {
            Set setKeySet = this.j.keySet();
            setKeySet.getClass();
            g((String) CollectionsKt.e0(setKeySet));
            h(name, false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
        synchronized (this.j) {
            try {
                Collection<sfy> collectionValues = this.j.values();
                collectionValues.getClass();
                for (sfy sfyVar : collectionValues) {
                    sfyVar.getClass();
                    baj.e0(sfyVar, null, 3);
                }
                this.j.clear();
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
