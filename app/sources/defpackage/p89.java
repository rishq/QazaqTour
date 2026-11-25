package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p89 extends iym {
    public final int o;
    public final boolean p;
    public final boolean q;
    public final x8g r;
    public final e9g s;

    public p89(int i, x8g x8gVar, e9g e9gVar, boolean z, boolean z2) {
        this.o = i;
        this.p = z;
        this.q = z2;
        this.r = x8gVar;
        this.s = e9gVar;
    }

    @Override // defpackage.iym
    public final int A() {
        return this.o;
    }

    @Override // defpackage.iym
    public final boolean H() {
        return this.p;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p89)) {
            return false;
        }
        p89 p89Var = (p89) obj;
        return this.o == p89Var.o && this.p == p89Var.p && this.q == p89Var.q && this.r.equals(p89Var.r) && this.s.equals(p89Var.s);
    }

    public final int hashCode() {
        return this.s.hashCode() + ((this.r.hashCode() + jg3.b(jg3.b(Integer.hashCode(this.o) * 31, 31, this.p), 31, this.q)) * 31);
    }

    public final String toString() {
        return "Normal(label=" + this.o + ", isPrimary=" + this.p + ", isEnabled=" + this.q + ", iconSource=" + this.r + ", iconStyle=" + this.s + ")";
    }

    @Override // defpackage.iym
    public final x8g v() {
        return this.r;
    }

    @Override // defpackage.iym
    public final e9g w() {
        return this.s;
    }
}
