package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gb8 {
    public final long a;
    public final long b;
    public final long c;

    public gb8(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gb8)) {
            return false;
        }
        gb8 gb8Var = (gb8) obj;
        return this.a == gb8Var.a && this.b == gb8Var.b && this.c == gb8Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + u.b(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "JoinReviewsToTrails(_canonicalTrailId=", ", _reviewId=");
        sbP.append(this.b);
        return hza.c(this.c, ", expirationId=", ")", sbP);
    }
}
