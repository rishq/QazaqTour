package defpackage;

import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gu7 extends vb3 {
    public final l8i e;
    public final oy5 f;

    public gu7(long j, oy5 oy5Var, l8i l8iVar) {
        super(j);
        this.e = l8iVar;
        this.f = oy5Var;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        ((du7) dj20Var).getClass();
    }

    @Override // defpackage.ub3
    /* JADX INFO: renamed from: e */
    public final o8f d(View view) {
        view.getClass();
        o8f o8fVar = new o8f(l(view));
        ComposeView composeView = ((du7) o8fVar.b).s;
        composeView.setViewCompositionStrategy(new fe20(this.e));
        composeView.setContent(new gh5(true, 1696899084, new fu7(this, (byte) 0)));
        return o8fVar;
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.custom_routes_cta_container;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        return ub3Var instanceof gu7;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = du7.t;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        du7 du7Var = (du7) ek20.c(null, view, R.layout.custom_routes_cta_container);
        s7j.U(du7Var, this.e);
        return du7Var;
    }

    @Override // defpackage.ub3
    public final boolean m(ub3 ub3Var) {
        ub3Var.getClass();
        return ub3Var instanceof gu7;
    }
}
