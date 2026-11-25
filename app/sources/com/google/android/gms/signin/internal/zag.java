package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.ict;
import defpackage.jq6;
import defpackage.no30;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zag extends AbstractSafeParcelable implements ict {
    public static final Parcelable.Creator<zag> CREATOR = new no30();
    public final List b;
    public final String c;

    public zag(String str, ArrayList arrayList) {
        this.b = arrayList;
        this.c = str;
    }

    @Override // defpackage.ict
    public final Status getStatus() {
        return this.c != null ? Status.f : Status.j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.A0(parcel, 1, this.b);
        jq6.y0(parcel, 2, this.c);
        jq6.F0(iE0, parcel);
    }
}
