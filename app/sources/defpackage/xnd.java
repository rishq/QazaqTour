package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class xnd extends ek20 {
    public static final /* synthetic */ int v = 0;
    public final RecyclerView s;
    public final SwipeRefreshLayout t;
    public yqi u;

    public xnd(y68 y68Var, View view, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout) {
        super(y68Var, view, 0);
        this.s = recyclerView;
        this.t = swipeRefreshLayout;
    }
}
