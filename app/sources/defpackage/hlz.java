package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hlz {
    public final ilz a;
    public final bpy b;
    public final glz c;

    public hlz(ilz ilzVar, bpy bpyVar, glz glzVar) {
        this.a = ilzVar;
        this.b = bpyVar;
        this.c = glzVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hlz)) {
            return false;
        }
        hlz hlzVar = (hlz) obj;
        return this.a == hlzVar.a && this.b.equals(hlzVar.b) && this.c.equals(hlzVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + d6e.a(this.b.a, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "AlertTag(type=" + this.a + ", title=" + this.b + ", subtitle=" + this.c + ")";
    }
}
