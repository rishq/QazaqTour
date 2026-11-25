package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ksb implements msb {
    public final vie a;
    public final vie b;
    public final vie c;
    public final vie d;

    public ksb(vie vieVar, vie vieVar2, vie vieVar3, vie vieVar4) {
        this.a = vieVar;
        this.b = vieVar2;
        this.c = vieVar3;
        this.d = vieVar4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ksb)) {
            return false;
        }
        ksb ksbVar = (ksb) obj;
        return this.a.equals(ksbVar.a) && this.b.equals(ksbVar.b) && this.c.equals(ksbVar.c) && this.d.equals(ksbVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + jwo.a(this.c, jwo.a(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "GeoRect(topLeft=" + this.a + ", topRight=" + this.b + ", bottomRight=" + this.c + ", bottomLeft=" + this.d + ")";
    }
}
