package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ng extends vb3 {
    public final l8i e;

    public ng(hf6 hf6Var, l8i l8iVar) {
        super(hf6Var.a);
        this.e = l8iVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        ((lg) dj20Var).getClass();
    }

    @Override // defpackage.ub3
    /* JADX INFO: renamed from: e */
    public final o8f d(View view) {
        view.getClass();
        o8f o8fVar = new o8f(l(view));
        ((lg) o8fVar.b).s.setContent(new gh5(true, 1494693969, new kb(this)));
        return o8fVar;
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.activity_card_skeleton_loader;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        return ub3Var instanceof ng;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = lg.u;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        lg lgVar = (lg) ek20.c(null, view, R.layout.activity_card_skeleton_loader);
        s7j.U(lgVar, this.e);
        return lgVar;
    }
}
