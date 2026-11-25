package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l22 {
    public final k22 a;
    public final nn9 b;

    public l22(k22 k22Var, nn9 nn9Var) {
        this.a = k22Var;
        this.b = nn9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l22)) {
            return false;
        }
        l22 l22Var = (l22) obj;
        return this.a.equals(l22Var.a) && this.b.equals(l22Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "AreaSummaryWithDownload(area=" + this.a + ", downloadStatus=" + this.b + ")";
    }
}
