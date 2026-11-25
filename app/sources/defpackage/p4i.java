package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p4i implements r4i {
    public final i1r a;
    public final bpy b;
    public final bpy c;

    public p4i(i1r i1rVar, bpy bpyVar, bpy bpyVar2) {
        i1rVar.getClass();
        this.a = i1rVar;
        this.b = bpyVar;
        this.c = bpyVar2;
    }

    @Override // defpackage.r4i
    public final i1r c() {
        return this.a;
    }

    @Override // defpackage.r4i
    public final cpy d() {
        return this.b;
    }

    @Override // defpackage.r4i
    public final cpy e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p4i)) {
            return false;
        }
        p4i p4iVar = (p4i) obj;
        return this.a == p4iVar.a && this.b.equals(p4iVar.b) && this.c.equals(p4iVar.c);
    }

    public final int hashCode() {
        return Integer.hashCode(this.c.a) + d6e.a(this.b.a, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "SavedAreasNullStateUpsell(premiumBadge=" + this.a + ", descriptionText=" + this.b + ", buttonText=" + this.c + ")";
    }
}
