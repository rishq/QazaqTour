package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vyq {
    public final id20 a;
    public final id20 b;
    public final id20 c;
    public final id20 d;
    public final id20 e;
    public final qbv f;
    public final Double g;

    public vyq(id20 id20Var, id20 id20Var2, id20 id20Var3, id20 id20Var4, id20 id20Var5, qbv qbvVar, Double d) {
        this.a = id20Var;
        this.b = id20Var2;
        this.c = id20Var3;
        this.d = id20Var4;
        this.e = id20Var5;
        this.f = qbvVar;
        this.g = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vyq)) {
            return false;
        }
        vyq vyqVar = (vyq) obj;
        return this.a.equals(vyqVar.a) && this.b.equals(vyqVar.b) && this.c.equals(vyqVar.c) && this.d.equals(vyqVar.d) && this.e.equals(vyqVar.e) && Intrinsics.f(this.f, vyqVar.f) && Intrinsics.f(this.g, vyqVar.g);
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31;
        qbv qbvVar = this.f;
        int iHashCode2 = (iHashCode + (qbvVar == null ? 0 : qbvVar.hashCode())) * 31;
        Double d = this.g;
        return iHashCode2 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        return "PredictionData(filteredPosition=" + this.a + ", filteredVelocity=" + this.b + ", positionCovariance=" + this.c + ", filterMovement=" + this.d + ", residual=" + this.e + ", nearestTrailSegment=" + this.f + ", trailScore=" + this.g + ")";
    }
}
