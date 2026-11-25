package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qqx {
    public final cpy a;
    public final bpy b;

    public qqx(cpy cpyVar, bpy bpyVar) {
        this.a = cpyVar;
        this.b = bpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qqx)) {
            return false;
        }
        qqx qqxVar = (qqx) obj;
        return this.a.equals(qqxVar.a) && this.b.equals(qqxVar.b);
    }

    public final int hashCode() {
        return Integer.hashCode(this.b.a) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SummaryStatAmount(value=" + this.a + ", unit=" + this.b + ")";
    }
}
