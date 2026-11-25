package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g05 implements bbt {
    public final int b;

    public static final o05 b(int i) {
        return new o05(rr4.l("#", Integer.toHexString(i)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g05) {
            return this.b == ((g05) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b);
    }

    public final String toString() {
        return d6e.h(this.b, "ColorResolved(colorInt=", ")");
    }
}
