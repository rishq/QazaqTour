package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wj20 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ View c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wj20(byte b, View view, Object obj) {
        this.b = b;
        this.c = view;
        this.d = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.b) {
            case 0:
                b2 b2Var = (b2) this.c;
                l8i l8iVarC = jiz.c(b2Var);
                if (l8iVarC == null) {
                    gmg.c("View tree for " + b2Var + " has no ViewTreeLifecycleOwner");
                    lr6.f();
                } else {
                    ((els) this.d).b = u9z.c(b2Var, l8iVarC.getLifecycle());
                    b2Var.removeOnAttachStateChangeListener(this);
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.b) {
            case 0:
                break;
            default:
                this.c.removeOnAttachStateChangeListener(this);
                ((m6s) this.d).A();
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
