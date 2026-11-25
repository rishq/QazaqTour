package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pht {
    public final tfg a;
    public final xe9 b;

    public pht(tfg tfgVar, xe9 xe9Var) {
        this.a = tfgVar;
        this.b = xe9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pht)) {
            return false;
        }
        pht phtVar = (pht) obj;
        return this.a.equals(phtVar.a) && this.b == phtVar.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.b.hashCode() * 31;
        xe9 xe9Var = this.b;
        return iHashCode + (xe9Var == null ? 0 : xe9Var.hashCode());
    }

    public final String toString() {
        return "ReviewDifficultyViewState(difficulties=" + this.a + ", selectedDifficulty=" + this.b + ")";
    }
}
