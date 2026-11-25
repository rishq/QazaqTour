package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xtq implements ztq {
    public final vie a;
    public final int b;

    public xtq(int i, vie vieVar) {
        this.a = vieVar;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xtq)) {
            return false;
        }
        xtq xtqVar = (xtq) obj;
        return this.a.equals(xtqVar.a) && this.b == xtqVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PolylineSegmentClicked(clickedCoordinate=" + this.a + ", polylineSegmentIndex=" + this.b + ")";
    }
}
