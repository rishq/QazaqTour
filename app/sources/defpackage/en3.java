package defpackage;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class en3 extends vb3 {
    public final l8i e;
    public final zb6 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public en3(l8i l8iVar, zb6 zb6Var, long j) {
        super(j);
        zb6Var.getClass();
        this.e = l8iVar;
        this.f = zb6Var;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        ec6 ec6Var = (ec6) dj20Var;
        ec6Var.getClass();
        ConstraintLayout constraintLayout = ec6Var.s;
        constraintLayout.getClass();
        vzd.B(constraintLayout, ec6Var.d.getContext().getString(R.string.accessibility_build_custom_route_click_label), new w1(this, (byte) 26));
    }

    @Override // defpackage.ub3
    public final int h() {
        return 0;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.content_list_build_custom_route_item;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        return ub3Var instanceof en3;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = ec6.t;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        ec6 ec6Var = (ec6) ek20.c(null, view, R.layout.content_list_build_custom_route_item);
        s7j.U(ec6Var, this.e);
        return ec6Var;
    }
}
