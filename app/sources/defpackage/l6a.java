package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l6a implements p6a {
    public final n6a a;
    public final bpy b;
    public final bpy c;
    public final bpy d;

    public l6a(n6a n6aVar, bpy bpyVar, bpy bpyVar2, bpy bpyVar3) {
        this.a = n6aVar;
        this.b = bpyVar;
        this.c = bpyVar2;
        this.d = bpyVar3;
    }

    @Override // defpackage.p6a
    public final o6a a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l6a)) {
            return false;
        }
        l6a l6aVar = (l6a) obj;
        return this.a.equals(l6aVar.a) && this.b.equals(l6aVar.b) && this.c.equals(l6aVar.c) && this.d.equals(l6aVar.d);
    }

    public final int hashCode() {
        return d6e.a(this.d.a, d6e.a(this.c.a, d6e.a(this.b.a, this.a.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        return "Compact(style=" + this.a + ", title=" + this.b + ", subtitle=" + this.c + ", ctaButton=" + this.d + ", image=null)";
    }
}
