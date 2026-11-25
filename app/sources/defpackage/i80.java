package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i80 {
    public final c80 a;
    public final long b;
    public final h80 c;
    public final long d;
    public final double e;
    public final int f;

    public i80(c80 c80Var, long j, h80 h80Var, long j2, double d, int i) {
        h80Var.getClass();
        this.a = c80Var;
        this.b = j;
        this.c = h80Var;
        this.d = j2;
        this.e = d;
        this.f = i;
    }

    public final h80 a() {
        return this.c;
    }

    public final double b() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i80) {
            i80 i80Var = (i80) obj;
            if (this.a.equals(i80Var.a) && this.b == i80Var.b && Intrinsics.f(this.c, i80Var.c) && wu9.d(this.d, i80Var.d) && Double.compare(this.e, i80Var.e) == 0 && this.f == i80Var.f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + u.b(this.a.hashCode() * 31, 31, this.b)) * 31;
        vu9 vu9Var = wu9.c;
        return Integer.hashCode(this.f) + jg3.a(this.e, u.b(iHashCode, 31, this.d), 31);
    }

    public final String toString() {
        String strJ = d6e.j(this.b, "ActivityId(id=", ")");
        String strR = wu9.r(this.d);
        String strH = u.h("ActivityRating(rating=", this.e, ")");
        String strH2 = d6e.h(this.f, "ActivityVisitorUsage(usage=", ")");
        StringBuilder sb = new StringBuilder("ActivitySpecificStats(activeSeason=");
        sb.append(this.a);
        sb.append(", activityId=");
        sb.append(strJ);
        sb.append(", difficulty=");
        sb.append(this.c);
        sb.append(", duration=");
        sb.append(strR);
        sb.append(", rating=");
        return rr4.r(sb, strH, ", visitorUsage=", strH2, ")");
    }
}
