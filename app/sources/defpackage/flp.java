package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class flp {
    public final long a;
    public final String b;
    public final double c;
    public final String d;
    public final double e;
    public final String f;
    public final elp g;
    public final long h;

    public flp(long j, String str, double d, String str2, double d2, String str3, elp elpVar, long j2) {
        this.a = j;
        this.b = str;
        this.c = d;
        this.d = str2;
        this.e = d2;
        this.f = str3;
        this.g = elpVar;
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof flp)) {
            return false;
        }
        flp flpVar = (flp) obj;
        return this.a == flpVar.a && this.b.equals(flpVar.b) && Double.compare(this.c, flpVar.c) == 0 && this.d.equals(flpVar.d) && n3l.g(this.e, flpVar.e) && this.f.equals(flpVar.f) && Intrinsics.f(this.g, flpVar.g) && this.h == flpVar.h;
    }

    public final int hashCode() {
        int iA = fbu.a(jg3.a(this.e, fbu.a(jg3.a(this.c, fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31), 31, this.d), 31), 31, this.f);
        elp elpVar = this.g;
        return Long.hashCode(this.h) + ((iA + (elpVar == null ? 0 : elpVar.hashCode())) * 31);
    }

    public final String toString() {
        String strJ = d6e.j(this.a, "TrailId(value=", ")");
        String strQ0 = mbj.q0(this.b);
        String strH = u.h("AvgRating(value=", this.c, ")");
        String strB = d6e.B("Difficulty(value=", this.d, ")");
        String strK = n3l.k(this.e);
        String strB2 = d6e.B("Slug(value=", this.f, ")");
        String strJ2 = d6e.j(this.h, "VerifiedMapId(value=", ")");
        StringBuilder sbW = rr4.w("ParkTrail(id=", strJ, ", name=", strQ0, ", avgRating=");
        rr4.B(sbW, strH, ", difficulty=", strB, ", length=");
        rr4.B(sbW, strK, ", slug=", strB2, ", profilePhoto=");
        sbW.append(this.g);
        sbW.append(", verifiedMapId=");
        sbW.append(strJ2);
        sbW.append(")");
        return sbW.toString();
    }
}
