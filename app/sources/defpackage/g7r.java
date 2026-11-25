package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g7r extends vb3 {
    public final f7r e;
    public final l8i f;

    public g7r(f7r f7rVar, l8i l8iVar) {
        super(1L);
        this.e = f7rVar;
        this.f = l8iVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        e7r e7rVar = (e7r) dj20Var;
        e7rVar.getClass();
        e7rVar.u = this.e;
        synchronized (e7rVar) {
            e7rVar.v |= 1;
        }
        e7rVar.m(21);
        e7rVar.p();
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.privacy_preference_header;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        g7r g7rVar = ub3Var instanceof g7r ? (g7r) ub3Var : null;
        return Intrinsics.f(g7rVar != null ? g7rVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = e7r.w;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        e7r e7rVar = (e7r) ek20.c(null, view, R.layout.privacy_preference_header);
        s7j.U(e7rVar, this.f);
        return e7rVar;
    }
}
