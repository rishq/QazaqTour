package com.mapbox.maps.plugin.scalebar.generated;

import android.os.Parcel;
import android.os.Parcelable;
import ch.qos.logback.core.CoreConstants;
import com.mapbox.maps.plugin.DistanceUnits;
import defpackage.euu;
import defpackage.ndx;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/maps/plugin/scalebar/generated/ScaleBarSettings;", "Landroid/os/Parcelable;", "euu", "sdk-base_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ScaleBarSettings implements Parcelable {
    public static final Parcelable.Creator<ScaleBarSettings> CREATOR = new a();
    public final boolean b;
    public final int c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final int h;
    public final int i;
    public final int j;
    public final float k;
    public final float l;
    public final float m;
    public final float n;
    public final float o;
    public final boolean p;
    public final long q;
    public final boolean r;
    public final float s;
    public final boolean t;
    public final DistanceUnits u;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<ScaleBarSettings> {
        @Override // android.os.Parcelable.Creator
        public final ScaleBarSettings createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            parcel.getClass();
            if (parcel.readInt() != 0) {
                z2 = false;
                z = true;
            } else {
                z = false;
                z2 = false;
            }
            int i = parcel.readInt();
            float f = parcel.readFloat();
            boolean z6 = z2;
            float f2 = parcel.readFloat();
            float f3 = parcel.readFloat();
            float f4 = parcel.readFloat();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            float f5 = parcel.readFloat();
            float f6 = parcel.readFloat();
            float f7 = parcel.readFloat();
            boolean z7 = true;
            float f8 = parcel.readFloat();
            float f9 = parcel.readFloat();
            if (parcel.readInt() == 0) {
                z7 = z6;
            }
            long j = parcel.readLong();
            if (parcel.readInt() != 0) {
                z3 = true;
                z5 = z6;
                z4 = true;
            } else {
                z3 = z7;
                z4 = z6;
                z5 = z4;
            }
            float f10 = parcel.readFloat();
            if (parcel.readInt() == 0) {
                z3 = z5;
            }
            return new ScaleBarSettings(z, i, f, f2, f3, f4, i2, i3, i4, f5, f6, f7, f8, f9, z7, j, z4, f10, z3, DistanceUnits.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final ScaleBarSettings[] newArray(int i) {
            return new ScaleBarSettings[i];
        }
    }

    public ScaleBarSettings(boolean z, int i, float f, float f2, float f3, float f4, int i2, int i3, int i4, float f5, float f6, float f7, float f8, float f9, boolean z2, long j, boolean z3, float f10, boolean z4, DistanceUnits distanceUnits) {
        this.b = z;
        this.c = i;
        this.d = f;
        this.e = f2;
        this.f = f3;
        this.g = f4;
        this.h = i2;
        this.i = i3;
        this.j = i4;
        this.k = f5;
        this.l = f6;
        this.m = f7;
        this.n = f8;
        this.o = f9;
        this.p = z2;
        this.q = j;
        this.r = z3;
        this.s = f10;
        this.t = z4;
        this.u = distanceUnits;
    }

    public final euu a() {
        euu euuVar = new euu();
        euuVar.a = this.b;
        euuVar.b = this.c;
        euuVar.c = this.d;
        euuVar.d = this.e;
        euuVar.e = this.f;
        euuVar.f = this.g;
        euuVar.g = this.h;
        euuVar.h = this.i;
        euuVar.i = this.j;
        euuVar.j = this.k;
        euuVar.k = this.l;
        euuVar.l = this.m;
        euuVar.m = this.n;
        euuVar.n = this.o;
        boolean z = this.p;
        euuVar.o = z;
        euuVar.t = z ? DistanceUnits.d : DistanceUnits.e;
        euuVar.p = this.q;
        euuVar.q = this.r;
        euuVar.r = this.s;
        euuVar.s = this.t;
        DistanceUnits distanceUnits = this.u;
        distanceUnits.getClass();
        euuVar.t = distanceUnits;
        euuVar.o = distanceUnits.equals(DistanceUnits.d);
        return euuVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!ScaleBarSettings.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        ScaleBarSettings scaleBarSettings = (ScaleBarSettings) obj;
        return this.b == scaleBarSettings.b && this.c == scaleBarSettings.c && Float.compare(this.d, scaleBarSettings.d) == 0 && Float.compare(this.e, scaleBarSettings.e) == 0 && Float.compare(this.f, scaleBarSettings.f) == 0 && Float.compare(this.g, scaleBarSettings.g) == 0 && this.h == scaleBarSettings.h && this.i == scaleBarSettings.i && this.j == scaleBarSettings.j && Float.compare(this.k, scaleBarSettings.k) == 0 && Float.compare(this.l, scaleBarSettings.l) == 0 && Float.compare(this.m, scaleBarSettings.m) == 0 && Float.compare(this.n, scaleBarSettings.n) == 0 && Float.compare(this.o, scaleBarSettings.o) == 0 && this.p == scaleBarSettings.p && this.q == scaleBarSettings.q && this.r == scaleBarSettings.r && Float.compare(this.s, scaleBarSettings.s) == 0 && this.t == scaleBarSettings.t && Intrinsics.f(this.u, scaleBarSettings.u);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Integer.valueOf(this.c), Float.valueOf(this.d), Float.valueOf(this.e), Float.valueOf(this.f), Float.valueOf(this.g), Integer.valueOf(this.h), Integer.valueOf(this.i), Integer.valueOf(this.j), Float.valueOf(this.k), Float.valueOf(this.l), Float.valueOf(this.m), Float.valueOf(this.n), Float.valueOf(this.o), Boolean.valueOf(this.p), Long.valueOf(this.q), Boolean.valueOf(this.r), Float.valueOf(this.s), Boolean.valueOf(this.t), this.u);
    }

    public final String toString() {
        return ndx.c("ScaleBarSettings(enabled=" + this.b + ", position=" + this.c + ",\n      marginLeft=" + this.d + ", marginTop=" + this.e + ", marginRight=" + this.f + ",\n      marginBottom=" + this.g + ", textColor=" + this.h + ", primaryColor=" + this.i + ",\n      secondaryColor=" + this.j + ", borderWidth=" + this.k + ", height=" + this.l + ",\n      textBarMargin=" + this.m + ", textBorderWidth=" + this.n + ", textSize=" + this.o + ",\n      isMetricUnits=" + this.p + ", refreshInterval=" + this.q + ",\n      showTextBorder=" + this.r + ", ratio=" + this.s + ",\n      useContinuousRendering=" + this.t + ", distanceUnits=" + this.u + CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.b ? 1 : 0);
        parcel.writeInt(this.c);
        parcel.writeFloat(this.d);
        parcel.writeFloat(this.e);
        parcel.writeFloat(this.f);
        parcel.writeFloat(this.g);
        parcel.writeInt(this.h);
        parcel.writeInt(this.i);
        parcel.writeInt(this.j);
        parcel.writeFloat(this.k);
        parcel.writeFloat(this.l);
        parcel.writeFloat(this.m);
        parcel.writeFloat(this.n);
        parcel.writeFloat(this.o);
        parcel.writeInt(this.p ? 1 : 0);
        parcel.writeLong(this.q);
        parcel.writeInt(this.r ? 1 : 0);
        parcel.writeFloat(this.s);
        parcel.writeInt(this.t ? 1 : 0);
        this.u.writeToParcel(parcel, i);
    }
}
