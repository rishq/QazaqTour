package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pzc {
    public final c7e a;
    public final id20 b;
    public final double c;
    public final id20 d;
    public Double e;
    public vyq f;
    public h1d g;

    public pzc(c7e c7eVar, id20 id20Var, double d, id20 id20Var2) {
        c7eVar.getClass();
        this.a = c7eVar;
        this.b = id20Var;
        this.c = d;
        this.d = id20Var2;
        this.e = null;
        this.f = null;
        this.g = null;
        double d2 = c7eVar.c;
        double[] dArr = {d2, d2, c7eVar.d};
        if (1 * 3 != dArr.length) {
            k530.l("Matrix.init: Invalid data length");
            throw null;
        }
        if (dArr.length == 3) {
            return;
        }
        k530.l("Vector.init: length of the data is not valid");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pzc)) {
            return false;
        }
        pzc pzcVar = (pzc) obj;
        return Intrinsics.f(this.a, pzcVar.a) && this.b.equals(pzcVar.b) && Double.compare(this.c, pzcVar.c) == 0 && this.d.equals(pzcVar.d) && Intrinsics.f(this.e, pzcVar.e) && Intrinsics.f(this.f, pzcVar.f) && Intrinsics.f(this.g, pzcVar.g);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + jg3.a(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31)) * 31;
        Double d = this.e;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        vyq vyqVar = this.f;
        int iHashCode3 = (iHashCode2 + (vyqVar == null ? 0 : vyqVar.hashCode())) * 31;
        h1d h1dVar = this.g;
        return iHashCode3 + (h1dVar != null ? h1dVar.hashCode() : 0);
    }

    public final String toString() {
        return "FilterCycleData(rawMeasurement=" + this.a + ", rawLocalPosition=" + this.b + ", timeStep=" + this.c + ", rawMovement=" + this.d + ", rawDistanceFromTrail=" + this.e + ", predictionData=" + this.f + ", updateData=" + this.g + ")";
    }
}
