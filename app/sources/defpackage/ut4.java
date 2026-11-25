package defpackage;

import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ut4 extends vb3 {
    public final yx4 e;
    public final l8i f;
    public final oy5 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ut4(long j, yx4 yx4Var, l8i l8iVar, oy5 oy5Var) {
        super(j);
        yx4Var.getClass();
        this.e = yx4Var;
        this.f = l8iVar;
        this.g = oy5Var;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        ((rt4) dj20Var).getClass();
    }

    @Override // defpackage.ub3
    /* JADX INFO: renamed from: e */
    public final o8f d(View view) {
        view.getClass();
        o8f o8fVar = new o8f(l(view));
        ComposeView composeView = ((rt4) o8fVar.b).s;
        composeView.setViewCompositionStrategy(new fe20(this.f));
        composeView.setContent(new gh5(true, 1057964411, new tt4(this, (byte) 0)));
        return o8fVar;
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.collab_list_bubble_stack_container;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        return ub3Var instanceof ut4;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = rt4.t;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        rt4 rt4Var = (rt4) ek20.c(null, view, R.layout.collab_list_bubble_stack_container);
        s7j.U(rt4Var, this.f);
        return rt4Var;
    }

    @Override // defpackage.ub3
    public final boolean m(ub3 ub3Var) {
        ub3Var.getClass();
        return ub3Var instanceof ut4;
    }
}
