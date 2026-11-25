package defpackage;

import android.content.Context;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sn40 {
    public final jn40 a;
    public final Context b;
    public final bo40 c;
    public final long d;

    public sn40(Context context, String str) {
        n640 n640Var = ua40.f.b;
        oi40 oi40Var = new oi40();
        n640Var.getClass();
        jn40 jn40Var = (jn40) new tq30(context, str, oi40Var).d(context, false);
        this.d = System.currentTimeMillis();
        this.b = context.getApplicationContext();
        this.a = jn40Var;
        this.c = new bo40();
    }

    public static void a(Context context, String str, to toVar, gc50 gc50Var) {
        cn1.y(context, "Context cannot be null.");
        cn1.y(str, "AdUnitId cannot be null.");
        cn1.t("#008 Must be called on the main UI thread.");
        xa40.a(context);
        if (((Boolean) ac40.i.e()).booleanValue()) {
            if (((Boolean) qb40.d.c.a(xa40.Oa)).booleanValue()) {
                z740.b.execute(new hb4(context, str, toVar, false, gc50Var, (byte) 9));
                return;
            }
        }
        zvz.R("Loading on UI thread");
        new sn40(context, str).b(toVar.a, gc50Var);
    }

    public final void b(nz3 nz3Var, gc50 gc50Var) {
        try {
            jn40 jn40Var = this.a;
            if (jn40Var != null) {
                nz3Var.d = this.d;
                jn40Var.V3(w2l.f1(this.b, nz3Var), new tn40(gc50Var, this, (byte) 0));
            }
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }
}
