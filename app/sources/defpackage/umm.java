package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class umm {
    public final float a;
    public final double b;
    public final double c;

    public umm(float f, double d, double d2) {
        this.a = f;
        this.b = d;
        this.c = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof umm)) {
            return false;
        }
        umm ummVar = (umm) obj;
        return Float.compare(this.a, ummVar.a) == 0 && n3l.g(this.b, ummVar.b) && n3l.g(this.c, ummVar.c);
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + jg3.a(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        String strK = n3l.k(this.b);
        String strK2 = n3l.k(this.c);
        StringBuilder sb = new StringBuilder("Endpoint(percentAlongTrail=");
        sb.append(this.a);
        sb.append(", distanceAlongTrail=");
        sb.append(strK);
        sb.append(", gainFromStart=");
        return u.p(sb, strK2, ")");
    }
}
