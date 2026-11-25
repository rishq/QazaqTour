package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.dw50;
import defpackage.jq6;
import defpackage.k530;
import defpackage.m240;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzfmy extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfmy> CREATOR = new dw50();
    public final int b;
    public m240 c = null;
    public byte[] d;

    public zzfmy(int i, byte[] bArr) {
        this.b = i;
        this.d = bArr;
        Z();
    }

    public final void Z() {
        m240 m240Var = this.c;
        if (m240Var != null || this.d == null) {
            if (m240Var == null || this.d != null) {
                if (m240Var != null && this.d != null) {
                    k530.f("Invalid internal representation - full");
                } else if (m240Var == null && this.d == null) {
                    k530.f("Invalid internal representation - empty");
                } else {
                    k530.f("Impossible");
                }
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(this.b);
        byte[] bArrC = this.d;
        if (bArrC == null) {
            bArrC = this.c.c();
        }
        jq6.u0(parcel, 2, bArrC);
        jq6.F0(iE0, parcel);
    }
}
