package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ma {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Double e;
    public final Double f;
    public final boolean g;
    public final Boolean h;
    public final pg2 i;
    public final String j;

    public ma(String str, String str2, String str3, String str4, Double d, Double d2, boolean z, Boolean bool, pg2 pg2Var, String str5) {
        d6e.z(str, str2, str3, str4);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = d;
        this.f = d2;
        this.g = z;
        this.h = bool;
        this.i = pg2Var;
        this.j = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ma)) {
            return false;
        }
        ma maVar = (ma) obj;
        return Intrinsics.f(this.a, maVar.a) && Intrinsics.f(this.b, maVar.b) && Intrinsics.f(this.c, maVar.c) && Intrinsics.f(this.d, maVar.d) && Intrinsics.f(this.e, maVar.e) && Intrinsics.f(this.f, maVar.f) && this.g == maVar.g && this.h.equals(maVar.h) && this.i.equals(maVar.i) && Intrinsics.f(this.j, maVar.j);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        Double d = this.e;
        int iHashCode = (iA + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.f;
        int iHashCode2 = (this.i.hashCode() + cy3.c(this.h, jg3.b((iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31, 31, this.g), 31)) * 31;
        String str = this.j;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("RegistrationInfo(email=", this.a, ", password=", this.b, ", firstName=");
        rr4.B(sbW, this.c, ", lastName=", this.d, ", latitude=");
        phd.n(sbW, this.e, ", longitude=", this.f, ", subscribed=");
        sbW.append(this.g);
        sbW.append(", metric=");
        sbW.append(this.h);
        sbW.append(", country=");
        sbW.append(this.i);
        sbW.append(", appsFlyerId=");
        sbW.append(this.j);
        sbW.append(")");
        return sbW.toString();
    }
}
