package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class l6t {
    public static final k6t Companion = new k6t();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public /* synthetic */ l6t(int i, String str, String str2, String str3, String str4, String str5, String str6) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, j6t.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str5;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str6;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l6t)) {
            return false;
        }
        l6t l6tVar = (l6t) obj;
        return Intrinsics.f(this.a, l6tVar.a) && Intrinsics.f(this.b, l6tVar.b) && Intrinsics.f(this.c, l6tVar.c) && Intrinsics.f(this.d, l6tVar.d) && Intrinsics.f(this.e, l6tVar.e) && Intrinsics.f(this.f, l6tVar.f);
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("RepositoryPromotion(campaignId=", u54.a(this.a), ", productId=", q20.a(this.b), ", offerId=");
        rr4.B(sbW, this.c, ", sheetHeaderText=", this.d, ", sheetSubHeaderText=");
        return rr4.r(sbW, this.e, ", sheetButtonText=", this.f, ")");
    }

    public l6t(String str, String str2, String str3, String str4, String str5, String str6) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
    }
}
