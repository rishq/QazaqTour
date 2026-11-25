package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lf00 {
    public final kf00 a;
    public final jf00 b;
    public final if00 c;
    public final hf00 d;

    public lf00(kf00 kf00Var, jf00 jf00Var, if00 if00Var, hf00 hf00Var) {
        this.a = kf00Var;
        this.b = jf00Var;
        this.c = if00Var;
        this.d = hf00Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lf00)) {
            return false;
        }
        lf00 lf00Var = (lf00) obj;
        return this.a.equals(lf00Var.a) && this.b.equals(lf00Var.b) && this.c.equals(lf00Var.c) && this.d.equals(lf00Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TrailPinLayerResources(trailRouteResource=" + this.a + ", trailHeadResource=" + this.b + ", trailClusterResource=" + this.c + ", customRouteResource=" + this.d + ")";
    }
}
