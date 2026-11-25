package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class suf {
    public final long a;
    public final double b;
    public final double c;
    public final double d;

    public suf(long j, double d, double d2, double d3) {
        this.a = j;
        this.b = d;
        this.c = d2;
        this.d = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof suf)) {
            return false;
        }
        suf sufVar = (suf) obj;
        return this.a == sufVar.a && Double.compare(this.b, sufVar.b) == 0 && Double.compare(this.c, sufVar.c) == 0 && Double.compare(this.d, sufVar.d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.d) + jg3.a(this.c, jg3.a(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "HistogramSnapshot(count=" + this.a + ", min=" + this.b + ", max=" + this.c + ", sum=" + this.d + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
