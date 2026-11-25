package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qc6 extends vb3 {
    public final te6 e;

    public qc6(te6 te6Var) {
        this.e = te6Var;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        ((oc6) dj20Var).getClass();
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.content_list_footer;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        return ub3Var instanceof qc6;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = oc6.u;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        oc6 oc6Var = (oc6) ek20.c(null, view, R.layout.content_list_footer);
        oc6Var.t.setOnClickListener(new go(this, (byte) 6));
        return oc6Var;
    }

    @Override // defpackage.ub3
    public final boolean m(ub3 ub3Var) {
        ub3Var.getClass();
        return ub3Var instanceof qc6;
    }
}
