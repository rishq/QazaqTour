package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ol10 {
    public final x8g a;
    public final bpy b;

    public ol10(x8g x8gVar, bpy bpyVar) {
        this.a = x8gVar;
        this.b = bpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ol10)) {
            return false;
        }
        ol10 ol10Var = (ol10) obj;
        return this.a.equals(ol10Var.a) && this.b.equals(ol10Var.b);
    }

    public final int hashCode() {
        return Integer.hashCode(this.b.a) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Item(icon=" + this.a + ", text=" + this.b + ")";
    }
}
