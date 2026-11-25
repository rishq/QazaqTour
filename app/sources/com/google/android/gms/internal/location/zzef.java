package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.location.LocationRequest;
import defpackage.al6;
import defpackage.cn1;
import defpackage.jq6;
import defpackage.ki50;
import defpackage.q930;
import defpackage.vaj;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class zzef extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzef> CREATOR = new ki50();
    public final LocationRequest b;

    /* JADX WARN: Code duplicated, block: B:34:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00af  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c0 A[LOOP:0: B:41:0x00ba->B:43:0x00c0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00db  */
    /* JADX WARN: Code duplicated, block: B:52:0x00df  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ea  */
    public zzef(LocationRequest locationRequest, ArrayList arrayList, boolean z, boolean z2, boolean z3, boolean z4, long j) {
        int i;
        boolean z5;
        WorkSource workSource;
        Iterator it;
        vaj vajVar = new vaj(locationRequest.b, locationRequest.e0());
        vajVar.d(locationRequest.n0());
        long j2 = locationRequest.e;
        cn1.o("maxUpdateDelayMillis must be greater than or equal to 0", j2 >= 0);
        vajVar.d = j2;
        long j3 = locationRequest.f;
        cn1.o("durationMillis must be greater than 0", j3 > 0);
        vajVar.e = j3;
        int i2 = locationRequest.g;
        cn1.o("maxUpdates must be greater than 0", i2 > 0);
        vajVar.f = i2;
        float f = locationRequest.h;
        cn1.o("minUpdateDistanceMeters must be greater than or equal to 0", f >= 0.0f);
        vajVar.g = f;
        vajVar.h = locationRequest.i;
        long j4 = locationRequest.j;
        vajVar.c(j4 == -1 ? locationRequest.c : j4);
        vajVar.b(locationRequest.k);
        int i3 = locationRequest.l;
        if (i3 != 0 && i3 != 1) {
            if (i3 == 2) {
                i = 2;
            } else {
                i = i3;
                z5 = false;
            }
            cn1.q(z5, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", Integer.valueOf(i));
            vajVar.k = i3;
            vajVar.l = locationRequest.m;
            vajVar.m = locationRequest.n;
            zzd zzdVar = locationRequest.o;
            cn1.p(zzdVar != null || zzdVar.g == null);
            vajVar.n = zzdVar;
            if (arrayList != null) {
                if (arrayList.isEmpty()) {
                    workSource = null;
                } else {
                    workSource = new WorkSource();
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        ClientIdentity clientIdentity = (ClientIdentity) it.next();
                        q930.a(workSource, clientIdentity.b, clientIdentity.c);
                    }
                }
                vajVar.m = workSource;
            }
            if (z) {
                vajVar.b(1);
            }
            if (z2) {
                vajVar.k = 2;
            }
            if (z3) {
                vajVar.l = true;
            }
            if (z4) {
                vajVar.h = true;
            }
            if (j != Long.MAX_VALUE) {
                vajVar.c(j);
            }
            this.b = vajVar.a();
        }
        i = i3;
        z5 = true;
        cn1.q(z5, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", Integer.valueOf(i));
        vajVar.k = i3;
        vajVar.l = locationRequest.m;
        vajVar.m = locationRequest.n;
        zzd zzdVar2 = locationRequest.o;
        cn1.p(zzdVar2 != null || zzdVar2.g == null);
        vajVar.n = zzdVar2;
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                workSource = null;
            } else {
                workSource = new WorkSource();
                it = arrayList.iterator();
                while (it.hasNext()) {
                    ClientIdentity clientIdentity2 = (ClientIdentity) it.next();
                    q930.a(workSource, clientIdentity2.b, clientIdentity2.c);
                }
            }
            vajVar.m = workSource;
        }
        if (z) {
            vajVar.b(1);
        }
        if (z2) {
            vajVar.k = 2;
        }
        if (z3) {
            vajVar.l = true;
        }
        if (z4) {
            vajVar.h = true;
        }
        if (j != Long.MAX_VALUE) {
            vajVar.c(j);
        }
        this.b = vajVar.a();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzef) {
            return al6.o0(this.b, ((zzef) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return this.b.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.x0(parcel, 1, this.b, i);
        jq6.F0(iE0, parcel);
    }
}
