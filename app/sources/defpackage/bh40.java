package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzr;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bh40 extends jyg {
    public final Context a;
    public final mo40 b;
    public final long c;

    public bh40(Context context, String str) {
        oi40 oi40Var = new oi40();
        this.c = System.currentTimeMillis();
        this.a = context;
        n640 n640Var = ua40.f.b;
        zzr zzrVar = new zzr();
        n640Var.getClass();
        this.b = (mo40) new e040(n640Var, context, zzrVar, str, oi40Var).d(context, false);
    }

    @Override // defpackage.jyg
    public final void b(Activity activity) {
        if (activity == null) {
            zvz.W("The activity for show is null, will proceed with show using the context provided when loading the ad.");
        }
        try {
            mo40 mo40Var = this.b;
            if (mo40Var != null) {
                mo40Var.f3(new ngn(activity));
            }
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }

    public final void c(nz3 nz3Var, d0f d0fVar) {
        try {
            mo40 mo40Var = this.b;
            if (mo40Var != null) {
                nz3Var.d = this.c;
                mo40Var.e2(w2l.f1(this.a, nz3Var), new pj60(d0fVar, this));
            }
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
            d0fVar.N0(new ryi(0, "Internal Error.", "com.google.android.gms.ads", null, null));
        }
    }
}
