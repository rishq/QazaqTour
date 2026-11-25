package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x36 extends vb3 {
    public final String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x36(long j, String str) {
        super(j);
        str.getClass();
        this.e = str;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        k55 k55Var = (k55) dj20Var;
        k55Var.getClass();
        k55Var.t = this.e;
        synchronized (k55Var) {
            k55Var.u |= 1;
        }
        k55Var.m(50);
        k55Var.p();
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.community_connection_header;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        x36 x36Var = ub3Var instanceof x36 ? (x36) ub3Var : null;
        return Intrinsics.f(x36Var != null ? x36Var.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = k55.v;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        k55 k55Var = (k55) ek20.c(null, view, R.layout.community_connection_header);
        k55Var.getClass();
        return k55Var;
    }
}
