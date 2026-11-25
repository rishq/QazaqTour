package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.fbu;
import defpackage.jq6;
import defpackage.ow40;
import defpackage.u;
import io.netty.channel.SelectStrategy;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzcj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzcj> CREATOR = new ow40();
    public final int b;
    public final String c;

    public zzcj(int i, String str) {
        this.b = i;
        this.c = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0012, code lost:
    
        r5 = r5.c;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.google.android.gms.wearable.internal.zzcj
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.google.android.gms.wearable.internal.zzcj r5 = (com.google.android.gms.wearable.internal.zzcj) r5
            int r1 = r4.b
            int r3 = r5.b
            if (r1 != r3) goto L21
            java.lang.String r5 = r5.c
            java.lang.String r4 = r4.c
            if (r4 == r5) goto L20
            if (r4 == 0) goto L21
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L21
        L20:
            return r0
        L21:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.wearable.internal.zzcj.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), this.c});
    }

    public final String toString() {
        String strF;
        int i = this.b;
        switch (i) {
            case -9:
                strF = "Migration was cancelled";
                break;
            case -8:
                strF = "Another migration is already in progress";
                break;
            case -7:
                strF = "Connect message malformed";
                break;
            case -6:
                strF = "Migration status mismatch between watch and phone";
                break;
            case -5:
                strF = "Phone switching feature disabled";
                break;
            case -4:
                strF = "Did not receive connect msg";
                break;
            case SelectStrategy.BUSY_WAIT /* -3 */:
                strF = "No bluetooth connection";
                break;
            case SelectStrategy.CONTINUE /* -2 */:
                strF = "Accounts mismatch";
                break;
            case -1:
                strF = "Unknown failure";
                break;
            case 0:
                strF = "Connected";
                break;
            case 1:
                strF = "Connection handshake in progress";
                break;
            case 2:
                strF = "Connection handshake complete";
                break;
            case 3:
                strF = "Sync with old node suspended";
                break;
            case 4:
                strF = "Control plane transport connected";
                break;
            case 5:
                strF = "Accounts Matched";
                break;
            case 6:
                strF = "Association to watch terminated";
                break;
            default:
                strF = fbu.f(i, "Unrecognized state value: ");
                break;
        }
        return u.j("ConnectionStateEvent: address: ", this.c, ", state: ", strF);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(this.b);
        jq6.y0(parcel, 2, this.c);
        jq6.F0(iE0, parcel);
    }
}
