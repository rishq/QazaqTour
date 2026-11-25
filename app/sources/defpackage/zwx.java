package defpackage;

import android.view.animation.Animation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zwx implements Animation.AnimationListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ SwipeRefreshLayout c;

    public /* synthetic */ zwx(SwipeRefreshLayout swipeRefreshLayout, byte b) {
        this.b = b;
        this.c = swipeRefreshLayout;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        dxx dxxVar;
        byte b = this.b;
        SwipeRefreshLayout swipeRefreshLayout = this.c;
        switch (b) {
            case 0:
                if (!swipeRefreshLayout.d) {
                    swipeRefreshLayout.l();
                } else {
                    swipeRefreshLayout.A.setAlpha(255);
                    swipeRefreshLayout.A.start();
                    if (swipeRefreshLayout.F && (dxxVar = swipeRefreshLayout.c) != null) {
                        dxxVar.onRefresh();
                    }
                    swipeRefreshLayout.o = swipeRefreshLayout.u.getTop();
                }
                break;
            default:
                axx axxVar = new axx(swipeRefreshLayout, (byte) 1);
                swipeRefreshLayout.C = axxVar;
                axxVar.setDuration(150L);
                fm4 fm4Var = swipeRefreshLayout.u;
                fm4Var.b = null;
                fm4Var.clearAnimation();
                swipeRefreshLayout.u.startAnimation(swipeRefreshLayout.C);
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        byte b = this.b;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        byte b = this.b;
    }

    private final void a(Animation animation) {
    }

    private final void b(Animation animation) {
    }

    private final void c(Animation animation) {
    }

    private final void d(Animation animation) {
    }
}
