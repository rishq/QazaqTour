package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pc40 {
    public final String a;
    public final double b;
    public final double c;
    public final double d;
    public final int e;

    public pc40(double d, double d2, double d3, int i, String str) {
        this.a = str;
        this.c = d;
        this.b = d2;
        this.d = d3;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pc40)) {
            return false;
        }
        pc40 pc40Var = (pc40) obj;
        return al6.o0(this.a, pc40Var.a) && this.b == pc40Var.b && this.c == pc40Var.c && this.e == pc40Var.e && Double.compare(this.d, pc40Var.d) == 0;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Double.valueOf(this.b), Double.valueOf(this.c), Double.valueOf(this.d), Integer.valueOf(this.e)});
    }

    public final String toString() {
        unm unmVar = new unm(this);
        unmVar.b(this.a, "name");
        unmVar.b(Double.valueOf(this.c), "minBound");
        unmVar.b(Double.valueOf(this.b), "maxBound");
        unmVar.b(Double.valueOf(this.d), "percent");
        unmVar.b(Integer.valueOf(this.e), "count");
        return unmVar.toString();
    }
}
