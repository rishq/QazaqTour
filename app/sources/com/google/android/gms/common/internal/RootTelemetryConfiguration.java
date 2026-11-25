package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jq6;
import defpackage.zu30;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class RootTelemetryConfiguration extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RootTelemetryConfiguration> CREATOR = new zu30();
    public final int b;
    public final boolean c;
    public final boolean d;
    public final int e;
    public final int f;

    public RootTelemetryConfiguration(int i, int i2, int i3, boolean z, boolean z2) {
        this.b = i;
        this.c = z;
        this.d = z2;
        this.e = i2;
        this.f = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(this.b);
        jq6.D0(parcel, 2, 4);
        parcel.writeInt(this.c ? 1 : 0);
        jq6.D0(parcel, 3, 4);
        parcel.writeInt(this.d ? 1 : 0);
        jq6.D0(parcel, 4, 4);
        parcel.writeInt(this.e);
        jq6.D0(parcel, 5, 4);
        parcel.writeInt(this.f);
        jq6.F0(iE0, parcel);
    }
}
