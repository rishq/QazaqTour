package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class v5y {
    public final o7l a;

    public v5y(o7l o7lVar) {
        o7lVar.getClass();
        this.a = o7lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v5y) {
            return fp9.b(24.0f, 24.0f) && this.a.equals(((v5y) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + ((this.a.hashCode() + (Float.hashCode(24.0f) * 31)) * 31);
    }

    public final String toString() {
        return "Rounded(radius=" + fp9.c(24.0f) + ", modifier=" + this.a + ", startAnimation=true)";
    }
}
