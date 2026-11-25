package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kix implements lix {
    public final String a;

    public final boolean equals(Object obj) {
        if (obj instanceof kix) {
            return this.a.equals(((kix) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return d6e.B("Server(resource=", d6e.B("DenaliServerIconResource(id=", this.a, ")"), ")");
    }
}
