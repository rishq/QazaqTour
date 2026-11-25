package defpackage;

import com.mapbox.geojson.Point;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class eam {
    public final Point a;
    public final Point b;

    public eam(Point point, Point point2) {
        point.getClass();
        point2.getClass();
        this.a = point;
        this.b = point2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eam)) {
            return false;
        }
        eam eamVar = (eam) obj;
        return Intrinsics.f(this.a, eamVar.a) && Intrinsics.f(this.b, eamVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Segment(start=" + this.a + ", end=" + this.b + ")";
    }
}
