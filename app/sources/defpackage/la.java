package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class la {
    public final String a;
    public final pg2 b;
    public final String c;
    public final String d;
    public final String e;
    public final Double f;
    public final Double g;
    public final Boolean h;
    public final String i;
    public final Boolean j;

    public la(String str, pg2 pg2Var, String str2, String str3, String str4, Double d, Double d2, Boolean bool, String str5, Boolean bool2) {
        d6e.z(str2, str3, str4, str5);
        this.a = str;
        this.b = pg2Var;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = d;
        this.g = d2;
        this.h = bool;
        this.i = str5;
        this.j = bool2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof la)) {
            return false;
        }
        la laVar = (la) obj;
        return Intrinsics.f(this.a, laVar.a) && this.b.equals(laVar.b) && Intrinsics.f(this.c, laVar.c) && Intrinsics.f(this.d, laVar.d) && Intrinsics.f(this.e, laVar.e) && Intrinsics.f(this.f, laVar.f) && Intrinsics.f(this.g, laVar.g) && Intrinsics.f(this.h, laVar.h) && Intrinsics.f(this.i, laVar.i) && Intrinsics.f(this.j, laVar.j);
    }

    public final int hashCode() {
        String str = this.a;
        int iA = fbu.a(fbu.a(fbu.a((this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31, 31, this.c), 31, this.d), 31, this.e);
        Double d = this.f;
        int iHashCode = (iA + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.g;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Boolean bool = this.h;
        int iA2 = fbu.a((iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31, 961, this.i);
        Boolean bool2 = this.j;
        return (iA2 + (bool2 != null ? bool2.hashCode() : 0)) * 961;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RegistrationInfo(appsFlyerId=");
        sb.append(this.a);
        sb.append(", country=");
        sb.append(this.b);
        sb.append(", email=");
        rr4.B(sb, this.c, ", firstName=", this.d, ", lastName=");
        phd.o(sb, this.e, ", latitude=", this.f, ", longitude=");
        sb.append(this.g);
        sb.append(", metric=");
        sb.append(this.h);
        sb.append(", password=");
        sb.append(this.i);
        sb.append(", referralCode=null, subscribed=");
        sb.append(this.j);
        sb.append(", username=null, zip=null)");
        return sb.toString();
    }
}
