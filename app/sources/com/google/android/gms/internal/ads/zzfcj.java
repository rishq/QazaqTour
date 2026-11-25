package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.ar50;
import defpackage.jq6;
import defpackage.zq50;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzfcj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfcj> CREATOR = new ar50();
    public final Context b;
    public final int c;
    public final zq50 d;
    public final int e;
    public final int f;
    public final int g;
    public final String h;
    public final int i;
    public final int j;
    public final int k;

    public zzfcj(Context context, zq50 zq50Var, int i, int i2, int i3, String str, String str2, String str3) {
        zq50.values();
        this.b = context;
        this.c = zq50Var.ordinal();
        this.d = zq50Var;
        this.e = i;
        this.f = i2;
        this.g = i3;
        this.h = str;
        int i4 = "oldest".equals(str2) ? 1 : (!"lru".equals(str2) && "lfu".equals(str2)) ? 3 : 2;
        this.k = i4;
        this.i = i4 - 1;
        "onAdClosed".equals(str3);
        this.j = 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(this.c);
        jq6.D0(parcel, 2, 4);
        parcel.writeInt(this.e);
        jq6.D0(parcel, 3, 4);
        parcel.writeInt(this.f);
        jq6.D0(parcel, 4, 4);
        parcel.writeInt(this.g);
        jq6.y0(parcel, 5, this.h);
        jq6.D0(parcel, 6, 4);
        parcel.writeInt(this.i);
        jq6.D0(parcel, 7, 4);
        parcel.writeInt(this.j);
        jq6.F0(iE0, parcel);
    }

    public zzfcj(int i, int i2, int i3, int i4, String str, int i5, int i6) {
        zq50[] zq50VarArrValues = zq50.values();
        this.b = null;
        this.c = i;
        this.d = zq50VarArrValues[i];
        this.e = i2;
        this.f = i3;
        this.g = i4;
        this.h = str;
        this.i = i5;
        this.k = new int[]{1, 2, 3}[i5];
        this.j = i6;
        int i7 = new int[]{1}[i6];
    }
}
