package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class idv {
    public final int a;
    public final cpy b;
    public final ufx c;

    public idv(int i, cpy cpyVar, ufx ufxVar) {
        this.a = i;
        this.b = cpyVar;
        this.c = ufxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof idv)) {
            return false;
        }
        idv idvVar = (idv) obj;
        return this.a == idvVar.a && this.b.equals(idvVar.b) && this.c.equals(idvVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + rr4.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "SegmentViewState(index=" + this.a + ", name=" + this.b + ", color=" + this.c + ")";
    }
}
