package defpackage;

import ch.qos.logback.classic.pattern.CallerDataConverter;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class or4 implements pr4 {
    public final float b;
    public final float c;

    public or4(float f, float f2) {
        this.b = f;
        this.c = f2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.pr4
    public final boolean d(Comparable comparable, Comparable comparable2) {
        return ((Number) comparable).floatValue() <= ((Number) comparable2).floatValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof or4)) {
            return false;
        }
        if (isEmpty() && ((or4) obj).isEmpty()) {
            return true;
        }
        or4 or4Var = (or4) obj;
        return this.b == or4Var.b && this.c == or4Var.c;
    }

    @Override // defpackage.qr4
    public final Comparable f() {
        return Float.valueOf(this.b);
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return Float.hashCode(this.c) + (Float.hashCode(this.b) * 31);
    }

    @Override // defpackage.qr4
    public final boolean isEmpty() {
        return this.b > this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.pr4
    public final boolean k(Comparable comparable) {
        float fFloatValue = ((Number) comparable).floatValue();
        return fFloatValue >= this.b && fFloatValue <= this.c;
    }

    @Override // defpackage.qr4
    public final Comparable l() {
        return Float.valueOf(this.c);
    }

    public final String toString() {
        return this.b + CallerDataConverter.DEFAULT_RANGE_DELIMITER + this.c;
    }
}
