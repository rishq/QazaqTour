package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cz4 implements ik1 {
    public final /* synthetic */ CollapsingToolbarLayout a;

    public cz4(CollapsingToolbarLayout collapsingToolbarLayout) {
        this.a = collapsingToolbarLayout;
    }

    @Override // defpackage.ik1
    public final void a(AppBarLayout appBarLayout, int i) {
        CollapsingToolbarLayout collapsingToolbarLayout = this.a;
        az4 az4Var = collapsingToolbarLayout.l;
        collapsingToolbarLayout.x = i;
        i530 i530Var = collapsingToolbarLayout.z;
        int iD = i530Var != null ? i530Var.d() : 0;
        int childCount = collapsingToolbarLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = collapsingToolbarLayout.getChildAt(i2);
            bz4 bz4Var = (bz4) childAt.getLayoutParams();
            sl20 sl20VarB = CollapsingToolbarLayout.b(childAt);
            int i3 = bz4Var.a;
            if (i3 == 1) {
                sl20VarB.b(o41.j(-i, 0, ((collapsingToolbarLayout.getHeight() - CollapsingToolbarLayout.b(childAt).b) - childAt.getHeight()) - ((FrameLayout.LayoutParams) ((bz4) childAt.getLayoutParams())).bottomMargin));
            } else if (i3 == 2) {
                sl20VarB.b(Math.round((-i) * bz4Var.b));
            }
        }
        collapsingToolbarLayout.d();
        if (collapsingToolbarLayout.q != null && iD > 0) {
            WeakHashMap weakHashMap = tj20.a;
            collapsingToolbarLayout.postInvalidateOnAnimation();
        }
        int height = collapsingToolbarLayout.getHeight();
        WeakHashMap weakHashMap2 = tj20.a;
        int minimumHeight = (height - collapsingToolbarLayout.getMinimumHeight()) - iD;
        float scrimVisibleHeightTrigger = height - collapsingToolbarLayout.getScrimVisibleHeightTrigger();
        float f = minimumHeight;
        float fMin = Math.min(1.0f, scrimVisibleHeightTrigger / f);
        az4Var.e = fMin;
        az4Var.f = u.a(1.0f, fMin, 0.5f, fMin);
        az4Var.g = collapsingToolbarLayout.x + minimumHeight;
        az4Var.q(Math.abs(i) / f);
    }
}
