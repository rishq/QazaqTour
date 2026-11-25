package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class hau {
    public static final gau Companion = new gau();
    public final double a;
    public final double b;
    public final double c;
    public final double d;
    public final double e;
    public final fau f;

    public /* synthetic */ hau(int i, double d, double d2, double d3, double d4, double d5, fau fauVar) {
        if (31 != (i & 31)) {
            waj.j0(i, 31, cau.a.getDescriptor());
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
            this.f = fauVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hau)) {
            return false;
        }
        hau hauVar = (hau) obj;
        return Double.compare(this.a, hauVar.a) == 0 && Double.compare(this.b, hauVar.b) == 0 && Double.compare(this.c, hauVar.c) == 0 && Double.compare(this.d, hauVar.d) == 0 && Double.compare(this.e, hauVar.e) == 0 && Intrinsics.f(this.f, hauVar.f);
    }

    public final int hashCode() {
        int iA = jg3.a(this.e, jg3.a(this.d, jg3.a(this.c, jg3.a(this.b, Double.hashCode(this.a) * 31, 31), 31), 31), 31);
        fau fauVar = this.f;
        return iA + (fauVar == null ? 0 : fauVar.hashCode());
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
