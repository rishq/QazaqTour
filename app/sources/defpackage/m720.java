package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class m720 {
    public final int a;
    public final double b;
    public final int c;
    public final double d;
    public final double e;
    public final double f;
    public final double g;
    public final int h;
    public final int i;
    public final String j;

    public m720(int i, double d, int i2, double d2, double d3, double d4, double d5, int i3, int i4, String str) {
        this.a = i;
        this.b = d;
        this.c = i2;
        this.d = d2;
        this.e = d3;
        this.f = d4;
        this.g = d5;
        this.h = i3;
        this.i = i4;
        this.j = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m720)) {
            return false;
        }
        m720 m720Var = (m720) obj;
        return this.a == m720Var.a && n3l.g(this.b, m720Var.b) && this.c == m720Var.c && n3l.g(this.d, m720Var.d) && n3l.g(this.e, m720Var.e) && Double.compare(this.f, m720Var.f) == 0 && Double.compare(this.g, m720Var.g) == 0 && this.h == m720Var.h && this.i == m720Var.i && this.j.equals(m720Var.j);
    }

    public final int hashCode() {
        return this.j.hashCode() + d6e.a(this.i, d6e.a(this.h, jg3.a(this.g, jg3.a(this.f, jg3.a(this.e, jg3.a(this.d, d6e.a(this.c, jg3.a(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        String strK = n3l.k(this.b);
        String strK2 = n3l.k(this.d);
        String strK3 = n3l.k(this.e);
        StringBuilder sbM = yjx.m(this.a, "SummaryStats(calories=", ", distanceTotal=", strK, ", duration=");
        jwo.n(this.c, ", elevationGain=", strK2, ", elevationLoss=", sbM);
        sbM.append(strK3);
        sbM.append(", paceAverage=");
        sbM.append(this.f);
        jg3.o(sbM, ", speedAverage=", this.g, ", timeMoving=");
        h18.o(this.h, this.i, ", timeTotal=", ", updatedAt=", sbM);
        return u.p(sbM, this.j, ")");
    }
}
