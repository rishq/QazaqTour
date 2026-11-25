package defpackage;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.runtime.b;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cf8 implements Application.ActivityLifecycleCallbacks {
    public static ze8 d;
    public static final cf8 b = new cf8();
    public static final LinkedHashMap c = new LinkedHashMap();
    public static final v2y e = myh.b(new b97((byte) 25));
    public static final uhl f = b.d(new ys9(rs9.Left), vlf.t);

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        activity.getClass();
        ye8 ye8Var = (ye8) c.remove(activity);
        if (ye8Var != null) {
            ((ViewGroup) activity.findViewById(R.id.content)).removeView(ye8Var);
        }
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        activity.getClass();
        if (activity instanceof ve8) {
            LinkedHashMap linkedHashMap = c;
            if (linkedHashMap.containsKey(activity)) {
                return;
            }
            ye8 ye8Var = new ye8(activity);
            ye8Var.setViewCompositionStrategy(vlf.w);
            ye8Var.setTag(com.qazaqtour.qazaqtour.R.id.view_tree_lifecycle_owner, activity instanceof l8i ? (l8i) activity : null);
            ye8Var.setTag(com.qazaqtour.qazaqtour.R.id.view_tree_view_model_store_owner, activity instanceof ol20 ? (ol20) activity : null);
            ye8Var.setTag(com.qazaqtour.qazaqtour.R.id.view_tree_saved_state_registry_owner, activity instanceof iqu ? (iqu) activity : null);
            ye8Var.setTranslationZ(10000.0f);
            ye8Var.setDrawerOpenAccessor(new b97((byte) 26));
            ye8Var.setUpdatePosition(new xb8((byte) 21));
            ye8Var.setHasVisibleOverlayAccessor(new b97((byte) 27));
            ye8Var.setContent(wq60.c);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
            if (viewGroup != null) {
                viewGroup.addView(ye8Var, layoutParams);
            }
            linkedHashMap.put(activity, ye8Var);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
    }
}
