package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class aj20 extends vb3 {
    public final String e;
    public final Function0 f;
    public final l8i g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj20(String str, Function0 function0, l8i l8iVar) {
        super(0L);
        str.getClass();
        this.e = str;
        this.f = function0;
        this.g = l8iVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        bj20 bj20Var = (bj20) dj20Var;
        bj20Var.getClass();
        bj20Var.s = this.e;
        synchronized (bj20Var) {
            bj20Var.w |= 2;
        }
        bj20Var.m(5);
        bj20Var.p();
        bj20Var.t = new zqi(this.f);
        synchronized (bj20Var) {
            bj20Var.w |= 1;
        }
        bj20Var.m(8);
        bj20Var.p();
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.view_all_list_item;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        aj20 aj20Var = ub3Var instanceof aj20 ? (aj20) ub3Var : null;
        return Intrinsics.f(aj20Var != null ? aj20Var.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = bj20.x;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        bj20 bj20Var = (bj20) ek20.c(null, view, R.layout.view_all_list_item);
        s7j.U(bj20Var, this.g);
        return bj20Var;
    }
}
