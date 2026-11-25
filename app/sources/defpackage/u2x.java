package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u2x extends vb3 {
    public final rpc e;
    public final mnc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2x(long j, rpc rpcVar, mnc mncVar) {
        super(j);
        mncVar.getClass();
        this.e = rpcVar;
        this.f = mncVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        foc focVar = (foc) dj20Var;
        focVar.getClass();
        focVar.s.setContent(new gh5(true, 1729092864, new t2x(this, (byte) 0)));
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.feed_star_rating;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        u2x u2xVar = ub3Var instanceof u2x ? (u2x) ub3Var : null;
        return Intrinsics.f(u2xVar != null ? u2xVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = foc.t;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        foc focVar = (foc) ek20.c(null, view, R.layout.feed_star_rating);
        s7j.U(focVar, this.f.a());
        return focVar;
    }
}
