package defpackage;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzm;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ij50 extends kj40 {
    public final mxt b;

    public ij50(Context context, av40 av40Var, cq50 cq50Var, h650 h650Var, eg40 eg40Var) {
        xd50 xd50Var = new xd50(h650Var, (pa50) av40Var.x.g());
        ((mj50) xd50Var.d).b.set(eg40Var);
        ftg ftgVar = new ftg(av40Var, context, xd50Var, cq50Var);
        String str = cq50Var.c;
        mxt mxtVar = new mxt();
        mxtVar.b = ftgVar;
        mxtVar.c = str;
        this.b = mxtVar;
    }

    @Override // defpackage.ak40
    public final synchronized String c() {
        String str;
        mxt mxtVar = this.b;
        synchronized (mxtVar) {
            str = null;
            try {
                r050 r050Var = (r050) mxtVar.d;
                str = r050Var != null ? r050Var.b : null;
            } catch (RemoteException e) {
                zvz.Y("#007 Could not call remote method.", e);
            }
        }
        return str;
    }

    @Override // defpackage.ak40
    public final synchronized String d() {
        String str;
        mxt mxtVar = this.b;
        synchronized (mxtVar) {
            str = null;
            try {
                r050 r050Var = (r050) mxtVar.d;
                str = r050Var != null ? r050Var.b : null;
            } catch (RemoteException e) {
                zvz.Y("#007 Could not call remote method.", e);
            }
        }
        return str;
    }

    @Override // defpackage.ak40
    public final synchronized boolean e() {
        boolean z;
        mxt mxtVar = this.b;
        synchronized (mxtVar) {
            try {
                kz40 kz40Var = (kz40) ((ftg) mxtVar.b).h;
                z = kz40Var != null && kz40Var.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.ak40
    public final synchronized void n2(zzm zzmVar, int i) {
        this.b.C(zzmVar, i);
    }

    @Override // defpackage.ak40
    public final void q2(zzm zzmVar) {
        this.b.C(zzmVar, 1);
    }
}
