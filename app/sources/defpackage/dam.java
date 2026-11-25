package defpackage;

import com.mapbox.geojson.Point;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dam {
    public final Point a;
    public final Point b;

    public dam(Point point, Point point2) {
        point.getClass();
        this.a = point;
        this.b = point2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dam)) {
            return false;
        }
        dam damVar = (dam) obj;
        return Intrinsics.f(this.a, damVar.a) && Intrinsics.f(this.b, damVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Point point = this.b;
        return iHashCode + (point == null ? 0 : point.hashCode());
    }

    public final String toString() {
        return "CueMarker(exact=" + this.a + ", projected=" + this.b + ")";
    }
}
