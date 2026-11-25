package com.qazaqtour.shared.flexmap.android.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.e9d;
import defpackage.fp9;
import defpackage.h18;
import defpackage.rr4;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"com/qazaqtour/shared/flexmap/android/models/FlexMapPadding$Dp", "Le9d;", "Landroid/os/Parcelable;", "shared-flexmap-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class FlexMapPadding$Dp implements e9d, Parcelable {
    public static final Parcelable.Creator<FlexMapPadding$Dp> CREATOR = new a();
    public final float b;
    public final float c;
    public final float d;
    public final float e;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final class a implements Parcelable.Creator<FlexMapPadding$Dp> {
        @Override // android.os.Parcelable.Creator
        public final FlexMapPadding$Dp createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new FlexMapPadding$Dp(((fp9) parcel.readValue(FlexMapPadding$Dp.class.getClassLoader())).b, ((fp9) parcel.readValue(FlexMapPadding$Dp.class.getClassLoader())).b, ((fp9) parcel.readValue(FlexMapPadding$Dp.class.getClassLoader())).b, ((fp9) parcel.readValue(FlexMapPadding$Dp.class.getClassLoader())).b);
        }

        @Override // android.os.Parcelable.Creator
        public final FlexMapPadding$Dp[] newArray(int i) {
            return new FlexMapPadding$Dp[i];
        }
    }

    public FlexMapPadding$Dp(int i, float f, float f2, float f3) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2, 0.0f, (i & 8) != 0 ? 0.0f : f3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlexMapPadding$Dp)) {
            return false;
        }
        FlexMapPadding$Dp flexMapPadding$Dp = (FlexMapPadding$Dp) obj;
        return fp9.b(this.b, flexMapPadding$Dp.b) && fp9.b(this.c, flexMapPadding$Dp.c) && fp9.b(this.d, flexMapPadding$Dp.d) && fp9.b(this.e, flexMapPadding$Dp.e);
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + h18.b(h18.b(Float.hashCode(this.b) * 31, this.c, 31), this.d, 31);
    }

    public final String toString() {
        String strC = fp9.c(this.b);
        String strC2 = fp9.c(this.c);
        return rr4.r(rr4.w("Dp(start=", strC, ", top=", strC2, ", end="), fp9.c(this.d), ", bottom=", fp9.c(this.e), ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeValue(new fp9(this.b));
        parcel.writeValue(new fp9(this.c));
        parcel.writeValue(new fp9(this.d));
        parcel.writeValue(new fp9(this.e));
    }

    public FlexMapPadding$Dp(float f, float f2, float f3, float f4) {
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }
}
