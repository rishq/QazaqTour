package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ckf extends vb3 {
    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        ejc ejcVar = (ejc) dj20Var;
        ejcVar.getClass();
        ejcVar.u.setVisibility(8);
        ejcVar.t.setVisibility(8);
        ejcVar.s.setVisibility(0);
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.feed_cta_header_shimmer;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        return ub3Var instanceof ckf;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = ejc.v;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        ejc ejcVar = (ejc) ek20.c(null, view, R.layout.feed_cta_header_shimmer);
        ejcVar.getClass();
        return ejcVar;
    }
}
