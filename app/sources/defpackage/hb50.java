package defpackage;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzm;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hb50 implements ab50 {
    public final long a;
    public final qvy b;
    public final cp50 c;

    public hb50(long j, Context context, qvy qvyVar, av40 av40Var, String str) {
        this.a = j;
        this.b = qvyVar;
        this.c = (cp50) ((rl60) new g620(av40Var.b, context, str).d).g();
    }

    @Override // defpackage.ab50
    public final void a(zzm zzmVar) {
        try {
            this.c.V3(zzmVar, new fb50(this));
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }

    @Override // defpackage.ab50
    public final void i() {
        cp50 cp50Var = this.c;
        try {
            cp50Var.X2(new gb50(this));
            cp50Var.q0(new ngn(null));
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }

    @Override // defpackage.ab50
    public final void b() {
    }
}
