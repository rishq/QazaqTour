package defpackage;

import com.mapbox.maps.CoordinateBounds;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class z34 extends f44 {
    public final CoordinateBounds a;

    public z34(CoordinateBounds coordinateBounds) {
        coordinateBounds.getClass();
        this.a = coordinateBounds;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z34) && Intrinsics.f(this.a, ((z34) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "MapContent2d(bounds=" + this.a + ")";
    }
}
