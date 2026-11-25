package defpackage;

import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.view.DenaliLinkPrimaryMedium;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u420 extends vb3 {
    public emt e;
    public final pjt f;
    public final l8i g;
    public final qnt h;
    public final skt i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u420(long j, emt emtVar, pjt pjtVar, l8i l8iVar, qnt qntVar, skt sktVar) {
        super(j);
        pjtVar.getClass();
        l8iVar.getClass();
        qntVar.getClass();
        sktVar.getClass();
        this.e = emtVar;
        this.f = pjtVar;
        this.g = l8iVar;
        this.h = qntVar;
        this.i = sktVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        h520 h520Var = (h520) dj20Var;
        h520Var.getClass();
        i520 i520Var = (i520) h520Var;
        i520Var.F = this.e;
        synchronized (i520Var) {
            i520Var.K |= 4;
        }
        i520Var.m(57);
        i520Var.p();
        i520Var.G = this.i;
        synchronized (i520Var) {
            i520Var.K |= 8;
        }
        i520Var.m(16);
        i520Var.p();
        h520Var.y.setOnClickListener(new edq(this, (byte) 23));
        h520Var.w.setContent(new gh5(true, -470844818, new t420(this, (byte) 0)));
        h520Var.z.setContent(new gh5(true, -1449066665, new t420(this, (byte) 1)));
        CardView cardView = h520Var.A;
        cardView.getClass();
        r9j.F(cardView, this.e.k, this.i);
        DenaliLinkPrimaryMedium denaliLinkPrimaryMedium = h520Var.D;
        denaliLinkPrimaryMedium.getClass();
        r9j.F(denaliLinkPrimaryMedium, this.e.k, this.i);
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.user_review_list_item_layout;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = h520.H;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        h520 h520Var = (h520) ek20.c(null, view, R.layout.user_review_list_item_layout);
        s7j.U(h520Var, this.g);
        return h520Var;
    }
}
