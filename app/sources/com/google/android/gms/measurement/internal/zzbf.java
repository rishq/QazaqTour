package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.cn1;
import defpackage.ff40;
import defpackage.jq6;
import defpackage.rr4;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbf> CREATOR = new ff40();
    public final String b;
    public final zzbe c;
    public final String d;
    public final long e;

    public zzbf(zzbf zzbfVar, long j) {
        cn1.x(zzbfVar);
        this.b = zzbfVar.b;
        this.c = zzbfVar.c;
        this.d = zzbfVar.d;
        this.e = j;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.c);
        StringBuilder sbW = rr4.w("origin=", this.d, ",name=", this.b, ",params=");
        sbW.append(strValueOf);
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.y0(parcel, 2, this.b);
        jq6.x0(parcel, 3, this.c, i);
        jq6.y0(parcel, 4, this.d);
        jq6.D0(parcel, 5, 8);
        parcel.writeLong(this.e);
        jq6.F0(iE0, parcel);
    }

    public zzbf(String str, zzbe zzbeVar, String str2, long j) {
        this.b = str;
        this.c = zzbeVar;
        this.d = str2;
        this.e = j;
    }
}
