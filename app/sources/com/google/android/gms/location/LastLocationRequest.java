package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.location.zzd;
import defpackage.al40;
import defpackage.al6;
import defpackage.coi;
import defpackage.hl50;
import defpackage.jq6;
import defpackage.u670;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class LastLocationRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LastLocationRequest> CREATOR = new u670();
    public final long b;
    public final int c;
    public final boolean d;
    public final zzd e;

    public LastLocationRequest(long j, int i, boolean z, zzd zzdVar) {
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = zzdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LastLocationRequest)) {
            return false;
        }
        LastLocationRequest lastLocationRequest = (LastLocationRequest) obj;
        return this.b == lastLocationRequest.b && this.c == lastLocationRequest.c && this.d == lastLocationRequest.d && al6.o0(this.e, lastLocationRequest.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.b), Integer.valueOf(this.c), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        StringBuilder sbN = coi.n("LastLocationRequest[");
        long j = this.b;
        if (j != Long.MAX_VALUE) {
            sbN.append("maxAge=");
            hl50.b(j, sbN);
        }
        int i = this.c;
        if (i != 0) {
            sbN.append(", ");
            sbN.append(al40.c(i));
        }
        if (this.d) {
            sbN.append(", bypass");
        }
        zzd zzdVar = this.e;
        if (zzdVar != null) {
            sbN.append(", impersonation=");
            sbN.append(zzdVar);
        }
        sbN.append(']');
        return sbN.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 8);
        parcel.writeLong(this.b);
        jq6.D0(parcel, 2, 4);
        parcel.writeInt(this.c);
        jq6.D0(parcel, 3, 4);
        parcel.writeInt(this.d ? 1 : 0);
        jq6.x0(parcel, 5, this.e, i);
        jq6.F0(iE0, parcel);
    }
}
