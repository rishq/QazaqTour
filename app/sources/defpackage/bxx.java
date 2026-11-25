package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bxx extends Animation {
    public final /* synthetic */ int b;
    public final /* synthetic */ short c;
    public final /* synthetic */ SwipeRefreshLayout d;

    /* JADX WARN: Multi-variable type inference failed */
    public bxx(SwipeRefreshLayout swipeRefreshLayout, int i, int i2) {
        this.d = swipeRefreshLayout;
        this.b = i;
        this.c = i2;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        vm4 vm4Var = this.d.A;
        int i = this.b;
        vm4Var.setAlpha((int) (((this.c - i) * f) + i));
    }
}
