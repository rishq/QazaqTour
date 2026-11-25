package com.google.android.gms.wearable.internal;

import android.content.IntentFilter;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.ez50;
import defpackage.jq6;
import defpackage.p560;
import defpackage.vq60;
import defpackage.vx50;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzf> CREATOR = new p560();
    public final ez50 b;
    public final IntentFilter[] c;
    public final String d;
    public final String e;

    public zzf(IBinder iBinder, IntentFilter[] intentFilterArr, String str, String str2) {
        if (iBinder != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableListener");
            this.b = iInterfaceQueryLocalInterface instanceof ez50 ? (ez50) iInterfaceQueryLocalInterface : new vx50(iBinder);
        } else {
            this.b = null;
        }
        this.c = intentFilterArr;
        this.d = str;
        this.e = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        ez50 ez50Var = this.b;
        jq6.v0(parcel, 2, ez50Var == null ? null : ez50Var.asBinder());
        jq6.B0(parcel, 3, this.c, i);
        jq6.y0(parcel, 4, this.d);
        jq6.y0(parcel, 5, this.e);
        jq6.F0(iE0, parcel);
    }

    public zzf(vq60 vq60Var) {
        this.b = vq60Var;
        this.c = vq60Var.d;
        this.d = null;
        this.e = null;
    }
}
