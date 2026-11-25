package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oc0 implements qc0 {
    public final long a;
    public final int b;
    public final mf0 c;

    public oc0(long j, int i, mf0 mf0Var) {
        mf0Var.getClass();
        this.a = j;
        this.b = i;
        this.c = mf0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oc0)) {
            return false;
        }
        oc0 oc0Var = (oc0) obj;
        return this.a == oc0Var.a && this.b == oc0Var.b && Double.compare(0.0d, 0.0d) == 0 && this.c == oc0Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + u.b(jg3.a(0.0d, u.b(d6e.a(0, d6e.a(0, d6e.a(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31, -1L), 961), 31, -1L);
    }

    public final String toString() {
        StringBuilder sbN = yjx.n(this.a, "FeaturedTrail(trailId=", ", trailPosition=", this.b);
        sbN.append(", photosCount=0, photoPosition=0, photoId=-1, photoScore=0.0, uploadedDate=null, uploaderId=-1, contentType=");
        sbN.append(this.c);
        sbN.append(")");
        return sbN.toString();
    }
}
