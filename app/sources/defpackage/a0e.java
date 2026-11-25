package defpackage;

import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.bannertoolbar.BannerToolbar;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a0e extends ek20 {
    public static final /* synthetic */ int x = 0;
    public final ComposeView s;
    public final ComposeView t;
    public final ker u;
    public final ConstraintLayout v;
    public final BannerToolbar w;

    public a0e(y68 y68Var, View view, ComposeView composeView, ComposeView composeView2, ker kerVar, ConstraintLayout constraintLayout, BannerToolbar bannerToolbar) {
        super(y68Var, view, 0);
        this.s = composeView;
        this.t = composeView2;
        this.u = kerVar;
        this.v = constraintLayout;
        this.w = bannerToolbar;
    }
}
