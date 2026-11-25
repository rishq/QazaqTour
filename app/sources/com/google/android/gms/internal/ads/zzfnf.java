package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jq6;
import defpackage.kw50;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzfnf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfnf> CREATOR = new kw50();
    public final int b;
    public final int c;
    public final String d;
    public final String e;
    public final int f;

    public zzfnf(String str, int i, int i2, int i3, String str2) {
        this.b = i;
        this.c = i2;
        this.d = str;
        this.e = str2;
        this.f = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(this.b);
        jq6.D0(parcel, 2, 4);
        parcel.writeInt(this.c);
        jq6.y0(parcel, 3, this.d);
        jq6.y0(parcel, 4, this.e);
        jq6.D0(parcel, 5, 4);
        parcel.writeInt(this.f);
        jq6.F0(iE0, parcel);
    }
}
