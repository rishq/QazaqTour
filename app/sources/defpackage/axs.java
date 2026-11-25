package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class axs {
    public final double a;
    public final double b;
    public final double c;

    public axs(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof axs)) {
            return false;
        }
        axs axsVar = (axs) obj;
        return n3l.g(this.a, axsVar.a) && qt8.b(this.b, axsVar.b) && n3l.g(this.c, axsVar.c);
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + jg3.a(this.b, Double.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        String strK = n3l.k(this.a);
        String strC = qt8.c(this.b);
        return u.p(rr4.w("RelativeLocation(distanceTo=", strK, ", bearing=", strC, ", elevation="), n3l.k(this.c), ")");
    }
}
