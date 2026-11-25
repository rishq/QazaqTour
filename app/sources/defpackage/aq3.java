package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class aq3 {
    public final gh5 a;
    public final tc b;

    public aq3(gh5 gh5Var, tc tcVar) {
        tcVar.getClass();
        this.a = gh5Var;
        this.b = tcVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof aq3) {
            aq3 aq3Var = (aq3) obj;
            if (this.a == aq3Var.a && this.b == aq3Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ButtonComposable(content=" + this.a + ", actionType=" + this.b + ")";
    }
}
