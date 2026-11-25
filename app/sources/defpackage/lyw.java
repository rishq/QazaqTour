package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lyw {
    public final String a;
    public final String b;
    public final String c;
    public final pyw d;

    public lyw(String str, String str2, String str3, pyw pywVar) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = pywVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lyw)) {
            return false;
        }
        lyw lywVar = (lyw) obj;
        return Intrinsics.f(this.a, lywVar.a) && Intrinsics.f(this.b, lywVar.b) && Intrinsics.f(this.c, lywVar.c) && Intrinsics.f(this.d, lywVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        pyw pywVar = this.d;
        return iHashCode3 + (pywVar != null ? pywVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Sponsor(sponsorName=", this.a, ", text=", this.b, ", publishDateText=");
        sbW.append(this.c);
        sbW.append(", logo=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
