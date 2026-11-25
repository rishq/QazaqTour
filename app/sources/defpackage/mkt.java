package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mkt implements rkt {
    public final xe9 a;

    public mkt(xe9 xe9Var) {
        this.a = xe9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mkt) && this.a == ((mkt) obj).a;
    }

    public final int hashCode() {
        xe9 xe9Var = this.a;
        if (xe9Var == null) {
            return 0;
        }
        return xe9Var.hashCode();
    }

    public final String toString() {
        return "UpdateSelectedDifficultyChip(selectedDifficulty=" + this.a + ")";
    }
}
