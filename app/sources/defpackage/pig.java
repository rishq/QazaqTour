package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pig {
    public final int a;
    public final double b;
    public final double c;
    public final double d;

    public pig(double d, double d2, double d3, int i) {
        this.a = i;
        this.b = d;
        this.c = d2;
        this.d = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pig)) {
            return false;
        }
        pig pigVar = (pig) obj;
        return this.a == pigVar.a && Double.compare(this.b, pigVar.b) == 0 && Double.compare(this.c, pigVar.c) == 0 && Double.compare(this.d, pigVar.d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.d) + jg3.a(this.c, jg3.a(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IndexedLocation(index=");
        sb.append(this.a);
        sb.append(", latitude=");
        sb.append(this.b);
        jg3.o(sb, ", longitude=", this.c, ", elevation=");
        return d6e.f(this.d, ")", sb);
    }
}
