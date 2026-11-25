package defpackage;

import android.content.Context;
import android.view.View;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o4j extends vb3 {
    public final mnc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4j(long j, mnc mncVar) {
        super(j);
        mncVar.getClass();
        this.e = mncVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        een eenVar = (een) dj20Var;
        eenVar.getClass();
        Context context = eenVar.d.getContext();
        String string = context.getString(R.string.local_feed_null_state_title);
        String strP = sh5.p(context, R.string.local_feed_null_state_message, string);
        String string2 = context.getString(R.string.change_location);
        string2.getClass();
        pen penVar = new pen(R.drawable.illustration_denali_binoculars, string, strP, string2, context.getResources().getDimension(R.dimen.feed_null_state_large_top_margin), context.getResources().getDimension(R.dimen.feed_null_state_bottom_margin), 16);
        nen nenVar = new nen(new zqi(new rog(this, (byte) 24)));
        mnc mncVar = this.e;
        wic wicVar = mncVar.i;
        if0 if0Var = mncVar.o;
        uo1 uo1VarA = mncVar.v.a();
        wd0 analyticsId = uo1VarA != null ? uo1VarA.getAnalyticsId() : null;
        wicVar.getClass();
        if0Var.getClass();
        wicVar.a.b(new c95(if0Var, kf0.NoContent, analyticsId));
        eenVar.w(penVar);
        eenVar.v(nenVar);
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.null_state;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        return ub3Var instanceof o4j;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        een eenVarU = een.u(view);
        s7j.U(eenVarU, this.e.a());
        return eenVarU;
    }
}
