package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fwv {
    public static final fwv d = new fwv(0.0f, uq50.c(4278190080L), 0);
    public final long a;
    public final long b;
    public final float c;

    public fwv(float f, long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fwv)) {
            return false;
        }
        fwv fwvVar = (fwv) obj;
        long j = fwvVar.a;
        int i = vz4.k;
        return l610.a(this.a, j) && z1o.d(this.b, fwvVar.b) && this.c == fwvVar.c;
    }

    public final int hashCode() {
        int i = vz4.k;
        k610 k610Var = l610.c;
        return Float.hashCode(this.c) + u.b(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shadow(color=");
        coi.u(sb, ", offset=", this.a);
        sb.append((Object) z1o.k(this.b));
        sb.append(", blurRadius=");
        return cy3.m(sb, this.c, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
