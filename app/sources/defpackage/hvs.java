package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hvs implements ivs {
    public final bpy a;
    public final bpy b;
    public final bpy c;

    public hvs(bpy bpyVar, bpy bpyVar2, bpy bpyVar3) {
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
        if (!(obj instanceof hvs)) {
            return false;
        }
        hvs hvsVar = (hvs) obj;
        return this.a.equals(hvsVar.a) && this.b.equals(hvsVar.b) && this.c.equals(hvsVar.c);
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
        return "Ineligible(title=" + this.a + ", description=" + this.b + ", cta=" + this.c + ")";
    }
}
