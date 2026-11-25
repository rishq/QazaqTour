package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fm10 implements xm10 {
    public final voy a;
    public final uoy b;

    public fm10(voy voyVar, uoy uoyVar) {
        this.a = voyVar;
        this.b = uoyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fm10)) {
            return false;
        }
        fm10 fm10Var = (fm10) obj;
        return this.a.equals(fm10Var.a) && this.b.equals(fm10Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ReiMemberDiscount(pricingText=" + this.a + ", discountPercentText=" + this.b + ")";
    }
}
