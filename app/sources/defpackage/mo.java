package defpackage;

import android.content.Context;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mo {
    public final Context a;
    public final ak40 b;

    public mo(Context context, ak40 ak40Var) {
        this.a = context;
        this.b = ak40Var;
    }

    public final void a(to toVar) {
        nz3 nz3Var = toVar.a;
        Context context = this.a;
        xa40.a(context);
        if (((Boolean) ac40.a.e()).booleanValue()) {
            if (((Boolean) qb40.d.c.a(xa40.Oa)).booleanValue()) {
                z740.b.execute(new b6e(this, nz3Var, (byte) 15));
                return;
            }
        }
        try {
            this.b.q2(w2l.f1(context, nz3Var));
        } catch (RemoteException e) {
            zvz.U("Failed to load ad.", e);
        }
    }
}
