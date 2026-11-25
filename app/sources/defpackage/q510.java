package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class q510 {
    public final ioy a;
    public final ioy b;
    public final ioy c;
    public final ioy d;
    public final ioy e;
    public final ioy f;
    public final ioy g;
    public final ioy h;
    public final ioy i;
    public final ioy j;
    public final ioy k;
    public final ioy l;
    public final ioy m;

    public q510(gqd gqdVar, ioy ioyVar, ioy ioyVar2, ioy ioyVar3, ioy ioyVar4, ioy ioyVar5, ioy ioyVar6, ioy ioyVar7, ioy ioyVar8, ioy ioyVar9, ioy ioyVar10, ioy ioyVar11, ioy ioyVar12, ioy ioyVar13) {
        ioy ioyVarA = r510.a(ioyVar, gqdVar);
        ioy ioyVarA2 = r510.a(ioyVar2, gqdVar);
        ioy ioyVarA3 = r510.a(ioyVar3, gqdVar);
        ioy ioyVarA4 = r510.a(ioyVar4, gqdVar);
        ioy ioyVarA5 = r510.a(ioyVar5, gqdVar);
        ioy ioyVarA6 = r510.a(ioyVar6, gqdVar);
        ioy ioyVarA7 = r510.a(ioyVar7, gqdVar);
        ioy ioyVarA8 = r510.a(ioyVar8, gqdVar);
        ioy ioyVarA9 = r510.a(ioyVar9, gqdVar);
        ioy ioyVarA10 = r510.a(ioyVar10, gqdVar);
        ioy ioyVarA11 = r510.a(ioyVar11, gqdVar);
        ioy ioyVarA12 = r510.a(ioyVar12, gqdVar);
        ioy ioyVarA13 = r510.a(ioyVar13, gqdVar);
        this.a = ioyVarA;
        this.b = ioyVarA2;
        this.c = ioyVarA3;
        this.d = ioyVarA4;
        this.e = ioyVarA5;
        this.f = ioyVarA6;
        this.g = ioyVarA7;
        this.h = ioyVarA8;
        this.i = ioyVarA9;
        this.j = ioyVarA10;
        this.k = ioyVarA11;
        this.l = ioyVarA12;
        this.m = ioyVarA13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q510)) {
            return false;
        }
        q510 q510Var = (q510) obj;
        return this.a.equals(q510Var.a) && this.b.equals(q510Var.b) && this.c.equals(q510Var.c) && this.d.equals(q510Var.d) && this.e.equals(q510Var.e) && this.f.equals(q510Var.f) && this.g.equals(q510Var.g) && this.h.equals(q510Var.h) && this.i.equals(q510Var.i) && this.j.equals(q510Var.j) && this.k.equals(q510Var.k) && this.l.equals(q510Var.l) && this.m.equals(q510Var.m);
    }

    public final int hashCode() {
        return this.m.hashCode() + jwo.b(this.l, jwo.b(this.k, jwo.b(this.j, jwo.b(this.i, jwo.b(this.h, jwo.b(this.g, jwo.b(this.f, jwo.b(this.e, jwo.b(this.d, jwo.b(this.c, jwo.b(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "Typography(h1=" + this.a + ", h2=" + this.b + ", h3=" + this.c + ", h4=" + this.d + ", h5=" + this.e + ", h6=" + this.f + ", subtitle1=" + this.g + ", subtitle2=" + this.h + ", body1=" + this.i + ", body2=" + this.j + ", button=" + this.k + ", caption=" + this.l + ", overline=" + this.m + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
