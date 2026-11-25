package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.cy3;
import defpackage.jq6;
import defpackage.qx40;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzcl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzcl> CREATOR = new qx40();
    public final int b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final List g;

    public zzcl(int i, boolean z, boolean z2, boolean z3, boolean z4, ArrayList arrayList) {
        this.b = i;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzcl)) {
            return false;
        }
        zzcl zzclVar = (zzcl) obj;
        if (this.b == zzclVar.b && this.c == zzclVar.c && this.d == zzclVar.d && this.e == zzclVar.e && this.f == zzclVar.f) {
            List list = zzclVar.g;
            List list2 = this.g;
            if (list2 == null || list == null ? list2 == list : !(!list2.containsAll(list) || list2.size() != list.size())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.e), Boolean.valueOf(this.f), this.g});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.g);
        StringBuilder sb = new StringBuilder("ConsentResponse {statusCode =");
        sb.append(this.b);
        sb.append(", hasTosConsent =");
        sb.append(this.c);
        sb.append(", hasLoggingConsent =");
        cy3.r(", hasCloudSyncConsent =", ", hasLocationConsent =", sb, this.d, this.e);
        sb.append(this.f);
        sb.append(", accountConsentRecords =");
        sb.append(strValueOf);
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(this.b);
        jq6.D0(parcel, 2, 4);
        parcel.writeInt(this.c ? 1 : 0);
        jq6.D0(parcel, 3, 4);
        parcel.writeInt(this.d ? 1 : 0);
        jq6.D0(parcel, 4, 4);
        parcel.writeInt(this.e ? 1 : 0);
        jq6.D0(parcel, 5, 4);
        parcel.writeInt(this.f ? 1 : 0);
        jq6.C0(parcel, 6, this.g);
        jq6.F0(iE0, parcel);
    }
}
