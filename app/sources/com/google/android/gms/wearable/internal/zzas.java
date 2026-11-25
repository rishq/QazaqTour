package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.cn1;
import defpackage.g340;
import defpackage.jq6;
import defpackage.t74;
import defpackage.u;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzas extends AbstractSafeParcelable implements t74 {
    public static final Parcelable.Creator<zzas> CREATOR = new g340();
    public final String c;
    public final List d;
    public final Object b = new Object();
    public HashSet e = null;

    public zzas(String str, ArrayList arrayList) {
        this.c = str;
        this.d = arrayList;
        cn1.x(str);
        cn1.x(arrayList);
    }

    @Override // defpackage.t74
    public final Set G() {
        HashSet hashSet;
        synchronized (this.b) {
            try {
                hashSet = this.e;
                if (hashSet == null) {
                    hashSet = new HashSet(this.d);
                    this.e = hashSet;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hashSet;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzas.class != obj.getClass()) {
            return false;
        }
        zzas zzasVar = (zzas) obj;
        String str = zzasVar.c;
        String str2 = this.c;
        if (str2 == null ? str != null : !str2.equals(str)) {
            return false;
        }
        List list = zzasVar.d;
        List list2 = this.d;
        return list2 == null ? list == null : list2.equals(list);
    }

    @Override // defpackage.t74
    public final String getName() {
        return this.c;
    }

    public final int hashCode() {
        String str = this.c;
        int iHashCode = str != null ? str.hashCode() : 0;
        List list = this.d;
        return ((iHashCode + 31) * 31) + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return u.k("CapabilityInfo{", this.c, ", ", String.valueOf(this.d), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.y0(parcel, 2, this.c);
        jq6.C0(parcel, 3, this.d);
        jq6.F0(iE0, parcel);
    }
}
