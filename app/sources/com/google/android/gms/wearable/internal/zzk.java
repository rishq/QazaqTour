package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.d6e;
import defpackage.jq6;
import defpackage.lt60;
import defpackage.u;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zzk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzk> CREATOR = new lt60();
    public final byte b;
    public final byte c;
    public final String d;

    public zzk(byte b, byte b2, String str) {
        this.b = b;
        this.c = b2;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzk.class != obj.getClass()) {
            return false;
        }
        zzk zzkVar = (zzk) obj;
        return this.b == zzkVar.b && this.c == zzkVar.c && this.d.equals(zzkVar.d);
    }

    public final int hashCode() {
        return ((((this.b + 31) * 31) + this.c) * 31) + this.d.hashCode();
    }

    public final String toString() {
        return u.p(d6e.s(this.b, this.c, "AmsEntityUpdateParcelable{, mEntityId=", ", mAttributeId=", ", mValue='"), this.d, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 2, 4);
        parcel.writeInt(this.b);
        jq6.D0(parcel, 3, 4);
        parcel.writeInt(this.c);
        jq6.y0(parcel, 4, this.d);
        jq6.F0(iE0, parcel);
    }
}
