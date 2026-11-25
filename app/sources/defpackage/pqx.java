package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pqx {
    public final cpy a;
    public final bpy b;
    public final bpy c;

    public pqx(bpy bpyVar, bpy bpyVar2, cpy cpyVar) {
        this.a = cpyVar;
        this.b = bpyVar;
        this.c = bpyVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pqx)) {
            return false;
        }
        pqx pqxVar = (pqx) obj;
        return this.a.equals(pqxVar.a) && this.b.equals(pqxVar.b) && this.c.equals(pqxVar.c);
    }

    public final int hashCode() {
        return Integer.hashCode(this.c.a) + d6e.a(this.b.a, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "SummaryStat(value=" + this.a + ", unit=" + this.b + ", label=" + this.c + ")";
    }
}
