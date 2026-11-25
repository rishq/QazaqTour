package com.google.android.gms.wearable;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.d3j;
import defpackage.hys;
import defpackage.jq6;
import defpackage.sn60;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zzh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzh> CREATOR = new sn60();
    public final Uri b;
    public final int c;

    public zzh(Uri uri, int i) {
        this.b = uri;
        this.c = i;
    }

    public final String toString() {
        hys hysVarV = d3j.V(this);
        hysVarV.C(this.b, "uri");
        hysVarV.B(this.c);
        return hysVarV.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.x0(parcel, 1, this.b, i);
        jq6.D0(parcel, 2, 4);
        parcel.writeInt(this.c);
        jq6.F0(iE0, parcel);
    }
}
