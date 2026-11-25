package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.qazaqtour.snackbar.SnackbarView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class wxd extends ek20 {
    public static final /* synthetic */ int w = 0;
    public final SnackbarView s;
    public final RecyclerView t;
    public final SwipeRefreshLayout u;
    public yqi v;

    public wxd(y68 y68Var, View view, SnackbarView snackbarView, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout) {
        super(y68Var, view, 0);
        this.s = snackbarView;
        this.t = recyclerView;
        this.u = swipeRefreshLayout;
    }
}
