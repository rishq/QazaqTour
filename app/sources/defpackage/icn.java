package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class icn extends vb3 {
    public final tcn e;

    public icn(long j, tcn tcnVar) {
        super(j);
        this.e = tcnVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        ((gcn) dj20Var).getClass();
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.notification_shimmer;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        icn icnVar = ub3Var instanceof icn ? (icn) ub3Var : null;
        return icnVar != null && icnVar.c == this.c;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = gcn.v;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        gcn gcnVar = (gcn) ek20.c(null, view, R.layout.notification_shimmer);
        s7j.U(gcnVar, this.e.a());
        return gcnVar;
    }
}
