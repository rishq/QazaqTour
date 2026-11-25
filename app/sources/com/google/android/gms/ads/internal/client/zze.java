package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jq6;
import defpackage.qbt;
import defpackage.qp50;
import defpackage.ryi;
import defpackage.uc50;
import defpackage.vd50;
import defpackage.zc50;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zze extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zze> CREATOR = new qp50();
    public final int b;
    public final String c;
    public final String d;
    public zze e;
    public IBinder f;

    public zze(int i, String str, String str2, zze zzeVar, IBinder iBinder) {
        this.b = i;
        this.c = str;
        this.d = str2;
        this.e = zzeVar;
        this.f = iBinder;
    }

    public final uc50 Z() {
        zze zzeVar = this.e;
        uc50 uc50Var = null;
        if (zzeVar != null) {
            String str = zzeVar.d;
            uc50Var = new uc50(zzeVar.b, zzeVar.c, str, (uc50) null);
        }
        return new uc50(this.b, this.c, this.d, uc50Var);
    }

    public final ryi e0() {
        uc50 uc50Var;
        vd50 zc50Var;
        zze zzeVar = this.e;
        if (zzeVar == null) {
            uc50Var = null;
        } else {
            uc50Var = new uc50(zzeVar.b, zzeVar.c, zzeVar.d, (uc50) null);
        }
        IBinder iBinder = this.f;
        if (iBinder == null) {
            zc50Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
            zc50Var = iInterfaceQueryLocalInterface instanceof vd50 ? (vd50) iInterfaceQueryLocalInterface : new zc50(iBinder);
        }
        return new ryi(this.b, this.c, this.d, uc50Var, zc50Var != null ? new qbt(zc50Var) : null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(this.b);
        jq6.y0(parcel, 2, this.c);
        jq6.y0(parcel, 3, this.d);
        jq6.x0(parcel, 4, this.e, i);
        jq6.v0(parcel, 5, this.f);
        jq6.F0(iE0, parcel);
    }
}
