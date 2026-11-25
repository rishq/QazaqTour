package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zzfx;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.ad40;
import defpackage.ai20;
import defpackage.jq6;
import defpackage.kll;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzben extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzben> CREATOR = new ad40();
    public final int b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final int f;
    public final zzfx g;
    public final boolean h;
    public final int i;
    public final int j;
    public final boolean k;
    public final int l;

    /* JADX WARN: Illegal instructions before constructor call */
    public zzben(kll kllVar) {
        boolean z = kllVar.a;
        int i = kllVar.b;
        boolean z2 = kllVar.d;
        int i2 = kllVar.e;
        ai20 ai20Var = kllVar.f;
        this(4, z, i, z2, i2, ai20Var != null ? new zzfx(ai20Var) : null, kllVar.g, kllVar.c, 0, false, 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(this.b);
        jq6.D0(parcel, 2, 4);
        parcel.writeInt(this.c ? 1 : 0);
        jq6.D0(parcel, 3, 4);
        parcel.writeInt(this.d);
        jq6.D0(parcel, 4, 4);
        parcel.writeInt(this.e ? 1 : 0);
        jq6.D0(parcel, 5, 4);
        parcel.writeInt(this.f);
        jq6.x0(parcel, 6, this.g, i);
        jq6.D0(parcel, 7, 4);
        parcel.writeInt(this.h ? 1 : 0);
        jq6.D0(parcel, 8, 4);
        parcel.writeInt(this.i);
        jq6.D0(parcel, 9, 4);
        parcel.writeInt(this.j);
        jq6.D0(parcel, 10, 4);
        parcel.writeInt(this.k ? 1 : 0);
        jq6.D0(parcel, 11, 4);
        parcel.writeInt(this.l);
        jq6.F0(iE0, parcel);
    }

    public zzben(int i, boolean z, int i2, boolean z2, int i3, zzfx zzfxVar, boolean z3, int i4, int i5, boolean z4, int i6) {
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = z2;
        this.f = i3;
        this.g = zzfxVar;
        this.h = z3;
        this.i = i4;
        this.k = z4;
        this.j = i5;
        this.l = i6;
    }
}
