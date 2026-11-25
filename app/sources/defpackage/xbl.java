package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xbl {
    public final long a;
    public final long b;
    public final boolean c;

    public xbl(long j, long j2, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = z;
    }

    public final xbl a(xbl xblVar) {
        return new xbl(z1o.i(this.a, xblVar.a), Math.max(this.b, xblVar.b), this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xbl)) {
            return false;
        }
        xbl xblVar = (xbl) obj;
        return z1o.d(this.a, xblVar.a) && this.b == xblVar.b && this.c == xblVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + u.b(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MouseWheelScrollDelta(value=");
        sb.append((Object) z1o.k(this.a));
        sb.append(", timeMillis=");
        sb.append(this.b);
        sb.append(", shouldApplyImmediately=");
        return fbu.n(sb, this.c, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
