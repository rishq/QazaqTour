package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jq6;
import defpackage.ngn;
import defpackage.ql40;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbsv extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbsv> CREATOR = new ql40();
    public final View b;
    public final Map c;

    public zzbsv(IBinder iBinder, IBinder iBinder2) {
        this.b = (View) ngn.E3(ngn.n3(iBinder));
        this.c = (Map) ngn.E3(ngn.n3(iBinder2));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.v0(parcel, 1, new ngn(this.b));
        jq6.v0(parcel, 2, new ngn(this.c));
        jq6.F0(iE0, parcel);
    }
}
