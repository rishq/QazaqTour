package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r40 {
    public final double a;

    public final boolean equals(Object obj) {
        if (obj instanceof r40) {
            return n3l.g(this.a, ((r40) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Double.hashCode(this.a);
    }

    public final String toString() {
        return d6e.B("DistanceTotal(value=", n3l.k(this.a), ")");
    }
}
