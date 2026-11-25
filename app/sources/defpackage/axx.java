package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class axx extends Animation {
    public final /* synthetic */ byte b;
    public final /* synthetic */ SwipeRefreshLayout c;

    public /* synthetic */ axx(SwipeRefreshLayout swipeRefreshLayout, byte b) {
        this.b = b;
        this.c = swipeRefreshLayout;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.b;
        SwipeRefreshLayout swipeRefreshLayout = this.c;
        switch (b) {
            case 0:
                swipeRefreshLayout.setAnimationProgress(f);
                break;
            case 1:
                swipeRefreshLayout.setAnimationProgress(1.0f - f);
                break;
            case 2:
                int iAbs = swipeRefreshLayout.y - Math.abs(swipeRefreshLayout.x);
                int i = swipeRefreshLayout.w;
                swipeRefreshLayout.setTargetOffsetTopAndBottom((i + ((int) ((iAbs - i) * f))) - swipeRefreshLayout.u.getTop());
                vm4 vm4Var = swipeRefreshLayout.A;
                float f2 = 1.0f - f;
                um4 um4Var = vm4Var.b;
                if (f2 != um4Var.p) {
                    um4Var.p = f2;
                }
                vm4Var.invalidateSelf();
                break;
            default:
                swipeRefreshLayout.k(f);
                break;
        }
    }
}
