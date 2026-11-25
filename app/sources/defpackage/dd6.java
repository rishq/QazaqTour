package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.appbar.MaterialToolbar;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class dd6 extends ek20 {
    public static final /* synthetic */ int I = 0;
    public final SwipeRefreshLayout A;
    public final SwipeRefreshLayout B;
    public final TextView C;
    public final MaterialToolbar D;
    public final CollapsingToolbarLayout E;
    public final ComposeView F;
    public final ComposeView G;
    public n640 H;
    public final AppBarLayout s;
    public final RecyclerView t;
    public final CoordinatorLayout u;
    public final CoordinatorLayout v;
    public final FrameLayout w;
    public final ComposeView x;
    public final ComposeView y;
    public final RecyclerView z;

    public dd6(y68 y68Var, View view, AppBarLayout appBarLayout, RecyclerView recyclerView, CoordinatorLayout coordinatorLayout, CoordinatorLayout coordinatorLayout2, FrameLayout frameLayout, ComposeView composeView, ComposeView composeView2, RecyclerView recyclerView2, SwipeRefreshLayout swipeRefreshLayout, SwipeRefreshLayout swipeRefreshLayout2, TextView textView, MaterialToolbar materialToolbar, CollapsingToolbarLayout collapsingToolbarLayout, ComposeView composeView3, ComposeView composeView4) {
        super(y68Var, view, 3);
        this.s = appBarLayout;
        this.t = recyclerView;
        this.u = coordinatorLayout;
        this.v = coordinatorLayout2;
        this.w = frameLayout;
        this.x = composeView;
        this.y = composeView2;
        this.z = recyclerView2;
        this.A = swipeRefreshLayout;
        this.B = swipeRefreshLayout2;
        this.C = textView;
        this.D = materialToolbar;
        this.E = collapsingToolbarLayout;
        this.F = composeView3;
        this.G = composeView4;
    }
}
