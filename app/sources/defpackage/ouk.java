package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ouk extends vb3 {
    public final l8i e;
    public final tck f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ouk(l8i l8iVar, tck tckVar) {
        super(1310L);
        l8iVar.getClass();
        this.e = l8iVar;
        this.f = tckVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        oa5 oa5Var = (oa5) dj20Var;
        oa5Var.getClass();
        oa5Var.t.setText(oa5Var.d.getResources().getString(R.string.community_member_search_prompt));
        oa5Var.s.setOnClickListener(new go(this, (byte) 27));
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.community_prompt_item;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        ouk oukVar = ub3Var instanceof ouk ? (ouk) ub3Var : null;
        return oukVar != null && oukVar.c == this.c;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = oa5.u;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        oa5 oa5Var = (oa5) ek20.c(null, view, R.layout.community_prompt_item);
        s7j.U(oa5Var, this.e);
        return oa5Var;
    }
}
