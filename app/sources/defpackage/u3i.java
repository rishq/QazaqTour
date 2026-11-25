package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class u3i implements v3i {
    public final qc5 a;
    public final dn10 b;

    public u3i(qc5 qc5Var, dn10 dn10Var) {
        this.a = qc5Var;
        this.b = dn10Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u3i)) {
            return false;
        }
        u3i u3iVar = (u3i) obj;
        return this.a.equals(u3iVar.a) && this.b.equals(u3iVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Visible(viewState=" + this.a + ", payload=" + this.b + ")";
    }
}
