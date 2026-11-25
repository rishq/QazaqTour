package com.google.android.gms.common;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.h070;
import defpackage.jq6;
import defpackage.ngn;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzp> CREATOR = new h070();
    public final String b;
    public final boolean c;
    public final boolean d;
    public final Context e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public zzp(String str, boolean z, boolean z2, IBinder iBinder, boolean z3, boolean z4, boolean z5) {
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = (Context) ngn.E3(ngn.n3(iBinder));
        this.f = z3;
        this.g = z4;
        this.h = z5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.y0(parcel, 1, this.b);
        jq6.D0(parcel, 2, 4);
        parcel.writeInt(this.c ? 1 : 0);
        jq6.D0(parcel, 3, 4);
        parcel.writeInt(this.d ? 1 : 0);
        jq6.v0(parcel, 4, new ngn(this.e));
        jq6.D0(parcel, 5, 4);
        parcel.writeInt(this.f ? 1 : 0);
        jq6.D0(parcel, 6, 4);
        parcel.writeInt(this.g ? 1 : 0);
        jq6.D0(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        jq6.F0(iE0, parcel);
    }
}
