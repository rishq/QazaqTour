package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ltm extends ul2 {
    public final vie a;

    public ltm(vie vieVar) {
        vieVar.getClass();
        this.a = vieVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ltm) && Intrinsics.f(this.a, ((ltm) obj).a) && Double.compare(11.0d, 11.0d) == 0;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + jg3.a(11.0d, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return hza.e(this.a, "SetMapTargetLocationWithZoom(geoCoordinate=", ", zoom=11.0, reorientNorth=false)");
    }
}
