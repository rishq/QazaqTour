package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g3s {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public g3s(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g3s)) {
            return false;
        }
        g3s g3sVar = (g3s) obj;
        return this.a == g3sVar.a && this.b == g3sVar.b && this.c == g3sVar.c && this.d == g3sVar.d && this.e == g3sVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + jg3.b(jg3.b(jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbE = phd.e("LocationAnchors(hasAroundPoint=", this.a, ", hasBoundingBox=", this.b, ", hasExploreLocation=");
        cy3.r(", hasCenterPoint=", ", hasExploreBox=", sbE, this.c, this.d);
        return u.m(")", sbE, this.e);
    }
}
