package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class b530 extends a530 {
    public static final i530 w = i530.h(WindowInsets.CONSUMED, null);

    public b530(i530 i530Var, WindowInsets windowInsets) {
        super(i530Var, windowInsets);
    }

    @Override // defpackage.x430, defpackage.f530
    public zng i(int i) {
        return zng.d(this.c.getInsets(g530.a(i)));
    }

    @Override // defpackage.x430, defpackage.f530
    public zng j(int i) {
        return zng.d(this.c.getInsetsIgnoringVisibility(g530.a(i)));
    }

    @Override // defpackage.x430, defpackage.f530
    public boolean u(int i) {
        return this.c.isVisible(g530.a(i));
    }

    public b530(i530 i530Var, b530 b530Var) {
        super(i530Var, b530Var);
    }

    @Override // defpackage.x430, defpackage.f530
    public final void d(View view) {
    }
}
