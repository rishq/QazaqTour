package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z7h {
    public final long a;
    public final long b;

    public z7h(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z7h)) {
            return false;
        }
        z7h z7hVar = (z7h) obj;
        return this.a == z7hVar.a && this.b == z7hVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return d6e.r(fbu.p(this.a, "JoinMapToConditionReport(mapLocalId=", ", conditionReportRowId="), ")", this.b);
    }
}
