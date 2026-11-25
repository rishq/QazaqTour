package com.mapbox.maps.plugin;

import android.os.Parcel;
import android.os.Parcelable;
import ch.qos.logback.core.CoreConstants;
import defpackage.u;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/maps/plugin/DistanceUnits;", "Landroid/os/Parcelable;", "gn1", "sdk-base_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DistanceUnits implements Parcelable {
    public static final Parcelable.Creator<DistanceUnits> CREATOR = new a();
    public static final DistanceUnits d = new DistanceUnits("metric");
    public static final DistanceUnits e = new DistanceUnits("imperial");
    public static final DistanceUnits f = new DistanceUnits("nautical");
    public final String b;
    public final int c;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<DistanceUnits> {
        @Override // android.os.Parcelable.Creator
        public final DistanceUnits createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new DistanceUnits(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final DistanceUnits[] newArray(int i) {
            return new DistanceUnits[i];
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a  */
    public DistanceUnits(String str) {
        int i;
        str.getClass();
        this.b = str;
        int iHashCode = str.hashCode();
        if (iHashCode != -1077545552) {
            if (iHashCode != -431614405) {
                if (iHashCode == 2084085079 && str.equals("nautical")) {
                    i = 2;
                } else {
                    i = -1;
                }
            } else if (str.equals("imperial")) {
                i = 1;
            } else {
                i = -1;
            }
        } else if (str.equals("metric")) {
            i = 0;
        } else {
            i = -1;
        }
        this.c = i;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getC() {
        return this.c;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof DistanceUnits) {
            return Intrinsics.f(this.b, ((DistanceUnits) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return u.o(new StringBuilder("DistanceUnits(value="), this.b, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.b);
    }
}
