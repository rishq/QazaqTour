package com.mapbox.maps.plugin;

import android.os.Parcel;
import android.os.Parcelable;
import ch.qos.logback.core.CoreConstants;
import com.mapbox.maps.ImageHolder;
import defpackage.cy3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/mapbox/maps/plugin/LocationPuck2D;", "Lcom/mapbox/maps/plugin/LocationPuck;", "sdk-base_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class LocationPuck2D extends LocationPuck {
    public static final Parcelable.Creator<LocationPuck2D> CREATOR = new a();
    public final ImageHolder b;
    public final ImageHolder c;
    public final ImageHolder d;
    public final String e;
    public final float f;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<LocationPuck2D> {
        @Override // android.os.Parcelable.Creator
        public final LocationPuck2D createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new LocationPuck2D(parcel.readInt() == 0 ? null : ImageHolder.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : ImageHolder.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? ImageHolder.CREATOR.createFromParcel(parcel) : null, parcel.readString(), parcel.readFloat());
        }

        @Override // android.os.Parcelable.Creator
        public final LocationPuck2D[] newArray(int i) {
            return new LocationPuck2D[i];
        }
    }

    public /* synthetic */ LocationPuck2D(ImageHolder imageHolder, ImageHolder imageHolder2, ImageHolder imageHolder3, int i) {
        this((i & 1) != 0 ? null : imageHolder, imageHolder2, (i & 4) != 0 ? null : imageHolder3, null, 1.0f);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationPuck2D)) {
            return false;
        }
        LocationPuck2D locationPuck2D = (LocationPuck2D) obj;
        return Intrinsics.f(this.b, locationPuck2D.b) && Intrinsics.f(this.c, locationPuck2D.c) && Intrinsics.f(this.d, locationPuck2D.d) && Intrinsics.f(this.e, locationPuck2D.e) && Float.compare(this.f, locationPuck2D.f) == 0;
    }

    public final int hashCode() {
        ImageHolder imageHolder = this.b;
        int iHashCode = (imageHolder == null ? 0 : imageHolder.hashCode()) * 31;
        ImageHolder imageHolder2 = this.c;
        int iHashCode2 = (iHashCode + (imageHolder2 == null ? 0 : imageHolder2.hashCode())) * 31;
        ImageHolder imageHolder3 = this.d;
        int iHashCode3 = (iHashCode2 + (imageHolder3 == null ? 0 : imageHolder3.hashCode())) * 31;
        String str = this.e;
        return Float.hashCode(this.f) + ((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LocationPuck2D(topImage=");
        sb.append(this.b);
        sb.append(", bearingImage=");
        sb.append(this.c);
        sb.append(", shadowImage=");
        sb.append(this.d);
        sb.append(", scaleExpression=");
        sb.append(this.e);
        sb.append(", opacity=");
        return cy3.m(sb, this.f, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        ImageHolder imageHolder = this.b;
        if (imageHolder == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            imageHolder.writeToParcel(parcel, i);
        }
        ImageHolder imageHolder2 = this.c;
        if (imageHolder2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            imageHolder2.writeToParcel(parcel, i);
        }
        ImageHolder imageHolder3 = this.d;
        if (imageHolder3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            imageHolder3.writeToParcel(parcel, i);
        }
        parcel.writeString(this.e);
        parcel.writeFloat(this.f);
    }

    public LocationPuck2D(ImageHolder imageHolder, ImageHolder imageHolder2, ImageHolder imageHolder3, String str, float f) {
        this.b = imageHolder;
        this.c = imageHolder2;
        this.d = imageHolder3;
        this.e = str;
        this.f = f;
    }
}
