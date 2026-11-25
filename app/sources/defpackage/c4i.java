package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class c4i {
    public final boolean a;
    public final bpy b;
    public final bpy c;

    public c4i(bpy bpyVar, bpy bpyVar2, boolean z) {
        this.a = z;
        this.b = bpyVar;
        this.c = bpyVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c4i)) {
            return false;
        }
        c4i c4iVar = (c4i) obj;
        return this.a == c4iVar.a && this.b.equals(c4iVar.b) && this.c.equals(c4iVar.c);
    }

    public final int hashCode() {
        return Integer.hashCode(this.c.a) + d6e.a(this.b.a, Boolean.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "ExploreNullStateUpsell(hasAccessToMapDownloads=" + this.a + ", descriptionText=" + this.b + ", buttonText=" + this.c + ")";
    }
}
