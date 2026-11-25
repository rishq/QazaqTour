package com.google.android.gms.ads.internal.client;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.al6;
import defpackage.fo40;
import defpackage.jq6;
import defpackage.px60;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzm> CREATOR = new px60();
    public final long A;
    public final int b;
    public final long c;
    public final Bundle d;
    public final int e;
    public final List f;
    public final boolean g;
    public final int h;
    public final boolean i;
    public final String j;
    public final zzfu k;
    public final Location l;
    public final String m;
    public final Bundle n;
    public final Bundle o;
    public final List p;
    public final String q;
    public final String r;
    public final boolean s;
    public final zzc t;
    public final int u;
    public final String v;
    public final List w;
    public final int x;
    public final String y;
    public final int z;

    public zzm(int i, long j, Bundle bundle, int i2, List list, boolean z, int i3, boolean z2, String str, zzfu zzfuVar, Location location, String str2, Bundle bundle2, Bundle bundle3, List list2, String str3, String str4, boolean z3, zzc zzcVar, int i4, String str5, List list3, int i5, String str6, int i6, long j2) {
        this.b = i;
        this.c = j;
        this.d = bundle == null ? new Bundle() : bundle;
        this.e = i2;
        this.f = list;
        this.g = z;
        this.h = i3;
        this.i = z2;
        this.j = str;
        this.k = zzfuVar;
        this.l = location;
        this.m = str2;
        this.n = bundle2 == null ? new Bundle() : bundle2;
        this.o = bundle3;
        this.p = list2;
        this.q = str3;
        this.r = str4;
        this.s = z3;
        this.t = zzcVar;
        this.u = i4;
        this.v = str5;
        this.w = list3 == null ? new ArrayList() : list3;
        this.x = i5;
        this.y = str6;
        this.z = i6;
        this.A = j2;
    }

    public final boolean Z(zzm zzmVar) {
        return zzmVar != null && this.b == zzmVar.b && this.c == zzmVar.c && fo40.b(this.d, zzmVar.d) && this.e == zzmVar.e && al6.o0(this.f, zzmVar.f) && this.g == zzmVar.g && this.h == zzmVar.h && this.i == zzmVar.i && al6.o0(this.j, zzmVar.j) && al6.o0(this.k, zzmVar.k) && al6.o0(this.l, zzmVar.l) && al6.o0(this.m, zzmVar.m) && fo40.b(this.n, zzmVar.n) && fo40.b(this.o, zzmVar.o) && al6.o0(this.p, zzmVar.p) && al6.o0(this.q, zzmVar.q) && al6.o0(this.r, zzmVar.r) && this.s == zzmVar.s && this.u == zzmVar.u && al6.o0(this.v, zzmVar.v) && al6.o0(this.w, zzmVar.w) && this.x == zzmVar.x && al6.o0(this.y, zzmVar.y) && this.z == zzmVar.z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzm)) {
            return false;
        }
        zzm zzmVar = (zzm) obj;
        return Z(zzmVar) && this.A == zzmVar.A;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Long.valueOf(this.c), this.d, Integer.valueOf(this.e), this.f, Boolean.valueOf(this.g), Integer.valueOf(this.h), Boolean.valueOf(this.i), this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, Boolean.valueOf(this.s), Integer.valueOf(this.u), this.v, this.w, Integer.valueOf(this.x), this.y, Integer.valueOf(this.z), Long.valueOf(this.A)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(this.b);
        jq6.D0(parcel, 2, 8);
        parcel.writeLong(this.c);
        jq6.t0(parcel, 3, this.d);
        jq6.D0(parcel, 4, 4);
        parcel.writeInt(this.e);
        jq6.A0(parcel, 5, this.f);
        jq6.D0(parcel, 6, 4);
        parcel.writeInt(this.g ? 1 : 0);
        jq6.D0(parcel, 7, 4);
        parcel.writeInt(this.h);
        jq6.D0(parcel, 8, 4);
        parcel.writeInt(this.i ? 1 : 0);
        jq6.y0(parcel, 9, this.j);
        jq6.x0(parcel, 10, this.k, i);
        jq6.x0(parcel, 11, this.l, i);
        jq6.y0(parcel, 12, this.m);
        jq6.t0(parcel, 13, this.n);
        jq6.t0(parcel, 14, this.o);
        jq6.A0(parcel, 15, this.p);
        jq6.y0(parcel, 16, this.q);
        jq6.y0(parcel, 17, this.r);
        jq6.D0(parcel, 18, 4);
        parcel.writeInt(this.s ? 1 : 0);
        jq6.x0(parcel, 19, this.t, i);
        jq6.D0(parcel, 20, 4);
        parcel.writeInt(this.u);
        jq6.y0(parcel, 21, this.v);
        jq6.A0(parcel, 22, this.w);
        jq6.D0(parcel, 23, 4);
        parcel.writeInt(this.x);
        jq6.y0(parcel, 24, this.y);
        jq6.D0(parcel, 25, 4);
        parcel.writeInt(this.z);
        jq6.D0(parcel, 26, 8);
        parcel.writeLong(this.A);
        jq6.F0(iE0, parcel);
    }
}
