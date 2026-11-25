package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p4j extends vb3 {
    public final l8i e;
    public final String f;
    public final s7c g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4j(l8i l8iVar, String str, s7c s7cVar) {
        super(UUID.randomUUID().getLeastSignificantBits());
        l8iVar.getClass();
        str.getClass();
        this.e = l8iVar;
        this.f = str;
        this.g = s7cVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        oa5 oa5Var = (oa5) dj20Var;
        oa5Var.getClass();
        oa5Var.t.setText(this.f);
        oa5Var.s.setOnClickListener(new go(this, (byte) 23));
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
        p4j p4jVar = ub3Var instanceof p4j ? (p4j) ub3Var : null;
        return p4jVar != null && p4jVar.c == this.c && Intrinsics.f(p4jVar.f, this.f);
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
