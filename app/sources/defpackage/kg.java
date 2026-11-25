package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kg extends vb3 {
    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.activity_card_shimmer;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        kg kgVar = ub3Var instanceof kg ? (kg) ub3Var : null;
        return kgVar != null && kgVar.c == this.c;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = ig.t;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        ig igVar = (ig) ek20.c(null, view, R.layout.activity_card_shimmer);
        igVar.getClass();
        return igVar;
    }
}
