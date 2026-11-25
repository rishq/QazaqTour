package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v06 extends vb3 {
    public final w06 e;
    public final l8i f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v06(w06 w06Var, l8i l8iVar) {
        super(w06Var.b);
        l8iVar.getClass();
        this.e = w06Var;
        this.f = l8iVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        sii siiVar = (sii) dj20Var;
        siiVar.getClass();
        siiVar.t = siiVar.d.getContext().getString(R.string.blocked_members_description);
        synchronized (siiVar) {
            siiVar.u |= 1;
        }
        siiVar.m(12);
        siiVar.p();
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.list_item_connection_description_header;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        v06 v06Var = ub3Var instanceof v06 ? (v06) ub3Var : null;
        return Intrinsics.f(v06Var != null ? v06Var.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = sii.v;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        sii siiVar = (sii) ek20.c(null, view, R.layout.list_item_connection_description_header);
        s7j.U(siiVar, this.f);
        return siiVar;
    }
}
