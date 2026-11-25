package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.al6;
import defpackage.jq6;
import defpackage.vm30;
import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class ClientIdentity extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ClientIdentity> CREATOR = new vm30();
    public final int b;
    public final String c;

    public ClientIdentity(int i, String str) {
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClientIdentity)) {
            return false;
        }
        ClientIdentity clientIdentity = (ClientIdentity) obj;
        return clientIdentity.b == this.b && al6.o0(clientIdentity.c, this.c);
    }

    public final int hashCode() {
        return this.b;
    }

    public final String toString() {
        int i = this.b;
        int length = String.valueOf(i).length();
        String str = this.c;
        StringBuilder sb = new StringBuilder(length + 1 + String.valueOf(str).length());
        sb.append(i);
        sb.append(ServerSentEventKt.COLON);
        sb.append(str);
        return sb.toString();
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
