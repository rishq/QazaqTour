package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@lmv
public final class gf30 {
    public static final ff30 Companion = new ff30();
    public final double a;

    public static String a(double d) {
        return u.h("ZoomLevel(value=", d, ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gf30) {
            return Double.compare(this.a, ((gf30) obj).a) == 0;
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
