package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l80 {
    public final double a;
    public final k80 b;
    public final long c;
    public final j80 d;

    public l80(double d, k80 k80Var, long j, j80 j80Var) {
        this.a = d;
        this.b = k80Var;
        this.c = j;
        this.d = j80Var;
    }

    public static l80 a(l80 l80Var, double d, k80 k80Var) {
        long j = l80Var.c;
        j80 j80Var = l80Var.d;
        l80Var.getClass();
        return new l80(d, k80Var, j, j80Var);
    }

    public final long b() {
        return this.c;
    }

    public final k80 c() {
        return this.b;
    }

    public final double d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l80)) {
            return false;
        }
        l80 l80Var = (l80) obj;
        return n3l.g(this.a, l80Var.a) && this.b.equals(l80Var.b) && wu9.d(this.c, l80Var.c) && Intrinsics.f(this.d, l80Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Double.hashCode(this.a) * 31)) * 31;
        vu9 vu9Var = wu9.c;
        int iB = u.b(iHashCode, 31, this.c);
        j80 j80Var = this.d;
        return iB + (j80Var == null ? 0 : j80Var.hashCode());
    }

    public final String toString() {
        return "GeoStats(length=" + n3l.k(this.a) + ", elevation=" + this.b + ", duration=" + wu9.r(this.c) + ", averageTimeToComplete=" + this.d + ")";
    }
}
