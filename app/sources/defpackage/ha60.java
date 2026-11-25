package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ha60 extends m33 {
    @Override // defpackage.m33
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
        return iInterfaceQueryLocalInterface instanceof j660 ? (j660) iInterfaceQueryLocalInterface : new o760(iBinder);
    }

    @Override // defpackage.m33
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // defpackage.m33
    public final String getServiceDescriptor() {
        return "com.google.android.gms.measurement.internal.IMeasurementService";
    }

    @Override // defpackage.m33
    public final String getStartServiceAction() {
        return "com.google.android.gms.measurement.START";
    }
}
