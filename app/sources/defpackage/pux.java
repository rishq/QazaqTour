package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pux {
    public final float a;
    public final cpy b;

    public pux(float f, cpy cpyVar) {
        this.a = f;
        this.b = cpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pux)) {
            return false;
        }
        pux puxVar = (pux) obj;
        return Float.compare(this.a, puxVar.a) == 0 && this.b.equals(puxVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "SurfaceTypePercentage(value=" + this.a + ", string=" + this.b + ")";
    }
}
