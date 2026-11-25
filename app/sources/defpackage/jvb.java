package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jvb {
    public final kvb a;
    public final bpy b;
    public final x8g c;

    public jvb(kvb kvbVar, bpy bpyVar, x8g x8gVar) {
        kvbVar.getClass();
        this.a = kvbVar;
        this.b = bpyVar;
        this.c = x8gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jvb)) {
            return false;
        }
        jvb jvbVar = (jvb) obj;
        return this.a == jvbVar.a && this.b.equals(jvbVar.b) && this.c.equals(jvbVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + d6e.a(this.b.a, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "ExploreSortOption(id=" + this.a + ", label=" + this.b + ", icon=" + this.c + ")";
    }
}
