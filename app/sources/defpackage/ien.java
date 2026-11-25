package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ien extends vb3 {
    public final l8i e;
    public final pen f;
    public final nen g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ien(l8i l8iVar, pen penVar, nen nenVar, long j) {
        super(j);
        l8iVar.getClass();
        nenVar.getClass();
        this.e = l8iVar;
        this.f = penVar;
        this.g = nenVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        gen genVar = (gen) dj20Var;
        genVar.getClass();
        genVar.v(this.f);
        genVar.u(this.g);
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.null_state_centered;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        if (ub3Var instanceof ien) {
            return ((ien) ub3Var).f.equals(this.f);
        }
        return false;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = gen.v;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        gen genVar = (gen) ek20.c(null, view, R.layout.null_state_centered);
        genVar.s(this.e);
        return genVar;
    }
}
