package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class t50 {
    public final s50 a;
    public final s50 b;

    public t50(s50 s50Var, s50 s50Var2) {
        s50Var.getClass();
        this.a = s50Var;
        this.b = s50Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t50)) {
            return false;
        }
        t50 t50Var = (t50) obj;
        return this.a == t50Var.a && this.b == t50Var.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        s50 s50Var = this.b;
        return iHashCode + (s50Var == null ? 0 : s50Var.hashCode());
    }

    public final String toString() {
        return "SupportLevel(started=" + this.a + ", ended=" + this.b + ")";
    }
}
