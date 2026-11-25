package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v15 extends vb3 {
    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        ((w15) dj20Var).getClass();
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.comment_header;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        return (ub3Var instanceof g35) && ((g35) ub3Var).c == this.c;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = w15.t;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        w15 w15Var = (w15) ek20.c(null, view, R.layout.comment_header);
        w15Var.getClass();
        return w15Var;
    }
}
