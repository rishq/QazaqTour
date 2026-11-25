package com.google.android.gms.wearable;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.al6;
import defpackage.jq6;
import defpackage.pf50;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class ConnectionConfiguration extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<ConnectionConfiguration> CREATOR = new pf50();
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final boolean f;
    public final boolean g;
    public volatile String h;
    public final boolean i;
    public final String j;
    public final String k;
    public final int l;
    public final List m;
    public final boolean n;
    public final boolean o;
    public final zzf p;

    public ConnectionConfiguration(String str, String str2, int i, int i2, boolean z, boolean z2, String str3, boolean z3, String str4, String str5, int i3, ArrayList arrayList, boolean z4, boolean z5, zzf zzfVar) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = i2;
        this.f = z;
        this.g = z2;
        this.h = str3;
        this.i = z3;
        this.j = str4;
        this.k = str5;
        this.l = i3;
        this.m = arrayList;
        this.n = z4;
        this.o = z5;
        this.p = zzfVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ConnectionConfiguration)) {
            return false;
        }
        ConnectionConfiguration connectionConfiguration = (ConnectionConfiguration) obj;
        return al6.o0(this.b, connectionConfiguration.b) && al6.o0(this.c, connectionConfiguration.c) && al6.o0(Integer.valueOf(this.d), Integer.valueOf(connectionConfiguration.d)) && al6.o0(Integer.valueOf(this.e), Integer.valueOf(connectionConfiguration.e)) && al6.o0(Boolean.valueOf(this.f), Boolean.valueOf(connectionConfiguration.f)) && al6.o0(Boolean.valueOf(this.i), Boolean.valueOf(connectionConfiguration.i)) && al6.o0(Boolean.valueOf(this.n), Boolean.valueOf(connectionConfiguration.n)) && al6.o0(Boolean.valueOf(this.o), Boolean.valueOf(connectionConfiguration.o));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, this.c, Integer.valueOf(this.d), Integer.valueOf(this.e), Boolean.valueOf(this.f), Boolean.valueOf(this.i), Boolean.valueOf(this.n), Boolean.valueOf(this.o)});
    }

    public final String toString() {
        return "ConnectionConfiguration[ Name=" + this.b + ", Address=" + this.c + ", Type=" + this.d + ", Role=" + this.e + ", Enabled=" + this.f + ", IsConnected=" + this.g + ", PeerNodeId=" + this.h + ", BtlePriority=" + this.i + ", NodeId=" + this.j + ", PackageName=" + this.k + ", ConnectionRetryStrategy=" + this.l + ", allowedConfigPackages=" + this.m + ", Migrating=" + this.n + ", DataItemSyncEnabled=" + this.o + ", ConnectionRestrictions=" + this.p + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.y0(parcel, 2, this.b);
        jq6.y0(parcel, 3, this.c);
        int i2 = this.d;
        jq6.D0(parcel, 4, 4);
        parcel.writeInt(i2);
        int i3 = this.e;
        jq6.D0(parcel, 5, 4);
        parcel.writeInt(i3);
        boolean z = this.f;
        jq6.D0(parcel, 6, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.g;
        jq6.D0(parcel, 7, 4);
        parcel.writeInt(z2 ? 1 : 0);
        jq6.y0(parcel, 8, this.h);
        boolean z3 = this.i;
        jq6.D0(parcel, 9, 4);
        parcel.writeInt(z3 ? 1 : 0);
        jq6.y0(parcel, 10, this.j);
        jq6.y0(parcel, 11, this.k);
        int i4 = this.l;
        jq6.D0(parcel, 12, 4);
        parcel.writeInt(i4);
        jq6.A0(parcel, 13, this.m);
        boolean z4 = this.n;
        jq6.D0(parcel, 14, 4);
        parcel.writeInt(z4 ? 1 : 0);
        boolean z5 = this.o;
        jq6.D0(parcel, 15, 4);
        parcel.writeInt(z5 ? 1 : 0);
        jq6.x0(parcel, 16, this.p, i);
        jq6.F0(iE0, parcel);
    }
}
