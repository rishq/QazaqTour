package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y700 {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public y700(long j, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = j;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y700)) {
            return false;
        }
        y700 y700Var = (y700) obj;
        return this.a == y700Var.a && this.b == y700Var.b && this.c == y700Var.c && this.d == y700Var.d && this.e == y700Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + jg3.b(jg3.b(jg3.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbV = rr4.v("TrailGallerySectionsAvailableEntity(trailRemoteId=", this.a, ", sights=", this.b);
        hza.k(", months=", ", latest=", sbV, this.c, this.d);
        return coi.m(sbV, ", tour=", this.e, ")");
    }
}
