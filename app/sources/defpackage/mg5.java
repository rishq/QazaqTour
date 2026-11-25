package defpackage;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.compose.ui.platform.ComposeView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class mg5 {
    public static final ViewGroup.LayoutParams a = new ViewGroup.LayoutParams(-2, -2);

    public static void a(ComponentActivity componentActivity, gh5 gh5Var) {
        View childAt = ((ViewGroup) componentActivity.getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        ComposeView composeView = childAt instanceof ComposeView ? (ComposeView) childAt : null;
        if (composeView != null) {
            composeView.setParentCompositionContext(null);
            composeView.setContent(gh5Var);
            return;
        }
        ComposeView composeView2 = new ComposeView(componentActivity, null, 6);
        composeView2.setParentCompositionContext(null);
        composeView2.setContent(gh5Var);
        View decorView = componentActivity.getWindow().getDecorView();
        if (jiz.c(decorView) == null) {
            decorView.setTag(com.qazaqtour.qazaqtour.R.id.view_tree_lifecycle_owner, componentActivity);
        }
        if (gr00.b(decorView) == null) {
            decorView.setTag(com.qazaqtour.qazaqtour.R.id.view_tree_view_model_store_owner, componentActivity);
        }
        if (go00.b(decorView) == null) {
            decorView.setTag(com.qazaqtour.qazaqtour.R.id.view_tree_saved_state_registry_owner, componentActivity);
        }
        componentActivity.setContentView(composeView2, a);
    }
}
