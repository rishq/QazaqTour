package defpackage;

import android.content.Context;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xn40 extends x0 {
    public final g370 d;
    public final String e;
    public final sk40 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xn40(Context context, String str, String str2, sk40 sk40Var) {
        super((byte) 18);
        String strX = g470.A.c.x(context, str);
        this.d = new g370(strX);
        this.e = str2;
        this.f = sk40Var;
    }

    @Override // defpackage.x0
    public final void A1() {
        String str = this.e;
        sk40 sk40Var = this.f;
        g370 g370Var = this.d;
        if (sk40Var == null) {
            g370Var.l(str);
            return;
        }
        try {
            new gi40((pv60) sk40Var.b, g370Var, qp40.e, false, null, (byte) 18).F(1, 0L, str);
        } catch (NullPointerException | RejectedExecutionException unused) {
            ha50.e(a270.zzb);
        }
    }
}
