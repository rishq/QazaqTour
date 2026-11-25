package defpackage;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;
import com.facebook.shimmer.ShimmerFrameLayout;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a9q extends vb3 {
    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        ((caq) dj20Var).getClass();
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.photo_shimmer;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        return ub3Var instanceof a9q;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        if (((ShimmerFrameLayout) h7z.a(view, R.id.photoShimmer)) != null) {
            return new caq((ConstraintLayout) view);
        }
        k530.j("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.photoShimmer)));
        return null;
    }
}
