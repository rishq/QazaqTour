package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.alltrails.bannertoolbar.BannerToolbar;
import com.alltrails.denali.view.DenaliTabLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ker implements dj20 {
    public final SwipeRefreshLayout a;
    public final ImageView b;
    public final ComposeView c;
    public final View d;
    public final FrameLayout e;
    public final FrameLayout f;
    public final ComposeView g;
    public final NestedScrollView h;
    public final AppBarLayout i;
    public final pcr j;
    public final CollapsingToolbarLayout k;
    public final edr l;
    public final fdr m;
    public final p03 n;
    public final pvd o;
    public final CoordinatorLayout p;
    public final DenaliTabLayout q;
    public final ConstraintLayout r;
    public final ConstraintLayout s;
    public final ViewPager2 t;
    public final SwipeRefreshLayout u;
    public final BannerToolbar v;

    public ker(SwipeRefreshLayout swipeRefreshLayout, ImageView imageView, ComposeView composeView, View view, FrameLayout frameLayout, FrameLayout frameLayout2, ComposeView composeView2, NestedScrollView nestedScrollView, AppBarLayout appBarLayout, pcr pcrVar, CollapsingToolbarLayout collapsingToolbarLayout, edr edrVar, fdr fdrVar, p03 p03Var, pvd pvdVar, CoordinatorLayout coordinatorLayout, DenaliTabLayout denaliTabLayout, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ViewPager2 viewPager2, SwipeRefreshLayout swipeRefreshLayout2, BannerToolbar bannerToolbar) {
        this.a = swipeRefreshLayout;
        this.b = imageView;
        this.c = composeView;
        this.d = view;
        this.e = frameLayout;
        this.f = frameLayout2;
        this.g = composeView2;
        this.h = nestedScrollView;
        this.i = appBarLayout;
        this.j = pcrVar;
        this.k = collapsingToolbarLayout;
        this.l = edrVar;
        this.m = fdrVar;
        this.n = p03Var;
        this.o = pvdVar;
        this.p = coordinatorLayout;
        this.q = denaliTabLayout;
        this.r = constraintLayout;
        this.s = constraintLayout2;
        this.t = viewPager2;
        this.u = swipeRefreshLayout2;
        this.v = bannerToolbar;
    }

    @Override // defpackage.dj20
    public final View getRoot() {
        return this.a;
    }
}
