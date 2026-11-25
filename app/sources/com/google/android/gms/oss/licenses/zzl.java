package com.google.android.gms.oss.licenses;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import defpackage.e1f;
import defpackage.jq4;
import defpackage.l1f;
import defpackage.m1f;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzl extends e1f {
    public zzl(Context context, Looper looper, jq4 jq4Var, l1f l1fVar, m1f m1fVar) {
        super(context, looper, 185, jq4Var, l1fVar, m1fVar);
    }

    private final zzb zzs() {
        try {
            return (zzb) getService();
        } catch (DeadObjectException | IllegalStateException unused) {
            return null;
        }
    }

    @Override // defpackage.m33
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.oss.licenses.IOSSLicenseService");
        return iInterfaceQueryLocalInterface instanceof zzb ? (zzb) iInterfaceQueryLocalInterface : new zzb(iBinder);
    }

    @Override // defpackage.m33
    public final boolean enableLocalFallback() {
        return true;
    }

    @Override // defpackage.m33
    public final int getMinApkVersion() {
        return 12600000;
    }

    @Override // defpackage.m33
    public final String getServiceDescriptor() {
        return "com.google.android.gms.oss.licenses.IOSSLicenseService";
    }

    @Override // defpackage.m33
    public final String getStartServiceAction() {
        return "com.google.android.gms.oss.licenses.service.START";
    }

    public final synchronized String zzp(String str) throws RemoteException {
        zzb zzbVarZzs;
        zzbVarZzs = zzs();
        if (zzbVarZzs == null) {
            throw new RemoteException("no service for getLicenseDetail call");
        }
        return zzbVarZzs.zzc(str);
    }

    public final synchronized String zzq(com.google.android.gms.internal.oss_licenses.zzg zzgVar) throws RemoteException {
        zzb zzbVarZzs;
        zzbVarZzs = zzs();
        if (zzbVarZzs == null) {
            throw new RemoteException("no service for getLicenseDetail call");
        }
        return zzbVarZzs.zzd(zzgVar.b);
    }

    public final synchronized List zzr(List list) throws RemoteException {
        zzb zzbVarZzs;
        zzbVarZzs = zzs();
        if (zzbVarZzs == null) {
            throw new RemoteException("no service for getLicenseDetail call");
        }
        return zzbVarZzs.zze(list);
    }
}
