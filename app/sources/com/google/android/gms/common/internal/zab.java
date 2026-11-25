package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jq6;
import defpackage.qn30;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zab extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zab> CREATOR = new qn30();
    public final int b;
    public final String c;
    public final long d;
    public final int e;
    public final boolean f;

    public zab(int i, int i2, long j, String str, boolean z) {
        this.b = i;
        this.c = str;
        this.d = j;
        this.e = i2;
        this.f = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(this.b);
        jq6.y0(parcel, 2, this.c);
        jq6.D0(parcel, 3, 8);
        parcel.writeLong(this.d);
        jq6.D0(parcel, 4, 4);
        parcel.writeInt(this.e);
        jq6.D0(parcel, 5, 4);
        parcel.writeInt(this.f ? 1 : 0);
        jq6.F0(iE0, parcel);
    }
}
