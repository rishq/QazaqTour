package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y7d implements l7d, www, s9d, y9d {
    public final x7d a;

    public y7d(x7d x7dVar) {
        x7dVar.getClass();
        this.a = x7dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y7d) && this.a == ((y7d) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ResetBearing(source=" + this.a + ")";
    }
}
