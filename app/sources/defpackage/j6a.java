package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j6a implements p6a {
    public final n6a a;
    public final bpy b;

    public j6a(n6a n6aVar, bpy bpyVar) {
        this.a = n6aVar;
        this.b = bpyVar;
    }

    @Override // defpackage.p6a
    public final o6a a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j6a)) {
            return false;
        }
        j6a j6aVar = (j6a) obj;
        return this.a.equals(j6aVar.a) && this.b.equals(j6aVar.b);
    }

    public final int hashCode() {
        return d6e.a(this.b.a, this.a.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "GlobalBanner(style=" + this.a + ", title=" + this.b + ", image=null)";
    }
}
