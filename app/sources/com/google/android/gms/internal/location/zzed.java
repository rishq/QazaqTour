package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jq6;
import defpackage.rh50;
import defpackage.rr4;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzed extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzed> CREATOR = new rh50();
    public final int b;
    public final IBinder c;
    public final IBinder d;
    public final PendingIntent e;
    public final String f;

    public zzed(int i, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, String str) {
        this.b = i;
        this.c = iBinder;
        this.d = iBinder2;
        this.e = pendingIntent;
        this.f = str;
    }

    public static zzed Z(PendingIntent pendingIntent) {
        int iHashCode = pendingIntent.hashCode();
        return new zzed(3, null, null, pendingIntent, rr4.q(new StringBuilder(String.valueOf(iHashCode).length() + 14), "PendingIntent@", iHashCode));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(this.b);
        jq6.v0(parcel, 2, this.c);
        jq6.v0(parcel, 3, this.d);
        jq6.x0(parcel, 4, this.e, i);
        jq6.y0(parcel, 6, this.f);
        jq6.F0(iE0, parcel);
    }
}
