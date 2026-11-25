package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fom implements jom {
    public final hom a;
    public final edv b;
    public final iom c;

    public fom(hom homVar, edv edvVar, iom iomVar) {
        this.a = homVar;
        this.b = edvVar;
        this.c = iomVar;
    }

    @Override // defpackage.jom
    public final iom a() {
        return this.c;
    }

    @Override // defpackage.jom
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fom)) {
            return false;
        }
        fom fomVar = (fom) obj;
        return this.a.equals(fomVar.a) && this.b.equals(fomVar.b) && this.c.equals(fomVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "FocusedSegment(segment=" + this.a + ", selector=" + this.b + ", list=" + this.c + ")";
    }
}
