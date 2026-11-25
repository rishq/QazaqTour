package defpackage;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class gfi extends ek20 {
    public static final /* synthetic */ int z = 0;
    public final RecyclerView s;
    public final AppBarLayout t;
    public final CoordinatorLayout u;
    public final SwipeRefreshLayout v;
    public final MaterialToolbar w;
    public boolean x;
    public yqi y;

    public gfi(y68 y68Var, View view, RecyclerView recyclerView, AppBarLayout appBarLayout, CoordinatorLayout coordinatorLayout, SwipeRefreshLayout swipeRefreshLayout, MaterialToolbar materialToolbar) {
        super(y68Var, view, 0);
        this.s = recyclerView;
        this.t = appBarLayout;
        this.u = coordinatorLayout;
        this.v = swipeRefreshLayout;
        this.w = materialToolbar;
    }

    public abstract void u(boolean z2);
}
