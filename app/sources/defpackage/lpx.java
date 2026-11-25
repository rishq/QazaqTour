package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lpx implements npx {
    public final String a;
    public final Long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final Integer h;

    public lpx(Integer num, Long l, String str, String str2, String str3, String str4, String str5, String str6) {
        this.a = str;
        this.b = l;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lpx)) {
            return false;
        }
        lpx lpxVar = (lpx) obj;
        return Intrinsics.f(this.a, lpxVar.a) && Intrinsics.f(this.b, lpxVar.b) && Intrinsics.f(this.c, lpxVar.c) && Intrinsics.f(this.d, lpxVar.d) && Intrinsics.f(this.e, lpxVar.e) && Intrinsics.f(this.f, lpxVar.f) && Intrinsics.f(this.g, lpxVar.g) && Intrinsics.f(this.h, lpxVar.h);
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
        String str6 = this.g;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.h;
        return iHashCode7 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbH = hza.h("ExploreCollection(objectId=", this.a, ", id=", this.b, ", slug=");
        rr4.B(sbH, this.c, ", name=", this.d, ", photoUrl=");
        rr4.B(sbH, this.e, ", typeLabel=", this.f, ", locationLabel=");
        sbH.append(this.g);
        sbH.append(", trailCount=");
        sbH.append(this.h);
        sbH.append(")");
        return sbH.toString();
    }
}
