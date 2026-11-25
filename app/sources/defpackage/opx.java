package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class opx {
    public final String a;
    public final Long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final Integer g;
    public final String h;

    public opx(Integer num, Long l, String str, String str2, String str3, String str4, String str5, String str6) {
        this.a = str;
        this.b = l;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = num;
        this.h = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof opx)) {
            return false;
        }
        opx opxVar = (opx) obj;
        return Intrinsics.f(this.a, opxVar.a) && Intrinsics.f(this.b, opxVar.b) && Intrinsics.f(this.c, opxVar.c) && Intrinsics.f(this.d, opxVar.d) && Intrinsics.f(this.e, opxVar.e) && Intrinsics.f(this.f, opxVar.f) && Intrinsics.f(this.g, opxVar.g) && Intrinsics.f(this.h, opxVar.h);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.g;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str6 = this.h;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbH = hza.h("SuggestionGuideInfo(objectId=", this.a, ", id=", this.b, ", slug=");
        rr4.B(sbH, this.c, ", name=", this.d, ", nameWithFormatting=");
        rr4.B(sbH, this.e, ", backgroundColor=", this.f, ", trailCount=");
        sbH.append(this.g);
        sbH.append(", photoUrl=");
        sbH.append(this.h);
        sbH.append(")");
        return sbH.toString();
    }
}
