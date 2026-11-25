package defpackage;

import android.content.Context;
import android.view.View;
import com.alltrails.alltrails.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nuk extends vb3 {
    public final l8i e;
    public final String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nuk(l8i l8iVar, String str) {
        super(str.hashCode());
        l8iVar.getClass();
        str.getClass();
        this.e = l8iVar;
        this.f = str;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        een eenVar = (een) dj20Var;
        eenVar.getClass();
        Context context = eenVar.d.getContext();
        String string = context.getString(R.string.no_results);
        string.getClass();
        String string2 = context.getString(R.string.no_results_message, this.f);
        string2.getClass();
        eenVar.w(new pen(R.drawable.illustration_denali_binoculars, string, string2, (String) null, context.getResources().getDimension(R.dimen.community_member_search_null_state_top_margin), 0.0f, 88));
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.null_state;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        return (ub3Var instanceof nuk) && Intrinsics.f(((nuk) ub3Var).f, this.f);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        een eenVarU = een.u(view);
        s7j.U(eenVarU, this.e);
        return eenVarU;
    }
}
