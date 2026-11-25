package com.google.android.gms.wearable.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.ez50;
import defpackage.jq6;
import defpackage.vq60;
import defpackage.vx50;
import defpackage.zm60;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzhq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzhq> CREATOR = new zm60();
    public final int b;
    public final ez50 c;

    public zzhq(int i, IBinder iBinder) {
        this.b = i;
        if (iBinder == null) {
            this.c = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableListener");
            this.c = iInterfaceQueryLocalInterface instanceof ez50 ? (ez50) iInterfaceQueryLocalInterface : new vx50(iBinder);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(this.b);
        ez50 ez50Var = this.c;
        jq6.v0(parcel, 2, ez50Var == null ? null : ez50Var.asBinder());
        jq6.F0(iE0, parcel);
    }

    public zzhq(vq60 vq60Var) {
        this.b = 1;
        this.c = vq60Var;
    }
}
