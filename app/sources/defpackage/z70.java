package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z70 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public z70(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z70)) {
            return false;
        }
        z70 z70Var = (z70) obj;
        return this.a == z70Var.a && this.b == z70Var.b && this.c == z70Var.c && this.d == z70Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + d6e.a(this.c, d6e.a(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        String strB = l60.b(this.a);
        String strB2 = l60.b(this.b);
        return rr4.r(rr4.w("TrailAspectCounts(reviewCount=", strB, ", photoCount=", strB2, ", trackCount="), l60.b(this.c), ", completedCount=", l60.b(this.d), ")");
    }

    public /* synthetic */ z70(int i, int i2) {
        this(i, i2, 0, 0);
    }
}
