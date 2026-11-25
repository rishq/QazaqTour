package com.google.android.gms.ads.internal.util.client;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.d6e;
import defpackage.h670;
import defpackage.jq6;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class VersionInfoParcel extends AbstractSafeParcelable {
    public static final Parcelable.Creator<VersionInfoParcel> CREATOR = new h670();
    public final String b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;

    /* JADX WARN: Illegal instructions before constructor call */
    public VersionInfoParcel(int i, int i2, int i3, boolean z, boolean z2) {
        String str = z ? "0" : "1";
        StringBuilder sbS = d6e.s(i, i2, "afma-sdk-a-v", ".", ".");
        sbS.append(str);
        this(sbS.toString(), i, i2, z, z2);
    }

    public static VersionInfoParcel Z() {
        return new VersionInfoParcel(12451000, 12451000, true);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.y0(parcel, 2, this.b);
        jq6.D0(parcel, 3, 4);
        parcel.writeInt(this.c);
        jq6.D0(parcel, 4, 4);
        parcel.writeInt(this.d);
        jq6.D0(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        jq6.D0(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        jq6.F0(iE0, parcel);
    }

    public VersionInfoParcel(int i, int i2, boolean z) {
        this(i, i2, 0, z, false);
    }

    public VersionInfoParcel(String str, int i, int i2, boolean z, boolean z2) {
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = z2;
    }
}
