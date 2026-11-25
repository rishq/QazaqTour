package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lc6 extends vb3 {
    public final mf6 e;
    public final l8i f;

    public lc6(mf6 mf6Var, l8i l8iVar) {
        this.e = mf6Var;
        this.f = l8iVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        jc6 jc6Var = (jc6) dj20Var;
        jc6Var.getClass();
        TextView textView = jc6Var.s;
        textView.setOnClickListener(new go(this, (byte) 5));
        mf6 mf6Var = this.e;
        textView.setText(mf6Var.b);
        textView.setVisibility(mf6Var.d ? 0 : 8);
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.content_list_description_field_container;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        lc6 lc6Var = ub3Var instanceof lc6 ? (lc6) ub3Var : null;
        return Intrinsics.f(lc6Var != null ? lc6Var.e.b : null, this.e.b);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = jc6.t;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        jc6 jc6Var = (jc6) ek20.c(null, view, R.layout.content_list_description_field_container);
        s7j.U(jc6Var, this.f);
        return jc6Var;
    }

    @Override // defpackage.ub3
    public final boolean m(ub3 ub3Var) {
        ub3Var.getClass();
        return ub3Var instanceof lc6;
    }
}
