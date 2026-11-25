package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.dm60;
import defpackage.jq6;
import defpackage.rr4;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzhg extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzhg> CREATOR = new dm60();
    public final String b;
    public final String c;
    public final int d;
    public final boolean e;

    public zzhg(int i, boolean z, String str, String str2) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzhg) {
            return ((zzhg) obj).b.equals(this.b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Node{", this.c, ", id=", this.b, ", hops=");
        sbW.append(this.d);
        sbW.append(", isNearby=");
        sbW.append(this.e);
        sbW.append("}");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.y0(parcel, 2, this.b);
        jq6.y0(parcel, 3, this.c);
        jq6.D0(parcel, 4, 4);
        parcel.writeInt(this.d);
        jq6.D0(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        jq6.F0(iE0, parcel);
    }
}
