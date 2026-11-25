package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class idn {
    public static final idn b = new idn(z8n.b);
    public final a9n a;

    public idn(a9n a9nVar) {
        this.a = a9nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof idn) && this.a.equals(((idn) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NotificationsInboxViewState(error=" + this.a + ")";
    }
}
