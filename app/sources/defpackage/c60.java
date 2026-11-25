package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c60 {
    public final String a;

    public static String a(String str) {
        return d6e.B("AlltrailsMapLayerUid(value=", str, ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c60) {
            return this.a.equals(((c60) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return a(this.a);
    }
}
