package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.cn1;
import defpackage.d070;
import defpackage.jq6;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzo> CREATOR = new d070();
    public final long A;
    public final int B;
    public final String C;
    public final int D;
    public final long E;
    public final String F;
    public final String G;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;
    public final long g;
    public final String h;
    public final boolean i;
    public final boolean j;
    public final long k;
    public final String l;
    public final long m;
    public final long n;
    public final int o;
    public final boolean p;
    public final boolean q;
    public final String r;
    public final Boolean s;
    public final long t;
    public final List u;
    public final String v;
    public final String w;
    public final String x;
    public final String y;
    public final boolean z;

    public zzo(String str, String str2, String str3, long j, String str4, long j2, long j3, String str5, boolean z, boolean z2, String str6, long j4, int i, boolean z3, boolean z4, String str7, Boolean bool, long j5, List list, String str8, String str9, String str10, boolean z5, long j6, int i2, String str11, int i3, long j7, String str12, String str13) {
        cn1.u(str);
        this.b = str;
        this.c = TextUtils.isEmpty(str2) ? null : str2;
        this.d = str3;
        this.k = j;
        this.e = str4;
        this.f = j2;
        this.g = j3;
        this.h = str5;
        this.i = z;
        this.j = z2;
        this.l = str6;
        this.m = 0L;
        this.n = j4;
        this.o = i;
        this.p = z3;
        this.q = z4;
        this.r = str7;
        this.s = bool;
        this.t = j5;
        this.u = list;
        this.v = null;
        this.w = str8;
        this.x = str9;
        this.y = str10;
        this.z = z5;
        this.A = j6;
        this.B = i2;
        this.C = str11;
        this.D = i3;
        this.E = j7;
        this.F = str12;
        this.G = str13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.y0(parcel, 2, this.b);
        jq6.y0(parcel, 3, this.c);
        jq6.y0(parcel, 4, this.d);
        jq6.y0(parcel, 5, this.e);
        jq6.D0(parcel, 6, 8);
        parcel.writeLong(this.f);
        jq6.D0(parcel, 7, 8);
        parcel.writeLong(this.g);
        jq6.y0(parcel, 8, this.h);
        jq6.D0(parcel, 9, 4);
        parcel.writeInt(this.i ? 1 : 0);
        jq6.D0(parcel, 10, 4);
        parcel.writeInt(this.j ? 1 : 0);
        jq6.D0(parcel, 11, 8);
        parcel.writeLong(this.k);
        jq6.y0(parcel, 12, this.l);
        jq6.D0(parcel, 13, 8);
        parcel.writeLong(this.m);
        jq6.D0(parcel, 14, 8);
        parcel.writeLong(this.n);
        jq6.D0(parcel, 15, 4);
        parcel.writeInt(this.o);
        jq6.D0(parcel, 16, 4);
        parcel.writeInt(this.p ? 1 : 0);
        jq6.D0(parcel, 18, 4);
        parcel.writeInt(this.q ? 1 : 0);
        jq6.y0(parcel, 19, this.r);
        Boolean bool = this.s;
        if (bool != null) {
            jq6.D0(parcel, 21, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        jq6.D0(parcel, 22, 8);
        parcel.writeLong(this.t);
        jq6.A0(parcel, 23, this.u);
        jq6.y0(parcel, 24, this.v);
        jq6.y0(parcel, 25, this.w);
        jq6.y0(parcel, 26, this.x);
        jq6.y0(parcel, 27, this.y);
        jq6.D0(parcel, 28, 4);
        parcel.writeInt(this.z ? 1 : 0);
        jq6.D0(parcel, 29, 8);
        parcel.writeLong(this.A);
        jq6.D0(parcel, 30, 4);
        parcel.writeInt(this.B);
        jq6.y0(parcel, 31, this.C);
        jq6.D0(parcel, 32, 4);
        parcel.writeInt(this.D);
        jq6.D0(parcel, 34, 8);
        parcel.writeLong(this.E);
        jq6.y0(parcel, 35, this.F);
        jq6.y0(parcel, 36, this.G);
        jq6.F0(iE0, parcel);
    }

    public zzo(String str, String str2, String str3, String str4, long j, long j2, String str5, boolean z, boolean z2, long j3, String str6, long j4, long j5, int i, boolean z3, boolean z4, String str7, Boolean bool, long j6, ArrayList arrayList, String str8, String str9, String str10, String str11, boolean z5, long j7, int i2, String str12, int i3, long j8, String str13, String str14) {
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.k = j3;
        this.e = str4;
        this.f = j;
        this.g = j2;
        this.h = str5;
        this.i = z;
        this.j = z2;
        this.l = str6;
        this.m = j4;
        this.n = j5;
        this.o = i;
        this.p = z3;
        this.q = z4;
        this.r = str7;
        this.s = bool;
        this.t = j6;
        this.u = arrayList;
        this.v = str8;
        this.w = str9;
        this.x = str10;
        this.y = str11;
        this.z = z5;
        this.A = j7;
        this.B = i2;
        this.C = str12;
        this.D = i3;
        this.E = j8;
        this.F = str13;
        this.G = str14;
    }
}
