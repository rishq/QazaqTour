package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class xih implements lb10 {
    public static final wih Companion = new wih();
    public final double a;

    public /* synthetic */ xih(double d) {
        this.a = d;
    }

    public static double g(double d) {
        return new xih(d).b();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xih) {
            return Double.compare(this.a, ((xih) obj).a) == 0;
        }
        return false;
    }

    @Override // defpackage.lb10
    public final double f() {
        return this.a / 0.001d;
    }

    @Override // defpackage.lb10
    public final double getValue() {
        return this.a;
    }

    public final int hashCode() {
        return Double.hashCode(this.a);
    }

    public final String toString() {
        return this.a + " kilometers";
    }
}
