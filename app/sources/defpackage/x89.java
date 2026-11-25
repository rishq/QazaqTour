package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x89 {
    public final w89 a;
    public final cpy b;
    public final v89 c;

    public x89(w89 w89Var, cpy cpyVar, v89 v89Var) {
        w89Var.getClass();
        this.a = w89Var;
        this.b = cpyVar;
        this.c = v89Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x89)) {
            return false;
        }
        x89 x89Var = (x89) obj;
        return this.a == x89Var.a && this.b.equals(x89Var.b) && this.c.equals(x89Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + rr4.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "DetailsStat(type=" + this.a + ", label=" + sh5.q("DetailsStatLabel(text=", this.b, ")") + ", value=" + this.c + ")";
    }
}
