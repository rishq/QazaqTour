package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class q4i {
    public final boolean a;
    public final i1r b;
    public final bpy c;
    public final bpy d;
    public final bpy e;

    public q4i(boolean z, i1r i1rVar, bpy bpyVar, bpy bpyVar2, bpy bpyVar3) {
        i1rVar.getClass();
        this.a = z;
        this.b = i1rVar;
        this.c = bpyVar;
        this.d = bpyVar2;
        this.e = bpyVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q4i)) {
            return false;
        }
        q4i q4iVar = (q4i) obj;
        return this.a == q4iVar.a && this.b == q4iVar.b && this.c.equals(q4iVar.c) && this.d.equals(q4iVar.d) && this.e.equals(q4iVar.e);
    }

    public final int hashCode() {
        return Integer.hashCode(this.e.a) + d6e.a(this.d.a, d6e.a(this.c.a, (this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31, 31), 31);
    }

    public final String toString() {
        return "SavedMapDownloadsUpsellState(hasAccessToMapDownloads=" + this.a + ", premiumBadge=" + this.b + ", titleText=" + this.c + ", bodyText=" + this.d + ", buttonText=" + this.e + ")";
    }
}
