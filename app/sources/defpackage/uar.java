package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.lifecycle.ReportFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uar extends n9a {
    final /* synthetic */ var this$0;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a extends n9a {
        final /* synthetic */ var this$0;

        public a(var varVar) {
            this.this$0 = varVar;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            var varVar = this.this$0;
            int i = varVar.b + 1;
            varVar.b = i;
            if (i == 1 && varVar.e) {
                varVar.g.f(j7i.ON_START);
                varVar.e = false;
            }
        }
    }

    public uar(var varVar) {
        this.this$0 = varVar;
    }

    @Override // defpackage.n9a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = ReportFragment.c;
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            fragmentFindFragmentByTag.getClass();
            ((ReportFragment) fragmentFindFragmentByTag).b = this.this$0.i;
        }
    }

    @Override // defpackage.n9a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        var varVar = this.this$0;
        int i = varVar.c - 1;
        varVar.c = i;
        if (i == 0) {
            Handler handler = varVar.f;
            handler.getClass();
            handler.postDelayed(varVar.h, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        c31.i(activity, new a(this.this$0));
    }

    @Override // defpackage.n9a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        var varVar = this.this$0;
        int i = varVar.b - 1;
        varVar.b = i;
        if (i == 0 && varVar.d) {
            varVar.g.f(j7i.ON_STOP);
            varVar.e = true;
        }
    }
}
