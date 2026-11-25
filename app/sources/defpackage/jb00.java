package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jb00 extends kb00 {
    public final vie c;
    public final long d;
    public final boolean e;
    public final boolean f;
    public final gh00 g;
    public final double h;
    public final boolean i;
    public final double j;
    public final boolean k;

    public jb00(vie vieVar, long j, boolean z, boolean z2, gh00 gh00Var, double d, boolean z3, double d2, boolean z4) {
        super(z, z4);
        this.c = vieVar;
        this.d = j;
        this.e = z;
        this.f = z2;
        this.g = gh00Var;
        this.h = d;
        this.i = z3;
        this.j = d2;
        this.k = z4;
    }

    public static jb00 a(jb00 jb00Var, boolean z, boolean z2, int i) {
        vie vieVar = jb00Var.c;
        long j = jb00Var.d;
        if ((i & 4) != 0) {
            z = jb00Var.e;
        }
        boolean z3 = z;
        boolean z4 = jb00Var.f;
        gh00 gh00Var = jb00Var.g;
        double d = jb00Var.h;
        if ((i & 64) != 0) {
            z2 = jb00Var.i;
        }
        double d2 = jb00Var.j;
        boolean z5 = jb00Var.k;
        jb00Var.getClass();
        return new jb00(vieVar, j, z3, z4, gh00Var, d, z2, d2, z5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jb00)) {
            return false;
        }
        jb00 jb00Var = (jb00) obj;
        return this.c.equals(jb00Var.c) && v30.b(this.d, jb00Var.d) && this.e == jb00Var.e && this.f == jb00Var.f && this.g.equals(jb00Var.g) && n3l.g(this.h, jb00Var.h) && this.i == jb00Var.i && Double.compare(this.j, jb00Var.j) == 0 && this.k == jb00Var.k;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.k) + jg3.a(this.j, jg3.b(jg3.a(this.h, (this.g.hashCode() + jg3.b(jg3.b((v30.c(this.d) + (this.c.hashCode() * 31)) * 31, 31, this.e), 31, this.f)) * 31, 31), 31, this.i), 31);
    }

    public final String toString() {
        String strD = v30.d(this.d);
        String strK = n3l.k(this.h);
        StringBuilder sb = new StringBuilder("TrailRoute(location=");
        sb.append(this.c);
        sb.append(", trailRemoteId=");
        sb.append(strD);
        sb.append(", selected=");
        cy3.r(", isClosed=", ", trailPinUserAttributes=", sb, this.e, this.f);
        sb.append(this.g);
        sb.append(", distance=");
        sb.append(strK);
        sb.append(", viewed=");
        sb.append(this.i);
        sb.append(", popularity=");
        sb.append(this.j);
        return coi.m(sb, ", collapsed=", this.k, ")");
    }
}
