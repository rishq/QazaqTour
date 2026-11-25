package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dob implements tob {
    public final double b;

    public /* synthetic */ dob(double d) {
        this.b = d;
    }

    public static final /* synthetic */ dob a(double d) {
        return new dob(d);
    }

    public final /* synthetic */ double b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dob) {
            return n3l.g(this.b, ((dob) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return Double.hashCode(this.b);
    }

    public final String toString() {
        return d6e.B("MaxDistance(meters=", n3l.k(this.b), ")");
    }
}
