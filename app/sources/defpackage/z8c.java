package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z8c extends vb3 {
    public final g8c e;
    public final w7c f;

    public z8c(g8c g8cVar, w7c w7cVar) {
        super(g8cVar.a);
        this.e = g8cVar;
        this.f = w7cVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        ((zii) dj20Var).getClass();
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.list_item_facebook_shimmer;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        z8c z8cVar = ub3Var instanceof z8c ? (z8c) ub3Var : null;
        return Intrinsics.f(z8cVar != null ? z8cVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = zii.v;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        zii ziiVar = (zii) ek20.c(null, view, R.layout.list_item_facebook_shimmer);
        l8i viewLifecycleOwner = this.f.a.getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        s7j.U(ziiVar, viewLifecycleOwner);
        return ziiVar;
    }
}
