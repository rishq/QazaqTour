package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bdg {
    public final int a;

    public static String a(int i) {
        return d6e.h(i, "Width(pixels=", ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bdg) {
            return this.a == ((bdg) obj).a;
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
