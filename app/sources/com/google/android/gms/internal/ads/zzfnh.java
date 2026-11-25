package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jq6;
import defpackage.lw50;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzfnh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfnh> CREATOR = new lw50();
    public final int b;
    public final byte[] c;
    public final int d;

    public zzfnh(byte[] bArr, int i, int i2) {
        this.b = i;
        this.c = bArr == null ? null : Arrays.copyOf(bArr, bArr.length);
        this.d = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(this.b);
        jq6.u0(parcel, 2, this.c);
        jq6.D0(parcel, 3, 4);
        parcel.writeInt(this.d);
        jq6.F0(iE0, parcel);
    }

    public zzfnh() {
        this(null, 1, 1);
    }
}
