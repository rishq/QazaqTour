package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pyr extends vb3 {
    public final l8i e;
    public final oyr f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pyr(long j, l8i l8iVar, oyr oyrVar) {
        super(j);
        l8iVar.getClass();
        oyrVar.getClass();
        this.e = l8iVar;
        this.f = oyrVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        qyr qyrVar = (qyr) dj20Var;
        qyrVar.getClass();
        qyrVar.t = this.f;
        synchronized (qyrVar) {
            qyrVar.u |= 1;
        }
        qyrVar.m(30);
        qyrVar.p();
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.ratings_breakdown;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        oyr oyrVar;
        ub3Var.getClass();
        pyr pyrVar = ub3Var instanceof pyr ? (pyr) ub3Var : null;
        if (pyrVar == null || (oyrVar = pyrVar.f) == null) {
            return false;
        }
        return oyrVar.equals(this.f);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = qyr.v;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        qyr qyrVar = (qyr) ek20.c(null, view, R.layout.ratings_breakdown);
        s7j.U(qyrVar, this.e);
        return qyrVar;
    }
}
