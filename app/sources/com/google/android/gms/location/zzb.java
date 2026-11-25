package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.cn1;
import defpackage.jq6;
import defpackage.wq40;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzb> CREATOR = new wq40();
    public final long b;
    public final boolean c;
    public final WorkSource d;
    public final String e;
    public final int[] f;
    public final boolean g;
    public final String h;
    public final long i;
    public String j;

    public zzb(long j, boolean z, WorkSource workSource, String str, int[] iArr, boolean z2, String str2, long j2, String str3) {
        this.b = j;
        this.c = z;
        this.d = workSource;
        this.e = str;
        this.f = iArr;
        this.g = z2;
        this.h = str2;
        this.i = j2;
        this.j = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        cn1.x(parcel);
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 8);
        parcel.writeLong(this.b);
        jq6.D0(parcel, 2, 4);
        parcel.writeInt(this.c ? 1 : 0);
        jq6.x0(parcel, 3, this.d, i);
        jq6.y0(parcel, 4, this.e);
        jq6.w0(parcel, 5, this.f);
        jq6.D0(parcel, 6, 4);
        parcel.writeInt(this.g ? 1 : 0);
        jq6.y0(parcel, 7, this.h);
        jq6.D0(parcel, 8, 8);
        parcel.writeLong(this.i);
        jq6.y0(parcel, 9, this.j);
        jq6.F0(iE0, parcel);
    }
}
