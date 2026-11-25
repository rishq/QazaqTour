package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.gg40;
import defpackage.jq6;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbkb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbkb> CREATOR = new gg40();
    public final boolean b;
    public final String c;
    public final int d;
    public final byte[] e;
    public final String[] f;
    public final String[] g;
    public final boolean h;
    public final long i;

    public zzbkb(boolean z, String str, int i, byte[] bArr, String[] strArr, String[] strArr2, boolean z2, long j) {
        this.b = z;
        this.c = str;
        this.d = i;
        this.e = bArr;
        this.f = strArr;
        this.g = strArr2;
        this.h = z2;
        this.i = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(this.b ? 1 : 0);
        jq6.y0(parcel, 2, this.c);
        jq6.D0(parcel, 3, 4);
        parcel.writeInt(this.d);
        jq6.u0(parcel, 4, this.e);
        jq6.z0(parcel, 5, this.f);
        jq6.z0(parcel, 6, this.g);
        jq6.D0(parcel, 7, 4);
        parcel.writeInt(this.h ? 1 : 0);
        jq6.D0(parcel, 8, 8);
        parcel.writeLong(this.i);
        jq6.F0(iE0, parcel);
    }
}
