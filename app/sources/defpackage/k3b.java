package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class k3b implements l3b {
    public final bpy a;
    public final bpy b;

    public k3b(bpy bpyVar, bpy bpyVar2) {
        this.a = bpyVar;
        this.b = bpyVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k3b)) {
            return false;
        }
        k3b k3bVar = (k3b) obj;
        return this.a.equals(k3bVar.a) && this.b.equals(k3bVar.b);
    }

    public final int hashCode() {
        return Integer.hashCode(this.b.a) + d6e.a(this.a.a, Integer.hashCode(5) * 31, 31);
    }

    public final String toString() {
        return "Toggle(collapsedCount=5, expandText=" + this.a + ", collapseText=" + this.b + ")";
    }
}
