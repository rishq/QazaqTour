package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class nu2 {
    public final tt2 a;
    public final rv2 b;
    public final int c;
    public final i4n d;

    public nu2(tt2 tt2Var, rv2 rv2Var, int i, i4n i4nVar) {
        this.a = tt2Var;
        this.b = rv2Var;
        this.c = i;
        if (i4nVar != null) {
            this.d = i4nVar;
        } else {
            k530.j("Null viewSourceInfo");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nu2)) {
            return false;
        }
        nu2 nu2Var = (nu2) obj;
        return this.a.equals(nu2Var.a) && this.b.equals(nu2Var.b) && this.c == nu2Var.c && this.d.equals(nu2Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() ^ ((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ chg.o.hashCode()) * 1000003) ^ this.c) * 1000003);
    }

    public final String toString() {
        return "RegisteredView{instrumentSelector=" + this.a + ", view=" + this.b + "}";
    }
}
