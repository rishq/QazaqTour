package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@lmv
public final class qt8 implements kb10 {
    public static final pt8 Companion = new pt8();
    public final double a;

    public static final boolean b(double d, double d2) {
        return Double.compare(d, d2) == 0;
    }

    public static String c(double d) {
        return u.h("Degrees(value=", d, ")");
    }

    @Override // defpackage.kb10
    public final double a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qt8) {
            return Double.compare(this.a, ((qt8) obj).a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Double.hashCode(this.a);
    }

    public final String toString() {
        return c(this.a);
    }
}
