package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o900 {
    public final long a;
    public final long b;

    public o900(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o900)) {
            return false;
        }
        o900 o900Var = (o900) obj;
        return this.a == o900Var.a && this.b == o900Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return d6e.r(fbu.p(this.a, "TrailHeroImageEntity(trailRemoteId=", ", heroImageRemoteId="), ")", this.b);
    }
}
