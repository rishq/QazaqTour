package defpackage;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class it50 {
    public final Context a;
    public final pp40 b;
    public final m660 c;
    public final g370 d;
    public final gt50 e;
    public final is50 f;

    public it50(Context context, pp40 pp40Var, m660 m660Var, g370 g370Var, gt50 gt50Var, is50 is50Var) {
        this.a = context;
        this.b = pp40Var;
        this.c = m660Var;
        this.d = g370Var;
        this.e = gt50Var;
        this.f = is50Var;
    }

    public final void a(String str, sk40 sk40Var, hs50 hs50Var) {
        lpi lpiVarB;
        boolean zA = is50.a();
        byte b = 1;
        pp40 pp40Var = this.b;
        if (!zA || !((Boolean) xb40.d.e()).booleanValue()) {
            pp40Var.execute(new xw40(this, str, sk40Var, b));
            return;
        }
        ds50 ds50VarA = cs50.a(14, this.a);
        ds50VarA.e();
        m660 m660Var = this.c;
        if (sk40Var != null) {
            boolean z = false;
            try {
                lpiVarB = new gi40((pv60) sk40Var.b, this.d, m660Var, z, this.e, (byte) 18).F(1, 0L, str);
            } catch (NullPointerException | RejectedExecutionException unused) {
                lpiVarB = ha50.e(a270.zzb);
            }
        } else {
            lpiVarB = m660Var.b(new y240(this, str, (byte) 12));
        }
        lpi lpiVar = lpiVarB;
        lpiVar.k(new d660(lpiVar, new xd50(this, ds50VarA, hs50Var, false, (byte) 3), (byte) 0), pp40Var);
    }

    public final void b(List list, sk40 sk40Var) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a((String) it.next(), sk40Var, null);
        }
    }
}
