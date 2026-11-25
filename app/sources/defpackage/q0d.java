package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q0d implements r0d {
    public final apy a;
    public final pr4 b;

    public q0d(apy apyVar, pr4 pr4Var) {
        this.a = apyVar;
        this.b = pr4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0d)) {
            return false;
        }
        q0d q0dVar = (q0d) obj;
        return this.a.equals(q0dVar.a) && this.b.equals(q0dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        return "Slider(title=" + this.a + ", initialValueRange=" + this.b + ")";
    }
}
