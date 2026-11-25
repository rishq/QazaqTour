package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class upl implements wpl {
    public final long a;
    public final double b;

    public upl(long j, double d) {
        this.a = j;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof upl)) {
            return false;
        }
        upl uplVar = (upl) obj;
        return v30.b(this.a, uplVar.a) && n3l.g(this.b, uplVar.b);
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return u.k("MarkTrailAsComplete(trailRemoteId=", v30.d(this.a), ", onTrailDistance=", n3l.k(this.b), ")");
    }
}
