package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ixa {
    public final double a;

    public final boolean equals(Object obj) {
        if (obj instanceof ixa) {
            return Double.compare(this.a, ((ixa) obj).a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Double.hashCode(this.a);
    }

    public final String toString() {
        return u.h("EventDuration(seconds=", this.a, ")");
    }
}
