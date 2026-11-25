package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p6p {
    public final wqa a;
    public final int b;

    public p6p(wqa wqaVar, int i) {
        this.a = wqaVar;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p6p)) {
            return false;
        }
        p6p p6pVar = (p6p) obj;
        return this.a.equals(p6pVar.a) && this.b == p6pVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ParkBoundsWithViewCount(parkBounds=" + this.a + ", views=" + this.b + ")";
    }
}
