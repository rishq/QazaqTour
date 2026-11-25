package defpackage;

import android.content.Context;
import android.view.View;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sjl extends vb3 {
    public final mnc e;
    public final boolean f;
    public final z85 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sjl(mnc mncVar, boolean z, z85 z85Var) {
        super(1L);
        mncVar.getClass();
        z85Var.getClass();
        this.e = mncVar;
        this.f = z;
        this.g = z85Var;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        pen penVar;
        een eenVar = (een) dj20Var;
        eenVar.getClass();
        nen nenVar = new nen(new zqi(new tck(this, (byte) 9)));
        Context context = eenVar.d.getContext();
        context.getClass();
        if (this.f) {
            String string = context.getString(R.string.profile_first_party_feed_null_state_title);
            String strP = sh5.p(context, R.string.profile_first_party_feed_null_state_message, string);
            String string2 = context.getString(R.string.explore_trails);
            string2.getClass();
            penVar = new pen(R.drawable.illustration_denali_bear, string, strP, string2, context.getResources().getDimension(R.dimen.profile_feed_null_state_top_margin), context.getResources().getDimension(R.dimen.feed_null_state_bottom_margin), 16);
        } else {
            String string3 = context.getString(R.string.my_feed_null_state_title);
            String strP2 = sh5.p(context, R.string.my_feed_null_state_message, string3);
            String string4 = context.getString(R.string.explore_trails);
            string4.getClass();
            penVar = new pen(R.drawable.illustration_denali_bear, string3, strP2, string4, context.getResources().getDimension(R.dimen.feed_null_state_large_top_margin), context.getResources().getDimension(R.dimen.feed_null_state_bottom_margin), 16);
        }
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
        return ub3Var instanceof sjl;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        een eenVarU = een.u(view);
        s7j.U(eenVarU, this.e.a());
        return eenVarU;
    }

    @Override // defpackage.ub3
    public final void n(o8f o8fVar) {
        this.g.a(this.e.o, kf0.NoContent);
    }
}
