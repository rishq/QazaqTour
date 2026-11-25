package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bph {
    public final byte a;
    public final String b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final lo9 g;

    /* JADX WARN: Multi-variable type inference failed */
    public bph(int i, String str, float f, float f2, float f3, float f4, lo9 lo9Var) {
        lo9Var.getClass();
        this.a = i;
        this.b = str;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = lo9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bph)) {
            return false;
        }
        bph bphVar = (bph) obj;
        return this.a == bphVar.a && this.b.equals(bphVar.b) && Float.compare(this.c, bphVar.c) == 0 && Float.compare(this.d, bphVar.d) == 0 && Float.compare(this.e, bphVar.e) == 0 && Float.compare(this.f, bphVar.f) == 0 && this.g == bphVar.g;
    }

    public final int hashCode() {
        return ((this.g.hashCode() + h18.b(h18.b(h18.b(h18.b(fbu.a(Integer.hashCode(this.a) * 31, 31, this.b), this.c, 31), this.d, 31), this.e, 31), this.f, 31)) * 31) + 1448620580;
    }

    public final String toString() {
        StringBuilder sbM = yjx.m(this.a, "LandmarkLensDownloadData(areaId=", ", name=", this.b, ", northEastLatitude=");
        sbM.append(this.c);
        sbM.append(", northEastLongitude=");
        sbM.append(this.d);
        sbM.append(", southWestLatitude=");
        sbM.append(this.e);
        sbM.append(", southWestLongitude=");
        sbM.append(this.f);
        sbM.append(", trigger=");
        sbM.append(this.g);
        sbM.append(", areaSize=100 MB)");
        return sbM.toString();
    }
}
