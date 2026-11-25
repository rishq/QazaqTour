package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yqr {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final String e;
    public final String f;
    public final int g;

    public yqr(String str, String str2, String str3, long j, String str4, String str5, int i) {
        d6e.z(str2, str3, str4, str5);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = str4;
        this.f = str5;
        this.g = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yqr)) {
            return false;
        }
        yqr yqrVar = (yqr) obj;
        return this.a.equals(yqrVar.a) && Intrinsics.f(this.b, yqrVar.b) && Intrinsics.f(this.c, yqrVar.c) && this.d == yqrVar.d && Intrinsics.f(this.e, yqrVar.e) && Intrinsics.f(this.f, yqrVar.f) && this.g == yqrVar.g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + fbu.a(fbu.a(u.b(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("PurchaseInfo(orderId=", this.a, ", packageName=", this.b, ", productId=");
        sh5.t(this.d, this.c, ", purchaseTime=", sbW);
        rr4.B(sbW, ", purchaseToken=", this.e, ", purchaseSignature=", this.f);
        sbW.append(", unmaskedPurchaseState=");
        sbW.append(this.g);
        sbW.append(")");
        return sbW.toString();
    }
}
