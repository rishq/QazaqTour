package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yb3 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ View c;

    public /* synthetic */ yb3(View view, byte b) {
        this.b = b;
        this.c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        View view = this.c;
        switch (b) {
            case 0:
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    k530.j("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                } else {
                    r76 r76Var = (r76) layoutParams;
                    r76Var.O = view.getWidth();
                    view.setLayoutParams(r76Var);
                }
                break;
            case 1:
                view.setNestedScrollingEnabled(true);
                break;
            default:
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 1);
                break;
        }
    }
}
