package defpackage;

import com.mapbox.maps.CoordinateBounds;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a44 extends f44 {
    public final CoordinateBounds a;
    public final double b;

    public a44(CoordinateBounds coordinateBounds, double d) {
        coordinateBounds.getClass();
        this.a = coordinateBounds;
        this.b = d;
    }

    public final double c() {
        return this.b;
    }

    public final CoordinateBounds d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a44)) {
            return false;
        }
        a44 a44Var = (a44) obj;
        return Intrinsics.f(this.a, a44Var.a) && Double.compare(this.b, a44Var.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MapContent3d(bounds=" + this.a + ", bearing=" + this.b + ")";
    }
}
