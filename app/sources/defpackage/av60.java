package defpackage;

import android.os.RemoteException;
import com.google.android.gms.measurement.internal.zzo;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class av60 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ zzo c;
    public final /* synthetic */ ou60 d;

    public /* synthetic */ av60(ou60 ou60Var, zzo zzoVar, byte b) {
        this.b = b;
        this.c = zzoVar;
        this.d = ou60Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        ou60 ou60Var = this.d;
        zzo zzoVar = this.c;
        switch (b) {
            case 0:
                j660 j660Var = ou60Var.f;
                if (j660Var != null) {
                    try {
                        j660Var.x2(zzoVar);
                    } catch (RemoteException e) {
                        ou60Var.j().h.a(e, "Failed to reset data on the service: remote exception");
                    }
                    ou60Var.m2();
                } else {
                    ou60Var.j().h.b("Failed to reset data on the service: not connected to service");
                }
                break;
            default:
                j660 j660Var2 = ou60Var.f;
                if (j660Var2 == null) {
                    ou60Var.j().k.b("Failed to send app backgrounded");
                } else {
                    try {
                        j660Var2.T2(zzoVar);
                        ou60Var.m2();
                    } catch (RemoteException e2) {
                        ou60Var.j().h.a(e2, "Failed to send app backgrounded to the service");
                    }
                }
                break;
        }
    }
}
