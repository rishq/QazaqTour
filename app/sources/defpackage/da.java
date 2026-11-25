package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class da {
    public final String a;
    public final String b;
    public final pg2 c;
    public final Double d;
    public final Double e;
    public final Boolean f;
    public final Boolean g;

    public da(String str, String str2, pg2 pg2Var, Double d, Double d2, Boolean bool, Boolean bool2) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = pg2Var;
        this.d = d;
        this.e = d2;
        this.f = bool;
        this.g = bool2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof da)) {
            return false;
        }
        da daVar = (da) obj;
        return Intrinsics.f(this.a, daVar.a) && Intrinsics.f(this.b, daVar.b) && this.c.equals(daVar.c) && this.d.equals(daVar.d) && this.e.equals(daVar.e) && this.f.equals(daVar.f) && this.g.equals(daVar.g);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return cy3.c(this.g, (((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 961)) * 31)) * 31)) * 961) - 1408438719) * 29791, 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("LoginInfo(googleToken=", this.a, ", appsflyerId=", this.b, ", country=");
        sbW.append(this.c);
        sbW.append(", createSession=null, latitude=");
        sbW.append(this.d);
        sbW.append(", longitude=");
        sbW.append(this.e);
        sbW.append(", metric=");
        sbW.append(this.f);
        sbW.append(", oneTap=null, packageName=com.alltrails.alltrails, referralCode=null, sig=null, subscribed=");
        sbW.append(this.g);
        sbW.append(", zip=null)");
        return sbW.toString();
    }
}
