package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class srb {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final Integer g;

    public srb(long j, String str, String str2, String str3, String str4, String str5, Integer num) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof srb)) {
            return false;
        }
        srb srbVar = (srb) obj;
        return this.a == srbVar.a && Intrinsics.f(this.b, srbVar.b) && Intrinsics.f(this.c, srbVar.c) && Intrinsics.f(this.d, srbVar.d) && Intrinsics.f(this.e, srbVar.e) && Intrinsics.f(this.f, srbVar.f) && Intrinsics.f(this.g, srbVar.g);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.g;
        return iHashCode6 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "Guide(id=", ", slug=", this.b);
        rr4.B(sbS, ", name=", this.c, ", nameWithFormatting=", this.d);
        rr4.B(sbS, ", backgroundColor=", this.e, ", photoUrl=", this.f);
        sbS.append(", trailCount=");
        sbS.append(this.g);
        sbS.append(")");
        return sbS.toString();
    }
}
