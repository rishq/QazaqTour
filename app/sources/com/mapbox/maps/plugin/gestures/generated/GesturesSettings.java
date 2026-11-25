package com.mapbox.maps.plugin.gestures.generated;

import android.os.Parcel;
import android.os.Parcelable;
import ch.qos.logback.core.CoreConstants;
import com.mapbox.maps.ScreenCoordinate;
import defpackage.lyu;
import defpackage.ndx;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/maps/plugin/gestures/generated/GesturesSettings;", "Landroid/os/Parcelable;", "gle", "sdk-base_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GesturesSettings implements Parcelable {
    public static final Parcelable.Creator<GesturesSettings> CREATOR = new a();
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final lyu g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final ScreenCoordinate k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final float q;
    public final boolean r;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<GesturesSettings> {
        @Override // android.os.Parcelable.Creator
        public final GesturesSettings createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            parcel.getClass();
            boolean z6 = false;
            boolean z7 = true;
            boolean z8 = parcel.readInt() != 0;
            if (parcel.readInt() != 0) {
                z6 = true;
            }
            if (parcel.readInt() == 0) {
                z7 = z6;
            }
            if (parcel.readInt() != 0) {
                z6 = z7;
            }
            if (parcel.readInt() == 0) {
                z7 = z6;
            }
            lyu lyuVarValueOf = lyu.valueOf(parcel.readString());
            if (parcel.readInt() == 0) {
                z7 = z6;
            }
            if (parcel.readInt() != 0) {
                z = false;
                z2 = z7;
            } else {
                z = z6;
                z2 = z;
            }
            if (parcel.readInt() == 0) {
                z7 = z;
            }
            ScreenCoordinate screenCoordinate = (ScreenCoordinate) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                z7 = z;
            }
            if (parcel.readInt() != 0) {
                z3 = z;
                z4 = z7;
            } else {
                z3 = z;
                z4 = z3;
            }
            if (parcel.readInt() == 0) {
                z7 = z3;
            }
            if (parcel.readInt() != 0) {
                z3 = z7;
            }
            if (parcel.readInt() != 0) {
                z5 = z3;
            } else {
                z7 = z3;
                z5 = z7;
            }
            return new GesturesSettings(z8, z6, z7, z6, z7, lyuVarValueOf, z7, z2, z7, screenCoordinate, z7, z4, z7, z3, z7, parcel.readFloat(), parcel.readInt() == 0 ? z5 : true);
        }

        @Override // android.os.Parcelable.Creator
        public final GesturesSettings[] newArray(int i) {
            return new GesturesSettings[i];
        }
    }

    public GesturesSettings(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, lyu lyuVar, boolean z6, boolean z7, boolean z8, ScreenCoordinate screenCoordinate, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, float f, boolean z14) {
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = z5;
        this.g = lyuVar;
        this.h = z6;
        this.i = z7;
        this.j = z8;
        this.k = screenCoordinate;
        this.l = z9;
        this.m = z10;
        this.n = z11;
        this.o = z12;
        this.p = z13;
        this.q = f;
        this.r = z14;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!GesturesSettings.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        GesturesSettings gesturesSettings = (GesturesSettings) obj;
        return this.b == gesturesSettings.b && this.c == gesturesSettings.c && this.d == gesturesSettings.d && this.e == gesturesSettings.e && this.f == gesturesSettings.f && this.g == gesturesSettings.g && this.h == gesturesSettings.h && this.i == gesturesSettings.i && this.j == gesturesSettings.j && Intrinsics.f(this.k, gesturesSettings.k) && this.l == gesturesSettings.l && this.m == gesturesSettings.m && this.n == gesturesSettings.n && this.o == gesturesSettings.o && this.p == gesturesSettings.p && Float.compare(this.q, gesturesSettings.q) == 0 && this.r == gesturesSettings.r;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.e), Boolean.valueOf(this.f), this.g, Boolean.valueOf(this.h), Boolean.valueOf(this.i), Boolean.valueOf(this.j), this.k, Boolean.valueOf(this.l), Boolean.valueOf(this.m), Boolean.valueOf(this.n), Boolean.valueOf(this.o), Boolean.valueOf(this.p), Float.valueOf(this.q), Boolean.valueOf(this.r));
    }

    public final String toString() {
        return ndx.c("GesturesSettings(rotateEnabled=" + this.b + ",\n      pinchToZoomEnabled=" + this.c + ", scrollEnabled=" + this.d + ",\n      simultaneousRotateAndPinchToZoomEnabled=" + this.e + ",\n      pitchEnabled=" + this.f + ", scrollMode=" + this.g + ",\n      doubleTapToZoomInEnabled=" + this.h + ",\n      doubleTouchToZoomOutEnabled=" + this.i + ", quickZoomEnabled=" + this.j + ",\n      focalPoint=" + this.k + ", pinchToZoomDecelerationEnabled=" + this.l + ",\n      rotateDecelerationEnabled=" + this.m + ",\n      scrollDecelerationEnabled=" + this.n + ",\n      increaseRotateThresholdWhenPinchingToZoom=" + this.o + ",\n      increasePinchToZoomThresholdWhenRotating=" + this.p + ",\n      zoomAnimationAmount=" + this.q + ",\n      pinchScrollEnabled=" + this.r + CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.b ? 1 : 0);
        parcel.writeInt(this.c ? 1 : 0);
        parcel.writeInt(this.d ? 1 : 0);
        parcel.writeInt(this.e ? 1 : 0);
        parcel.writeInt(this.f ? 1 : 0);
        parcel.writeString(this.g.name());
        parcel.writeInt(this.h ? 1 : 0);
        parcel.writeInt(this.i ? 1 : 0);
        parcel.writeInt(this.j ? 1 : 0);
        parcel.writeSerializable(this.k);
        parcel.writeInt(this.l ? 1 : 0);
        parcel.writeInt(this.m ? 1 : 0);
        parcel.writeInt(this.n ? 1 : 0);
        parcel.writeInt(this.o ? 1 : 0);
        parcel.writeInt(this.p ? 1 : 0);
        parcel.writeFloat(this.q);
        parcel.writeInt(this.r ? 1 : 0);
    }
}
