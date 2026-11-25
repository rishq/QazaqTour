package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hf00 {
    public final pf00 a;
    public final qf00 b;

    public hf00(pf00 pf00Var, qf00 qf00Var) {
        this.a = pf00Var;
        this.b = qf00Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hf00)) {
            return false;
        }
        hf00 hf00Var = (hf00) obj;
        return this.a.equals(hf00Var.a) && this.b.equals(hf00Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomRouteResource(default=" + this.a + ", selected=" + this.b + ")";
    }
}
