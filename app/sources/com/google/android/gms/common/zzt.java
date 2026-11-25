package com.google.android.gms.common;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.c470;
import defpackage.cs60;
import defpackage.h7g;
import defpackage.i370;
import defpackage.jq6;
import defpackage.ngn;
import defpackage.pp60;
import defpackage.q570;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzt> CREATOR = new i370();
    public final String b;
    public final cs60 c;
    public final boolean d;
    public final boolean e;

    public zzt(String str, IBinder iBinder, boolean z, boolean z2) {
        this.b = str;
        cs60 cs60Var = null;
        if (iBinder != null) {
            try {
                int i = pp60.d;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
                h7g h7gVarK = (iInterfaceQueryLocalInterface instanceof q570 ? (q570) iInterfaceQueryLocalInterface : new c470(iBinder, "com.google.android.gms.common.internal.ICertData", (byte) 0)).k();
                byte[] bArr = h7gVarK == null ? null : (byte[]) ngn.E3(h7gVarK);
                if (bArr != null) {
                    cs60Var = new cs60(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e);
            }
        }
        this.c = cs60Var;
        this.d = z;
        this.e = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.y0(parcel, 1, this.b);
        cs60 cs60Var = this.c;
        if (cs60Var == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            cs60Var = null;
        }
        jq6.v0(parcel, 2, cs60Var);
        jq6.D0(parcel, 3, 4);
        parcel.writeInt(this.d ? 1 : 0);
        jq6.D0(parcel, 4, 4);
        parcel.writeInt(this.e ? 1 : 0);
        jq6.F0(iE0, parcel);
    }

    public zzt(String str, cs60 cs60Var, boolean z, boolean z2) {
        this.b = str;
        this.c = cs60Var;
        this.d = z;
        this.e = z2;
    }
}
