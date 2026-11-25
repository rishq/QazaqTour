package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ryk {
    public final bpy a;
    public final qf1 b;

    public ryk(bpy bpyVar, qf1 qf1Var) {
        this.a = bpyVar;
        this.b = qf1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ryk)) {
            return false;
        }
        ryk rykVar = (ryk) obj;
        return this.a.equals(rykVar.a) && this.b.equals(rykVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a.a) * 31);
    }

    public final String toString() {
        return "MemoryStatViewState(title=" + this.a + ", stat=" + this.b + ")";
    }
}
