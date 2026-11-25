package defpackage;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wn20 extends vn20 {
    @Override // defpackage.pgj
    public final float H(View view) {
        return view.getTransitionAlpha();
    }

    @Override // defpackage.pgj
    public final void Q(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // defpackage.vn20
    public final void a0(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // defpackage.vn20
    public final void b0(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // defpackage.vn20
    public final void c0(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // defpackage.vn20
    public final void d0(ViewGroup viewGroup, Matrix matrix) {
        viewGroup.transformMatrixToLocal(matrix);
    }
}
