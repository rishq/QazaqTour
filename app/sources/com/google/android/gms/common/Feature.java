package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.al6;
import defpackage.f740;
import defpackage.jq6;
import defpackage.unm;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class Feature extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Feature> CREATOR = new f740();
    public final String b;
    public final int c;
    public final long d;
    public final boolean e;

    public Feature(String str, int i, long j, boolean z) {
        this.b = str;
        this.c = i;
        this.d = j;
        this.e = z;
    }

    public final long Z() {
        long j = this.d;
        return j == -1 ? this.c : j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            if (al6.o0(this.b, feature.b) && Z() == feature.Z() && this.e == feature.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, Long.valueOf(Z()), Boolean.valueOf(this.e)});
    }

    public final String toString() {
        unm unmVar = new unm(this);
        unmVar.b(this.b, "name");
        unmVar.b(Long.valueOf(Z()), "version");
        unmVar.b(Boolean.valueOf(this.e), "is_fully_rolled_out");
        return unmVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.y0(parcel, 1, this.b);
        jq6.D0(parcel, 2, 4);
        parcel.writeInt(this.c);
        long jZ = Z();
        jq6.D0(parcel, 3, 8);
        parcel.writeLong(jZ);
        jq6.D0(parcel, 4, 4);
        parcel.writeInt(this.e ? 1 : 0);
        jq6.F0(iE0, parcel);
    }

    public Feature(String str, long j) {
        this(str, -1, j, false);
    }
}
