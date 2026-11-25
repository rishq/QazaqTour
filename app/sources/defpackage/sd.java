package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sd {
    public final qlo a;
    public final zgo b;

    public sd(qlo qloVar, zgo zgoVar) {
        qloVar.getClass();
        zgoVar.getClass();
        this.a = qloVar;
        this.b = zgoVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sd)) {
            return false;
        }
        sd sdVar = (sd) obj;
        return this.a == sdVar.a && this.b == sdVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ActivePreviewOverlay(overlay=" + this.a + ", overlayContext=" + this.b + ")";
    }
}
