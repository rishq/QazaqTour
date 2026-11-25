package com.mapbox.maps.plugin.attribution.generated;

import android.os.Parcel;
import android.os.Parcelable;
import ch.qos.logback.core.CoreConstants;
import defpackage.ndx;
import java.util.Objects;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/maps/plugin/attribution/generated/AttributionSettings;", "Landroid/os/Parcelable;", "ic2", "sdk-base_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AttributionSettings implements Parcelable {
    public static final Parcelable.Creator<AttributionSettings> CREATOR = new a();
    public final boolean b;
    public final int c;
    public final int d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final boolean i;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<AttributionSettings> {
        @Override // android.os.Parcelable.Creator
        public final AttributionSettings createFromParcel(Parcel parcel) {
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
            int i2 = parcel.readInt();
            float f = parcel.readFloat();
            float f2 = parcel.readFloat();
            float f3 = parcel.readFloat();
            boolean z4 = z3;
            float f4 = parcel.readFloat();
            if (parcel.readInt() == 0) {
                z4 = false;
            }
            return new AttributionSettings(z2, i, i2, f, f2, f3, f4, z4);
        }

        @Override // android.os.Parcelable.Creator
        public final AttributionSettings[] newArray(int i) {
            return new AttributionSettings[i];
        }
    }

    public AttributionSettings(boolean z, int i, int i2, float f, float f2, float f3, float f4, boolean z2) {
        this.b = z;
        this.c = i;
        this.d = i2;
        this.e = f;
        this.f = f2;
        this.g = f3;
        this.h = f4;
        this.i = z2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!AttributionSettings.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        AttributionSettings attributionSettings = (AttributionSettings) obj;
        return this.b == attributionSettings.b && this.c == attributionSettings.c && this.d == attributionSettings.d && Float.compare(this.e, attributionSettings.e) == 0 && Float.compare(this.f, attributionSettings.f) == 0 && Float.compare(this.g, attributionSettings.g) == 0 && Float.compare(this.h, attributionSettings.h) == 0 && this.i == attributionSettings.i;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d), Float.valueOf(this.e), Float.valueOf(this.f), Float.valueOf(this.g), Float.valueOf(this.h), Boolean.valueOf(this.i));
    }

    public final String toString() {
        return ndx.c("AttributionSettings(enabled=" + this.b + ", iconColor=" + this.c + ",\n      position=" + this.d + ", marginLeft=" + this.e + ", marginTop=" + this.f + ", marginRight=" + this.g + ",\n      marginBottom=" + this.h + ", clickable=" + this.i + CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.b ? 1 : 0);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeFloat(this.e);
        parcel.writeFloat(this.f);
        parcel.writeFloat(this.g);
        parcel.writeFloat(this.h);
        parcel.writeInt(this.i ? 1 : 0);
    }
}
