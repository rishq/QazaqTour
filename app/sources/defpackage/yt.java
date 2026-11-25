package defpackage;

import android.view.View;
import android.widget.TextView;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yt extends vb3 {
    public final woc e;
    public final mnc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yt(long j, woc wocVar, mnc mncVar) {
        super(j);
        mncVar.getClass();
        this.e = wocVar;
        this.f = mncVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        qic qicVar = (qic) dj20Var;
        qicVar.getClass();
        qicVar.a.setOnClickListener(new go(this, (byte) 2));
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.feed_add_review_link;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        yt ytVar = ub3Var instanceof yt ? (yt) ub3Var : null;
        return Intrinsics.f(ytVar != null ? ytVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        return new qic((TextView) view);
    }
}
