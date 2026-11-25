package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cr2 extends gq4 {
    public final fq4 a;
    public final sq2 b;

    public cr2(fq4 fq4Var, sq2 sq2Var) {
        this.a = fq4Var;
        this.b = sq2Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gq4)) {
            return false;
        }
        gq4 gq4Var = (gq4) obj;
        fq4 fq4Var = this.a;
        if (fq4Var == null) {
            if (((cr2) gq4Var).a != null) {
                return false;
            }
        } else if (!fq4Var.equals(((cr2) gq4Var).a)) {
            return false;
        }
        return this.b.equals(((cr2) gq4Var).b);
    }

    public final int hashCode() {
        fq4 fq4Var = this.a;
        return this.b.hashCode() ^ (((fq4Var == null ? 0 : fq4Var.hashCode()) ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "ClientInfo{clientType=" + this.a + ", androidClientInfo=" + this.b + "}";
    }
}
