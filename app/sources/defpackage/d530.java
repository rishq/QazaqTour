package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class d530 extends c530 {
    public static final i530 x = i530.h(WindowInsets.CONSUMED, null);

    public d530(i530 i530Var, WindowInsets windowInsets) {
        super(i530Var, windowInsets);
    }

    @Override // defpackage.b530, defpackage.x430, defpackage.f530
    public zng i(int i) {
        return zng.d(this.c.getInsets(h530.a(i)));
    }

    @Override // defpackage.b530, defpackage.x430, defpackage.f530
    public zng j(int i) {
        return zng.d(this.c.getInsetsIgnoringVisibility(h530.a(i)));
    }

    @Override // defpackage.b530, defpackage.x430, defpackage.f530
    public boolean u(int i) {
        return this.c.isVisible(h530.a(i));
    }

    public d530(i530 i530Var, d530 d530Var) {
        super(i530Var, d530Var);
    }

    @Override // defpackage.x430, defpackage.f530
    public void p(View view) {
    }
}
