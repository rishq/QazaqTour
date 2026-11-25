package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gob implements tob {
    public final double b;

    public /* synthetic */ gob(double d) {
        this.b = d;
    }

    public static final /* synthetic */ gob a(double d) {
        return new gob(d);
    }

    public final /* synthetic */ double b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gob) {
            return Double.compare(this.b, ((gob) obj).b) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Double.hashCode(this.b);
    }

    public final String toString() {
        return u.h("MinimumRating(value=", this.b, ")");
    }
}
