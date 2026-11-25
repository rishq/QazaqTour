package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.Feature;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hp30 extends e1f {
    public final wfy a;

    public hp30(Context context, Looper looper, jq4 jq4Var, wfy wfyVar, l06 l06Var, s4o s4oVar) {
        super(context, looper, 270, jq4Var, l06Var, s4oVar);
        this.a = wfyVar;
    }

    @Override // defpackage.m33
    public final IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof to30 ? (to30) iInterfaceQueryLocalInterface : new to30(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 0);
    }

    @Override // defpackage.m33
    public final Feature[] getApiFeatures() {
        return do30.c;
    }

    @Override // defpackage.m33
    public final Bundle getGetServiceRequestExtraArgs() {
        wfy wfyVar = this.a;
        wfyVar.getClass();
        Bundle bundle = new Bundle();
        String str = wfyVar.b;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // defpackage.m33
    public final int getMinApkVersion() {
        return 203400000;
    }

    @Override // defpackage.m33
    public final String getServiceDescriptor() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // defpackage.m33
    public final String getStartServiceAction() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // defpackage.m33
    public final boolean getUseDynamicLookup() {
        return true;
    }
}
