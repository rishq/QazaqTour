package defpackage;

import android.content.Context;
import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class inj extends e98 {
    public final qtg i;
    public final vy2 j;
    public final bxq k;
    public sfy l;

    public inj(qtg qtgVar, vy2 vy2Var, qw qwVar) {
        super(qtgVar, new t040(new v5j(HttpConstants.CR)), "low_power_data_source");
        this.i = qtgVar;
        this.j = vy2Var;
        this.k = new bxq(qwVar, new aaj(1, this, inj.class, "onPowerSaveModeChanged", "onPowerSaveModeChanged(Z)V", 0, (byte) 2));
    }

    @Override // defpackage.e98
    public final void f() {
        Context context = this.i.e;
        bxq bxqVar = this.k;
        bxqVar.getClass();
        context.getClass();
        vy2 vy2Var = this.j;
        vy2Var.getClass();
        vy2Var.a.submit(new c9i(bxqVar, context, (byte) 21)).getClass();
    }
}
