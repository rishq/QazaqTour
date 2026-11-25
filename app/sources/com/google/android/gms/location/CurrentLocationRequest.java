package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.location.zzd;
import defpackage.al40;
import defpackage.al6;
import defpackage.coi;
import defpackage.d8j;
import defpackage.hl50;
import defpackage.ip60;
import defpackage.jq6;
import defpackage.mbj;
import defpackage.q930;
import defpackage.u;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class CurrentLocationRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CurrentLocationRequest> CREATOR = new ip60();
    public final long b;
    public final int c;
    public final int d;
    public final long e;
    public final boolean f;
    public final int g;
    public final WorkSource h;
    public final zzd i;

    public CurrentLocationRequest(long j, int i, int i2, long j2, boolean z, int i3, WorkSource workSource, zzd zzdVar) {
        this.b = j;
        this.c = i;
        this.d = i2;
        this.e = j2;
        this.f = z;
        this.g = i3;
        this.h = workSource;
        this.i = zzdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof CurrentLocationRequest)) {
            return false;
        }
        CurrentLocationRequest currentLocationRequest = (CurrentLocationRequest) obj;
        return this.b == currentLocationRequest.b && this.c == currentLocationRequest.c && this.d == currentLocationRequest.d && this.e == currentLocationRequest.e && this.f == currentLocationRequest.f && this.g == currentLocationRequest.g && al6.o0(this.h, currentLocationRequest.h) && al6.o0(this.i, currentLocationRequest.i);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d), Long.valueOf(this.e)});
    }

    public final String toString() {
        StringBuilder sbN = coi.n("CurrentLocationRequest[");
        sbN.append(d8j.Y(this.d));
        long j = this.b;
        if (j != Long.MAX_VALUE) {
            sbN.append(", maxAge=");
            hl50.b(j, sbN);
        }
        long j2 = this.e;
        if (j2 != Long.MAX_VALUE) {
            u.B(j2, ", duration=", "ms", sbN);
        }
        int i = this.c;
        if (i != 0) {
            sbN.append(", ");
            sbN.append(al40.c(i));
        }
        if (this.f) {
            sbN.append(", bypass");
        }
        int i2 = this.g;
        if (i2 != 0) {
            sbN.append(", ");
            sbN.append(mbj.r0(i2));
        }
        WorkSource workSource = this.h;
        if (!q930.b(workSource)) {
            sbN.append(", workSource=");
            sbN.append(workSource);
        }
        zzd zzdVar = this.i;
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
        parcel.writeInt(this.d);
        jq6.D0(parcel, 4, 8);
        parcel.writeLong(this.e);
        jq6.D0(parcel, 5, 4);
        parcel.writeInt(this.f ? 1 : 0);
        jq6.x0(parcel, 6, this.h, i);
        jq6.D0(parcel, 7, 4);
        parcel.writeInt(this.g);
        jq6.x0(parcel, 9, this.i, i);
        jq6.F0(iE0, parcel);
    }
}
