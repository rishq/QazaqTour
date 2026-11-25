package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ypa {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final qph f;
    public final Double g;
    public final boolean h;
    public final String i;
    public final String j;

    public ypa(long j, long j2, String str, String str2, String str3, qph qphVar, Double d, boolean z, String str4, String str5) {
        str.getClass();
        str2.getClass();
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = qphVar;
        this.g = d;
        this.h = z;
        this.i = str4;
        this.j = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ypa)) {
            return false;
        }
        ypa ypaVar = (ypa) obj;
        return this.a == ypaVar.a && this.b == ypaVar.b && Intrinsics.f(this.c, ypaVar.c) && Intrinsics.f(this.d, ypaVar.d) && Intrinsics.f(this.e, ypaVar.e) && this.f.equals(ypaVar.f) && Intrinsics.f(this.g, ypaVar.g) && this.h == ypaVar.h && Intrinsics.f(this.i, ypaVar.i) && Intrinsics.f(this.j, ypaVar.j);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        int iHashCode = (this.f.hashCode() + ((iA + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        Double d = this.g;
        int iB = jg3.b((iHashCode + (d == null ? 0 : d.hashCode())) * 31, 31, this.h);
        String str2 = this.i;
        int iHashCode2 = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.j;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityLandmarkLensPoi(_rowId=", ", canonicalPoiId=");
        jg3.j(this.b, ", name=", this.c, sbP);
        rr4.B(sbP, ", subType=", this.d, ", typeLabel=", this.e);
        sbP.append(", coordinates=");
        sbP.append(this.f);
        sbP.append(", popularity=");
        sbP.append(this.g);
        sbP.append(", hasProfilePhoto=");
        sbP.append(this.h);
        sbP.append(", category=");
        sbP.append(this.i);
        return u.q(sbP, ", locationLabel=", this.j, ")");
    }
}
