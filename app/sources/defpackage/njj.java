package defpackage;

import ch.qos.logback.classic.pattern.CallerDataConverter;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class njj extends kjj implements qr4 {
    public static final mjj e = new mjj(null);
    public static final njj f = new njj(1, 0);

    public final boolean equals(Object obj) {
        if (!(obj instanceof njj)) {
            return false;
        }
        if (isEmpty() && ((njj) obj).isEmpty()) {
            return true;
        }
        njj njjVar = (njj) obj;
        return this.b == njjVar.b && this.c == njjVar.c;
    }

    @Override // defpackage.qr4
    public final Comparable f() {
        return Long.valueOf(this.b);
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return Long.hashCode(this.c) + (Long.hashCode(this.b) * 31);
    }

    @Override // defpackage.qr4
    public final boolean isEmpty() {
        return this.b > this.c;
    }

    @Override // defpackage.qr4
    public final Comparable l() {
        return Long.valueOf(this.c);
    }

    public final String toString() {
        return this.b + CallerDataConverter.DEFAULT_RANGE_DELIMITER + this.c;
    }
}
