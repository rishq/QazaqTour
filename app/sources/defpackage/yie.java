package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yie {
    public double a = 0.0d;
    public Double b = null;
    public Double c = null;
    public final aje d;
    public final boolean e;
    public final int f;

    public yie(aje ajeVar, boolean z, int i) {
        this.d = ajeVar;
        this.e = z;
        this.f = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yie)) {
            return false;
        }
        yie yieVar = (yie) obj;
        return Double.compare(this.a, yieVar.a) == 0 && Intrinsics.f(this.b, yieVar.b) && Intrinsics.f(this.c, yieVar.c) && this.d == yieVar.d && this.e == yieVar.e && this.f == yieVar.f;
    }

    public final int hashCode() {
        int iHashCode = Double.hashCode(this.a) * 31;
        Double d = this.b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.c;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        aje ajeVar = this.d;
        return Integer.hashCode(this.f) + jg3.b((iHashCode3 + (ajeVar != null ? ajeVar.hashCode() : 0)) * 31, 31, this.e);
    }

    public final String toString() {
        return "CoordinateComponent(degrees=" + this.a + ", minutes=" + this.b + ", seconds=" + this.c + ", hemisphere=" + this.d + ", hasExplicitSign=" + this.e + ", explicitSign=" + this.f + ")";
    }
}
