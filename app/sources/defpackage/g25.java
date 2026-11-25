package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class g25 extends vb3 {
    public final f25 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g25(long j, f25 f25Var) {
        super(j);
        f25Var.getClass();
        this.e = f25Var;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        h25 h25Var = (h25) dj20Var;
        h25Var.getClass();
        i25 i25Var = (i25) h25Var;
        i25Var.A = new j25(this.e);
        synchronized (i25Var) {
            i25Var.C |= 1;
        }
        i25Var.m(3);
        i25Var.p();
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.comment_item_shimmer;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        if (!(ub3Var instanceof g25)) {
            return false;
        }
        g25 g25Var = (g25) ub3Var;
        return g25Var.c == this.c && g25Var.e == this.e;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = h25.B;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        h25 h25Var = (h25) ek20.c(null, view, R.layout.comment_item_shimmer);
        h25Var.getClass();
        return h25Var;
    }
}
