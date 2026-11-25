package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class v5a {
    public final bpy a;
    public final uoy b;
    public final bpy c;

    public v5a(bpy bpyVar, uoy uoyVar, bpy bpyVar2) {
        this.a = bpyVar;
        this.b = uoyVar;
        this.c = bpyVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v5a)) {
            return false;
        }
        v5a v5aVar = (v5a) obj;
        return this.a.equals(v5aVar.a) && this.b.equals(v5aVar.b) && this.c.equals(v5aVar.c);
    }

    public final int hashCode() {
        return Integer.hashCode(this.c.a) + ((this.b.hashCode() + (Integer.hashCode(this.a.a) * 31)) * 31);
    }

    public final String toString() {
        return "Informative(title=" + this.a + ", description=" + this.b + ", buttonText=" + this.c + ")";
    }
}
