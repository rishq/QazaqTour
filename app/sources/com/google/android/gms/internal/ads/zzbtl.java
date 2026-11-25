package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jq6;
import defpackage.zl40;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbtl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbtl> CREATOR = new zl40();
    public final boolean b;
    public final List c;

    public zzbtl(boolean z, List list) {
        this.b = z;
        this.c = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        jq6.A0(parcel, 3, this.c);
        jq6.F0(iE0, parcel);
    }
}
