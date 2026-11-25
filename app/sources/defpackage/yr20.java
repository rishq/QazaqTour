package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yr20 {
    public final long a;
    public final long b;
    public final long c;

    public yr20(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yr20)) {
            return false;
        }
        yr20 yr20Var = (yr20) obj;
        return this.a == yr20Var.a && this.b == yr20Var.b && this.c == yr20Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + u.b(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "WaypointIds(remoteId=", ", localId=");
        sbP.append(this.b);
        return hza.c(this.c, ", mapLocalId=", ")", sbP);
    }
}
