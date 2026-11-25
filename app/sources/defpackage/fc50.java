package defpackage;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzcec;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fc50 implements y070, zt40 {
    public final Context b;
    public final VersionInfoParcel c;
    public ec50 d;
    public gt40 e;
    public boolean f;
    public boolean g;
    public long h;
    public v750 i;
    public boolean j;

    public fc50(Context context, VersionInfoParcel versionInfoParcel) {
        this.b = context;
        this.c = versionInfoParcel;
    }

    @Override // defpackage.y070
    public final synchronized void E1(int i) {
        this.e.destroy();
        if (!this.j) {
            zvz.N("Inspector closed.");
            v750 v750Var = this.i;
            if (v750Var != null) {
                try {
                    v750Var.p1(null);
                } catch (RemoteException unused) {
                }
            }
        }
        this.g = false;
        this.f = false;
        this.h = 0L;
        this.j = false;
        this.i = null;
    }

    public final synchronized void a(v750 v750Var, we40 we40Var, kf40 kf40Var, kf40 kf40Var2) {
        if (c(v750Var)) {
            try {
                g470 g470Var = g470.A;
                u4u u4uVar = g470Var.d;
                gt40 gt40VarF = u4u.f(this.b, new cu40(0, 0, 0), "", false, false, null, null, this.c, null, null, new i840(), null, null, null, null);
                this.e = gt40VarF;
                wt40 wt40VarW = gt40VarF.W();
                if (wt40VarW == null) {
                    zvz.W("Failed to obtain a web view for the ad inspector");
                    try {
                        g470Var.g.h("InspectorUi.openInspector 2", new NullPointerException("Failed to obtain a web view for the ad inspector"));
                        v750Var.p1(qq50.e(17, "Failed to obtain a web view for the ad inspector", null));
                        return;
                    } catch (RemoteException e) {
                        g470.A.g.h("InspectorUi.openInspector 3", e);
                        return;
                    }
                }
                this.i = v750Var;
                wt40VarW.l(null, null, null, null, null, false, null, null, null, null, null, null, null, we40Var, null, new we40(this.b, (byte) 3), kf40Var, kf40Var2, null);
                wt40VarW.h = this;
                this.e.loadUrl((String) qb40.d.c.a(xa40.D8));
                r760.c(this.b, new AdOverlayInfoParcel(this, this.e, this.c), true, null);
                this.h = System.currentTimeMillis();
            } catch (zzcec e2) {
                zvz.X("Failed to obtain a web view for the ad inspector", e2);
                try {
                    g470.A.g.h("InspectorUi.openInspector 0", e2);
                    v750Var.p1(qq50.e(17, "Failed to obtain a web view for the ad inspector", null));
                } catch (RemoteException e3) {
                    g470.A.g.h("InspectorUi.openInspector 1", e3);
                }
            }
        }
    }

    public final synchronized void b(String str) {
        if (this.f && this.g) {
            qp40.f.execute(new z250(this, str, (byte) 4));
        }
    }

    public final synchronized boolean c(v750 v750Var) {
        qa40 qa40Var = xa40.C8;
        qb40 qb40Var = qb40.d;
        if (!((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
            zvz.W("Ad inspector had an internal error.");
            try {
                v750Var.p1(qq50.e(16, null, null));
            } catch (RemoteException unused) {
            }
            return false;
        }
        if (this.d == null) {
            zvz.W("Ad inspector had an internal error.");
            try {
                g470.A.g.h("InspectorUi.shouldOpenUi", new NullPointerException("InspectorManager null"));
                v750Var.p1(qq50.e(16, null, null));
            } catch (RemoteException unused2) {
            }
            return false;
        }
        if (!this.f && !this.g) {
            g470.A.getClass();
            if (System.currentTimeMillis() >= this.h + ((long) ((Integer) qb40Var.c.a(xa40.F8)).intValue())) {
                return true;
            }
        }
        zvz.W("Ad inspector cannot be opened because it is already open.");
        try {
            v750Var.p1(qq50.e(19, null, null));
        } catch (RemoteException unused3) {
        }
        return false;
    }

    @Override // defpackage.y070
    public final synchronized void i1() {
        this.g = true;
        b("");
    }

    @Override // defpackage.zt40
    public final synchronized void o(int i, boolean z, String str, String str2) {
        if (z) {
            zvz.N("Ad inspector loaded.");
            this.f = true;
            b("");
            return;
        }
        zvz.W("Ad inspector failed to load.");
        try {
            g470.A.g.h("InspectorUi.onAdWebViewFinishedLoading 0", new Exception("Failed to load UI. Error code: " + i + ", Description: " + str + ", Failing URL: " + str2));
            v750 v750Var = this.i;
            if (v750Var != null) {
                v750Var.p1(qq50.e(17, null, null));
            }
        } catch (RemoteException e) {
            g470.A.g.h("InspectorUi.onAdWebViewFinishedLoading 1", e);
        }
        this.j = true;
        this.e.destroy();
    }

    @Override // defpackage.y070
    public final void C2() {
    }

    @Override // defpackage.y070
    public final void U2() {
    }

    @Override // defpackage.y070
    public final void g0() {
    }

    @Override // defpackage.y070
    public final void l0() {
    }
}
