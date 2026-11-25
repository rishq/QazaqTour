package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rbn extends vb3 {
    public final xan e;
    public final l8i f;
    public final Function1 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rbn(xan xanVar, l8i l8iVar, Function1 function1) {
        super(xanVar.b);
        l8iVar.getClass();
        this.e = xanVar;
        this.f = l8iVar;
        this.g = function1;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        obn obnVar = (obn) dj20Var;
        obnVar.getClass();
        pbn pbnVar = (pbn) obnVar;
        pbnVar.v = this.e;
        synchronized (pbnVar) {
            pbnVar.x |= 1;
        }
        pbnVar.m(21);
        pbnVar.p();
        obnVar.u.setOnClickListener(new qbn(obnVar, this));
        obnVar.t.setOnClickListener(new qbn(this, obnVar));
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.notification_settings_row;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        rbn rbnVar = ub3Var instanceof rbn ? (rbn) ub3Var : null;
        return Intrinsics.f(rbnVar != null ? rbnVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = obn.w;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        obn obnVar = (obn) ek20.c(null, view, R.layout.notification_settings_row);
        s7j.U(obnVar, this.f);
        return obnVar;
    }
}
