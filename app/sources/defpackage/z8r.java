package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z8r extends vb3 {
    public final o8r e;
    public final l8i f;

    public z8r(o8r o8rVar, l8i l8iVar) {
        super(o8rVar.a);
        this.e = o8rVar;
        this.f = l8iVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        a9r a9rVar = (a9r) dj20Var;
        a9rVar.getClass();
        b9r b9rVar = (b9r) a9rVar;
        b9rVar.t = this.e;
        synchronized (b9rVar) {
            b9rVar.v |= 1;
        }
        b9rVar.m(21);
        b9rVar.p();
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.privacy_settings_screen_description;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        z8r z8rVar = ub3Var instanceof z8r ? (z8r) ub3Var : null;
        return Intrinsics.f(z8rVar != null ? z8rVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = a9r.u;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        a9r a9rVar = (a9r) ek20.c(null, view, R.layout.privacy_settings_screen_description);
        s7j.U(a9rVar, this.f);
        return a9rVar;
    }
}
