package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jie extends vb3 {
    public final gpc e;
    public final Function1 f;
    public final l8i g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jie(gpc gpcVar, Function1 function1, l8i l8iVar) {
        super(gpcVar.a);
        l8iVar.getClass();
        this.e = gpcVar;
        this.f = function1;
        this.g = l8iVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        pii piiVar = (pii) dj20Var;
        piiVar.getClass();
        piiVar.s.setBackground(piiVar.d.getContext().getDrawable(this.e.b));
        piiVar.t = new ari(this.f, Integer.valueOf(i));
        synchronized (piiVar) {
            piiVar.v |= 1;
        }
        piiVar.m(7);
        piiVar.p();
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.list_item_community_generic_overflow;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        jie jieVar = ub3Var instanceof jie ? (jie) ub3Var : null;
        return Intrinsics.f(jieVar != null ? jieVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = pii.w;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        pii piiVar = (pii) ek20.c(null, view, R.layout.list_item_community_generic_overflow);
        s7j.U(piiVar, this.g);
        return piiVar;
    }
}
