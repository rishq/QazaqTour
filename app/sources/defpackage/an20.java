package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class an20 {
    public final boolean a;
    public final boolean b;

    public an20(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof an20)) {
            return false;
        }
        an20 an20Var = (an20) obj;
        return this.a == an20Var.a && this.b == an20Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return yjx.k("ViewState(isMetric=", this.a, ", isDirty=", this.b, ")");
    }
}
