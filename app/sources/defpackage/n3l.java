package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@lmv
public final class n3l implements lb10 {
    public static final m3l Companion = new m3l();
    public final double a;

    public /* synthetic */ n3l(double d) {
        this.a = d;
    }

    public static final boolean g(double d, double d2) {
        return Double.compare(d, d2) == 0;
    }

    public static double h(double d) {
        return new n3l(d).c();
    }

    public static double i(double d) {
        return new n3l(d).e();
    }

    public static double j(double d) {
        return new n3l(d).b();
    }

    public static String k(double d) {
        return d + " meters";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n3l) {
            return Double.compare(this.a, ((n3l) obj).a) == 0;
        }
        return false;
    }

    @Override // defpackage.lb10
    public final double f() {
        return this.a;
    }

    @Override // defpackage.lb10
    public final double getValue() {
        return this.a;
    }

    public final int hashCode() {
        return Double.hashCode(this.a);
    }

    public final String toString() {
        return k(this.a);
    }
}
