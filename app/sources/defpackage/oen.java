package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.alltrails.alltrails.R;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oen extends vb3 {
    public final l8i e;
    public final pen f;
    public final nen g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oen(l8i l8iVar, pen penVar, nen nenVar, long j) {
        super(j);
        l8iVar.getClass();
        nenVar.getClass();
        this.e = l8iVar;
        this.f = penVar;
        this.g = nenVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        een eenVar = (een) dj20Var;
        eenVar.getClass();
        pen penVar = this.f;
        eenVar.w(penVar);
        eenVar.v(this.g);
        ImageView imageView = eenVar.s;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = (int) penVar.f;
            imageView.setLayoutParams(marginLayoutParams);
        }
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.null_state;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        if (ub3Var instanceof oen) {
            return ((oen) ub3Var).f.equals(this.f);
        }
        return false;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        een eenVarU = een.u(view);
        eenVarU.s(this.e);
        return eenVarU;
    }
}
