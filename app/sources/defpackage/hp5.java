package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hp5 implements x3f, f3l {
    public final double a;
    public final double b;
    public final float c;
    public final float d;

    public hp5(double d, double d2) {
        this.a = d;
        this.b = d2;
        this.c = (float) d;
        this.d = (float) d2;
    }

    @Override // defpackage.f3l
    public final double a() {
        return this.a;
    }

    @Override // defpackage.x3f
    public final float b() {
        return this.c;
    }

    @Override // defpackage.x3f
    public final float c() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hp5)) {
            return false;
        }
        hp5 hp5Var = (hp5) obj;
        return n3l.g(this.a, hp5Var.a) && n3l.g(this.b, hp5Var.b);
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Double.hashCode(this.a) * 31);
    }

    public final String toString() {
        return u.k("ElevationPoint(distance=", n3l.k(this.a), ", elevation=", n3l.k(this.b), ")");
    }
}
