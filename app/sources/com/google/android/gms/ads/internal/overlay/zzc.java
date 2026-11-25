package com.google.android.gms.ads.internal.overlay;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jq6;
import defpackage.ngn;
import defpackage.uq30;
import defpackage.y740;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzc> CREATOR = new y740();
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final Intent i;
    public final uq30 j;
    public final boolean k;

    public zzc(String str, String str2, String str3, String str4, String str5, String str6, String str7, Intent intent, IBinder iBinder, boolean z) {
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = intent;
        this.j = (uq30) ngn.E3(ngn.n3(iBinder));
        this.k = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.y0(parcel, 2, this.b);
        jq6.y0(parcel, 3, this.c);
        jq6.y0(parcel, 4, this.d);
        jq6.y0(parcel, 5, this.e);
        jq6.y0(parcel, 6, this.f);
        jq6.y0(parcel, 7, this.g);
        jq6.y0(parcel, 8, this.h);
        jq6.x0(parcel, 9, this.i, i);
        jq6.v0(parcel, 10, new ngn(this.j));
        jq6.D0(parcel, 11, 4);
        parcel.writeInt(this.k ? 1 : 0);
        jq6.F0(iE0, parcel);
    }

    public zzc(Intent intent, uq30 uq30Var) {
        this(null, null, null, null, null, null, null, intent, new ngn(uq30Var), false);
    }

    public zzc(String str, String str2, String str3, String str4, String str5, String str6, String str7, uq30 uq30Var) {
        this(str, str2, str3, str4, str5, str6, str7, null, new ngn(uq30Var), false);
    }
}
