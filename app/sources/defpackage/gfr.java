package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gfr {
    public final bpy a;
    public final bpy b;
    public final bpy c;

    public gfr(bpy bpyVar, bpy bpyVar2, bpy bpyVar3) {
        this.a = bpyVar;
        this.b = bpyVar2;
        this.c = bpyVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gfr)) {
            return false;
        }
        gfr gfrVar = (gfr) obj;
        return this.a.equals(gfrVar.a) && this.b.equals(gfrVar.b) && this.c.equals(gfrVar.c);
    }

    public final int hashCode() {
        return Integer.hashCode(this.c.a) + d6e.a(this.b.a, Integer.hashCode(this.a.a) * 31, 31);
    }

    public final String toString() {
        return "DownloadStateTitles(notStarted=" + this.a + ", inProgress=" + this.b + ", downloaded=" + this.c + ")";
    }
}
