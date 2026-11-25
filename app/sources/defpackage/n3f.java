package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n3f extends c0f {
    public final wb10 j;
    public final wb10 k;

    public n3f(wb10 wb10Var, wb10 wb10Var2) {
        this.j = wb10Var;
        this.k = wb10Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n3f)) {
            return false;
        }
        n3f n3fVar = (n3f) obj;
        return this.j.equals(n3fVar.j) && this.k.equals(n3fVar.k);
    }

    public final int hashCode() {
        return this.k.hashCode() + (this.j.hashCode() * 31);
    }

    public final String toString() {
        return "UnitTicksLabel(imperialLabel=" + this.j + ", metricLabel=" + this.k + ")";
    }
}
