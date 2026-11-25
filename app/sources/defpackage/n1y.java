package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n1y {
    public final z1y a;
    public final Integer b;
    public final int c;
    public final int d;

    public n1y(z1y z1yVar, Integer num, int i, int i2) {
        z1yVar.getClass();
        this.a = z1yVar;
        this.b = num;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n1y)) {
            return false;
        }
        n1y n1yVar = (n1y) obj;
        return this.a == n1yVar.a && Intrinsics.f(this.b, n1yVar.b) && this.c == n1yVar.c && this.d == n1yVar.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        return Integer.hashCode(this.d) + d6e.a(this.c, (iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Record(status=");
        sb.append(this.a);
        sb.append(", measuredRemaining=");
        sb.append(this.b);
        sb.append(", attemptsWithoutProgress=");
        return rr4.g(this.c, this.d, ", consecutiveFailures=", ")", sb);
    }
}
