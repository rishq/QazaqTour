package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e2b implements vpi, x3o {
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ e2b(int i, int i2) {
        this.b = i;
        this.c = i2;
    }

    @Override // defpackage.x3o
    public i530 K(i530 i530Var, View view) {
        view.getClass();
        view.setPadding(view.getPaddingLeft(), i530Var.d() + this.b, view.getPaddingRight(), i530Var.a() + this.c);
        return i530Var;
    }

    @Override // defpackage.vpi
    public void invoke(Object obj) {
        ((xhq) obj).x(this.b, this.c);
    }
}
