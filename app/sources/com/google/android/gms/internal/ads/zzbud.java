package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jq6;
import defpackage.lm40;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbud extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbud> CREATOR = new lm40();
    public final Bundle b;
    public final VersionInfoParcel c;
    public final ApplicationInfo d;
    public final String e;
    public final List f;
    public final PackageInfo g;
    public final String h;
    public final String i;
    public zzfcj j;
    public String k;
    public final boolean l;
    public final boolean m;
    public final Bundle n;
    public final Bundle o;

    public zzbud(Bundle bundle, VersionInfoParcel versionInfoParcel, ApplicationInfo applicationInfo, String str, ArrayList arrayList, PackageInfo packageInfo, String str2, String str3, zzfcj zzfcjVar, String str4, boolean z, boolean z2, Bundle bundle2, Bundle bundle3) {
        this.b = bundle;
        this.c = versionInfoParcel;
        this.e = str;
        this.d = applicationInfo;
        this.f = arrayList;
        this.g = packageInfo;
        this.h = str2;
        this.i = str3;
        this.j = zzfcjVar;
        this.k = str4;
        this.l = z;
        this.m = z2;
        this.n = bundle2;
        this.o = bundle3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.t0(parcel, 1, this.b);
        jq6.x0(parcel, 2, this.c, i);
        jq6.x0(parcel, 3, this.d, i);
        jq6.y0(parcel, 4, this.e);
        jq6.A0(parcel, 5, this.f);
        jq6.x0(parcel, 6, this.g, i);
        jq6.y0(parcel, 7, this.h);
        jq6.y0(parcel, 9, this.i);
        jq6.x0(parcel, 10, this.j, i);
        jq6.y0(parcel, 11, this.k);
        jq6.D0(parcel, 12, 4);
        parcel.writeInt(this.l ? 1 : 0);
        jq6.D0(parcel, 13, 4);
        parcel.writeInt(this.m ? 1 : 0);
        jq6.t0(parcel, 14, this.n);
        jq6.t0(parcel, 15, this.o);
        jq6.F0(iE0, parcel);
    }
}
