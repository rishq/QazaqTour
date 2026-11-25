package defpackage;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i350 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ i23 c;

    public /* synthetic */ i350(i23 i23Var, byte b) {
        this.b = b;
        this.c = i23Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        i23 i23Var = this.c;
        switch (b) {
            case 0:
                try {
                    ivf ivfVar = i23Var.b;
                    ivfVar.getClass();
                    try {
                        mo40 mo40Var = (mo40) ivfVar.l;
                        if (mo40Var != null) {
                            mo40Var.H();
                        }
                    } catch (RemoteException e) {
                        zvz.Y("#007 Could not call remote method.", e);
                    }
                } catch (IllegalStateException e2) {
                    vl40.e(i23Var.getContext()).c("BaseAdView.resume", e2);
                    return;
                }
                break;
            case 1:
                try {
                    ivf ivfVar2 = i23Var.b;
                    ivfVar2.getClass();
                    try {
                        mo40 mo40Var2 = (mo40) ivfVar2.l;
                        if (mo40Var2 != null) {
                            mo40Var2.x();
                        }
                    } catch (RemoteException e3) {
                        zvz.Y("#007 Could not call remote method.", e3);
                    }
                } catch (IllegalStateException e4) {
                    vl40.e(i23Var.getContext()).c("BaseAdView.destroy", e4);
                    return;
                }
                break;
            default:
                try {
                    ivf ivfVar3 = i23Var.b;
                    ivfVar3.getClass();
                    try {
                        mo40 mo40Var3 = (mo40) ivfVar3.l;
                        if (mo40Var3 != null) {
                            mo40Var3.M();
                        }
                    } catch (RemoteException e5) {
                        zvz.Y("#007 Could not call remote method.", e5);
                        return;
                    }
                } catch (IllegalStateException e6) {
                    vl40.e(i23Var.getContext()).c("BaseAdView.pause", e6);
                    return;
                }
                vl40.e(i23Var.getContext()).c("BaseAdView.pause", e6);
                break;
        }
    }
}
