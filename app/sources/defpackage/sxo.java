package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sxo {
    public final long a;
    public final String b;
    public final Long c;
    public final Double d;
    public final String e;
    public final Integer f;
    public final n3l g;
    public final String h;
    public final String i;
    public final String j;
    public final sqh k;
    public final sqh l;
    public final Integer m;
    public final String n;
    public final p3h o;

    public sxo(long j, String str, Long l, Double d, String str2, Integer num, n3l n3lVar, String str3, String str4, String str5, sqh sqhVar, sqh sqhVar2, Integer num2, String str6, p3h p3hVar) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = l;
        this.d = d;
        this.e = str2;
        this.f = num;
        this.g = n3lVar;
        this.h = str3;
        this.i = str4;
        this.j = str5;
        this.k = sqhVar;
        this.l = sqhVar2;
        this.m = num2;
        this.n = str6;
        this.o = p3hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sxo)) {
            return false;
        }
        sxo sxoVar = (sxo) obj;
        return this.a == sxoVar.a && Intrinsics.f(this.b, sxoVar.b) && Intrinsics.f(this.c, sxoVar.c) && Intrinsics.f(this.d, sxoVar.d) && Intrinsics.f(this.e, sxoVar.e) && Intrinsics.f(this.f, sxoVar.f) && Intrinsics.f(this.g, sxoVar.g) && Intrinsics.f(this.h, sxoVar.h) && Intrinsics.f(this.i, sxoVar.i) && Intrinsics.f(this.j, sxoVar.j) && Intrinsics.f(this.k, sxoVar.k) && Intrinsics.f(this.l, sxoVar.l) && Intrinsics.f(this.m, sxoVar.m) && Intrinsics.f(this.n, sxoVar.n) && Intrinsics.f(this.o, sxoVar.o);
    }

    public final int hashCode() {
        int iA = fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
        Long l = this.c;
        int iHashCode = (iA + (l == null ? 0 : l.hashCode())) * 31;
        Double d = this.d;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        String str = this.e;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        n3l n3lVar = this.g;
        int iHashCode5 = (iHashCode4 + (n3lVar == null ? 0 : Double.hashCode(n3lVar.a))) * 31;
        String str2 = this.h;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.i;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.j;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        sqh sqhVar = this.k;
        int iHashCode9 = (iHashCode8 + (sqhVar == null ? 0 : sqhVar.hashCode())) * 31;
        sqh sqhVar2 = this.l;
        int iHashCode10 = (iHashCode9 + (sqhVar2 == null ? 0 : sqhVar2.hashCode())) * 31;
        Integer num2 = this.m;
        int iHashCode11 = (iHashCode10 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str5 = this.n;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        p3h p3hVar = this.o;
        return iHashCode12 + (p3hVar != null ? p3hVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "PageUiTrail(trailId=", ", name=", this.b);
        sbS.append(", verifiedMapId=");
        sbS.append(this.c);
        sbS.append(", avgRating=");
        sbS.append(this.d);
        sbS.append(", difficulty=");
        sbS.append(this.e);
        sbS.append(", difficultyRating=");
        sbS.append(this.f);
        sbS.append(", length=");
        sbS.append(this.g);
        sbS.append(", locationLabel=");
        sbS.append(this.h);
        rr4.B(sbS, ", slug=", this.i, ", profilePhotoUrl=", this.j);
        sbS.append(", geoloc=");
        sbS.append(this.k);
        sbS.append(", clusterGeoloc=");
        sbS.append(this.l);
        sbS.append(", durationMinutes=");
        sbS.append(this.m);
        sbS.append(", estimatedTimeToComplete=");
        sbS.append(this.n);
        sbS.append(", eventProperties=");
        sbS.append(this.o);
        sbS.append(")");
        return sbS.toString();
    }
}
