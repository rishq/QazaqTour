package defpackage;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.qazaqtour.snackbar.SnackbarView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class u55 extends ek20 {
    public static final /* synthetic */ int y = 0;
    public final RecyclerView s;
    public final SwipeRefreshLayout t;
    public final SnackbarView u;
    public final RecyclerView v;
    public final Toolbar w;
    public pl40 x;

    public u55(y68 y68Var, View view, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, SnackbarView snackbarView, RecyclerView recyclerView2, Toolbar toolbar) {
        super(y68Var, view, 3);
        this.s = recyclerView;
        this.t = swipeRefreshLayout;
        this.u = snackbarView;
        this.v = recyclerView2;
        this.w = toolbar;
    }
}
