package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uj7 {
    public final bpy a;
    public final st7 b;
    public final cpy c;

    public uj7(bpy bpyVar, st7 st7Var, cpy cpyVar) {
        this.a = bpyVar;
        this.b = st7Var;
        this.c = cpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uj7)) {
            return false;
        }
        uj7 uj7Var = (uj7) obj;
        return this.a.equals(uj7Var.a) && this.b.equals(uj7Var.b) && this.c.equals(uj7Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Integer.hashCode(this.a.a) * 31)) * 31);
    }

    public final String toString() {
        return "CustomRouteEditorStatsData(label=" + this.a + ", value=" + this.b + ", valueLabel=" + this.c + ")";
    }
}
