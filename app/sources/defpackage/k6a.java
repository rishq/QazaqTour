package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class k6a implements p6a {
    public final n6a a;
    public final bpy b;
    public final cpy c;
    public final cpy d;

    public k6a(n6a n6aVar, bpy bpyVar, cpy cpyVar, cpy cpyVar2) {
        this.a = n6aVar;
        this.b = bpyVar;
        this.c = cpyVar;
        this.d = cpyVar2;
    }

    @Override // defpackage.p6a
    public final o6a a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k6a)) {
            return false;
        }
        k6a k6aVar = (k6a) obj;
        return this.a.equals(k6aVar.a) && this.b.equals(k6aVar.b) && this.c.equals(k6aVar.c) && this.d.equals(k6aVar.d);
    }

    public final int hashCode() {
        return rr4.b(this.d, rr4.b(this.c, d6e.a(this.b.a, this.a.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        return "Standard(style=" + this.a + ", title=" + this.b + ", subtitle=" + this.c + ", ctaButton=" + this.d + ", image=null)";
    }
}
