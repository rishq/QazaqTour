package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.eo40;
import defpackage.jq6;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbwk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbwk> CREATOR = new eo40();
    public final String b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final List f;
    public final boolean g;
    public final boolean h;
    public final List i;

    public zzbwk(String str, String str2, boolean z, boolean z2, List list, boolean z3, boolean z4, List list2) {
        this.b = str;
        this.c = str2;
        this.d = z;
        this.e = z2;
        this.f = list;
        this.g = z3;
        this.h = z4;
        this.i = list2 == null ? new ArrayList() : list2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.y0(parcel, 2, this.b);
        jq6.y0(parcel, 3, this.c);
        jq6.D0(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        jq6.D0(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        jq6.A0(parcel, 6, this.f);
        jq6.D0(parcel, 7, 4);
        parcel.writeInt(this.g ? 1 : 0);
        jq6.D0(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        jq6.A0(parcel, 9, this.i);
        jq6.F0(iE0, parcel);
    }
}
