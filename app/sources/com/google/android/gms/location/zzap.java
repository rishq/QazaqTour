package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.c140;
import defpackage.cn1;
import defpackage.fbu;
import defpackage.jq6;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzap extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzap> CREATOR = new c140();
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public zzap(int i, int i2, int i3, int i4) {
        cn1.z("Start hour must be in range [0, 23].", i >= 0 && i <= 23);
        cn1.z("Start minute must be in range [0, 59].", i2 >= 0 && i2 <= 59);
        cn1.z("End hour must be in range [0, 23].", i3 >= 0 && i3 <= 23);
        cn1.z("End minute must be in range [0, 59].", i4 >= 0 && i4 <= 59);
        cn1.z("Parameters can't be all 0.", ((i + i2) + i3) + i4 > 0);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzap)) {
            return false;
        }
        zzap zzapVar = (zzap) obj;
        return this.b == zzapVar.b && this.c == zzapVar.c && this.d == zzapVar.d && this.e == zzapVar.e;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d), Integer.valueOf(this.e)});
    }

    public final String toString() {
        int i = this.b;
        int length = String.valueOf(i).length();
        int i2 = this.c;
        int length2 = String.valueOf(i2).length();
        int i3 = this.d;
        int length3 = String.valueOf(i3).length();
        int i4 = this.e;
        StringBuilder sb = new StringBuilder(length + 50 + length2 + 10 + length3 + 12 + String.valueOf(i4).length() + 1);
        fbu.r(i, i2, "UserPreferredSleepWindow [startHour=", ", startMinute=", sb);
        fbu.r(i3, i4, ", endHour=", ", endMinute=", sb);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        cn1.x(parcel);
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(this.b);
        jq6.D0(parcel, 2, 4);
        parcel.writeInt(this.c);
        jq6.D0(parcel, 3, 4);
        parcel.writeInt(this.d);
        jq6.D0(parcel, 4, 4);
        parcel.writeInt(this.e);
        jq6.F0(iE0, parcel);
    }
}
