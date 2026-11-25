package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tux {
    public final vux a;
    public final float b;
    public final n3l c;

    public tux(vux vuxVar, float f, n3l n3lVar) {
        this.a = vuxVar;
        this.b = f;
        this.c = n3lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tux)) {
            return false;
        }
        tux tuxVar = (tux) obj;
        return this.a.equals(tuxVar.a) && Float.compare(this.b, tuxVar.b) == 0 && this.c.equals(tuxVar.c);
    }

    public final int hashCode() {
        return Double.hashCode(this.c.a) + h18.b(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        return "Aggregation(surfaceType=" + this.a + ", percentOfSurface=" + this.b + ", totalLength=" + this.c + ")";
    }
}
