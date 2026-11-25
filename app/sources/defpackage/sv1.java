package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sv1 {
    public final long a;
    public final apy b;
    public final uoy c;
    public final tv1 d;
    public final double e;
    public final double f;
    public final double g;

    public sv1(long j, apy apyVar, uoy uoyVar, tv1 tv1Var, double d, double d2, double d3) {
        tv1Var.getClass();
        this.a = j;
        this.b = apyVar;
        this.c = uoyVar;
        this.d = tv1Var;
        this.e = d;
        this.f = d2;
        this.g = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sv1)) {
            return false;
        }
        sv1 sv1Var = (sv1) obj;
        return gz1.a(this.a, sv1Var.a) && this.b.equals(sv1Var.b) && this.c.equals(sv1Var.c) && this.d == sv1Var.d && Double.compare(this.e, sv1Var.e) == 0 && Double.compare(this.f, sv1Var.f) == 0 && Double.compare(this.g, sv1Var.g) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.g) + jg3.a(this.f, jg3.a(this.e, (this.d.hashCode() + ((gx8.f.hashCode() + ((this.c.hashCode() + cy3.b(Long.hashCode(this.a) * 31, 31, this.b.a)) * 31)) * 31)) * 31, 31), 31);
    }

    public final String toString() {
        String strB = gz1.b(this.a);
        gx8 gx8Var = gx8.f;
        StringBuilder sb = new StringBuilder("ArFinderPoiFlagViewState(id=");
        sb.append(strB);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", subtext=");
        sb.append(this.c);
        sb.append(", icon=");
        sb.append(gx8Var);
        sb.append(", interactionState=");
        sb.append(this.d);
        sb.append(", popularity=");
        sb.append(this.e);
        jg3.o(sb, ", distanceTo=", this.f, ", elevation=");
        return d6e.f(this.g, ")", sb);
    }
}
