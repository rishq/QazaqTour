package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zay;
import defpackage.jq6;
import defpackage.wo30;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zak> CREATOR = new wo30();
    public final int b;
    public final ConnectionResult c;
    public final zay d;

    public zak(int i, ConnectionResult connectionResult, zay zayVar) {
        this.b = i;
        this.c = connectionResult;
        this.d = zayVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(this.b);
        jq6.x0(parcel, 2, this.c, i);
        jq6.x0(parcel, 3, this.d, i);
        jq6.F0(iE0, parcel);
    }
}
