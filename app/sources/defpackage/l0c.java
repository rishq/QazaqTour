package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l0c implements w7b {
    public final ai0 a;
    public final ai0 b;
    public final u3c c;

    public l0c(ai0 ai0Var, ai0 ai0Var2, u3c u3cVar) {
        ai0Var.getClass();
        ai0Var2.getClass();
        u3cVar.getClass();
        this.a = ai0Var;
        this.b = ai0Var2;
        this.c = u3cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0c)) {
            return false;
        }
        l0c l0cVar = (l0c) obj;
        return this.a == l0cVar.a && this.b == l0cVar.b && this.c == l0cVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ViewSwitched(newState=" + this.a + ", previousState=" + this.b + ", method=" + this.c + ")";
    }
}
