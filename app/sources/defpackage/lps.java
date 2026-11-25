package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lps {
    public final String a;
    public final Long b;
    public final String c;
    public final long d;
    public final String e;
    public final String f;

    public lps(String str, Long l, String str2, long j, String str3, String str4, int i) {
        str = (i & 1) != 0 ? null : str;
        l = (i & 2) != 0 ? null : l;
        str2 = (i & 4) != 0 ? null : str2;
        str4.getClass();
        this.a = str;
        this.b = l;
        this.c = str2;
        this.d = j;
        this.e = str3;
        this.f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lps)) {
            return false;
        }
        lps lpsVar = (lps) obj;
        return Intrinsics.f(this.a, lpsVar.a) && Intrinsics.f(this.b, lpsVar.b) && Intrinsics.f(this.c, lpsVar.c) && this.d == lpsVar.d && this.e.equals(lpsVar.e) && Intrinsics.f(this.f, lpsVar.f);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.c;
        return this.f.hashCode() + fbu.a(u.b((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbH = hza.h("PricingInfo(trialPeriod=", this.a, ", introductoryPriceMicros=", this.b, ", introductoryPricePeriod=");
        sh5.t(this.d, this.c, ", priceAmountMicros=", sbH);
        rr4.B(sbH, ", subscriptionPeriod=", this.e, ", priceCurrencyCode=", this.f);
        sbH.append(")");
        return sbH.toString();
    }
}
