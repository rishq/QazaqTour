package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l5t {
    public final bpy a;
    public final bpy b;
    public final tfg c = isg.c0(q5t.getEntries());

    public l5t(bpy bpyVar, bpy bpyVar2) {
        this.a = bpyVar;
        this.b = bpyVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l5t)) {
            return false;
        }
        l5t l5tVar = (l5t) obj;
        return this.a.equals(l5tVar.a) && this.b.equals(l5tVar.b);
    }

    public final int hashCode() {
        return Integer.hashCode(this.b.a) + (Integer.hashCode(this.a.a) * 31);
    }

    public final String toString() {
        return "ReportIssueResource(title=" + this.a + ", placeholder=" + this.b + ")";
    }
}
