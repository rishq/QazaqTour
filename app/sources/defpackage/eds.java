package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class eds extends hds {
    public final long a;
    public final long b;
    public final mjt c;

    public eds(long j, long j2, mjt mjtVar) {
        mjtVar.getClass();
        this.a = j;
        this.b = j2;
        this.c = mjtVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eds)) {
            return false;
        }
        eds edsVar = (eds) obj;
        return this.a == edsVar.a && this.b == edsVar.b && this.c == edsVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + u.b(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "OnShowReviewFlowEndRecordingEvent(mapLocalId=", ", trailId=");
        sbP.append(this.b);
        sbP.append(", reviewFlowType=");
        sbP.append(this.c);
        sbP.append(")");
        return sbP.toString();
    }
}
