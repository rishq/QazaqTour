package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m9y {
    public final double a;
    public final double b;
    public final double c;
    public final double d;
    public final double e;
    public final q1u f;

    public m9y(double d, double d2, double d3, double d4, double d5, q1u q1uVar) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = d5;
        this.f = q1uVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m9y)) {
            return false;
        }
        m9y m9yVar = (m9y) obj;
        return n3l.g(this.a, m9yVar.a) && n3l.g(this.b, m9yVar.b) && n3l.g(this.c, m9yVar.c) && n3l.g(this.d, m9yVar.d) && n3l.g(this.e, m9yVar.e) && Intrinsics.f(this.f, m9yVar.f);
    }

    public final int hashCode() {
        int iA = jg3.a(this.e, jg3.a(this.d, jg3.a(this.c, jg3.a(this.b, Double.hashCode(this.a) * 31, 31), 31), 31), 31);
        q1u q1uVar = this.f;
        return iA + (q1uVar == null ? 0 : q1uVar.hashCode());
    }

    public final String toString() {
        String strK = n3l.k(this.a);
        String strK2 = n3l.k(this.b);
        String strK3 = n3l.k(this.c);
        String strK4 = n3l.k(this.d);
        String strK5 = n3l.k(this.e);
        StringBuilder sbW = rr4.w("Metadata(elevationGain=", strK, ", elevationLoss=", strK2, ", elevationMin=");
        rr4.B(sbW, strK3, ", elevationMax=", strK4, ", length=");
        sbW.append(strK5);
        sbW.append(", averageTimeToComplete=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
