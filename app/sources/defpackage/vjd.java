package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vjd implements xjd {
    public static final vjd a = new vjd();

    @Override // defpackage.xjd
    public final Double a() {
        return Double.valueOf(12000.0d);
    }

    @Override // defpackage.xjd
    public final double b(double d) {
        return ixr.b(12000.0d / d, 0.0d, 1.0d);
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof vjd);
    }

    public final int hashCode() {
        return -1004125766;
    }

    public final String toString() {
        return "Clipped";
    }
}
