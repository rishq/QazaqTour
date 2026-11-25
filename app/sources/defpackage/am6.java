package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class am6 {
    public final int a;
    public final int b;

    public am6(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof am6)) {
            return false;
        }
        am6 am6Var = (am6) obj;
        return this.a == am6Var.a && this.b == am6Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + d6e.a(0, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return fbu.e(this.a, this.b, "Coordinates(x=", ", y=0, width=", ")");
    }
}
