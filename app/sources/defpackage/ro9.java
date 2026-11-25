package defpackage;

import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ro9 extends vb3 {
    public final l8i e;
    public final q4i f;
    public final oy5 g;

    public ro9(long j, l8i l8iVar, q4i q4iVar, oy5 oy5Var) {
        super(j);
        this.e = l8iVar;
        this.f = q4iVar;
        this.g = oy5Var;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        so9 so9Var = (so9) dj20Var;
        so9Var.getClass();
        ComposeView composeView = so9Var.s;
        composeView.setVisibility(0);
        composeView.setViewCompositionStrategy(new fe20(this.e));
        composeView.setContent(new gh5(true, 929004109, new qo9(this, (byte) 0)));
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.downloaded_maps_plus_upsell_null_state;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = so9.t;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        so9 so9Var = (so9) ek20.c(null, view, R.layout.downloaded_maps_plus_upsell_null_state);
        s7j.U(so9Var, this.e);
        return so9Var;
    }
}
