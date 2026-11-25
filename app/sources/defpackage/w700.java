package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w700 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public w700(boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w700)) {
            return false;
        }
        w700 w700Var = (w700) obj;
        return this.a == w700Var.a && this.b == w700Var.b && this.c == w700Var.c && this.d == w700Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + jg3.b(jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return rr4.m(", latest=", ")", phd.e("TrailGallerySectionsAvailability(tour=", this.a, ", sights=", this.b, ", seasons="), this.c, this.d);
    }
}
