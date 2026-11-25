package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b430 extends rm20 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d430 b;

    public /* synthetic */ b430(d430 d430Var, byte b) {
        this.a = b;
        this.b = d430Var;
    }

    @Override // defpackage.qm20
    public final void c() {
        View view;
        byte b = this.a;
        d430 d430Var = this.b;
        switch (b) {
            case 0:
                if (d430Var.o && (view = d430Var.g) != null) {
                    view.setTranslationY(0.0f);
                    d430Var.d.setTranslationY(0.0f);
                }
                d430Var.d.setVisibility(8);
                d430Var.d.setTransitioning(false);
                d430Var.t = null;
                tb60 tb60Var = d430Var.k;
                if (tb60Var != null) {
                    tb60Var.q(d430Var.j);
                    d430Var.j = null;
                    d430Var.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = d430Var.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = tj20.a;
                    actionBarOverlayLayout.requestApplyInsets();
                }
                break;
            default:
                d430Var.t = null;
                d430Var.d.requestLayout();
                break;
        }
    }
}
