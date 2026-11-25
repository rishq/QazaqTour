package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class adu {
    public static final zcu Companion = new zcu();
    public final double a;
    public final double b;
    public final double c;
    public final double d;
    public final double e;
    public final ycu f;

    public /* synthetic */ adu(int i, double d, double d2, double d3, double d4, double d5, ycu ycuVar) {
        if (31 != (i & 31)) {
            waj.j0(i, 31, vcu.a.getDescriptor());
            throw null;
        }
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = d5;
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = ycuVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof adu)) {
            return false;
        }
        adu aduVar = (adu) obj;
        return Double.compare(this.a, aduVar.a) == 0 && Double.compare(this.b, aduVar.b) == 0 && Double.compare(this.c, aduVar.c) == 0 && Double.compare(this.d, aduVar.d) == 0 && Double.compare(this.e, aduVar.e) == 0 && Intrinsics.f(this.f, aduVar.f);
    }

    public final int hashCode() {
        int iA = jg3.a(this.e, jg3.a(this.d, jg3.a(this.c, jg3.a(this.b, Double.hashCode(this.a) * 31, 31), 31), 31), 31);
        ycu ycuVar = this.f;
        return iA + (ycuVar == null ? 0 : ycuVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbT = rr4.t("Metadata(elevationGain=", this.a, ", elevationLoss=");
        sbT.append(this.b);
        jg3.o(sbT, ", elevationMin=", this.c, ", elevationMax=");
        sbT.append(this.d);
        jg3.o(sbT, ", length=", this.e, ", averageTimeToComplete=");
        sbT.append(this.f);
        sbT.append(")");
        return sbT.toString();
    }
}
