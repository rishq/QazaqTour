package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qio {
    public final double a;

    public static String a(double d) {
        return u.h("OverlayOpacity(scale=", d, ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qio) {
            return Double.compare(this.a, ((qio) obj).a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Double.hashCode(this.a);
    }

    public final String toString() {
        return a(this.a);
    }
}
