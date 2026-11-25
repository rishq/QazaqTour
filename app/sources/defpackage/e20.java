package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class e20 implements y20 {
    public static final d20 Companion = new d20();
    public final String a;
    public final m10 b;
    public final n20 c;
    public final String d;
    public String e;

    public /* synthetic */ e20(int i, String str, m10 m10Var, n20 n20Var, String str2, String str3) {
        if (15 != (i & 15)) {
            waj.j0(i, 15, c20.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = m10Var;
        this.c = n20Var;
        this.d = str2;
        if ((i & 16) == 0) {
            this.e = "";
        } else {
            this.e = str3;
        }
    }

    @Override // defpackage.y20
    public final String a() {
        return this.a;
    }

    @Override // defpackage.y20
    public final m10 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e20)) {
            return false;
        }
        e20 e20Var = (e20) obj;
        return Intrinsics.f(this.a, e20Var.a) && Intrinsics.f(this.b, e20Var.b) && Intrinsics.f(this.c, e20Var.c) && Intrinsics.f(this.d, e20Var.d) && Intrinsics.f(this.e, e20Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fbu.a((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31, this.d);
    }

    public final String toString() {
        String strA = q20.a(this.a);
        String strA2 = h20.a(this.d);
        String str = this.e;
        StringBuilder sb = new StringBuilder("DiscountOffer(productId=");
        sb.append(strA);
        sb.append(", basePlan=");
        sb.append(this.b);
        sb.append(", discountPricingDetails=");
        sb.append(this.c);
        sb.append(", offerId=");
        sb.append(strA2);
        sb.append(", campaignId=");
        return u.p(sb, str, ")");
    }

    public e20(String str, m10 m10Var, n20 n20Var, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = m10Var;
        this.c = n20Var;
        this.d = str2;
        this.e = "";
    }
}
