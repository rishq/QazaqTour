package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dr9 {
    public static final dr9 c = new dr9(0.0d, 0.0d);
    public final double a;
    public final double b;

    public dr9(double d, double d2) {
        this.a = d;
        this.b = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dr9)) {
            return false;
        }
        dr9 dr9Var = (dr9) obj;
        return qt8.b(this.a, dr9Var.a) && qt8.b(this.b, dr9Var.b);
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Double.hashCode(this.a) * 31);
    }

    public final String toString() {
        return u.k("DragOffset(hAngle=", qt8.c(this.a), ", vAngle=", qt8.c(this.b), ")");
    }
}
