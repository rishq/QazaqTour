package com.alltrails.alltrails.ui.map.util.state;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.geojson.Point;
import defpackage.coi;
import defpackage.cvt;
import defpackage.jg3;
import defpackage.ooj;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00032\u00020\u00012\u00020\u0002:\u0001\u0004¨\u0006\u0005"}, d2 = {"com/alltrails/alltrails/ui/map/util/state/ManualCameraMode$Location", "Looj;", "Landroid/os/Parcelable;", "CREATOR", "a", "ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class ManualCameraMode$Location extends ooj implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    public final Point b;
    public final double c;
    public final boolean d;

    public ManualCameraMode$Location(Point point, double d, boolean z) {
        point.getClass();
        this.b = point;
        this.c = d;
        this.d = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ManualCameraMode$Location)) {
            return false;
        }
        ManualCameraMode$Location manualCameraMode$Location = (ManualCameraMode$Location) obj;
        return Intrinsics.f(this.b, manualCameraMode$Location.b) && Double.compare(this.c, manualCameraMode$Location.c) == 0 && this.d == manualCameraMode$Location.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + jg3.a(this.c, this.b.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Location(location=");
        sb.append(this.b);
        sb.append(", zoom=");
        sb.append(this.c);
        return coi.m(sb, ", reorientNorth=", this.d, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        Point point = this.b;
        parcel.writeDouble(point.longitude());
        parcel.writeDouble(point.latitude());
        parcel.writeDouble(this.c);
        cvt.D(parcel, this.d);
    }

    /* JADX INFO: renamed from: com.alltrails.alltrails.ui.map.util.state.ManualCameraMode$Location$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/alltrails/alltrails/ui/map/util/state/ManualCameraMode$Location$a;", "Landroid/os/Parcelable$Creator;", "Lcom/alltrails/alltrails/ui/map/util/state/ManualCameraMode$Location;", "<init>", "()V", "ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<ManualCameraMode$Location> {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        public final ManualCameraMode$Location createFromParcel(Parcel parcel) {
            parcel.getClass();
            Point pointFromLngLat = Point.fromLngLat(parcel.readDouble(), parcel.readDouble());
            pointFromLngLat.getClass();
            return new ManualCameraMode$Location(pointFromLngLat, parcel.readDouble(), cvt.C(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final ManualCameraMode$Location[] newArray(int i) {
            return new ManualCameraMode$Location[i];
        }

        private Companion() {
        }
    }
}
