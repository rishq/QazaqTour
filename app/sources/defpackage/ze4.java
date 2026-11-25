package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ze4 {
    public static final he4 Companion = new he4();
    public static final xvh[] m = {null, null, null, null, null, myh.a(f2i.PUBLICATION, new au1(27)), null, null, null, null, null, null};
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final se4 f;
    public final String g;
    public final String h;
    public final ye4 i;
    public final ke4 j;
    public final String k;
    public final ne4 l;

    public /* synthetic */ ze4(int i, long j, String str, String str2, String str3, String str4, se4 se4Var, String str5, String str6, ye4 ye4Var, ke4 ke4Var, String str7, ne4 ne4Var) {
        if (511 != (i & 511)) {
            waj.j0(i, 511, ge4.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = se4Var;
        this.g = str5;
        this.h = str6;
        this.i = ye4Var;
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = ke4Var;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str7;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = ne4Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ze4)) {
            return false;
        }
        ze4 ze4Var = (ze4) obj;
        return this.a == ze4Var.a && Intrinsics.f(this.b, ze4Var.b) && Intrinsics.f(this.c, ze4Var.c) && Intrinsics.f(this.d, ze4Var.d) && Intrinsics.f(this.e, ze4Var.e) && this.f == ze4Var.f && Intrinsics.f(this.g, ze4Var.g) && Intrinsics.f(this.h, ze4Var.h) && Intrinsics.f(this.i, ze4Var.i) && Intrinsics.f(this.j, ze4Var.j) && Intrinsics.f(this.k, ze4Var.k) && Intrinsics.f(this.l, ze4Var.l);
    }

    public final int hashCode() {
        int iHashCode = (this.i.hashCode() + fbu.a(fbu.a((this.f.hashCode() + fbu.a(fbu.a(fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e)) * 31, 31, this.g), 31, this.h)) * 31;
        ke4 ke4Var = this.j;
        int iHashCode2 = (iHashCode + (ke4Var == null ? 0 : ke4Var.hashCode())) * 31;
        String str = this.k;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        ne4 ne4Var = this.l;
        return iHashCode3 + (ne4Var != null ? ne4Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "ChallengeMetadataApiResponse(id=", ", uid=", this.b);
        rr4.B(sbS, ", title=", this.c, ", subtitle=", this.d);
        sbS.append(", logoUrl=");
        sbS.append(this.e);
        sbS.append(", status=");
        sbS.append(this.f);
        rr4.B(sbS, ", startsOn=", this.g, ", endsOn=", this.h);
        sbS.append(", userProgress=");
        sbS.append(this.i);
        sbS.append(", socialProof=");
        sbS.append(this.j);
        sbS.append(", shareUrl=");
        sbS.append(this.k);
        sbS.append(", sponsor=");
        sbS.append(this.l);
        sbS.append(")");
        return sbS.toString();
    }
}
