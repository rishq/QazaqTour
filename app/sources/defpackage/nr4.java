package defpackage;

import ch.qos.logback.classic.pattern.CallerDataConverter;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nr4 implements pr4 {
    public final double b;
    public final double c;

    public nr4(double d, double d2) {
        this.b = d;
        this.c = d2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.pr4
    public final boolean d(Comparable comparable, Comparable comparable2) {
        return ((Number) comparable).doubleValue() <= ((Number) comparable2).doubleValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nr4)) {
            return false;
        }
        if (isEmpty() && ((nr4) obj).isEmpty()) {
            return true;
        }
        nr4 nr4Var = (nr4) obj;
        return this.b == nr4Var.b && this.c == nr4Var.c;
    }

    @Override // defpackage.qr4
    public final Comparable f() {
        return Double.valueOf(this.b);
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return Double.hashCode(this.c) + (Double.hashCode(this.b) * 31);
    }

    @Override // defpackage.qr4
    public final boolean isEmpty() {
        return this.b > this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.pr4
    public final boolean k(Comparable comparable) {
        double dDoubleValue = ((Number) comparable).doubleValue();
        return dDoubleValue >= this.b && dDoubleValue <= this.c;
    }

    @Override // defpackage.qr4
    public final Comparable l() {
        return Double.valueOf(this.c);
    }

    public final String toString() {
        return this.b + CallerDataConverter.DEFAULT_RANGE_DELIMITER + this.c;
    }
}
