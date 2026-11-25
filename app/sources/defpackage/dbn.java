package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dbn extends vb3 {
    public final van e;

    public dbn(van vanVar) {
        super(vanVar.b);
        this.e = vanVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        jji jjiVar = (jji) dj20Var;
        jjiVar.getClass();
        ConstraintLayout constraintLayout = jjiVar.a;
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (layoutParams == null) {
            k530.j("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMargins(constraintLayout.getContext().getResources().getDimensionPixelSize(R.dimen.space_24), constraintLayout.getContext().getResources().getDimensionPixelSize(R.dimen.spacer_empty), constraintLayout.getContext().getResources().getDimensionPixelSize(R.dimen.space_24), constraintLayout.getContext().getResources().getDimensionPixelSize(R.dimen.spacer_empty));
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
        return R.layout.list_item_settings_divider;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        dbn dbnVar = ub3Var instanceof dbn ? (dbn) ub3Var : null;
        return Intrinsics.f(dbnVar != null ? dbnVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        return new jji((ConstraintLayout) view);
    }
}
