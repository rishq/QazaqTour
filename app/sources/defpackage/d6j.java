package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class d6j extends f6j {
    public final g6j b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public d6j(g6j g6jVar, boolean z, boolean z2, boolean z3) {
        this.b = g6jVar;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d6j) {
            d6j d6jVar = (d6j) obj;
            if (this.b == d6jVar.b && this.c == d6jVar.c && this.d == d6jVar.d && this.e == d6jVar.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + jg3.b(jg3.b(this.b.hashCode() * 31, 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InvalidTrail(original=");
        sb.append(this.b);
        sb.append(", shouldFetchTrail=");
        sb.append(this.c);
        sb.append(", shouldFetchPois=");
        return rr4.m(", shouldFetchRouteDirections=", ")", sb, this.d, this.e);
    }
}
