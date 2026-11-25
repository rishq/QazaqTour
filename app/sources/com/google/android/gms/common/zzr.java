package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.doy;
import defpackage.dz40;
import defpackage.jq6;
import defpackage.n170;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new n170();
    public final boolean b;
    public final String c;
    public final int d;
    public final int e;
    public final long f;

    public zzr(int i, int i2, long j, String str, boolean z) {
        this.b = z;
        this.c = str;
        this.d = dz40.a(i) - 1;
        this.e = doy.g(i2) - 1;
        this.f = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(this.b ? 1 : 0);
        jq6.y0(parcel, 2, this.c);
        jq6.D0(parcel, 3, 4);
        parcel.writeInt(this.d);
        jq6.D0(parcel, 4, 4);
        parcel.writeInt(this.e);
        jq6.D0(parcel, 5, 8);
        parcel.writeLong(this.f);
        jq6.F0(iE0, parcel);
    }
}
