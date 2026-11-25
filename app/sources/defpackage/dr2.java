package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dr2 extends vf5 {
    public final z6c a;
    public final uf5 b;

    public dr2(ct2 ct2Var, uf5 uf5Var) {
        this.a = ct2Var;
        this.b = uf5Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof vf5) {
            vf5 vf5Var = (vf5) obj;
            z6c z6cVar = this.a;
            if (z6cVar != null ? z6cVar.equals(((dr2) vf5Var).a) : ((dr2) vf5Var).a == null) {
                uf5 uf5Var = this.b;
                if (uf5Var != null ? uf5Var.equals(((dr2) vf5Var).b) : ((dr2) vf5Var).b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        z6c z6cVar = this.a;
        int iHashCode = ((z6cVar == null ? 0 : z6cVar.hashCode()) ^ 1000003) * 1000003;
        uf5 uf5Var = this.b;
        return iHashCode ^ (uf5Var != null ? uf5Var.hashCode() : 0);
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + this.b + "}";
    }
}
