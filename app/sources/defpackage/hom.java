package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hom {
    public final int a;
    public final cpy b;
    public final ufx c;
    public final uoy d;
    public final cpy e;
    public final cpy f;
    public final uoy g;

    public hom(int i, cpy cpyVar, ufx ufxVar, uoy uoyVar, cpy cpyVar2, cpy cpyVar3, uoy uoyVar2) {
        this.a = i;
        this.b = cpyVar;
        this.c = ufxVar;
        this.d = uoyVar;
        this.e = cpyVar2;
        this.f = cpyVar3;
        this.g = uoyVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hom)) {
            return false;
        }
        hom homVar = (hom) obj;
        return this.a == homVar.a && this.b.equals(homVar.b) && this.c.equals(homVar.c) && this.d.equals(homVar.d) && this.e.equals(homVar.e) && this.f.equals(homVar.f) && this.g.equals(homVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + rr4.b(this.f, rr4.b(this.e, (this.d.hashCode() + h18.c(this.c, rr4.b(this.b, Integer.hashCode(this.a) * 31, 31), 31)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Segment(index=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", color=");
        sb.append(this.c);
        sb.append(", distance=");
        sb.append(this.d);
        sb.append(", elevationGain=");
        sh5.w(sb, this.e, ", elevationLoss=", this.f, ", startOffset=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }
}
