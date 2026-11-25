package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.dg40;
import defpackage.dh4;
import defpackage.jq6;
import defpackage.rr4;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbj> CREATOR = new dg40();
    public final zzbu b;
    public final int c;
    public final int d;
    public final int e;

    public zzbj(zzbu zzbuVar, int i, int i2, int i3) {
        this.b = zzbuVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    public final void Z(dh4 dh4Var) {
        zzbu zzbuVar = this.b;
        int i = this.c;
        if (i == 1) {
            dh4Var.c(zzbuVar);
            return;
        }
        if (i == 2) {
            dh4Var.a(zzbuVar);
            return;
        }
        if (i == 3) {
            dh4Var.e(zzbuVar);
        } else {
            if (i == 4) {
                dh4Var.d(zzbuVar);
                return;
            }
            Log.w("ChannelEventParcelable", "Unknown type: " + i);
        }
    }

    public final String toString() {
        String string;
        String string2;
        String strValueOf = String.valueOf(this.b);
        int i = this.c;
        if (i == 1) {
            string = "CHANNEL_OPENED";
        } else if (i == 2) {
            string = "CHANNEL_CLOSED";
        } else if (i != 3) {
            string = i != 4 ? Integer.toString(i) : "OUTPUT_CLOSED";
        } else {
            string = "INPUT_CLOSED";
        }
        int i2 = this.d;
        if (i2 == 0) {
            string2 = "CLOSE_REASON_NORMAL";
        } else if (i2 == 1) {
            string2 = "CLOSE_REASON_DISCONNECTED";
        } else if (i2 != 2) {
            string2 = i2 != 3 ? Integer.toString(i2) : "CLOSE_REASON_LOCAL_CLOSE";
        } else {
            string2 = "CLOSE_REASON_REMOTE_CLOSE";
        }
        StringBuilder sbW = rr4.w("ChannelEventParcelable[, channel=", strValueOf, ", type=", string, ", closeReason=");
        sbW.append(string2);
        sbW.append(", appErrorCode=");
        sbW.append(this.e);
        sbW.append("]");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.x0(parcel, 2, this.b, i);
        jq6.D0(parcel, 3, 4);
        parcel.writeInt(this.c);
        jq6.D0(parcel, 4, 4);
        parcel.writeInt(this.d);
        jq6.D0(parcel, 5, 4);
        parcel.writeInt(this.e);
        jq6.F0(iE0, parcel);
    }
}
