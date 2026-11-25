package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vz50 extends bgs {
    public final Object b;

    public vz50(Object obj) {
        this.b = obj;
    }

    @Override // defpackage.bgs
    public final bgs a(iz50 iz50Var) {
        Object objApply = iz50Var.apply(this.b);
        oz50.e(objApply, "the Function passed to Optional.transform() must not return null.");
        return new vz50(objApply);
    }

    @Override // defpackage.bgs
    public final Object b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vz50) {
            return this.b.equals(((vz50) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + 1502476572;
    }

    public final String toString() {
        return d6e.B("Optional.of(", this.b.toString(), ")");
    }
}
