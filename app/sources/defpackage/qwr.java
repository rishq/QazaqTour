package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class qwr implements kb10 {
    public static final pwr Companion = new pwr();
    public final double a;

    public /* synthetic */ qwr(double d) {
        this.a = d;
    }

    public static double b(double d) {
        return Math.toDegrees(d);
    }

    @Override // defpackage.kb10
    public final double a() {
        return Math.toDegrees(this.a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qwr) {
            return Double.compare(this.a, ((qwr) obj).a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Double.hashCode(this.a);
    }

    public final String toString() {
        return u.h("Radians(value=", this.a, ")");
    }
}
