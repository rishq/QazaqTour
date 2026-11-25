package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class aci {
    public final zbi a;
    public final zbi b;

    static {
        zbi zbiVar = zbi.c;
        new aci(zbiVar, zbiVar);
    }

    public aci(zbi zbiVar, zbi zbiVar2) {
        this.a = zbiVar;
        this.b = zbiVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aci)) {
            return false;
        }
        aci aciVar = (aci) obj;
        return this.a.equals(aciVar.a) && this.b.equals(aciVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "LineSegment(start=" + this.a + ", end=" + this.b + ")";
    }
}
