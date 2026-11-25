package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ij6 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public ij6(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ij6)) {
            return false;
        }
        ij6 ij6Var = (ij6) obj;
        long j = ij6Var.a;
        int i = vz4.k;
        return l610.a(this.a, j) && l610.a(this.b, ij6Var.b) && l610.a(this.c, ij6Var.c) && l610.a(this.d, ij6Var.d) && l610.a(this.e, ij6Var.e);
    }

    public final int hashCode() {
        int i = vz4.k;
        k610 k610Var = l610.c;
        return Long.hashCode(this.e) + u.b(u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContextMenuColors(backgroundColor=");
        coi.u(sb, ", textColor=", this.a);
        coi.u(sb, ", iconColor=", this.b);
        coi.u(sb, ", disabledTextColor=", this.c);
        coi.u(sb, ", disabledIconColor=", this.d);
        sb.append((Object) vz4.i(this.e));
        sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        return sb.toString();
    }
}
