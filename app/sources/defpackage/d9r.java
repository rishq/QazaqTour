package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d9r extends vb3 {
    public final q8r e;
    public final l8i f;

    public d9r(q8r q8rVar, l8i l8iVar) {
        super(q8rVar.a);
        this.e = q8rVar;
        this.f = l8iVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        e9r e9rVar = (e9r) dj20Var;
        e9rVar.getClass();
        f9r f9rVar = (f9r) e9rVar;
        f9rVar.t = this.e;
        synchronized (f9rVar) {
            f9rVar.v |= 1;
        }
        f9rVar.m(21);
        f9rVar.p();
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.privacy_settings_screen_header;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        d9r d9rVar = ub3Var instanceof d9r ? (d9r) ub3Var : null;
        return Intrinsics.f(d9rVar != null ? d9rVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = e9r.u;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        e9r e9rVar = (e9r) ek20.c(null, view, R.layout.privacy_settings_screen_header);
        s7j.U(e9rVar, this.f);
        return e9rVar;
    }
}
