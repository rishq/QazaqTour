package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nhy {
    public final int a;
    public final int b;
    public final edk c;
    public final rie d;

    public nhy(int i, int i2) {
        edk edkVar = edk.Large;
        edkVar.getClass();
        this.a = i;
        this.b = i2;
        this.c = edkVar;
        double dPow = Math.pow(2.0d, 12.0d);
        double d = ((((double) i) / dPow) * 360.0d) - 180.0d;
        double degrees = Math.toDegrees(Math.atan(Math.sinh((1.0d - (((double) (i2 * 2)) / dPow)) * 3.141592653589793d)));
        double d2 = ((((double) (i + 1)) / dPow) * 360.0d) - 180.0d;
        double degrees2 = Math.toDegrees(Math.atan(Math.sinh((1.0d - (((double) ((i2 + 1) * 2)) / dPow)) * 3.141592653589793d)));
        this.d = new rie(new vie(degrees, d, (n3l) null), new vie(degrees, d2, (n3l) null), new vie(degrees2, d, (n3l) null), new vie(degrees2, d2, (n3l) null));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nhy)) {
            return false;
        }
        nhy nhyVar = (nhy) obj;
        return this.a == nhyVar.a && this.b == nhyVar.b && this.c == nhyVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + d6e.a(12, d6e.a(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("TerrainTileCoordinates(x=", chj.W(this.a), ", y=", chj.W(this.b), ", zoom=TileZoomLevel(value=12), sizePx=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
