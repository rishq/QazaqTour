package defpackage;

import android.content.Context;
import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class muk extends vb3 {
    public final ruk e;
    public final l8i f;
    public final pbf g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public muk(long j, ruk rukVar, l8i l8iVar, pbf pbfVar) {
        super(j);
        l8iVar.getClass();
        this.e = rukVar;
        this.f = l8iVar;
        this.g = pbfVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        String strH;
        s85 s85Var = (s85) dj20Var;
        s85Var.getClass();
        s85Var.v = Long.valueOf(this.e.b);
        synchronized (s85Var) {
            s85Var.B |= 16;
        }
        s85Var.m(28);
        s85Var.p();
        s85Var.w = this.e.a;
        synchronized (s85Var) {
            s85Var.B |= 8;
        }
        s85Var.m(23);
        s85Var.p();
        ruk rukVar = this.e;
        quk qukVar = rukVar.e;
        if (qukVar != null) {
            strH = qukVar.c;
        } else {
            jdr jdrVar = rukVar.c;
            Context context = s85Var.d.getContext();
            context.getClass();
            strH = jdrVar.H(context);
        }
        s85Var.x = strH;
        synchronized (s85Var) {
            s85Var.B |= 1;
        }
        s85Var.m(43);
        s85Var.p();
        s85Var.y = new zqi(new yx5(this, i, (byte) 2));
        synchronized (s85Var) {
            s85Var.B |= 4;
        }
        s85Var.m(7);
        s85Var.p();
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.community_member_search_item;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        muk mukVar = ub3Var instanceof muk ? (muk) ub3Var : null;
        return Intrinsics.f(mukVar != null ? mukVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = s85.C;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        s85 s85Var = (s85) ek20.c(null, view, R.layout.community_member_search_item);
        s7j.U(s85Var, this.f);
        return s85Var;
    }
}
