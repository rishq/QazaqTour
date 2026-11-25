package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nji implements oji {
    public final g120 a;
    public final t60 b;

    public nji(g120 g120Var, t60 t60Var) {
        this.a = g120Var;
        this.b = t60Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nji)) {
            return false;
        }
        nji njiVar = (nji) obj;
        return this.a.equals(njiVar.a) && this.b.equals(njiVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TrailListItem(listItem=" + this.a + ", trail=" + this.b + ")";
    }
}
