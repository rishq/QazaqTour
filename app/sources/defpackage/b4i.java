package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b4i {
    public final i1r a;
    public final bpy b;
    public final bpy c;
    public final bpy d;
    public final bpy e;

    public b4i(i1r i1rVar, bpy bpyVar, bpy bpyVar2, bpy bpyVar3, bpy bpyVar4) {
        i1rVar.getClass();
        this.a = i1rVar;
        this.b = bpyVar;
        this.c = bpyVar2;
        this.d = bpyVar3;
        this.e = bpyVar4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b4i)) {
            return false;
        }
        b4i b4iVar = (b4i) obj;
        return this.a == b4iVar.a && this.b.equals(b4iVar.b) && this.c.equals(b4iVar.c) && this.d.equals(b4iVar.d) && this.e.equals(b4iVar.e);
    }

    public final int hashCode() {
        return Integer.hashCode(this.e.a) + ((dx8.s.hashCode() + d6e.a(this.d.a, d6e.a(this.c.a, d6e.a(this.b.a, this.a.hashCode() * 31, 31), 31), 31)) * 31);
    }

    public final String toString() {
        return "CustomRouteEditorBottomSheet(premiumBadge=" + this.a + ", titleText=" + this.b + ", bodyText=" + this.c + ", primaryButtonText=" + this.d + ", primaryButtonIcon=" + dx8.s + ", secondaryButtonText=" + this.e + ")";
    }
}
