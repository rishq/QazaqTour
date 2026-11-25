package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lji implements oji {
    public final g120 a;
    public final b40 b;

    public lji(g120 g120Var, b40 b40Var) {
        this.a = g120Var;
        this.b = b40Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lji)) {
            return false;
        }
        lji ljiVar = (lji) obj;
        return this.a.equals(ljiVar.a) && this.b.equals(ljiVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MapListItem(listItem=" + this.a + ", map=" + this.b + ")";
    }
}
