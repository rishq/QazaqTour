package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class g36 {
    public final qyi a;
    public final uz5 b;

    public g36(qyi qyiVar, uz5 uz5Var) {
        this.a = qyiVar;
        this.b = uz5Var;
    }

    public final uz5 a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g36)) {
            return false;
        }
        g36 g36Var = (g36) obj;
        return this.a.equals(g36Var.a) && this.b.equals(g36Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ConnectionUpdateDetails(connectModel=" + this.a + ", connection=" + this.b + ")";
    }
}
