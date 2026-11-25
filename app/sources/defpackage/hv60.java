package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hv60 implements ServiceConnection, i33, j33 {
    public volatile boolean b;
    public volatile ha60 c;
    public final /* synthetic */ ou60 d;

    public hv60(ou60 ou60Var) {
        this.d = ou60Var;
    }

    @Override // defpackage.i33
    public final void g0(int i) {
        cn1.t("MeasurementServiceConnection.onConnectionSuspended");
        ou60 ou60Var = this.d;
        ou60Var.j().o.b("Service connection suspended");
        ou60Var.m().d2(new jv60(this, (byte) 1));
    }

    @Override // defpackage.i33
    public final void h0(Bundle bundle) {
        cn1.t("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            boolean z = false;
            try {
                cn1.x(this.c);
                this.d.m().d2(new z250(this, (j660) this.c.getService(), z, (byte) 18));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.c = null;
                this.b = false;
            }
        }
    }

    @Override // defpackage.j33
    public final void l0(ConnectionResult connectionResult) {
        byte b;
        cn1.t("MeasurementServiceConnection.onConnectionFailed");
        qc60 qc60Var = ((ln60) this.d.c).j;
        if (qc60Var == null || !qc60Var.d) {
            qc60Var = null;
        }
        if (qc60Var != null) {
            qc60Var.k.a(connectionResult, "Service connection failed");
        }
        synchronized (this) {
            b = 0;
            this.b = false;
            this.c = null;
        }
        this.d.m().d2(new jv60(this, b));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        cn1.t("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            boolean z = false;
            if (iBinder == null) {
                this.b = false;
                this.d.j().h.b("Service connected with null binder");
                return;
            }
            Object o760Var = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    o760Var = iInterfaceQueryLocalInterface instanceof j660 ? (j660) iInterfaceQueryLocalInterface : new o760(iBinder);
                    this.d.j().p.b("Bound to IMeasurementService interface");
                } else {
                    this.d.j().h.a(interfaceDescriptor, "Got binder with a wrong descriptor");
                }
            } catch (RemoteException unused) {
                this.d.j().h.b("Service connect failed to get IMeasurementService");
            }
            if (o760Var == null) {
                this.b = false;
                try {
                    d36 d36VarB = d36.b();
                    ou60 ou60Var = this.d;
                    d36VarB.c(((ln60) ou60Var.c).b, ou60Var.e);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.d.m().d2(new m650((Object) this, o760Var, z, (byte) 15));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        cn1.t("MeasurementServiceConnection.onServiceDisconnected");
        ou60 ou60Var = this.d;
        ou60Var.j().o.b("Service disconnected");
        ou60Var.m().d2(new l650(this, componentName, false, (byte) 19));
    }
}
