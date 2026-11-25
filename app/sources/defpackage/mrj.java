package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class mrj {
    public static final lrj Companion = new lrj();
    public final double a;
    public final double b;
    public final double c;
    public final double d;
    public final double e;

    public /* synthetic */ mrj(int i, double d, double d2, double d3, double d4, double d5) {
        if (31 != (i & 31)) {
            waj.j0(i, 31, krj.a.getDescriptor());
            throw null;
        }
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = d5;
    }

    public final double a() {
        return this.d;
    }

    public final double b() {
        return this.a;
    }

    public final double c() {
        return this.b;
    }

    public final double d() {
        return this.e;
    }

    public final double e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mrj)) {
            return false;
        }
        mrj mrjVar = (mrj) obj;
        return Double.compare(this.a, mrjVar.a) == 0 && Double.compare(this.b, mrjVar.b) == 0 && Double.compare(this.c, mrjVar.c) == 0 && Double.compare(this.d, mrjVar.d) == 0 && Double.compare(this.e, mrjVar.e) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.e) + jg3.a(this.d, jg3.a(this.c, jg3.a(this.b, Double.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = rr4.t("CameraStateData(latitude=", this.a, ", longitude=");
        sbT.append(this.b);
        jg3.o(sbT, ", zoom=", this.c, ", bearing=");
        sbT.append(this.d);
        return coi.l(sbT, ", pitch=", this.e, ")");
    }

    public mrj(double d, double d2, double d3, double d4) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = 0.0d;
        this.e = d4;
    }
}
