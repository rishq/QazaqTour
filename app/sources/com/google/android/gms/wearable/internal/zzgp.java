package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jq6;
import defpackage.u;
import defpackage.wd60;
import defpackage.yjx;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzgp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzgp> CREATOR = new wd60();
    public final int b;
    public final String c;
    public final byte[] d;
    public final String e;

    public zzgp(int i, String str, String str2, byte[] bArr) {
        this.b = i;
        this.c = str;
        this.d = bArr;
        this.e = str2;
    }

    public final String Z() {
        return this.c;
    }

    public final String toString() {
        byte[] bArr = this.d;
        return u.p(yjx.m(this.b, "MessageEventParcelable[", ",", this.c, ", size="), (bArr == null ? "null" : Integer.valueOf(bArr.length)).toString(), "]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 2, 4);
        parcel.writeInt(this.b);
        jq6.y0(parcel, 3, this.c);
        jq6.u0(parcel, 4, this.d);
        jq6.y0(parcel, 5, this.e);
        jq6.F0(iE0, parcel);
    }
}
