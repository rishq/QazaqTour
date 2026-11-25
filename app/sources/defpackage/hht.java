package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hht {
    public final long a;
    public final Long b;
    public final long c;
    public final String d;
    public final String e;
    public final Long f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final int k;
    public final Integer l;
    public final boolean m;
    public final String n;
    public final fht o;
    public final eht p;
    public final ght q;

    public hht(long j, Long l, long j2, String str, String str2, Long l2, String str3, String str4, String str5, String str6, int i, Integer num, boolean z, String str7, fht fhtVar, eht ehtVar, ght ghtVar) {
        d6e.y(str, str6, str7);
        this.a = j;
        this.b = l;
        this.c = j2;
        this.d = str;
        this.e = str2;
        this.f = l2;
        this.g = str3;
        this.h = str4;
        this.i = str5;
        this.j = str6;
        this.k = i;
        this.l = num;
        this.m = z;
        this.n = str7;
        this.o = fhtVar;
        this.p = ehtVar;
        this.q = ghtVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hht)) {
            return false;
        }
        hht hhtVar = (hht) obj;
        return this.a == hhtVar.a && Intrinsics.f(this.b, hhtVar.b) && this.c == hhtVar.c && Intrinsics.f(this.d, hhtVar.d) && Intrinsics.f(this.e, hhtVar.e) && Intrinsics.f(this.f, hhtVar.f) && Intrinsics.f(this.g, hhtVar.g) && Intrinsics.f(this.h, hhtVar.h) && Intrinsics.f(this.i, hhtVar.i) && Intrinsics.f(this.j, hhtVar.j) && this.k == hhtVar.k && Intrinsics.f(this.l, hhtVar.l) && this.m == hhtVar.m && Intrinsics.f(this.n, hhtVar.n) && Intrinsics.f(this.o, hhtVar.o) && Intrinsics.f(this.p, hhtVar.p) && Intrinsics.f(this.q, hhtVar.q);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        Long l = this.b;
        int iA = fbu.a(u.b((iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31, this.c), 31, this.d);
        String str = this.e;
        int iHashCode2 = (iA + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.f;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str2 = this.g;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.h;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.i;
        int iA2 = d6e.a(this.k, fbu.a((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.j), 31);
        Integer num = this.l;
        int iA3 = fbu.a(jg3.b((iA2 + (num == null ? 0 : num.hashCode())) * 31, 31, this.m), 31, this.n);
        fht fhtVar = this.o;
        int iHashCode6 = (iA3 + (fhtVar == null ? 0 : fhtVar.hashCode())) * 31;
        eht ehtVar = this.p;
        int iHashCode7 = (iHashCode6 + (ehtVar == null ? 0 : ehtVar.hashCode())) * 31;
        ght ghtVar = this.q;
        return iHashCode7 + (ghtVar != null ? ghtVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbU = d6e.u("ReviewDataEntity(localId=", this.a, ", canonicalId=", this.b);
        u.B(this.c, ", canonicalTrailId=", ", createdAt=", sbU);
        rr4.B(sbU, this.d, ", updatedAt=", this.e, ", userRemoteId=");
        h18.s(sbU, this.f, ", comment=", this.g, ", commentOriginal=");
        rr4.B(sbU, this.h, ", commentLocale=", this.i, ", date=");
        fbu.s(this.k, this.j, ", rating=", ", difficulty=", sbU);
        sbU.append(this.l);
        sbU.append(", isFirstReview=");
        sbU.append(this.m);
        sbU.append(", trailName=");
        sbU.append(this.n);
        sbU.append(", reviewActivityType=");
        sbU.append(this.o);
        sbU.append(", associatedRecording=");
        sbU.append(this.p);
        sbU.append(", votes=");
        sbU.append(this.q);
        sbU.append(")");
        return sbU.toString();
    }
}
