package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lpq {
    public final double a;

    public /* synthetic */ lpq(double d) {
        this.a = d;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lpq) {
            return Double.compare(this.a, ((lpq) obj).a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Double.hashCode(this.a);
    }

    public final String toString() {
        return u.h("PoiPopularity(value=", this.a, ")");
    }
}
