package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.location.zzd;
import defpackage.al6;
import defpackage.coi;
import defpackage.jq6;
import defpackage.ns30;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzac extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzac> CREATOR = new ns30();
    public final boolean b;
    public final zzd c;

    public zzac(boolean z, zzd zzdVar) {
        this.b = z;
        this.c = zzdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzac)) {
            return false;
        }
        zzac zzacVar = (zzac) obj;
        return this.b == zzacVar.b && al6.o0(this.c, zzacVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.b)});
    }

    public final String toString() {
        StringBuilder sbN = coi.n("LocationAvailabilityRequest[");
        if (this.b) {
            sbN.append("bypass, ");
        }
        zzd zzdVar = this.c;
        if (zzdVar != null) {
            sbN.append("impersonation=");
            sbN.append(zzdVar);
            sbN.append(", ");
        }
        sbN.setLength(sbN.length() - 2);
        sbN.append(']');
        return sbN.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(this.b ? 1 : 0);
        jq6.x0(parcel, 2, this.c, i);
        jq6.F0(iE0, parcel);
    }
}
