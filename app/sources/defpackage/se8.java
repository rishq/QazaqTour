package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class se8 {
    public final vie a;
    public final vie b;
    public final vie c;
    public final vie d;

    public se8(vie vieVar, vie vieVar2, vie vieVar3, vie vieVar4) {
        this.a = vieVar;
        this.b = vieVar2;
        this.c = vieVar3;
        this.d = vieVar4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof se8)) {
            return false;
        }
        se8 se8Var = (se8) obj;
        return this.a.equals(se8Var.a) && this.b.equals(se8Var.b) && this.c.equals(se8Var.c) && this.d.equals(se8Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + jwo.a(this.c, jwo.a(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "DebugBoundingBox(topLeft=" + this.a + ", topRight=" + this.b + ", bottomLeft=" + this.c + ", bottomRight=" + this.d + ")";
    }
}
