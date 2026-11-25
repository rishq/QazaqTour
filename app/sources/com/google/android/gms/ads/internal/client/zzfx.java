package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.ai20;
import defpackage.jq6;
import defpackage.v360;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzfx extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfx> CREATOR = new v360();
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public zzfx(ai20 ai20Var) {
        this(ai20Var.a, ai20Var.b, ai20Var.c);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        jq6.D0(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        jq6.D0(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        jq6.F0(iE0, parcel);
    }

    public zzfx(boolean z, boolean z2, boolean z3) {
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
