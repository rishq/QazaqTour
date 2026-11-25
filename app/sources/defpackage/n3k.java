package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n3k implements p3k {
    public final qlo a;

    public n3k(qlo qloVar) {
        qloVar.getClass();
        this.a = qloVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n3k) && this.a == ((n3k) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "RequestPremiumOverlay(overlayType=" + this.a + ")";
    }
}
