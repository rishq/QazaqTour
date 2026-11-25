package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w60 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;
    public final String g;
    public final boolean h;

    public w60(String str, String str2, String str3, String str4, String str5, boolean z, String str6, boolean z2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = z;
        this.g = str6;
        this.h = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w60)) {
            return false;
        }
        w60 w60Var = (w60) obj;
        return this.a.equals(w60Var.a) && this.b.equals(w60Var.b) && this.c.equals(w60Var.c) && this.d.equals(w60Var.d) && this.e.equals(w60Var.e) && this.f == w60Var.f && this.g.equals(w60Var.g) && this.h == w60Var.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + fbu.a(jg3.b(fbu.a(fbu.a(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        String strB = d6e.B("ExtendedInfoDescription(description=", this.a, ")");
        String strB2 = d6e.B("ExtendedInfoGettingThere(gettingThere=", this.b, ")");
        String strB3 = d6e.B("ExtendedInfoParkingFacilities(facilities=", this.c, ")");
        String strB4 = d6e.B("ExtendedInfoContactInfo(contactInfo=", this.d, ")");
        String strB5 = d6e.B("ExtendedInfoTips(tips=", this.e, ")");
        String strN = rr4.n("ExtendedInfoLowCellService(lowCellService=", ")", this.f);
        String strB6 = d6e.B("ExtendedInfoAccessibility(value=", this.g, ")");
        String strN2 = rr4.n("ExtendedInfoHasVisitations(value=", ")", this.h);
        StringBuilder sbW = rr4.w("ExtendedInfo(description=", strB, ", gettingThere=", strB2, ", parkingFacilities=");
        rr4.B(sbW, strB3, ", contactInfo=", strB4, ", tips=");
        rr4.B(sbW, strB5, ", lowCellService=", strN, ", accessibility=");
        return rr4.r(sbW, strB6, ", hasVisitations=", strN2, ")");
    }
}
