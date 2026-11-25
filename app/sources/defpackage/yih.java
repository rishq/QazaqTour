package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yih implements yb10 {
    public final double a;

    public final boolean equals(Object obj) {
        if (obj instanceof yih) {
            return Double.compare(this.a, ((yih) obj).a) == 0;
        }
        return false;
    }

    @Override // defpackage.yb10
    public final double getValue() {
        return this.a;
    }

    public final int hashCode() {
        return Double.hashCode(this.a);
    }

    public final String toString() {
        return this.a + " km/h";
    }
}
