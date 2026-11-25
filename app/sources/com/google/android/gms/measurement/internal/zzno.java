package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jq6;
import defpackage.lw60;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzno extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzno> CREATOR = new lw60();
    public final String b;
    public final long c;
    public final int d;

    public zzno(int i, long j, String str) {
        this.b = str;
        this.c = j;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.y0(parcel, 1, this.b);
        jq6.D0(parcel, 2, 8);
        parcel.writeLong(this.c);
        jq6.D0(parcel, 3, 4);
        parcel.writeInt(this.d);
        jq6.F0(iE0, parcel);
    }
}
