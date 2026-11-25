package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jq6;
import defpackage.pw30;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class LocationSettingsStates extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LocationSettingsStates> CREATOR = new pw30();
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    public LocationSettingsStates(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = z5;
        this.g = z6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(this.b ? 1 : 0);
        jq6.D0(parcel, 2, 4);
        parcel.writeInt(this.c ? 1 : 0);
        jq6.D0(parcel, 3, 4);
        parcel.writeInt(this.d ? 1 : 0);
        jq6.D0(parcel, 4, 4);
        parcel.writeInt(this.e ? 1 : 0);
        jq6.D0(parcel, 5, 4);
        parcel.writeInt(this.f ? 1 : 0);
        jq6.D0(parcel, 6, 4);
        parcel.writeInt(this.g ? 1 : 0);
        jq6.F0(iE0, parcel);
    }
}
