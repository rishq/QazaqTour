package defpackage;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.qazaqtour.snackbar.SnackbarView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class uyd extends ek20 {
    public static final /* synthetic */ int B = 0;
    public bis A;
    public final SnackbarView s;
    public final View t;
    public final TextInputEditText u;
    public final TextInputLayout v;
    public final RecyclerView w;
    public final SwipeRefreshLayout x;
    public final Toolbar y;
    public ftg z;

    public uyd(y68 y68Var, View view, SnackbarView snackbarView, View view2, TextInputEditText textInputEditText, TextInputLayout textInputLayout, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, Toolbar toolbar) {
        super(y68Var, view, 4);
        this.s = snackbarView;
        this.t = view2;
        this.u = textInputEditText;
        this.v = textInputLayout;
        this.w = recyclerView;
        this.x = swipeRefreshLayout;
        this.y = toolbar;
    }
}
