package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m7c extends vb3 {
    public final g8c e;
    public final w7c f;

    public m7c(g8c g8cVar, w7c w7cVar) {
        super(g8cVar.a);
        this.e = g8cVar;
        this.f = w7cVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        tii tiiVar = (tii) dj20Var;
        tiiVar.getClass();
        tiiVar.s.setOnClickListener(new go(this, HttpConstants.CR));
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.list_item_facebook_account_linked;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        m7c m7cVar = ub3Var instanceof m7c ? (m7c) ub3Var : null;
        return Intrinsics.f(m7cVar != null ? m7cVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = tii.t;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        tii tiiVar = (tii) ek20.c(null, view, R.layout.list_item_facebook_account_linked);
        l8i viewLifecycleOwner = this.f.a.getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        s7j.U(tiiVar, viewLifecycleOwner);
        return tiiVar;
    }
}
