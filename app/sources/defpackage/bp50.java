package defpackage;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bp50 implements v3o {
    public final /* synthetic */ byte b;
    public final /* synthetic */ wm30 c;
    public final /* synthetic */ l540 d;

    public /* synthetic */ bp50(l540 l540Var, wm30 wm30Var, byte b) {
        this.b = b;
        this.c = wm30Var;
        this.d = l540Var;
    }

    @Override // defpackage.v3o
    public final void g() {
        byte b = this.b;
        wm30 wm30Var = this.c;
        l540 l540Var = this.d;
        switch (b) {
            case 0:
                if (((cp50) l540Var).k != null) {
                    try {
                        l850 l850Var = (l850) wm30Var;
                        l850Var.E1(1, l850Var.l0());
                    } catch (RemoteException e) {
                        zvz.Y("#007 Could not call remote method.", e);
                        return;
                    }
                }
                break;
            default:
                if (((dp50) l540Var).e != null) {
                    try {
                        zp40 zp40Var = (zp40) wm30Var;
                        zp40Var.E1(1, zp40Var.l0());
                    } catch (RemoteException e2) {
                        zvz.Y("#007 Could not call remote method.", e2);
                    }
                }
                break;
        }
    }
}
