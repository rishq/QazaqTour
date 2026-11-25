package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.al6;
import defpackage.cn1;
import defpackage.ff50;
import defpackage.ict;
import defpackage.jq6;
import defpackage.koy;
import defpackage.unm;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class Status extends AbstractSafeParcelable implements ict, ReflectedParcelable {
    public final int b;
    public final String c;
    public final PendingIntent d;
    public final ConnectionResult e;
    public static final Status f = new Status(0, null, null, null);
    public static final Status g = new Status(14, null, null, null);
    public static final Status h = new Status(8, null, null, null);
    public static final Status i = new Status(15, null, null, null);
    public static final Status j = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new ff50();

    public Status(int i2, String str, PendingIntent pendingIntent, ConnectionResult connectionResult) {
        this.b = i2;
        this.c = str;
        this.d = pendingIntent;
        this.e = connectionResult;
    }

    public final void Z(Activity activity) throws IntentSender.SendIntentException {
        PendingIntent pendingIntent = this.d;
        if (pendingIntent != null) {
            Bundle bundle = Build.VERSION.SDK_INT >= 34 ? ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle() : null;
            cn1.x(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), 1, null, 0, 0, 0, bundle);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.b == status.b && al6.o0(this.c, status.c) && al6.o0(this.d, status.d) && al6.o0(this.e, status.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), this.c, this.d, this.e});
    }

    public final boolean isSuccess() {
        return this.b <= 0;
    }

    public final String toString() {
        unm unmVar = new unm(this);
        String strB = this.c;
        if (strB == null) {
            strB = koy.b(this.b);
        }
        unmVar.b(strB, "statusCode");
        unmVar.b(this.d, "resolution");
        return unmVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(this.b);
        jq6.y0(parcel, 2, this.c);
        jq6.x0(parcel, 3, this.d, i2);
        jq6.x0(parcel, 4, this.e, i2);
        jq6.F0(iE0, parcel);
    }

    @Override // defpackage.ict
    public final Status getStatus() {
        return this;
    }
}
