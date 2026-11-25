package com.alltrails.alltrails.ui.map.util.state;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CoordinateBounds;
import defpackage.c44;
import defpackage.cvt;
import defpackage.jg3;
import defpackage.ooj;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0081\b\u0018\u0000 \u00032\u00020\u00012\u00020\u0002:\u0001\u0004¨\u0006\u0005"}, d2 = {"com/alltrails/alltrails/ui/map/util/state/ManualCameraMode$Bounds", "Looj;", "Landroid/os/Parcelable;", "CREATOR", "a", "ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class ManualCameraMode$Bounds extends ooj implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    public final CoordinateBounds b;
    public final boolean c;
    public final c44 d;

    public ManualCameraMode$Bounds(CoordinateBounds coordinateBounds, boolean z, c44 c44Var) {
        c44Var.getClass();
        this.b = coordinateBounds;
        this.c = z;
        this.d = c44Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ManualCameraMode$Bounds)) {
            return false;
        }
        ManualCameraMode$Bounds manualCameraMode$Bounds = (ManualCameraMode$Bounds) obj;
        return this.b.equals(manualCameraMode$Bounds.b) && this.c == manualCameraMode$Bounds.c && this.d == manualCameraMode$Bounds.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + jg3.b(this.b.hashCode() * 31, 31, this.c);
    }

    public final String toString() {
        return "Bounds(bounds=" + this.b + ", reorientNorth=" + this.c + ", orientation=" + this.d + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        CoordinateBounds coordinateBounds = this.b;
        parcel.writeDouble(coordinateBounds.getSouthwest().longitude());
        parcel.writeDouble(coordinateBounds.getSouthwest().latitude());
        parcel.writeDouble(coordinateBounds.getNortheast().longitude());
        parcel.writeDouble(coordinateBounds.getNortheast().latitude());
        cvt.D(parcel, this.c);
        parcel.writeString(this.d.name());
    }

    /* JADX INFO: renamed from: com.alltrails.alltrails.ui.map.util.state.ManualCameraMode$Bounds$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/alltrails/alltrails/ui/map/util/state/ManualCameraMode$Bounds$a;", "Landroid/os/Parcelable$Creator;", "Lcom/alltrails/alltrails/ui/map/util/state/ManualCameraMode$Bounds;", "<init>", "()V", "ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<ManualCameraMode$Bounds> {
        public /* synthetic */ Companion(int i) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        public final ManualCameraMode$Bounds createFromParcel(Parcel parcel) {
            parcel.getClass();
            CoordinateBounds coordinateBounds = new CoordinateBounds(Point.fromLngLat(parcel.readDouble(), parcel.readDouble()), Point.fromLngLat(parcel.readDouble(), parcel.readDouble()));
            boolean zC = cvt.C(parcel);
            String string = parcel.readString();
            if (string == null) {
                string = "NONE";
            }
            return new ManualCameraMode$Bounds(coordinateBounds, zC, c44.valueOf(string));
        }

        @Override // android.os.Parcelable.Creator
        public final ManualCameraMode$Bounds[] newArray(int i) {
            return new ManualCameraMode$Bounds[i];
        }

        private Companion() {
        }
    }
}
