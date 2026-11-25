package defpackage;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q85 extends vb3 {
    public final kjc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q85(kjc kjcVar) {
        super(kjcVar.c);
        kjcVar.getClass();
        this.e = kjcVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        oii oiiVar = (oii) dj20Var;
        oiiVar.getClass();
        ConstraintLayout constraintLayout = oiiVar.a;
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (layoutParams == null) {
            k530.j("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            Resources resources = constraintLayout.getContext().getResources();
            kjc kjcVar = this.e;
            marginLayoutParams.setMargins(resources.getDimensionPixelSize(kjcVar.d), constraintLayout.getContext().getResources().getDimensionPixelSize(kjcVar.f), constraintLayout.getContext().getResources().getDimensionPixelSize(kjcVar.e), constraintLayout.getContext().getResources().getDimensionPixelSize(kjcVar.g));
        }
        constraintLayout.setLayoutParams(layoutParams);
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.list_item_community_generic_divider;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        q85 q85Var = ub3Var instanceof q85 ? (q85) ub3Var : null;
        return Intrinsics.f(q85Var != null ? q85Var.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        return new oii((ConstraintLayout) view);
    }
}
