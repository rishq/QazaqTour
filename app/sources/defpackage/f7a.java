package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f7a {
    public long a;
    public int b;
    public long c;
    public long d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f7a)) {
            return false;
        }
        f7a f7aVar = (f7a) obj;
        return this.a == f7aVar.a && this.b == f7aVar.b && this.c == f7aVar.c && this.d == f7aVar.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + u.b(d6e.a(this.b, Long.hashCode(this.a) * 31, 31), 31, this.c);
    }

    public final String toString() {
        long j = this.a;
        int i = this.b;
        long j2 = this.c;
        long j3 = this.d;
        StringBuilder sbN = yjx.n(j, "AggregateState(traceTimeSumMs=", ", traceCount=", i);
        u.B(j2, ", currentStartTrace=", ", aggregateStartTime=", sbN);
        return d6e.r(sbN, ")", j3);
    }
}
