package defpackage;

import com.mapbox.geojson.Point;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l010 {
    public final double a;
    public final double b;

    public l010(double d, double d2) {
        this.a = d;
        this.b = d2;
    }

    public final double a(l010 l010Var, o010 o010Var) {
        l010Var.getClass();
        o010Var.getClass();
        return fti.N(c(), l010Var.c(), o010Var.resolve());
    }

    public final Point c() {
        Point pointFromLngLat = Point.fromLngLat(this.b, this.a);
        pointFromLngLat.getClass();
        return pointFromLngLat;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l010)) {
            return false;
        }
        l010 l010Var = (l010) obj;
        return Double.compare(this.a, l010Var.a) == 0 && Double.compare(this.b, l010Var.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Double.hashCode(this.a) * 31);
    }

    public final String toString() {
        return d6e.f(this.b, ")", rr4.t("TurfPoint(latitude=", this.a, ", longitude="));
    }
}
