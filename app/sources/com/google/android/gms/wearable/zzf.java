package com.google.android.gms.wearable;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.d3j;
import defpackage.hys;
import defpackage.jq6;
import defpackage.o560;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzf> CREATOR = new o560();
    public final List b;
    public final List c;
    public final List d;

    public zzf(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.b = arrayList;
        this.c = arrayList2;
        this.d = arrayList3;
    }

    public final String toString() {
        hys hysVarV = d3j.V(this);
        hysVarV.C(this.b, "allowedDataItemFilters");
        hysVarV.C(this.c, "allowedCapabilities");
        hysVarV.C(this.d, "allowedPackages");
        return hysVarV.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.C0(parcel, 1, this.b);
        jq6.A0(parcel, 2, this.c);
        jq6.A0(parcel, 3, this.d);
        jq6.F0(iE0, parcel);
    }
}
