package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zw1 {
    public final double a;
    public final double b;
    public final ubd c;

    public zw1(double d, double d2, ubd ubdVar) {
        this.a = d;
        this.b = d2;
        this.c = ubdVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zw1)) {
            return false;
        }
        zw1 zw1Var = (zw1) obj;
        return qt8.b(this.a, zw1Var.a) && qt8.b(this.b, zw1Var.b) && this.c.equals(zw1Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + jg3.a(this.b, Double.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Flag(bearing=", qt8.c(this.a), ", pitch=", qt8.c(this.b), ", node=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
