package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d9n extends vb3 {
    public final s7n e;
    public final tcn f;

    public d9n(int i, s7n s7nVar, tcn tcnVar) {
        super(i);
        this.e = s7nVar;
        this.f = tcnVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        c9n c9nVar = (c9n) dj20Var;
        c9nVar.getClass();
        c9nVar.s = new tx9(this.e);
        synchronized (c9nVar) {
            c9nVar.u |= 1;
        }
        c9nVar.m(21);
        c9nVar.p();
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.notification_header;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        d9n d9nVar = ub3Var instanceof d9n ? (d9n) ub3Var : null;
        return Intrinsics.f(d9nVar != null ? d9nVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = c9n.v;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        c9n c9nVar = (c9n) ek20.c(null, view, R.layout.notification_header);
        s7j.U(c9nVar, this.f.a());
        return c9nVar;
    }
}
