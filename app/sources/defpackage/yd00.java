package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yd00 {
    public final long a;
    public final long b;

    public yd00(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final long a() {
        return this.b;
    }

    public final long b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yd00)) {
            return false;
        }
        yd00 yd00Var = (yd00) obj;
        return this.a == yd00Var.a && this.b == yd00Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return d6e.r(fbu.p(this.a, "TrailPhotoLookup(trailCanonicalId=", ", photoLocalId="), ")", this.b);
    }
}
