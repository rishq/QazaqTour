package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class krq {
    public final ilq a;
    public final double b;

    public krq(ilq ilqVar, double d) {
        ilqVar.getClass();
        this.a = ilqVar;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof krq)) {
            return false;
        }
        krq krqVar = (krq) obj;
        return Intrinsics.f(this.a, krqVar.a) && n3l.g(this.b, krqVar.b);
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PoiWithDistance(poi=" + this.a + ", distanceAlongTrail=" + n3l.k(this.b) + ")";
    }
}
