package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y2u {
    public final int a;
    public final tfg b;
    public final ouq c;
    public final boolean d;

    public y2u(int i, tfg tfgVar, ouq ouqVar, boolean z) {
        ouqVar.getClass();
        this.a = i;
        this.b = tfgVar;
        this.c = ouqVar;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y2u)) {
            return false;
        }
        y2u y2uVar = (y2u) obj;
        return this.a == y2uVar.a && this.b.equals(y2uVar.b) && this.c == y2uVar.c && this.d == y2uVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + fbu.b(Integer.hashCode(this.a) * 31, 31, this.b.b)) * 31);
    }

    public final String toString() {
        return "RoutePolylineData(segmentIndex=" + this.a + ", polylines=" + this.b + ", polylineVariant=" + this.c + ", selected=" + this.d + ")";
    }
}
