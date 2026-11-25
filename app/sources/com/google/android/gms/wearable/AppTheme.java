package com.google.android.gms.wearable;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.d6e;
import defpackage.jq6;
import defpackage.rr4;
import defpackage.yq40;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class AppTheme extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<AppTheme> CREATOR = new yq40();
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public AppTheme(int i, int i2, int i3, int i4) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppTheme)) {
            return false;
        }
        AppTheme appTheme = (AppTheme) obj;
        return this.c == appTheme.c && this.b == appTheme.b && this.d == appTheme.d && this.e == appTheme.e;
    }

    public final int hashCode() {
        return (((((this.c * 31) + this.b) * 31) + this.d) * 31) + this.e;
    }

    public final String toString() {
        return rr4.g(this.d, this.e, ", screenItemsSize =", "}", d6e.s(this.c, this.b, "AppTheme {dynamicColor =", ", colorTheme =", ", screenAlignment ="));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        int i2 = this.b;
        if (i2 == 0) {
            i2 = 1;
        }
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = this.c;
        if (i3 == 0) {
            i3 = 1;
        }
        jq6.D0(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = this.d;
        int i5 = i4 != 0 ? i4 : 1;
        jq6.D0(parcel, 3, 4);
        parcel.writeInt(i5);
        int i6 = this.e;
        int i7 = i6 != 0 ? i6 : 3;
        jq6.D0(parcel, 4, 4);
        parcel.writeInt(i7);
        jq6.F0(iE0, parcel);
    }
}
