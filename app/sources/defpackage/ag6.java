package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ag6 extends cg6 {
    public final li6 b;
    public final boolean c;

    public ag6(li6 li6Var, boolean z) {
        super(li6Var.a().c().a());
        this.b = li6Var;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ag6)) {
            return false;
        }
        ag6 ag6Var = (ag6) obj;
        return this.b.equals(ag6Var.b) && this.c == ag6Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "Item(uiModelWrapper=" + this.b + ", isInDownloadsList=" + this.c + ")";
    }
}
