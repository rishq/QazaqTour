package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bw50 extends qq40 {
    public final int a;

    public bw50(int i, i33 i33Var, j33 j33Var, Context context, Looper looper) {
        super(116, i33Var, j33Var, context, looper);
        this.a = i;
    }

    @Override // defpackage.m33
    public final IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.gass.internal.IGassService");
        return iInterfaceQueryLocalInterface instanceof iw50 ? (iw50) iInterfaceQueryLocalInterface : new iw50(iBinder, "com.google.android.gms.gass.internal.IGassService", (byte) 3);
    }

    @Override // defpackage.m33
    public final int getMinApkVersion() {
        return this.a;
    }

    @Override // defpackage.m33
    public final String getServiceDescriptor() {
        return "com.google.android.gms.gass.internal.IGassService";
    }

    @Override // defpackage.m33
    public final String getStartServiceAction() {
        return "com.google.android.gms.gass.START";
    }
}
