package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vp50 extends dq30 {
    public final IBinder g;
    public final /* synthetic */ m33 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vp50(m33 m33Var, int i, IBinder iBinder, Bundle bundle) {
        super(m33Var, i, bundle);
        this.h = m33Var;
        this.g = iBinder;
    }

    @Override // defpackage.dq30
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            cn1.x(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            m33 m33Var = this.h;
            if (!m33Var.getServiceDescriptor().equals(interfaceDescriptor)) {
                String serviceDescriptor = m33Var.getServiceDescriptor();
                Log.w("GmsClient", rr4.r(new StringBuilder(String.valueOf(serviceDescriptor).length() + 34 + String.valueOf(interfaceDescriptor).length()), "service descriptor mismatch: ", serviceDescriptor, " vs. ", interfaceDescriptor));
                return false;
            }
            IInterface iInterfaceCreateServiceInterface = m33Var.createServiceInterface(iBinder);
            if (iInterfaceCreateServiceInterface == null || !(m33Var.zze(2, 4, iInterfaceCreateServiceInterface) || m33Var.zze(3, 4, iInterfaceCreateServiceInterface))) {
                return false;
            }
            m33Var.zzn(null);
            i33 i33VarZzk = m33Var.zzk();
            Bundle connectionHint = m33Var.getConnectionHint();
            if (i33VarZzk == null) {
                return true;
            }
            m33Var.zzk().h0(connectionHint);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // defpackage.dq30
    public final void b(ConnectionResult connectionResult) {
        m33 m33Var = this.h;
        if (m33Var.zzl() != null) {
            m33Var.zzl().l0(connectionResult);
        }
        m33Var.onConnectionFailed(connectionResult);
    }
}
