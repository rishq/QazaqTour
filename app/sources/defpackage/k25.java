package defpackage;

import android.content.Context;
import android.view.View;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k25 extends vb3 {
    public final l8i e;

    public k25(l8i l8iVar) {
        super(1L);
        this.e = l8iVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        een eenVar = (een) dj20Var;
        eenVar.getClass();
        Context context = eenVar.d.getContext();
        String string = context.getString(R.string.comments_null_state_title);
        eenVar.w(new pen(R.drawable.illustration_denali_butterfly_multiple, string, sh5.p(context, R.string.comments_null_state_message, string), (String) null, context.getResources().getDimension(R.dimen.comment_null_state_vertical_margin), context.getResources().getDimension(R.dimen.comment_null_state_vertical_margin), 24));
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.null_state;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        return ub3Var instanceof k25;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        een eenVarU = een.u(view);
        s7j.U(eenVarU, this.e);
        return eenVarU;
    }
}
