package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bds extends hds {
    public final long a;
    public final long b;
    public final mjt c;
    public final qr0 d;
    public final int e;
    public final mr0 f;
    public final boolean g;

    public bds(long j, long j2, mjt mjtVar, qr0 qr0Var, int i, mr0 mr0Var, boolean z) {
        mjtVar.getClass();
        qr0Var.getClass();
        mr0Var.getClass();
        this.a = j;
        this.b = j2;
        this.c = mjtVar;
        this.d = qr0Var;
        this.e = i;
        this.f = mr0Var;
        this.g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bds)) {
            return false;
        }
        bds bdsVar = (bds) obj;
        return this.a == bdsVar.a && this.b == bdsVar.b && this.c == bdsVar.c && this.d == bdsVar.d && this.e == bdsVar.e && this.f == bdsVar.f && this.g == bdsVar.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + ((this.f.hashCode() + d6e.a(this.e, (this.d.hashCode() + ((this.c.hashCode() + u.b(Long.hashCode(this.a) * 31, 31, this.b)) * 31)) * 31, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "OnEditReviewFlowEvent(mapLocalId=", ", trailId=");
        sbP.append(this.b);
        sbP.append(", reviewFlowType=");
        sbP.append(this.c);
        sbP.append(", reviewSource=");
        sbP.append(this.d);
        sbP.append(", rating=");
        sbP.append(this.e);
        sbP.append(", editReviewSource=");
        sbP.append(this.f);
        sbP.append(", isEdit=");
        sbP.append(this.g);
        sbP.append(")");
        return sbP.toString();
    }
}
