package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k03 implements n03 {
    public final mx10 a;
    public final int b;
    public final double c;

    public k03(mx10 mx10Var, int i, double d) {
        mx10Var.getClass();
        this.a = mx10Var;
        this.b = i;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k03)) {
            return false;
        }
        k03 k03Var = (k03) obj;
        return this.a == k03Var.a && this.b == k03Var.b && n3l.g(this.c, k03Var.c);
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + d6e.a(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        String strK = n3l.k(this.c);
        StringBuilder sb = new StringBuilder("Cue(direction=");
        sb.append(this.a);
        sb.append(", cueIndex=");
        sb.append(this.b);
        sb.append(", targetDistance=");
        return u.p(sb, strK, ")");
    }
}
