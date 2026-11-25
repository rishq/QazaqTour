package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.e370;
import defpackage.jq6;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzt> CREATOR = new e370();
    public final int b;
    public final int c;
    public final String d;
    public final long e;

    public zzt(long j, String str, int i, int i2) {
        this.b = i;
        this.c = i2;
        this.d = str;
        this.e = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(this.b);
        jq6.D0(parcel, 2, 4);
        parcel.writeInt(this.c);
        jq6.y0(parcel, 3, this.d);
        jq6.D0(parcel, 4, 8);
        parcel.writeLong(this.e);
        jq6.F0(iE0, parcel);
    }
}
