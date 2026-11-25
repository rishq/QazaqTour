package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ma10 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public ma10(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ma10)) {
            return false;
        }
        ma10 ma10Var = (ma10) obj;
        return this.a == ma10Var.a && this.b == ma10Var.b && this.c == ma10Var.c && this.d == ma10Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + d6e.a(this.c, d6e.a(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return rr4.g(this.c, this.d, ", logoRes=", ")", d6e.s(this.a, this.b, "UnconnectedResources(titleRes=", ", descriptionRes=", ", connectCtaRes="));
    }
}
