package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wc0 extends tc0 {
    public final double b;

    public wc0(double d) {
        super(Double.valueOf(d));
        this.b = d;
    }

    @Override // defpackage.tc0
    public final Object a() {
        return Double.valueOf(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wc0) && Double.compare(this.b, ((wc0) obj).b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b);
    }

    public final String toString() {
        return String.valueOf(this.b);
    }
}
