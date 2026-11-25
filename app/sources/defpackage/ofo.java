package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ofo implements pfo {
    public final ub10 a;
    public final float b;

    public ofo(ub10 ub10Var) {
        this.a = ub10Var;
        this.b = (float) ub10Var.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ofo) && this.a.equals(((ofo) obj).a);
    }

    @Override // defpackage.pfo
    public final float getValue() {
        return this.b;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Temperature(temperature=" + this.a + ")";
    }
}
