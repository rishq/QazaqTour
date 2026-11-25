package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class z270 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public z270(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final z270 a(Object obj) {
        return this.a.equals(obj) ? this : new z270(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b() {
        return this.b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z270)) {
            return false;
        }
        z270 z270Var = (z270) obj;
        return this.a.equals(z270Var.a) && this.b == z270Var.b && this.c == z270Var.c && this.d == z270Var.d && this.e == z270Var.e;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public z270(Object obj, long j) {
        this(obj, -1, -1, j, -1);
    }

    public z270(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }
}
