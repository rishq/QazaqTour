package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.seemoreview.SeeMoreView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class z5q extends ek20 {
    public static final /* synthetic */ int A = 0;
    public final ConstraintLayout s;
    public final TextView t;
    public final SeeMoreView u;
    public final ImageView v;
    public final View w;
    public final TextView x;
    public final TextView y;
    public l6q z;

    public z5q(y68 y68Var, View view, ConstraintLayout constraintLayout, TextView textView, SeeMoreView seeMoreView, ImageView imageView, View view2, TextView textView2, TextView textView3) {
        super(y68Var, view, 0);
        this.s = constraintLayout;
        this.t = textView;
        this.u = seeMoreView;
        this.v = imageView;
        this.w = view2;
        this.x = textView2;
        this.y = textView3;
    }

    public abstract void u(l6q l6qVar);
}
