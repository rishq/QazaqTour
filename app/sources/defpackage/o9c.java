package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o9c implements ub10 {
    public final double a;

    public /* synthetic */ o9c(double d) {
        this.a = d;
    }

    @Override // defpackage.ub10
    public final double b() {
        return (this.a - 32.0d) * 0.5555555555555556d;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o9c) {
            return Double.compare(this.a, ((o9c) obj).a) == 0;
        }
        return false;
    }

    @Override // defpackage.ub10
    public final double getValue() {
        return this.a;
    }

    public final int hashCode() {
        return Double.hashCode(this.a);
    }

    public final String toString() {
        return u.h("Fahrenheit(value=", this.a, ")");
    }
}
