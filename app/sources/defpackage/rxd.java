package defpackage;

import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class rxd extends ek20 {
    public static final /* synthetic */ int z = 0;
    public final LinearLayoutCompat s;
    public final RecyclerView t;
    public final SwipeRefreshLayout u;
    public final pw9 v;
    public final Toolbar w;
    public yqi x;
    public xme y;

    public rxd(y68 y68Var, View view, LinearLayoutCompat linearLayoutCompat, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, pw9 pw9Var, Toolbar toolbar) {
        super(y68Var, view, 2);
        this.s = linearLayoutCompat;
        this.t = recyclerView;
        this.u = swipeRefreshLayout;
        this.v = pw9Var;
        this.w = toolbar;
    }
}
