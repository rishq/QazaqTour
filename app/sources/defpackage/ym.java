package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ym {
    public final bn a;
    public final eq00 b;

    public ym(bn bnVar, eq00 eq00Var) {
        bnVar.getClass();
        eq00Var.getClass();
        this.a = bnVar;
        this.b = eq00Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ym)) {
            return false;
        }
        ym ymVar = (ym) obj;
        return this.a == ymVar.a && this.b == ymVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ActivityTransitionEvent(activity=" + this.a + ", transition=" + this.b + ")";
    }
}
