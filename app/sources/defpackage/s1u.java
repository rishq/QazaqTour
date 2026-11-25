package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s1u {
    public final double a;
    public final double b;
    public final double c;
    public final q1u d;
    public final cuq e;

    public s1u(double d, double d2, double d3, q1u q1uVar, cuq cuqVar) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = q1uVar;
        this.e = cuqVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s1u)) {
            return false;
        }
        s1u s1uVar = (s1u) obj;
        return n3l.g(this.a, s1uVar.a) && n3l.g(this.b, s1uVar.b) && n3l.g(this.c, s1uVar.c) && Intrinsics.f(this.d, s1uVar.d) && this.e.equals(s1uVar.e);
    }

    public final int hashCode() {
        int iA = jg3.a(this.c, jg3.a(this.b, Double.hashCode(this.a) * 31, 31), 31);
        q1u q1uVar = this.d;
        return this.e.hashCode() + ((iA + (q1uVar == null ? 0 : q1uVar.hashCode())) * 31);
    }

    public final String toString() {
        String strK = n3l.k(this.a);
        String strK2 = n3l.k(this.b);
        String strK3 = n3l.k(this.c);
        StringBuilder sbW = rr4.w("RouteSegmentMetadata(elevationGain=", strK, ", elevationLoss=", strK2, ", length=");
        sbW.append(strK3);
        sbW.append(", averageTimeToComplete=");
        sbW.append(this.d);
        sbW.append(", smoothedElevation=");
        sbW.append(this.e);
        sbW.append(")");
        return sbW.toString();
    }
}
