package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gvs implements ivs {
    public final bpy a;
    public final bpy b;
    public final bpy c;

    public gvs(bpy bpyVar, bpy bpyVar2, bpy bpyVar3) {
        this.a = bpyVar;
        this.b = bpyVar2;
        this.c = bpyVar3;
    }

    @Override // defpackage.ivs
    public final cpy a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gvs)) {
            return false;
        }
        gvs gvsVar = (gvs) obj;
        return this.a.equals(gvsVar.a) && this.b.equals(gvsVar.b) && this.c.equals(gvsVar.c);
    }

    @Override // defpackage.ivs
    public final cpy getDescription() {
        return this.b;
    }

    @Override // defpackage.ivs
    public final cpy getTitle() {
        return this.a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c.a) + d6e.a(this.b.a, Integer.hashCode(this.a.a) * 31, 31);
    }

    public final String toString() {
        return "General(title=" + this.a + ", description=" + this.b + ", cta=" + this.c + ")";
    }
}
