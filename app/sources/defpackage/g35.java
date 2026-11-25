package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class g35 extends vb3 {
    public final djv e;

    public g35(djv djvVar) {
        super(Long.MIN_VALUE);
        this.e = djvVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        f35 f35Var = (f35) dj20Var;
        f35Var.getClass();
        f35Var.d.setOnClickListener(new go(this, (byte) 4));
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.comment_view_previous_comments;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        return (ub3Var instanceof g35) && ((g35) ub3Var).c == this.c;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = f35.t;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        f35 f35Var = (f35) ek20.c(null, view, R.layout.comment_view_previous_comments);
        f35Var.getClass();
        return f35Var;
    }
}
