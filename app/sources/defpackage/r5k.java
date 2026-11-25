package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r5k {
    public final y50 a;
    public final boolean b;

    public r5k(y50 y50Var, boolean z) {
        y50Var.getClass();
        this.a = y50Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r5k)) {
            return false;
        }
        r5k r5kVar = (r5k) obj;
        return this.a == r5kVar.a && this.b == r5kVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MapMigrationAlert(layer=" + this.a + ", shouldBeVisible=" + this.b + ")";
    }
}
