package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a1a implements x3f {
    public final float a;
    public final float b;

    public a1a(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    @Override // defpackage.x3f
    public final float b() {
        return this.a;
    }

    @Override // defpackage.x3f
    public final float c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1a)) {
            return false;
        }
        a1a a1aVar = (a1a) obj;
        return Float.compare(this.a, a1aVar.a) == 0 && Float.compare(this.b, a1aVar.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ElevationGraphPoint(x=" + this.a + ", y=" + this.b + ")";
    }
}
