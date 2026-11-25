package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p6f {
    public final vok a;
    public final tfg b;
    public final c3a c;

    public p6f(vok vokVar, tfg tfgVar, c3a c3aVar) {
        vokVar.getClass();
        this.a = vokVar;
        this.b = tfgVar;
        this.c = c3aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p6f)) {
            return false;
        }
        p6f p6fVar = (p6f) obj;
        return this.a == p6fVar.a && this.b.equals(p6fVar.b) && this.c.equals(p6fVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.b(this.a.hashCode() * 31, 31, this.b.b);
    }

    public final String toString() {
        return "ElevationGraph(measurementSystem=" + this.a + ", elevationPoints=" + this.b + ", elevationSections=" + this.c + ")";
    }
}
