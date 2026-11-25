package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class xyw {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public xyw(String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xyw)) {
            return false;
        }
        xyw xywVar = (xyw) obj;
        return Intrinsics.f(this.a, xywVar.a) && Intrinsics.f(this.b, xywVar.b) && Intrinsics.f(this.c, xywVar.c) && Intrinsics.f(this.d, xywVar.d) && Intrinsics.f(this.e, xywVar.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.e;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("SponsoredComponentViewState(sponsorImageUrlLightMode=", this.a, ", sponsorImageUrlDarkMode=", this.b, ", sponsorName=");
        rr4.B(sbW, this.c, ", sponsorText=", this.d, ", publishDateText=");
        return u.p(sbW, this.e, ")");
    }
}
