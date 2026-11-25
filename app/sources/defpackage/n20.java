package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class n20 {
    public static final m20 Companion = new m20();
    public static final xvh[] e = {myh.a(f2i.PUBLICATION, new u6(14)), null, null, null};
    public final a20 a;
    public final long b;
    public final String c;
    public final String d;

    public /* synthetic */ n20(int i, a20 a20Var, k20 k20Var, String str, String str2) {
        if (15 != (i & 15)) {
            waj.j0(i, 15, l20.a.getDescriptor());
            throw null;
        }
        this.a = a20Var;
        this.b = k20Var.a;
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n20)) {
            return false;
        }
        n20 n20Var = (n20) obj;
        return Intrinsics.f(this.a, n20Var.a) && this.b == n20Var.b && Intrinsics.f(this.c, n20Var.c) && Intrinsics.f(this.d, n20Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(u.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        String strJ = d6e.j(this.b, "Price(priceInMicros=", ")");
        StringBuilder sb = new StringBuilder("PricingDetails(billingPeriod=");
        sb.append(this.a);
        sb.append(", price=");
        sb.append(strJ);
        sb.append(", formattedText=");
        return rr4.r(sb, this.c, ", currencyCode=", this.d, ")");
    }

    public n20(a20 a20Var, long j, String str, String str2) {
        a20Var.getClass();
        str.getClass();
        str2.getClass();
        this.a = a20Var;
        this.b = j;
        this.c = str;
        this.d = str2;
    }
}
