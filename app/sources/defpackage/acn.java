package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class acn extends vb3 {
    public final yan e;

    public acn(yan yanVar) {
        super(yanVar.b);
        this.e = yanVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        kji kjiVar = (kji) dj20Var;
        kjiVar.getClass();
        kjiVar.t = this.e;
        synchronized (kjiVar) {
            kjiVar.v |= 1;
        }
        kjiVar.m(3);
        kjiVar.p();
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.list_item_settings_spacer;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        acn acnVar = ub3Var instanceof acn ? (acn) ub3Var : null;
        return Intrinsics.f(acnVar != null ? acnVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = kji.w;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        kji kjiVar = (kji) ek20.c(null, view, R.layout.list_item_settings_spacer);
        kjiVar.getClass();
        return kjiVar;
    }
}
