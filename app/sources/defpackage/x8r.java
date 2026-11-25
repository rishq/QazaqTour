package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x8r extends vb3 {
    public final n8r e;
    public final l8i f;
    public final s8r g;

    public x8r(n8r n8rVar, l8i l8iVar, s8r s8rVar) {
        super(n8rVar.a);
        this.e = n8rVar;
        this.f = l8iVar;
        this.g = s8rVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        y8r y8rVar = (y8r) dj20Var;
        y8rVar.getClass();
        y8rVar.s = this.e;
        synchronized (y8rVar) {
            y8rVar.w |= 1;
        }
        y8rVar.m(21);
        y8rVar.p();
        y8rVar.t = new zqi(new w8r(this, (byte) 0));
        synchronized (y8rVar) {
            y8rVar.w |= 2;
        }
        y8rVar.m(7);
        y8rVar.p();
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.privacy_settings_screen_clickable_item;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        x8r x8rVar = ub3Var instanceof x8r ? (x8r) ub3Var : null;
        return Intrinsics.f(x8rVar != null ? x8rVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = y8r.x;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        y8r y8rVar = (y8r) ek20.c(null, view, R.layout.privacy_settings_screen_clickable_item);
        s7j.U(y8rVar, this.f);
        return y8rVar;
    }
}
