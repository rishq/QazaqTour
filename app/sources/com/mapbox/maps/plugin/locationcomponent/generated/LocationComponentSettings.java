package com.mapbox.maps.plugin.locationcomponent.generated;

import android.os.Parcel;
import android.os.Parcelable;
import ch.qos.logback.core.CoreConstants;
import com.mapbox.maps.plugin.LocationPuck;
import defpackage.d9j;
import defpackage.ndx;
import defpackage.opr;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/maps/plugin/locationcomponent/generated/LocationComponentSettings;", "Landroid/os/Parcelable;", "d9j", "sdk-base_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class LocationComponentSettings implements Parcelable {
    public static final Parcelable.Creator<LocationComponentSettings> CREATOR = new a();
    public final boolean b;
    public final boolean c;
    public final int d;
    public final float e;
    public final boolean f;
    public final int g;
    public final int h;
    public final String i;
    public final String j;
    public final boolean k;
    public final opr l;
    public final String m;
    public final LocationPuck n;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<LocationComponentSettings> {
        @Override // android.os.Parcelable.Creator
        public final LocationComponentSettings createFromParcel(Parcel parcel) {
            parcel.getClass();
            boolean z = false;
            boolean z2 = true;
            if (parcel.readInt() != 0) {
                z = true;
            }
            if (parcel.readInt() == 0) {
                z2 = z;
            }
            int i = parcel.readInt();
            boolean z3 = true;
            float f = parcel.readFloat();
            if (parcel.readInt() == 0) {
                z3 = z;
            }
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            String string = parcel.readString();
            boolean z4 = true;
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                z4 = false;
            }
            return new LocationComponentSettings(z, z2, i, f, z3, i2, i3, string, string2, z4, opr.valueOf(parcel.readString()), parcel.readString(), (LocationPuck) parcel.readParcelable(LocationComponentSettings.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        public final LocationComponentSettings[] newArray(int i) {
            return new LocationComponentSettings[i];
        }
    }

    public LocationComponentSettings(boolean z, boolean z2, int i, float f, boolean z3, int i2, int i3, String str, String str2, boolean z4, opr oprVar, String str3, LocationPuck locationPuck) {
        this.b = z;
        this.c = z2;
        this.d = i;
        this.e = f;
        this.f = z3;
        this.g = i2;
        this.h = i3;
        this.i = str;
        this.j = str2;
        this.k = z4;
        this.l = oprVar;
        this.m = str3;
        this.n = locationPuck;
    }

    public final d9j a() {
        LocationPuck locationPuck = this.n;
        d9j d9jVar = new d9j(locationPuck);
        d9jVar.b = this.b;
        d9jVar.c = this.c;
        d9jVar.d = this.d;
        d9jVar.e = this.e;
        d9jVar.f = this.f;
        d9jVar.g = this.g;
        d9jVar.h = this.h;
        d9jVar.i = this.i;
        d9jVar.j = this.j;
        d9jVar.k = this.k;
        opr oprVar = this.l;
        oprVar.getClass();
        d9jVar.l = oprVar;
        d9jVar.m = this.m;
        locationPuck.getClass();
        d9jVar.a = locationPuck;
        return d9jVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!LocationComponentSettings.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        LocationComponentSettings locationComponentSettings = (LocationComponentSettings) obj;
        return this.b == locationComponentSettings.b && this.c == locationComponentSettings.c && this.d == locationComponentSettings.d && Float.compare(this.e, locationComponentSettings.e) == 0 && this.f == locationComponentSettings.f && this.g == locationComponentSettings.g && this.h == locationComponentSettings.h && Intrinsics.f(this.i, locationComponentSettings.i) && Intrinsics.f(this.j, locationComponentSettings.j) && this.k == locationComponentSettings.k && this.l == locationComponentSettings.l && Intrinsics.f(this.m, locationComponentSettings.m) && Intrinsics.f(this.n, locationComponentSettings.n);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c), Integer.valueOf(this.d), Float.valueOf(this.e), Boolean.valueOf(this.f), Integer.valueOf(this.g), Integer.valueOf(this.h), this.i, this.j, Boolean.valueOf(this.k), this.l, this.m, this.n);
    }

    public final String toString() {
        return ndx.c("LocationComponentSettings(enabled=" + this.b + ",\n      pulsingEnabled=" + this.c + ", pulsingColor=" + this.d + ",\n      pulsingMaxRadius=" + this.e + ", showAccuracyRing=" + this.f + ",\n      accuracyRingColor=" + this.g + ", accuracyRingBorderColor=" + this.h + ",\n      layerAbove=" + this.i + ", layerBelow=" + this.j + ", puckBearingEnabled=" + this.k + ",\n      puckBearing=" + this.l + ", slot=" + this.m + ", locationPuck=" + this.n + CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.b ? 1 : 0);
        parcel.writeInt(this.c ? 1 : 0);
        parcel.writeInt(this.d);
        parcel.writeFloat(this.e);
        parcel.writeInt(this.f ? 1 : 0);
        parcel.writeInt(this.g);
        parcel.writeInt(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
        parcel.writeInt(this.k ? 1 : 0);
        parcel.writeString(this.l.name());
        parcel.writeString(this.m);
        parcel.writeParcelable(this.n, i);
    }
}
