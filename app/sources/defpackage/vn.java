package defpackage;

import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vn extends vb3 {
    public final l8i e;
    public final un f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vn(l8i l8iVar, un unVar, long j) {
        super(j);
        unVar.getClass();
        this.e = l8iVar;
        this.f = unVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        ((wn) dj20Var).getClass();
    }

    @Override // defpackage.ub3
    /* JADX INFO: renamed from: e */
    public final o8f d(View view) {
        view.getClass();
        o8f o8fVar = new o8f(l(view));
        ComposeView composeView = ((wn) o8fVar.b).s;
        composeView.setViewCompositionStrategy(new fe20(this.e));
        composeView.setContent(new gh5(true, -1689564828, new tn(this, (byte) 0)));
        return o8fVar;
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.activity_you_null_state_item;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        return ub3Var instanceof vn;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = wn.u;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        wn wnVar = (wn) ek20.c(null, view, R.layout.activity_you_null_state_item);
        s7j.U(wnVar, this.e);
        return wnVar;
    }

    @Override // defpackage.ub3
    public final boolean m(ub3 ub3Var) {
        ub3Var.getClass();
        return ub3Var instanceof vn;
    }
}
