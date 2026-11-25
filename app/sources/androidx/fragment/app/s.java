package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s implements View.OnAttachStateChangeListener {
    public final /* synthetic */ a0 b;
    public final /* synthetic */ t c;

    public s(t tVar, a0 a0Var) {
        this.c = tVar;
        this.b = a0Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        a0 a0Var = this.b;
        Fragment fragment = a0Var.c;
        a0Var.k();
        g.j((ViewGroup) fragment.mView.getParent(), this.c.b).i();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
