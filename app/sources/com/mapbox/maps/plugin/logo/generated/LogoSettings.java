package com.mapbox.maps.plugin.logo.generated;

import android.os.Parcel;
import android.os.Parcelable;
import ch.qos.logback.core.CoreConstants;
import defpackage.ndx;
import java.util.Objects;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/mapbox/maps/plugin/logo/generated/LogoSettings;", "Landroid/os/Parcelable;", "sdk-base_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class LogoSettings implements Parcelable {
    public static final Parcelable.Creator<LogoSettings> CREATOR = new a();
    public final boolean b;
    public final int c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<LogoSettings> {
        @Override // android.os.Parcelable.Creator
        public final LogoSettings createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new LogoSettings(parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readInt(), parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        public final LogoSettings[] newArray(int i) {
            return new LogoSettings[i];
        }
    }

    public LogoSettings(float f, float f2, float f3, float f4, int i, boolean z) {
        this.b = z;
        this.c = i;
        this.d = f;
        this.e = f2;
        this.f = f3;
        this.g = f4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!LogoSettings.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        LogoSettings logoSettings = (LogoSettings) obj;
        return this.b == logoSettings.b && this.c == logoSettings.c && Float.compare(this.d, logoSettings.d) == 0 && Float.compare(this.e, logoSettings.e) == 0 && Float.compare(this.f, logoSettings.f) == 0 && Float.compare(this.g, logoSettings.g) == 0;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Integer.valueOf(this.c), Float.valueOf(this.d), Float.valueOf(this.e), Float.valueOf(this.f), Float.valueOf(this.g));
    }

    public final String toString() {
        return ndx.c("LogoSettings(enabled=" + this.b + ", position=" + this.c + ",\n      marginLeft=" + this.d + ", marginTop=" + this.e + ", marginRight=" + this.f + ",\n      marginBottom=" + this.g + CoreConstants.RIGHT_PARENTHESIS_CHAR);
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
    }
}
