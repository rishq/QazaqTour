package com.google.android.gms.oss.licenses;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.iq30;
import defpackage.m740;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzb extends iq30 implements IInterface {
    public zzb(IBinder iBinder) {
        super(iBinder);
    }

    public final String zzc(String str) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        Parcel parcelZzb = zzb(2, parcelZza);
        String string = parcelZzb.readString();
        parcelZzb.recycle();
        return string;
    }

    public final String zzd(String str) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        Parcel parcelZzb = zzb(4, parcelZza);
        String string = parcelZzb.readString();
        parcelZzb.recycle();
        return string;
    }

    public final List zze(List list) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeList(list);
        Parcel parcelZzb = zzb(5, parcelZza);
        ArrayList arrayList = parcelZzb.readArrayList(m740.a);
        parcelZzb.recycle();
        return arrayList;
    }
}
