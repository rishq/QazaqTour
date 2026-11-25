package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jq6;
import defpackage.xy50;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzfq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfq> CREATOR = new xy50();
    public final String b;
    public final int c;
    public final zzm d;
    public final int e;

    public zzfq(String str, int i, zzm zzmVar, int i2) {
        this.b = str;
        this.c = i;
        this.d = zzmVar;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzfq)) {
            return false;
        }
        zzfq zzfqVar = (zzfq) obj;
        return this.b.equals(zzfqVar.b) && this.c == zzfqVar.c && this.d.Z(zzfqVar.d);
    }

    public final int hashCode() {
        return Objects.hash(this.b, Integer.valueOf(this.c), this.d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.y0(parcel, 1, this.b);
        jq6.D0(parcel, 2, 4);
        parcel.writeInt(this.c);
        jq6.x0(parcel, 3, this.d, i);
        jq6.D0(parcel, 4, 4);
        parcel.writeInt(this.e);
        jq6.F0(iE0, parcel);
    }
}
