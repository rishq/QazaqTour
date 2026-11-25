package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b1a {
    public final tfg a;
    public final zb30 b;
    public final tfg c;
    public final tfg d;

    public b1a(tfg tfgVar, zb30 zb30Var, tfg tfgVar2, tfg tfgVar3) {
        this.a = tfgVar;
        this.b = zb30Var;
        this.c = tfgVar2;
        this.d = tfgVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1a)) {
            return false;
        }
        b1a b1aVar = (b1a) obj;
        return this.a.equals(b1aVar.a) && this.b.equals(b1aVar.b) && this.c.equals(b1aVar.c) && this.d.equals(b1aVar.d);
    }

    public final int hashCode() {
        return this.d.b.hashCode() + fbu.b((this.b.hashCode() + (this.a.b.hashCode() * 31)) * 31, 31, this.c.b);
    }

    public final String toString() {
        return "ElevationGraphOverlayViewState(points=" + this.a + ", yAxisRange=" + this.b + ", xAxisLabels=" + this.c + ", stats=" + this.d + ")";
    }
}
