package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j60 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public j60(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j60)) {
            return false;
        }
        j60 j60Var = (j60) obj;
        return this.a == j60Var.a && this.b == j60Var.b && this.c == j60Var.c && this.d == j60Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + d6e.a(this.c, d6e.a(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        String strB = l60.b(this.a);
        String strB2 = l60.b(this.b);
        return rr4.r(rr4.w("AspectCounts(photo=", strB, ", review=", strB2, ", track="), l60.b(this.c), ", trail=", l60.b(this.d), ")");
    }

    public /* synthetic */ j60() {
        this(0, 0, 0, 0);
    }
}
