package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.coi;
import defpackage.jq6;
import defpackage.xq30;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class LocationAvailability extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new xq30();
    public final int b;

    public LocationAvailability(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof LocationAvailability) && this.b == ((LocationAvailability) obj).b;
    }

    public final int hashCode() {
        return this.b;
    }

    public final String toString() {
        boolean z = this.b < 1000;
        return coi.m(new StringBuilder(String.valueOf(z).length() + 22), "LocationAvailability[", z, "]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 4, 4);
        int i2 = this.b;
        parcel.writeInt(i2);
        int i3 = i2 < 1000 ? 1 : 0;
        jq6.D0(parcel, 6, 4);
        parcel.writeInt(i3);
        jq6.F0(iE0, parcel);
    }
}
