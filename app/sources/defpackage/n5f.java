package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n5f {
    public final bpy a;
    public final tfg b;
    public final x5f c;

    public n5f(bpy bpyVar, tfg tfgVar, x5f x5fVar) {
        x5fVar.getClass();
        this.a = bpyVar;
        this.b = tfgVar;
        this.c = x5fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n5f)) {
            return false;
        }
        n5f n5fVar = (n5f) obj;
        return this.a.equals(n5fVar.a) && this.b.equals(n5fVar.b) && this.c == n5fVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.b(Integer.hashCode(this.a.a) * 31, 31, this.b.b);
    }

    public final String toString() {
        return "Tab(title=" + this.a + ", sections=" + this.b + ", kind=" + this.c + ")";
    }
}
