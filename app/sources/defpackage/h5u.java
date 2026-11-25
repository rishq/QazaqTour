package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h5u implements i5u {
    public final int a;
    public final double b;

    public h5u(double d, int i) {
        this.a = i;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h5u)) {
            return false;
        }
        h5u h5uVar = (h5u) obj;
        return this.a == h5uVar.a && n3l.g(this.b, h5uVar.b);
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "UpdateSuggestedSplitCount(segmentCount=" + this.a + ", totalDistance=" + n3l.k(this.b) + ")";
    }
}
