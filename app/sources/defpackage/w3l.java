package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@lmv
public final class w3l implements lb10 {
    public static final v3l Companion = new v3l();
    public final double a;

    public /* synthetic */ w3l(double d) {
        this.a = d;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof w3l) {
            return Double.compare(this.a, ((w3l) obj).a) == 0;
        }
        return false;
    }

    @Override // defpackage.lb10
    public final double f() {
        return this.a / 6.21371E-4d;
    }

    @Override // defpackage.lb10
    public final double getValue() {
        return this.a;
    }

    public final int hashCode() {
        return Double.hashCode(this.a);
    }

    public final String toString() {
        return this.a + " miles";
    }
}
