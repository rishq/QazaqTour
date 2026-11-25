package defpackage;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t0d extends vb3 {
    public final l8i e;
    public final wf6 f;

    public t0d(l8i l8iVar, wf6 wf6Var) {
        super(wf6Var.a);
        this.e = l8iVar;
        this.f = wf6Var;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        mc6 mc6Var = (mc6) dj20Var;
        mc6Var.getClass();
        mc6Var.u.setOnClickListener(new go(this, (byte) 18));
    }

    @Override // defpackage.ub3
    /* JADX INFO: renamed from: e */
    public final o8f d(View view) {
        view.getClass();
        o8f o8fVar = new o8f(l(view));
        dj20 dj20Var = o8fVar.b;
        dj20Var.getClass();
        mc6 mc6Var = (mc6) dj20Var;
        Resources resources = mc6Var.d.getResources();
        ComposeView composeView = mc6Var.s;
        ViewGroup.LayoutParams layoutParams = composeView.getLayoutParams();
        layoutParams.getClass();
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = resources.getDimensionPixelSize(R.dimen.space_24);
        ViewGroup.LayoutParams layoutParams2 = mc6Var.u.getLayoutParams();
        layoutParams2.getClass();
        ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = resources.getDimensionPixelSize(R.dimen.space_16);
        composeView.setViewCompositionStrategy(new fe20(this.e));
        composeView.setContent(new gh5(true, 1024390835, new r07(this, (byte) 24)));
        return o8fVar;
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.content_list_filter_sort_bar;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        return ub3Var instanceof t0d;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = mc6.v;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        mc6 mc6Var = (mc6) ek20.c(null, view, R.layout.content_list_filter_sort_bar);
        s7j.U(mc6Var, this.e);
        return mc6Var;
    }

    @Override // defpackage.ub3
    public final boolean m(ub3 ub3Var) {
        ub3Var.getClass();
        return ub3Var instanceof t0d;
    }
}
