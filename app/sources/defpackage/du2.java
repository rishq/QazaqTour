package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class du2 {
    public final dr4 a;
    public final ou2 b;

    public du2(dr4 dr4Var, ou2 ou2Var) {
        this.a = dr4Var;
        if (ou2Var != null) {
            this.b = ou2Var;
        } else {
            k530.j("Null resource");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof du2)) {
            return false;
        }
        du2 du2Var = (du2) obj;
        return this.a.equals(du2Var.a) && this.b.equals(du2Var.b);
    }

    public final int hashCode() {
        return ((this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003)) * 1000003) ^ ofj.z.hashCode();
    }

    public final String toString() {
        return "MeterProviderSharedState{clock=" + this.a + ", resource=" + this.b + ", exemplarFilter=" + ofj.z + "}";
    }
}
