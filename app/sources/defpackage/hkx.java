package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class hkx {
    public static final gkx Companion = new gkx();
    public static final xvh[] g = {null, null, null, myh.a(f2i.PUBLICATION, new ekx(0)), null, null};
    public final double a;
    public final String b;
    public final double c;
    public final a20 d;
    public final Long e;
    public final Double f;

    public /* synthetic */ hkx(int i, double d, String str, double d2, a20 a20Var, Long l, Double d3) {
        if (15 != (i & 15)) {
            waj.j0(i, 15, fkx.a.getDescriptor());
            throw null;
        }
        this.a = d;
        this.b = str;
        this.c = d2;
        this.d = a20Var;
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = l;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = d3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hkx)) {
            return false;
        }
        hkx hkxVar = (hkx) obj;
        return Double.compare(this.a, hkxVar.a) == 0 && Intrinsics.f(this.b, hkxVar.b) && Double.compare(this.c, hkxVar.c) == 0 && Intrinsics.f(this.d, hkxVar.d) && Intrinsics.f(this.e, hkxVar.e) && Intrinsics.f(this.f, hkxVar.f);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + jg3.a(this.c, fbu.a(Double.hashCode(this.a) * 31, 31, this.b), 31)) * 31;
        Long l = this.e;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Double d = this.f;
        return iHashCode2 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PricingInfo(renewalPrice=");
        sb.append(this.a);
        sb.append(", currencyCode=");
        sb.append(this.b);
        jg3.o(sb, ", unitPrice=", this.c, ", billingPeriod=");
        sb.append(this.d);
        sb.append(", promoPercent=");
        sb.append(this.e);
        sb.append(", promoPrice=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }

    public hkx(double d, String str, double d2, a20 a20Var, Long l, Double d3) {
        str.getClass();
        a20Var.getClass();
        this.a = d;
        this.b = str;
        this.c = d2;
        this.d = a20Var;
        this.e = l;
        this.f = d3;
    }

    public /* synthetic */ hkx(double d, String str, double d2, a20 a20Var, Double d3, int i) {
        this(d, str, d2, a20Var, (Long) null, (i & 32) != 0 ? null : d3);
    }
}
