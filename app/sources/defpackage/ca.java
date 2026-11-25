package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ca {
    public final String a;
    public final String b;
    public final Long c;
    public final Double d;
    public final Double e;
    public final Boolean f;
    public final Boolean g;
    public final pg2 h;
    public final String i;

    public ca(String str, String str2, Long l, Double d, Double d2, Boolean bool, Boolean bool2, pg2 pg2Var, String str3) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = l;
        this.d = d;
        this.e = d2;
        this.f = bool;
        this.g = bool2;
        this.h = pg2Var;
        this.i = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ca)) {
            return false;
        }
        ca caVar = (ca) obj;
        return Intrinsics.f(this.a, caVar.a) && Intrinsics.f(this.b, caVar.b) && Intrinsics.f(this.c, caVar.c) && Intrinsics.f(this.d, caVar.d) && Intrinsics.f(this.e, caVar.e) && Intrinsics.f(this.f, caVar.f) && Intrinsics.f(this.g, caVar.g) && this.h.equals(caVar.h) && Intrinsics.f(this.i, caVar.i);
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        Long l = this.c;
        int iHashCode = (iA + (l == null ? 0 : l.hashCode())) * 31;
        Double d = this.d;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.e;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Boolean bool = this.f;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.g;
        int iHashCode5 = (this.h.hashCode() + ((iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31)) * 31;
        String str = this.i;
        return (iHashCode5 + (str != null ? str.hashCode() : 0)) * 28629151;
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("LoginInfo(facebookId=", this.a, ", facebookToken=", this.b, ", facebookExpires=");
        sbW.append(this.c);
        sbW.append(", latitude=");
        sbW.append(this.d);
        sbW.append(", longitude=");
        sbW.append(this.e);
        sbW.append(", subscribed=");
        sbW.append(this.f);
        sbW.append(", metric=");
        sbW.append(this.g);
        sbW.append(", country=");
        sbW.append(this.h);
        sbW.append(", appsFlyerId=");
        return u.p(sbW, this.i, ", createSession=null, referralCode=null, sig=null, zip=null, limitedLogin=null)");
    }
}
