package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qqt extends vb3 {
    public final l8i e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qqt(long j, l8i l8iVar) {
        super(j);
        l8iVar.getClass();
        this.e = l8iVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        ((unc) dj20Var).getClass();
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.feed_review_shimmer_item;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = unc.s;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        unc uncVar = (unc) ek20.c(null, view, R.layout.feed_review_shimmer_item);
        s7j.U(uncVar, this.e);
        return uncVar;
    }
}
