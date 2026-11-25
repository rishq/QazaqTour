package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.service.privacy.a;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g9r extends vb3 {
    public final r8r e;
    public final l8i f;
    public final s8r g;

    public g9r(r8r r8rVar, l8i l8iVar, s8r s8rVar) {
        super(r8rVar.a);
        this.e = r8rVar;
        this.f = l8iVar;
        this.g = s8rVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        h9r h9rVar = (h9r) dj20Var;
        h9rVar.getClass();
        h9rVar.t = this.e;
        synchronized (h9rVar) {
            h9rVar.u |= 1;
        }
        h9rVar.m(21);
        h9rVar.p();
        h9rVar.s.setEnabled(!Intrinsics.f(this.e.e, a.d.INSTANCE));
        h9rVar.s.setOnClickListener(new edq(this, (byte) 10));
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.privacy_settings_screen_item;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        g9r g9rVar = ub3Var instanceof g9r ? (g9r) ub3Var : null;
        return Intrinsics.f(g9rVar != null ? g9rVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = h9r.v;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        h9r h9rVar = (h9r) ek20.c(null, view, R.layout.privacy_settings_screen_item);
        s7j.U(h9rVar, this.f);
        return h9rVar;
    }
}
