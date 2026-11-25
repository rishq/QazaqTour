package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bp6 {
    public final vv a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    static {
        new bp6(vv.ShortenRoute, -1, -1, -1, -1);
    }

    public bp6(vv vvVar, int i, int i2, int i3, int i4) {
        vvVar.getClass();
        this.a = vvVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public static bp6 a(bp6 bp6Var, int i) {
        vv vvVar = bp6Var.a;
        int i2 = bp6Var.b;
        int i3 = bp6Var.c;
        int i4 = bp6Var.d;
        vvVar.getClass();
        return new bp6(vvVar, i2, i3, i4, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bp6)) {
            return false;
        }
        bp6 bp6Var = (bp6) obj;
        return this.a == bp6Var.a && this.b == bp6Var.b && this.c == bp6Var.c && this.d == bp6Var.d && this.e == bp6Var.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + d6e.a(this.d, d6e.a(this.c, d6e.a(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        String strT = zi3.T(this.b);
        String strT2 = zi3.T(this.c);
        String strT3 = zi3.T(this.d);
        String strT4 = zi3.T(this.e);
        StringBuilder sb = new StringBuilder("CostingOption(type=");
        sb.append(this.a);
        sb.append(", default=");
        sb.append(strT);
        sb.append(", minimum=");
        rr4.B(sb, strT2, ", maximum=", strT3, ", current=");
        return u.p(sb, strT4, ")");
    }
}
