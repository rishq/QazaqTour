package com.google.android.gms.ads.internal.client;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jq6;
import defpackage.y470;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzv extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzv> CREATOR = new y470();
    public final String b;
    public long c;
    public zze d;
    public final Bundle e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;

    public zzv(String str, long j, zze zzeVar, Bundle bundle, String str2, String str3, String str4, String str5) {
        this.b = str;
        this.c = j;
        this.d = zzeVar;
        this.e = bundle;
        this.f = str2;
        this.g = str3;
        this.h = str4;
        this.i = str5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.y0(parcel, 1, this.b);
        long j = this.c;
        jq6.D0(parcel, 2, 8);
        parcel.writeLong(j);
        jq6.x0(parcel, 3, this.d, i);
        jq6.t0(parcel, 4, this.e);
        jq6.y0(parcel, 5, this.f);
        jq6.y0(parcel, 6, this.g);
        jq6.y0(parcel, 7, this.h);
        jq6.y0(parcel, 8, this.i);
        jq6.F0(iE0, parcel);
    }
}
