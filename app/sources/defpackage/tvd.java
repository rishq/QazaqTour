package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class tvd extends ek20 {
    public static final /* synthetic */ int E = 0;
    public final ConstraintLayout A;
    public final RecyclerView B;
    public final TextView C;
    public dl D;
    public final ImageButton s;
    public final gen t;
    public final TextView u;
    public final ConstraintLayout v;
    public final TextView w;
    public final FrameLayout x;
    public final ConstraintLayout y;
    public final View z;

    public tvd(y68 y68Var, View view, ImageButton imageButton, gen genVar, TextView textView, ConstraintLayout constraintLayout, TextView textView2, FrameLayout frameLayout, ConstraintLayout constraintLayout2, View view2, ConstraintLayout constraintLayout3, RecyclerView recyclerView, TextView textView3) {
        super(y68Var, view, 8);
        this.s = imageButton;
        this.t = genVar;
        this.u = textView;
        this.v = constraintLayout;
        this.w = textView2;
        this.x = frameLayout;
        this.y = constraintLayout2;
        this.z = view2;
        this.A = constraintLayout3;
        this.B = recyclerView;
        this.C = textView3;
    }
}
