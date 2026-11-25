package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mc4 implements ub10 {
    public final double a;

    public /* synthetic */ mc4(double d) {
        this.a = d;
    }

    public static final /* synthetic */ mc4 d(double d) {
        return new mc4(d);
    }

    public static String e(double d) {
        return u.h("Celsius(value=", d, ")");
    }

    @Override // defpackage.ub10
    public final double b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof mc4) {
            return Double.compare(this.a, ((mc4) obj).a) == 0;
        }
        return false;
    }

    public final /* synthetic */ double f() {
        return this.a;
    }

    @Override // defpackage.ub10
    public final double getValue() {
        return this.a;
    }

    public final int hashCode() {
        return Double.hashCode(this.a);
    }

    public final String toString() {
        return e(this.a);
    }
}
