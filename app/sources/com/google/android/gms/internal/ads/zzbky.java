package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jq6;
import defpackage.rg40;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbky extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbky> CREATOR = new rg40();
    public final int b;
    public final int c;
    public final String d;
    public final int e;

    public zzbky(int i, int i2, int i3, String str) {
        this.b = i;
        this.c = i2;
        this.d = str;
        this.e = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(this.c);
        jq6.y0(parcel, 2, this.d);
        jq6.D0(parcel, 3, 4);
        parcel.writeInt(this.e);
        jq6.D0(parcel, 1000, 4);
        parcel.writeInt(this.b);
        jq6.F0(iE0, parcel);
    }
}
