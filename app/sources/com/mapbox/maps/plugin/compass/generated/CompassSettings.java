package com.mapbox.maps.plugin.compass.generated;

import android.os.Parcel;
import android.os.Parcelable;
import ch.qos.logback.core.CoreConstants;
import com.mapbox.maps.ImageHolder;
import defpackage.ndx;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/maps/plugin/compass/generated/CompassSettings;", "Landroid/os/Parcelable;", "gd5", "sdk-base_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CompassSettings implements Parcelable {
    public static final Parcelable.Creator<CompassSettings> CREATOR = new a();
    public final boolean b;
    public final int c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final ImageHolder m;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<CompassSettings> {
        @Override // android.os.Parcelable.Creator
        public final CompassSettings createFromParcel(Parcel parcel) {
            boolean z;
            parcel.getClass();
            boolean z2 = false;
            if (parcel.readInt() != 0) {
                z2 = true;
                z = true;
            } else {
                z = true;
            }
            int i = parcel.readInt();
            boolean z3 = z;
            float f = parcel.readFloat();
            float f2 = parcel.readFloat();
            float f3 = parcel.readFloat();
            float f4 = parcel.readFloat();
            float f5 = parcel.readFloat();
            boolean z4 = z3;
            float f6 = parcel.readFloat();
            if (parcel.readInt() == 0) {
                z4 = z2;
            }
            if (parcel.readInt() == 0) {
                z4 = z2;
            }
            if (parcel.readInt() == 0) {
                z4 = false;
            }
            return new CompassSettings(z2, i, f, f2, f3, f4, f5, f6, z4, z4, z4, parcel.readInt() == 0 ? null : ImageHolder.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final CompassSettings[] newArray(int i) {
            return new CompassSettings[i];
        }
    }

    public CompassSettings(boolean z, int i, float f, float f2, float f3, float f4, float f5, float f6, boolean z2, boolean z3, boolean z4, ImageHolder imageHolder) {
        this.b = z;
        this.c = i;
        this.d = f;
        this.e = f2;
        this.f = f3;
        this.g = f4;
        this.h = f5;
        this.i = f6;
        this.j = z2;
        this.k = z3;
        this.l = z4;
        this.m = imageHolder;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!CompassSettings.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        CompassSettings compassSettings = (CompassSettings) obj;
        return this.b == compassSettings.b && this.c == compassSettings.c && Float.compare(this.d, compassSettings.d) == 0 && Float.compare(this.e, compassSettings.e) == 0 && Float.compare(this.f, compassSettings.f) == 0 && Float.compare(this.g, compassSettings.g) == 0 && Float.compare(this.h, compassSettings.h) == 0 && Float.compare(this.i, compassSettings.i) == 0 && this.j == compassSettings.j && this.k == compassSettings.k && this.l == compassSettings.l && Intrinsics.f(this.m, compassSettings.m);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Integer.valueOf(this.c), Float.valueOf(this.d), Float.valueOf(this.e), Float.valueOf(this.f), Float.valueOf(this.g), Float.valueOf(this.h), Float.valueOf(this.i), Boolean.valueOf(this.j), Boolean.valueOf(this.k), Boolean.valueOf(this.l), this.m);
    }

    public final String toString() {
        return ndx.c("CompassSettings(enabled=" + this.b + ", position=" + this.c + ",\n      marginLeft=" + this.d + ", marginTop=" + this.e + ", marginRight=" + this.f + ",\n      marginBottom=" + this.g + ", opacity=" + this.h + ", rotation=" + this.i + ", visibility=" + this.j + ",\n      fadeWhenFacingNorth=" + this.k + ", clickable=" + this.l + ", image=" + this.m + CoreConstants.RIGHT_PARENTHESIS_CHAR);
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
        parcel.writeFloat(this.h);
        parcel.writeFloat(this.i);
        parcel.writeInt(this.j ? 1 : 0);
        parcel.writeInt(this.k ? 1 : 0);
        parcel.writeInt(this.l ? 1 : 0);
        ImageHolder imageHolder = this.m;
        if (imageHolder == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            imageHolder.writeToParcel(parcel, i);
        }
    }
}
