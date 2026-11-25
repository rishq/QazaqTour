package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.Feature;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class h350 extends e1f {
    @Override // defpackage.m33
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.appset.internal.IAppSetService");
        return iInterfaceQueryLocalInterface instanceof j560 ? (j560) iInterfaceQueryLocalInterface : new j560(iBinder);
    }

    @Override // defpackage.m33
    public final Feature[] getApiFeatures() {
        return tf50.b;
    }

    @Override // defpackage.m33
    public final int getMinApkVersion() {
        return 212800000;
    }

    @Override // defpackage.m33
    public final String getServiceDescriptor() {
        return "com.google.android.gms.appset.internal.IAppSetService";
    }

    @Override // defpackage.m33
    public final String getStartServiceAction() {
        return "com.google.android.gms.appset.service.START";
    }

    @Override // defpackage.m33
    public final boolean getUseDynamicLookup() {
        return true;
    }

    @Override // defpackage.m33
    public final boolean usesClientTelemetry() {
        return true;
    }
}
