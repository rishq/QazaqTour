package com.google.android.gms.ads.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jq6;
import defpackage.zu60;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzl> CREATOR = new zu60();
    public final boolean b;
    public final boolean c;
    public final String d;
    public final boolean e;
    public final float f;
    public final int g;
    public final boolean h;
    public final boolean i;
    public final boolean j;

    public zzl(boolean z, boolean z2, String str, boolean z3, float f, int i, boolean z4, boolean z5, boolean z6) {
        this.b = z;
        this.c = z2;
        this.d = str;
        this.e = z3;
        this.f = f;
        this.g = i;
        this.h = z4;
        this.i = z5;
        this.j = z6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        jq6.D0(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        jq6.y0(parcel, 4, this.d);
        jq6.D0(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        jq6.D0(parcel, 6, 4);
        parcel.writeFloat(this.f);
        jq6.D0(parcel, 7, 4);
        parcel.writeInt(this.g);
        jq6.D0(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        jq6.D0(parcel, 9, 4);
        parcel.writeInt(this.i ? 1 : 0);
        jq6.D0(parcel, 10, 4);
        parcel.writeInt(this.j ? 1 : 0);
        jq6.F0(iE0, parcel);
    }

    public zzl(boolean z, boolean z2, boolean z3, float f, boolean z4, boolean z5, boolean z6) {
        this(z, z2, null, z3, f, -1, z4, z5, z6);
    }
}
