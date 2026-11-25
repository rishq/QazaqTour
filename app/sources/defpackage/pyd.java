package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class pyd extends ek20 {
    public static final /* synthetic */ int y = 0;
    public final gen s;
    public final ConstraintLayout t;
    public final SwipeRefreshLayout u;
    public final TextView v;
    public final ConstraintLayout w;
    public dl x;

    public pyd(y68 y68Var, View view, gen genVar, ConstraintLayout constraintLayout, SwipeRefreshLayout swipeRefreshLayout, TextView textView, ConstraintLayout constraintLayout2) {
        super(y68Var, view, 7);
        this.s = genVar;
        this.t = constraintLayout;
        this.u = swipeRefreshLayout;
        this.v = textView;
        this.w = constraintLayout2;
    }
}
