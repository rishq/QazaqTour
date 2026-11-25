package defpackage;

import android.view.View;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class oh30 implements wvm, x3o {
    public final /* synthetic */ oi30 b;

    public /* synthetic */ oh30(oi30 oi30Var) {
        this.b = oi30Var;
    }

    @Override // defpackage.x3o
    public i530 K(i530 i530Var, View view) {
        view.getClass();
        int i = i530Var.a.i(2).d;
        oi30 oi30Var = this.b;
        if (i > oi30Var.s) {
            oi30Var.s = i;
            if (!oi30Var.j) {
                view.setTranslationY(-oi30Var.g());
            }
        }
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), 0);
        return i530Var;
    }

    @Override // defpackage.wvm
    public void c(NestedScrollView nestedScrollView, int i) {
        this.b.b(i);
    }
}
