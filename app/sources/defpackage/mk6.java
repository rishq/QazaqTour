package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mk6 {
    public final tfg a;
    public final cpy b;

    public mk6(tfg tfgVar, cpy cpyVar) {
        this.a = tfgVar;
        this.b = cpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mk6)) {
            return false;
        }
        mk6 mk6Var = (mk6) obj;
        return this.a.equals(mk6Var.a) && this.b.equals(mk6Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.b.hashCode() * 31);
    }

    public final String toString() {
        return "SubMenuStackEntry(items=" + this.a + ", backLabel=" + this.b + ")";
    }
}
