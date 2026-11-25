package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s87 implements v87 {
    public final apy a;
    public final apy b;
    public final bpy c;
    public final boolean d;

    public s87(apy apyVar, apy apyVar2, bpy bpyVar, boolean z) {
        this.a = apyVar;
        this.b = apyVar2;
        this.c = bpyVar;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s87)) {
            return false;
        }
        s87 s87Var = (s87) obj;
        return this.a.equals(s87Var.a) && this.b.equals(s87Var.b) && this.c.equals(s87Var.c) && this.d == s87Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + d6e.a(this.c.a, cy3.b(this.a.a.hashCode() * 31, 31, this.b.a), 31);
    }

    public final String toString() {
        return "Title(routeName=" + this.a + ", location=" + this.b + ", editRouteText=" + this.c + ", shouldShowOverflowMenuButton=" + this.d + ")";
    }
}
