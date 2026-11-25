package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zcg {
    public final int a;

    public static String a(int i) {
        return d6e.h(i, "Height(pixels=", ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zcg) {
            return this.a == ((zcg) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return a(this.a);
    }
}
