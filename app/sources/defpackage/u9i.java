package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u9i {
    public final id20 a;
    public final id20 b;

    public u9i(id20 id20Var, id20 id20Var2) {
        this.a = id20Var;
        this.b = id20Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u9i)) {
            return false;
        }
        u9i u9iVar = (u9i) obj;
        return this.a.equals(u9iVar.a) && this.b.equals(u9iVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "LineDefinition(slope=" + this.a + ", intercept=" + this.b + ")";
    }
}
