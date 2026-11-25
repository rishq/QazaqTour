package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p97 implements x97 {
    public final long a;
    public final String b;
    public final String c;
    public final double d;

    public p97(double d, long j, String str, String str2) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p97)) {
            return false;
        }
        p97 p97Var = (p97) obj;
        return this.a == p97Var.a && this.b.equals(p97Var.b) && this.c.equals(p97Var.c) && Double.compare(this.d, p97Var.d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.d) + fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "NavigateToRoutePreview(mapCanonicalId=", ", routeName=", this.b);
        cy3.s(sbS, ", routeLocation=", this.c, ", length=");
        return d6e.f(this.d, ")", sbS);
    }
}
