package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.dp40;
import defpackage.jq6;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbxr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbxr> CREATOR = new dp40();
    public final String b;
    public final String c;
    public final com.google.android.gms.ads.internal.client.zzr d;
    public final zzm e;
    public final int f;
    public final String g;

    public zzbxr(String str, String str2, com.google.android.gms.ads.internal.client.zzr zzrVar, zzm zzmVar, int i, String str3) {
        this.b = str;
        this.c = str2;
        this.d = zzrVar;
        this.e = zzmVar;
        this.f = i;
        this.g = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.y0(parcel, 1, this.b);
        jq6.y0(parcel, 2, this.c);
        jq6.x0(parcel, 3, this.d, i);
        jq6.x0(parcel, 4, this.e, i);
        jq6.D0(parcel, 5, 4);
        parcel.writeInt(this.f);
        jq6.y0(parcel, 6, this.g);
        jq6.F0(iE0, parcel);
    }
}
