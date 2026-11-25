package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class u7k {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public u7k(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static u7k a(u7k u7kVar, int i, int i2, int i3) {
        int i4 = u7kVar.a;
        if ((i3 & 2) != 0) {
            i = u7kVar.b;
        }
        int i5 = u7kVar.c;
        if ((i3 & 8) != 0) {
            i2 = u7kVar.d;
        }
        u7kVar.getClass();
        return new u7k(i4, i, i5, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u7k)) {
            return false;
        }
        u7k u7kVar = (u7k) obj;
        return this.a == u7kVar.a && this.b == u7kVar.b && this.c == u7kVar.c && this.d == u7kVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + d6e.a(this.c, d6e.a(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return rr4.g(this.c, this.d, ", bottom=", ")", d6e.s(this.a, this.b, "MapPadding(left=", ", top=", ", right="));
    }
}
