package defpackage;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class mu60 implements Runnable {
    public final /* synthetic */ byte b;
    public /* synthetic */ ou60 c;

    public /* synthetic */ mu60(byte b) {
        this.b = b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        ou60 ou60Var = this.c;
        switch (b) {
            case 0:
                j660 j660Var = ou60Var.f;
                if (j660Var == null) {
                    ou60Var.j().h.b("Failed to send storage consent settings to service");
                } else {
                    try {
                        j660Var.d3(ou60Var.n2(false));
                        ou60Var.m2();
                    } catch (RemoteException e) {
                        ou60Var.j().h.a(e, "Failed to send storage consent settings to the service");
                        return;
                    }
                }
                break;
            default:
                j660 j660Var2 = ou60Var.f;
                if (j660Var2 == null) {
                    ou60Var.j().h.b("Failed to send Dma consent settings to service");
                } else {
                    try {
                        j660Var2.D3(ou60Var.n2(false));
                        ou60Var.m2();
                    } catch (RemoteException e2) {
                        ou60Var.j().h.a(e2, "Failed to send Dma consent settings to the service");
                    }
                }
                break;
        }
    }
}
