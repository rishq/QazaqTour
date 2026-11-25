package defpackage;

import ch.qos.logback.classic.pattern.CallerDataConverter;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class oi4 extends li4 implements qr4 {
    public static final ni4 e = new ni4(null);

    static {
        new oi4((char) 1, (char) 0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof oi4)) {
            return false;
        }
        if (isEmpty() && ((oi4) obj).isEmpty()) {
            return true;
        }
        oi4 oi4Var = (oi4) obj;
        return this.b == oi4Var.b && this.c == oi4Var.c;
    }

    @Override // defpackage.qr4
    public final Comparable f() {
        return Character.valueOf(this.b);
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.b * 31) + this.c;
    }

    @Override // defpackage.qr4
    public final boolean isEmpty() {
        return this.b > this.c;
    }

    @Override // defpackage.qr4
    public final Comparable l() {
        return Character.valueOf(this.c);
    }

    public final String toString() {
        return this.b + CallerDataConverter.DEFAULT_RANGE_DELIMITER + this.c;
    }
}
