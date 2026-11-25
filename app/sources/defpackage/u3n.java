package defpackage;

import android.content.Context;
import android.view.View;
import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u3n extends vb3 {
    public final if0 e;
    public final Function0 f;
    public final l8i g;
    public final boolean h;
    public final z85 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3n(if0 if0Var, Function0 function0, l8i l8iVar, boolean z, z85 z85Var) {
        super(1L);
        if0Var.getClass();
        l8iVar.getClass();
        z85Var.getClass();
        this.e = if0Var;
        this.f = function0;
        this.g = l8iVar;
        this.h = z;
        this.i = z85Var;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        een eenVar = (een) dj20Var;
        eenVar.getClass();
        Context context = eenVar.d.getContext();
        int i2 = this.h ? R.dimen.profile_feed_null_state_top_margin : R.dimen.feed_null_state_large_top_margin;
        String string = context.getString(R.string.feed_no_service_null_state_title);
        String strP = sh5.p(context, R.string.feed_no_service_null_state_message, string);
        String string2 = context.getString(R.string.retry);
        string2.getClass();
        pen penVar = new pen(R.drawable.illustration_denali_tent, string, strP, string2, context.getResources().getDimension(i2), 0.0f, 80);
        nen nenVar = new nen(new zqi(new tck(this, (byte) 23)));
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
        return ub3Var instanceof u3n;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        een eenVarU = een.u(view);
        s7j.U(eenVarU, this.g);
        return eenVarU;
    }

    @Override // defpackage.ub3
    public final void n(o8f o8fVar) {
        this.i.a(this.e, kf0.NoService);
    }
}
