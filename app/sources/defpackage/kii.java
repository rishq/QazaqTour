package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kii implements mii {
    public final long a;

    public final boolean equals(Object obj) {
        if (obj instanceof kii) {
            return l220.b(this.a, ((kii) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d6e.B("ListId(id=", l220.d(this.a), ")");
    }
}
