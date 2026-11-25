package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzbvw;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cp50 extends in40 {
    public final ap50 c;
    public final vo50 d;
    public final String e;
    public final aq50 f;
    public final Context g;
    public final VersionInfoParcel h;
    public final x340 i;
    public final pa50 j;
    public b950 k;
    public boolean l = ((Boolean) qb40.d.c.a(xa40.F0)).booleanValue();

    public cp50(String str, ap50 ap50Var, Context context, vo50 vo50Var, aq50 aq50Var, VersionInfoParcel versionInfoParcel, x340 x340Var, pa50 pa50Var) {
        this.e = str;
        this.c = ap50Var;
        this.d = vo50Var;
        this.f = aq50Var;
        this.g = context;
        this.h = versionInfoParcel;
        this.i = x340Var;
        this.j = pa50Var;
    }

    @Override // defpackage.jn40
    public final void H2(l850 l850Var) {
        vo50 vo50Var = this.d;
        if (l850Var == null) {
            vo50Var.c.set(null);
        } else {
            vo50Var.c.set(new bp50(this, l850Var, (byte) 0));
        }
    }

    @Override // defpackage.jn40
    public final synchronized void I2(h7g h7gVar, boolean z) {
        cn1.t("#008 Must be called on the main UI thread.");
        if (this.k == null) {
            zvz.W("Rewarded can not be shown before loaded");
            this.d.l(qq50.e(9, null, null));
            return;
        }
        if (((Boolean) qb40.d.c.a(xa40.L2)).booleanValue()) {
            this.i.b.f(new Throwable().getStackTrace());
        }
        this.k.b((Activity) ngn.E3(h7gVar), z);
    }

    @Override // defpackage.jn40
    public final synchronized void V3(zzm zzmVar, qn40 qn40Var) {
        b4(zzmVar, qn40Var, 2);
    }

    @Override // defpackage.jn40
    public final void W0(rn40 rn40Var) {
        cn1.t("#008 Must be called on the main UI thread.");
        this.d.g.set(rn40Var);
    }

    @Override // defpackage.jn40
    public final void X2(mn40 mn40Var) {
        cn1.t("#008 Must be called on the main UI thread.");
        this.d.e.set(mn40Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void b4(zzm zzmVar, qn40 qn40Var, int i) {
        try {
            boolean z = false;
            if (!zzmVar.d.getBoolean("is_sdk_preload", false)) {
                if (((Boolean) ac40.i.e()).booleanValue()) {
                    if (((Boolean) qb40.d.c.a(xa40.Oa)).booleanValue()) {
                        z = true;
                    }
                }
                if (this.h.d < ((Integer) qb40.d.c.a(xa40.Pa)).intValue() || !z) {
                    cn1.t("#008 Must be called on the main UI thread.");
                }
            }
            this.d.d.set(qn40Var);
            m170 m170Var = g470.A.c;
            if (m170.g(this.g) && zzmVar.t == null) {
                zvz.T("Failed to load the ad because app ID is missing.");
                this.d.b1(qq50.e(4, null, null));
                return;
            }
            if (this.k != null) {
                return;
            }
            wo50 wo50Var = new wo50();
            ap50 ap50Var = this.c;
            ap50Var.h.o.b = i;
            ap50Var.a(zzmVar, this.e, wo50Var, new gfz(this, (byte) 24));
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.jn40
    public final synchronized String c() {
        b950 b950Var = this.k;
        if (b950Var == null) {
            return null;
        }
        return b950Var.f.b;
    }

    @Override // defpackage.jn40
    public final Bundle g() {
        Bundle bundle;
        cn1.t("#008 Must be called on the main UI thread.");
        b950 b950Var = this.k;
        if (b950Var == null) {
            return new Bundle();
        }
        t150 t150Var = b950Var.o;
        synchronized (t150Var) {
            bundle = new Bundle(t150Var.d);
        }
        return bundle;
    }

    @Override // defpackage.jn40
    public final vd50 i() {
        b950 b950Var;
        if (((Boolean) qb40.d.c.a(xa40.r6)).booleanValue() && (b950Var = this.k) != null) {
            return b950Var.f;
        }
        return null;
    }

    @Override // defpackage.jn40
    public final gn40 k() {
        cn1.t("#008 Must be called on the main UI thread.");
        b950 b950Var = this.k;
        if (b950Var != null) {
            return b950Var.q;
        }
        return null;
    }

    @Override // defpackage.jn40
    public final synchronized void q0(h7g h7gVar) {
        I2(h7gVar, this.l);
    }

    @Override // defpackage.jn40
    public final synchronized void r2(zzm zzmVar, qn40 qn40Var) {
        b4(zzmVar, qn40Var, 3);
    }

    @Override // defpackage.jn40
    public final synchronized void t1(boolean z) {
        cn1.t("setImmersiveMode must be called on the main UI thread.");
        this.l = z;
    }

    @Override // defpackage.jn40
    public final boolean u() {
        cn1.t("#008 Must be called on the main UI thread.");
        b950 b950Var = this.k;
        return (b950Var == null || b950Var.t) ? false : true;
    }

    @Override // defpackage.jn40
    public final void v1(na50 na50Var) {
        cn1.t("setOnPaidEventListener must be called on the main UI thread.");
        try {
            if (!na50Var.d()) {
                this.j.b();
            }
        } catch (RemoteException e) {
            zvz.S("Error in making CSI ping for reporting paid event callback", e);
        }
        this.d.i.set(na50Var);
    }

    @Override // defpackage.jn40
    public final synchronized void x1(zzbvw zzbvwVar) {
        cn1.t("#008 Must be called on the main UI thread.");
        aq50 aq50Var = this.f;
        aq50Var.a = zzbvwVar.b;
        aq50Var.b = zzbvwVar.c;
    }
}
