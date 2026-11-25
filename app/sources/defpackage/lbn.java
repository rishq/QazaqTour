package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lbn extends vb3 {
    public final wan e;
    public final l8i f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lbn(wan wanVar, l8i l8iVar) {
        super(wanVar.b);
        l8iVar.getClass();
        this.e = wanVar;
        this.f = l8iVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        jbn jbnVar = (jbn) dj20Var;
        jbnVar.getClass();
        kbn kbnVar = (kbn) jbnVar;
        kbnVar.u = this.e;
        synchronized (kbnVar) {
            kbnVar.w |= 1;
        }
        kbnVar.m(21);
        kbnVar.p();
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.notification_settings_header;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        lbn lbnVar = ub3Var instanceof lbn ? (lbn) ub3Var : null;
        return Intrinsics.f(lbnVar != null ? lbnVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = jbn.v;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        jbn jbnVar = (jbn) ek20.c(null, view, R.layout.notification_settings_header);
        s7j.U(jbnVar, this.f);
        return jbnVar;
    }
}
