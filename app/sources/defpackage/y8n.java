package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y8n extends vb3 {
    public final long e;
    public final tcn f;

    public y8n(long j, tcn tcnVar) {
        super(j);
        this.e = j;
        this.f = tcnVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        ((w8n) dj20Var).getClass();
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.notification_divider;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        y8n y8nVar = ub3Var instanceof y8n ? (y8n) ub3Var : null;
        return y8nVar != null && y8nVar.e == this.e;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = w8n.t;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        w8n w8nVar = (w8n) ek20.c(null, view, R.layout.notification_divider);
        s7j.U(w8nVar, this.f.a());
        return w8nVar;
    }
}
