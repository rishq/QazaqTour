package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.alltrails.seemoreview.SeeMoreView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class wnc extends ek20 {
    public static final /* synthetic */ int D = 0;
    public final TextView A;
    public npc B;
    public pqt C;
    public final TextView s;
    public final ConstraintLayout t;
    public final TextView u;
    public final SeeMoreView v;
    public final RecyclerView w;
    public final FrameLayout x;
    public final ConstraintLayout y;
    public final ImageView z;

    public wnc(y68 y68Var, View view, TextView textView, ConstraintLayout constraintLayout, TextView textView2, SeeMoreView seeMoreView, RecyclerView recyclerView, FrameLayout frameLayout, ConstraintLayout constraintLayout2, ImageView imageView, TextView textView3) {
        super(y68Var, view, 0);
        this.s = textView;
        this.t = constraintLayout;
        this.u = textView2;
        this.v = seeMoreView;
        this.w = recyclerView;
        this.x = frameLayout;
        this.y = constraintLayout2;
        this.z = imageView;
        this.A = textView3;
    }
}
