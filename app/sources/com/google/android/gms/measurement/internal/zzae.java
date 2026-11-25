package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.cn1;
import defpackage.jq6;
import defpackage.ks30;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzae extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzae> CREATOR = new ks30();
    public String b;
    public String c;
    public zzon d;
    public long e;
    public boolean f;
    public String g;
    public final zzbf h;
    public long i;
    public zzbf j;
    public final long k;
    public final zzbf l;

    public zzae(zzae zzaeVar) {
        cn1.x(zzaeVar);
        this.b = zzaeVar.b;
        this.c = zzaeVar.c;
        this.d = zzaeVar.d;
        this.e = zzaeVar.e;
        this.f = zzaeVar.f;
        this.g = zzaeVar.g;
        this.h = zzaeVar.h;
        this.i = zzaeVar.i;
        this.j = zzaeVar.j;
        this.k = zzaeVar.k;
        this.l = zzaeVar.l;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.y0(parcel, 2, this.b);
        jq6.y0(parcel, 3, this.c);
        jq6.x0(parcel, 4, this.d, i);
        long j = this.e;
        jq6.D0(parcel, 5, 8);
        parcel.writeLong(j);
        boolean z = this.f;
        jq6.D0(parcel, 6, 4);
        parcel.writeInt(z ? 1 : 0);
        jq6.y0(parcel, 7, this.g);
        jq6.x0(parcel, 8, this.h, i);
        long j2 = this.i;
        jq6.D0(parcel, 9, 8);
        parcel.writeLong(j2);
        jq6.x0(parcel, 10, this.j, i);
        jq6.D0(parcel, 11, 8);
        parcel.writeLong(this.k);
        jq6.x0(parcel, 12, this.l, i);
        jq6.F0(iE0, parcel);
    }

    public zzae(String str, String str2, zzon zzonVar, long j, boolean z, String str3, zzbf zzbfVar, long j2, zzbf zzbfVar2, long j3, zzbf zzbfVar3) {
        this.b = str;
        this.c = str2;
        this.d = zzonVar;
        this.e = j;
        this.f = z;
        this.g = str3;
        this.h = zzbfVar;
        this.i = j2;
        this.j = zzbfVar2;
        this.k = j3;
        this.l = zzbfVar3;
    }
}
