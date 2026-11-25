package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.bo60;
import defpackage.jq6;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzic extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzic> CREATOR = new bo60();
    public final int b;
    public final long c;
    public final List d;

    public zzic(int i, long j, ArrayList arrayList) {
        this.b = i;
        this.c = j;
        this.d = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 2, 4);
        parcel.writeInt(this.b);
        jq6.D0(parcel, 3, 8);
        parcel.writeLong(this.c);
        jq6.C0(parcel, 4, this.d);
        jq6.F0(iE0, parcel);
    }
}
