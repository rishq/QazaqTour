package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class y8k implements b9k {
    public final cf00 a;

    public y8k(cf00 cf00Var) {
        this.a = cf00Var;
    }

    @Override // defpackage.b9k
    public final gf00 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y8k) && this.a.equals(((y8k) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CustomRoute(trailPin=" + this.a + ")";
    }
}
