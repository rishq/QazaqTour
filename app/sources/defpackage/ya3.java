package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ya3 {
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final String e;
    public final String f;
    public final int g;
    public final int h;
    public final ArrayList i;

    public ya3(String str, String str2, long j, String str3, String str4, String str5, int i, int i2, ArrayList arrayList) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = i;
        this.h = i2;
        this.i = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ya3)) {
            return false;
        }
        ya3 ya3Var = (ya3) obj;
        return Intrinsics.f(this.a, ya3Var.a) && Intrinsics.f(this.b, ya3Var.b) && this.c == ya3Var.c && Intrinsics.f(this.d, ya3Var.d) && Intrinsics.f(this.e, ya3Var.e) && Intrinsics.f(this.f, ya3Var.f) && this.g == ya3Var.g && this.h == ya3Var.h && this.i.equals(ya3Var.i);
    }

    public final int hashCode() {
        return this.i.hashCode() + d6e.a(this.h, d6e.a(this.g, fbu.a(fbu.a(fbu.a(u.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Offer(offerId=", this.a, ", offerIdToken=", this.b, ", priceAmountMicros=");
        jg3.j(this.c, ", priceCurrencyCode=", this.d, sbW);
        rr4.B(sbW, ", formattedPrice=", this.e, ", billingPeriod=", this.f);
        fbu.r(this.g, this.h, ", recurrenceMode=", ", billingCycleCount=", sbW);
        sbW.append(", offerTags=");
        sbW.append(this.i);
        sbW.append(")");
        return sbW.toString();
    }
}
