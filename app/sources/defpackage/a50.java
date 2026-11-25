package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a50 {
    public final q40 a;
    public final r40 b;
    public final s40 c;
    public final t40 d;
    public final u40 e;
    public final v40 f;
    public final w40 g;
    public final x40 h;
    public final y40 i;
    public final z40 j;

    public a50(q40 q40Var, r40 r40Var, s40 s40Var, t40 t40Var, u40 u40Var, v40 v40Var, w40 w40Var, x40 x40Var, y40 y40Var, z40 z40Var) {
        this.a = q40Var;
        this.b = r40Var;
        this.c = s40Var;
        this.d = t40Var;
        this.e = u40Var;
        this.f = v40Var;
        this.g = w40Var;
        this.h = x40Var;
        this.i = y40Var;
        this.j = z40Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a50)) {
            return false;
        }
        a50 a50Var = (a50) obj;
        return Intrinsics.f(this.a, a50Var.a) && Intrinsics.f(this.b, a50Var.b) && Intrinsics.f(this.c, a50Var.c) && Intrinsics.f(this.d, a50Var.d) && Intrinsics.f(this.e, a50Var.e) && Intrinsics.f(this.f, a50Var.f) && Intrinsics.f(this.g, a50Var.g) && Intrinsics.f(this.h, a50Var.h) && Intrinsics.f(this.i, a50Var.i) && Intrinsics.f(this.j, a50Var.j);
    }

    public final int hashCode() {
        q40 q40Var = this.a;
        int iHashCode = (q40Var == null ? 0 : Double.hashCode(q40Var.a)) * 31;
        r40 r40Var = this.b;
        int iHashCode2 = (iHashCode + (r40Var == null ? 0 : Double.hashCode(r40Var.a))) * 31;
        s40 s40Var = this.c;
        int iHashCode3 = (iHashCode2 + (s40Var == null ? 0 : Long.hashCode(s40Var.a))) * 31;
        t40 t40Var = this.d;
        int iHashCode4 = (iHashCode3 + (t40Var == null ? 0 : Double.hashCode(t40Var.a))) * 31;
        u40 u40Var = this.e;
        int iHashCode5 = (iHashCode4 + (u40Var == null ? 0 : Double.hashCode(u40Var.a))) * 31;
        v40 v40Var = this.f;
        int iHashCode6 = (iHashCode5 + (v40Var == null ? 0 : v40Var.hashCode())) * 31;
        w40 w40Var = this.g;
        int iHashCode7 = (iHashCode6 + (w40Var == null ? 0 : Double.hashCode(w40Var.a))) * 31;
        x40 x40Var = this.h;
        int iHashCode8 = (iHashCode7 + (x40Var == null ? 0 : Double.hashCode(x40Var.a))) * 31;
        y40 y40Var = this.i;
        int iHashCode9 = (iHashCode8 + (y40Var == null ? 0 : Long.hashCode(y40Var.a))) * 31;
        z40 z40Var = this.j;
        return iHashCode9 + (z40Var != null ? Long.hashCode(z40Var.a) : 0);
    }

    public final String toString() {
        return "SummaryStats(calories=" + this.a + ", distanceTotal=" + this.b + ", duration=" + this.c + ", elevationGain=" + this.d + ", elevationLoss=" + this.e + ", estimatedTimeToComplete=" + this.f + ", paceAverage=" + this.g + ", speedAverage=" + this.h + ", timeMoving=" + this.i + ", timeTotal=" + this.j + ")";
    }
}
