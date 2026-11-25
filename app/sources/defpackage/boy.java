package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class boy {
    public final long a;
    public final long b;

    public boy(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof boy)) {
            return false;
        }
        boy boyVar = (boy) obj;
        long j = boyVar.a;
        int i = vz4.k;
        return l610.a(this.a, j) && l610.a(this.b, boyVar.b);
    }

    public final int hashCode() {
        int i = vz4.k;
        k610 k610Var = l610.c;
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionColors(selectionHandleColor=");
        coi.u(sb, ", selectionBackgroundColor=", this.a);
        sb.append((Object) vz4.i(this.b));
        sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        return sb.toString();
    }
}
