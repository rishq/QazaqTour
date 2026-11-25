package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.bh50;
import defpackage.jq6;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzeb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzeb> CREATOR = new bh50();
    public final int b;
    public final zzas c;

    public zzeb(int i, zzas zzasVar) {
        this.b = i;
        this.c = zzasVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 2, 4);
        parcel.writeInt(this.b);
        jq6.x0(parcel, 3, this.c, i);
        jq6.F0(iE0, parcel);
    }
}
