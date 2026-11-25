package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.WorkSource;
import ch.qos.logback.core.CoreConstants;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.location.zzd;
import defpackage.al40;
import defpackage.al6;
import defpackage.at30;
import defpackage.coi;
import defpackage.d8j;
import defpackage.hl50;
import defpackage.jq6;
import defpackage.mbj;
import defpackage.q930;
import io.ktor.sse.ServerSentEventKt;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class LocationRequest extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationRequest> CREATOR = new at30();
    public int b;
    public long c;
    public long d;
    public long e;
    public final long f;
    public final int g;
    public float h;
    public final boolean i;
    public long j;
    public final int k;
    public final int l;
    public final boolean m;
    public final WorkSource n;
    public final zzd o;

    public LocationRequest(int i, long j, long j2, long j3, long j4, long j5, int i2, float f, boolean z, long j6, int i3, int i4, boolean z2, WorkSource workSource, zzd zzdVar) {
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = j4 != Long.MAX_VALUE ? Math.min(Math.max(1L, j4 - SystemClock.elapsedRealtime()), j5) : j5;
        this.g = i2;
        this.h = f;
        this.i = z;
        this.j = j6;
        this.k = i3;
        this.l = i4;
        this.m = z2;
        this.n = workSource;
        this.o = zzdVar;
    }

    public static LocationRequest Z() {
        return new LocationRequest(102, CoreConstants.MILLIS_IN_ONE_HOUR, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, CoreConstants.MILLIS_IN_ONE_HOUR, 0, 0, false, new WorkSource(), null);
    }

    public final long e0() {
        if (this.b == 105) {
            return Long.MAX_VALUE;
        }
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LocationRequest)) {
            return false;
        }
        LocationRequest locationRequest = (LocationRequest) obj;
        boolean zP0 = p0();
        int i = this.b;
        if (i != locationRequest.b) {
            return false;
        }
        if ((i == 105 || this.c == locationRequest.c) && n0() == locationRequest.n0() && zP0 == locationRequest.p0()) {
            return (!zP0 || this.e == locationRequest.e) && this.f == locationRequest.f && this.g == locationRequest.g && this.h == locationRequest.h && this.i == locationRequest.i && this.k == locationRequest.k && this.l == locationRequest.l && this.m == locationRequest.m && this.n.equals(locationRequest.n) && al6.o0(this.o, locationRequest.o);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Long.valueOf(e0()), Long.valueOf(n0()), this.n});
    }

    public final long n0() {
        long j = this.d;
        return j == -1 ? this.c / 2 : j;
    }

    public final boolean p0() {
        long j = this.e;
        return j > 0 && (j >> 1) >= e0();
    }

    public final String toString() {
        StringBuilder sbN = coi.n("Request[");
        int i = this.b;
        if (i == 105) {
            sbN.append(d8j.Y(i));
            if (this.e > 0) {
                sbN.append("/");
                hl50.b(this.e, sbN);
            }
        } else {
            sbN.append("@");
            if (p0()) {
                hl50.b(e0(), sbN);
                sbN.append("/");
                hl50.b(this.e, sbN);
            } else {
                hl50.b(e0(), sbN);
            }
            sbN.append(ServerSentEventKt.SPACE);
            sbN.append(d8j.Y(this.b));
        }
        if (this.b == 105 || this.d != -1) {
            sbN.append(", minUpdateInterval=");
            long j = this.d;
            sbN.append(j == Long.MAX_VALUE ? "∞" : hl50.a(j));
        }
        if (this.h > 0.0d) {
            sbN.append(", minUpdateDistance=");
            sbN.append(this.h);
        }
        if (this.j != -1) {
            sbN.append(", maxUpdateAge=");
            long j2 = this.j;
            sbN.append(j2 != Long.MAX_VALUE ? hl50.a(j2) : "∞");
        }
        long j3 = this.f;
        if (j3 != Long.MAX_VALUE) {
            sbN.append(", duration=");
            hl50.b(j3, sbN);
        }
        int i2 = this.g;
        if (i2 != Integer.MAX_VALUE) {
            sbN.append(", maxUpdates=");
            sbN.append(i2);
        }
        int i3 = this.l;
        if (i3 != 0) {
            sbN.append(", ");
            sbN.append(mbj.r0(i3));
        }
        int i4 = this.k;
        if (i4 != 0) {
            sbN.append(", ");
            sbN.append(al40.c(i4));
        }
        if (this.i) {
            sbN.append(", waitForAccurateLocation");
        }
        if (this.m) {
            sbN.append(", bypass");
        }
        WorkSource workSource = this.n;
        if (!q930.b(workSource)) {
            sbN.append(", ");
            sbN.append(workSource);
        }
        zzd zzdVar = this.o;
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
        int i2 = this.b;
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(i2);
        long jE0 = e0();
        jq6.D0(parcel, 2, 8);
        parcel.writeLong(jE0);
        long jN0 = n0();
        jq6.D0(parcel, 3, 8);
        parcel.writeLong(jN0);
        jq6.D0(parcel, 6, 4);
        parcel.writeInt(this.g);
        float f = this.h;
        jq6.D0(parcel, 7, 4);
        parcel.writeFloat(f);
        long j = this.e;
        jq6.D0(parcel, 8, 8);
        parcel.writeLong(j);
        jq6.D0(parcel, 9, 4);
        parcel.writeInt(this.i ? 1 : 0);
        jq6.D0(parcel, 10, 8);
        parcel.writeLong(this.f);
        long j2 = this.j;
        if (j2 == -1) {
            j2 = this.c;
        }
        jq6.D0(parcel, 11, 8);
        parcel.writeLong(j2);
        jq6.D0(parcel, 12, 4);
        parcel.writeInt(this.k);
        jq6.D0(parcel, 13, 4);
        parcel.writeInt(this.l);
        jq6.D0(parcel, 15, 4);
        parcel.writeInt(this.m ? 1 : 0);
        jq6.x0(parcel, 16, this.n, i);
        jq6.x0(parcel, 17, this.o, i);
        jq6.F0(iE0, parcel);
    }
}
