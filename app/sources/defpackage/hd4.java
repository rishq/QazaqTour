package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hd4 {
    public final String a;
    public final String b;
    public final String c;
    public final gd4 d;

    public hd4(String str, String str2, String str3, gd4 gd4Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = gd4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hd4)) {
            return false;
        }
        hd4 hd4Var = (hd4) obj;
        return Intrinsics.f(this.a, hd4Var.a) && Intrinsics.f(this.b, hd4Var.b) && Intrinsics.f(this.c, hd4Var.c) && Intrinsics.f(this.d, hd4Var.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        gd4 gd4Var = this.d;
        return iHashCode3 + (gd4Var != null ? gd4Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Sponsor(text=", this.a, ", sponsorName=", this.b, ", publishDateText=");
        sbW.append(this.c);
        sbW.append(", sponsorLogoImage=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
