package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cb8 {
    public final long a;
    public final int b;
    public final double c;
    public final double d;
    public final int e;
    public final double f;
    public final double g;
    public final String h;

    public cb8(long j, int i, double d, double d2, int i2, double d3, double d4, String str) {
        str.getClass();
        this.a = j;
        this.b = i;
        this.c = d;
        this.d = d2;
        this.e = i2;
        this.f = d3;
        this.g = d4;
        this.h = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cb8)) {
            return false;
        }
        cb8 cb8Var = (cb8) obj;
        return this.a == cb8Var.a && this.b == cb8Var.b && Double.compare(this.c, cb8Var.c) == 0 && Double.compare(this.d, cb8Var.d) == 0 && this.e == cb8Var.e && Double.compare(this.f, cb8Var.f) == 0 && Double.compare(this.g, cb8Var.g) == 0 && Intrinsics.f(this.h, cb8Var.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + jg3.a(this.g, jg3.a(this.f, d6e.a(this.e, jg3.a(this.d, jg3.a(this.c, d6e.a(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbN = yjx.n(this.a, "EntityTrailVisitations(canonicalTrailId=", ", dailyTotalActivities=", this.b);
        jg3.o(sbN, ", dailyRangeMin=", this.c, ", dailyRangeMax=");
        sbN.append(this.d);
        sbN.append(", monthlyTotalActivities=");
        sbN.append(this.e);
        jg3.o(sbN, ", monthlyRangeMin=", this.f, ", monthlyRangeMax=");
        sbN.append(this.g);
        sbN.append(", footer=");
        sbN.append(this.h);
        sbN.append(")");
        return sbN.toString();
    }
}
