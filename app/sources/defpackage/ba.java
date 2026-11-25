package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ba {
    public final String a;
    public final String b;
    public final String c;
    public final Double d;
    public final Double e;
    public final Boolean f;
    public final Boolean g;
    public final pg2 h;
    public final String i;

    public ba(String str, String str2, String str3, Double d, Double d2, Boolean bool, Boolean bool2, pg2 pg2Var, String str4) {
        d6e.y(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = d;
        this.e = d2;
        this.f = bool;
        this.g = bool2;
        this.h = pg2Var;
        this.i = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ba)) {
            return false;
        }
        ba baVar = (ba) obj;
        return Intrinsics.f(this.a, baVar.a) && Intrinsics.f(this.b, baVar.b) && Intrinsics.f(this.c, baVar.c) && Intrinsics.f(this.d, baVar.d) && Intrinsics.f(this.e, baVar.e) && Intrinsics.f(this.f, baVar.f) && Intrinsics.f(this.g, baVar.g) && this.h.equals(baVar.h) && Intrinsics.f(this.i, baVar.i);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        Double d = this.d;
        int iHashCode = (iA + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.e;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Boolean bool = this.f;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.g;
        int iHashCode4 = (this.h.hashCode() + ((iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31)) * 31;
        String str = this.i;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("LoginInfo(facebookId=", this.a, ", facebookToken=", this.b, ", facebookExpires=");
        phd.o(sbW, this.c, ", latitude=", this.d, ", longitude=");
        sbW.append(this.e);
        sbW.append(", subscribed=");
        sbW.append(this.f);
        sbW.append(", metric=");
        sbW.append(this.g);
        sbW.append(", country=");
        sbW.append(this.h);
        sbW.append(", appsFlyerId=");
        return u.p(sbW, this.i, ")");
    }
}
