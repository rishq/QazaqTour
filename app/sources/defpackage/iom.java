package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class iom implements jom {
    public final cpy a;
    public final tfg b;
    public final eom c;
    public final boolean d;

    public iom(cpy cpyVar, tfg tfgVar, eom eomVar, boolean z) {
        eomVar.getClass();
        this.a = cpyVar;
        this.b = tfgVar;
        this.c = eomVar;
        this.d = z;
    }

    @Override // defpackage.jom
    public final boolean b() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iom)) {
            return false;
        }
        iom iomVar = (iom) obj;
        return this.a.equals(iomVar.a) && this.b.equals(iomVar.b) && this.c == iomVar.c && this.d == iomVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + fbu.b(this.a.hashCode() * 31, 31, this.b.b)) * 31);
    }

    public final String toString() {
        return "SegmentList(title=" + this.a + ", segments=" + this.b + ", expansion=" + this.c + ", showsStartOffset=" + this.d + ")";
    }

    @Override // defpackage.jom
    public final iom a() {
        return this;
    }
}
