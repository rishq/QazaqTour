package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jq6;
import defpackage.wc50;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzdw extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdw> CREATOR = new wc50();
    public final long b;
    public final long c;
    public final boolean d;
    public final String e;
    public final String f;
    public final String g;
    public final Bundle h;
    public final String i;

    public zzdw(long j, long j2, boolean z, String str, String str2, String str3, Bundle bundle, String str4) {
        this.b = j;
        this.c = j2;
        this.d = z;
        this.e = str;
        this.f = str2;
        this.g = str3;
        this.h = bundle;
        this.i = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 8);
        parcel.writeLong(this.b);
        jq6.D0(parcel, 2, 8);
        parcel.writeLong(this.c);
        jq6.D0(parcel, 3, 4);
        parcel.writeInt(this.d ? 1 : 0);
        jq6.y0(parcel, 4, this.e);
        jq6.y0(parcel, 5, this.f);
        jq6.y0(parcel, 6, this.g);
        jq6.t0(parcel, 7, this.h);
        jq6.y0(parcel, 8, this.i);
        jq6.F0(iE0, parcel);
    }
}
