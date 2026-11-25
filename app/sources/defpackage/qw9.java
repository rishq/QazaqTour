package defpackage;

import android.view.View;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qw9 extends vb3 {
    public final ax9 e;
    public final mr4 f;
    public final w7i g;

    public qw9(ax9 ax9Var, mr4 mr4Var, w7i w7iVar) {
        super(43L);
        this.e = ax9Var;
        this.f = mr4Var;
        this.g = w7iVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        pw9 pw9Var = (pw9) dj20Var;
        pw9Var.getClass();
        p9q.s(pw9Var, this.e, this.f, this.g);
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.dynamic_null_state;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        return (ub3Var instanceof qw9) && ((qw9) ub3Var).e == this.e;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        return pw9.a(view);
    }
}
