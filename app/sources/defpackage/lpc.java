package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lpc extends xpc {
    public final long b;
    public final long c;
    public final boolean d;
    public final String e;
    public final klc f;
    public final klc g;
    public final String h;
    public final int i;
    public final String j;
    public final String k;
    public final String l;
    public final boolean m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lpc(long j, long j2, boolean z, String str, klc klcVar, klc klcVar2, String str2, int i, String str3, String str4, String str5, boolean z2) {
        super(j);
        str.getClass();
        str2.getClass();
        this.b = j;
        this.c = j2;
        this.d = z;
        this.e = str;
        this.f = klcVar;
        this.g = klcVar2;
        this.h = str2;
        this.i = i;
        this.j = str3;
        this.k = str4;
        this.l = str5;
        this.m = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lpc)) {
            return false;
        }
        lpc lpcVar = (lpc) obj;
        return this.b == lpcVar.b && this.c == lpcVar.c && this.d == lpcVar.d && Intrinsics.f(this.e, lpcVar.e) && Intrinsics.f(this.f, lpcVar.f) && Intrinsics.f(this.g, lpcVar.g) && Intrinsics.f(this.h, lpcVar.h) && this.i == lpcVar.i && Intrinsics.f(this.j, lpcVar.j) && Intrinsics.f(this.k, lpcVar.k) && Intrinsics.f(this.l, lpcVar.l) && this.m == lpcVar.m;
    }

    public final int hashCode() {
        int iA = fbu.a(jg3.b(u.b(Long.hashCode(this.b) * 31, 31, this.c), 31, this.d), 31, this.e);
        klc klcVar = this.f;
        int iHashCode = (iA + (klcVar == null ? 0 : klcVar.hashCode())) * 31;
        klc klcVar2 = this.g;
        int iA2 = d6e.a(this.i, fbu.a((iHashCode + (klcVar2 == null ? 0 : klcVar2.hashCode())) * 31, 31, this.h), 31);
        String str = this.j;
        int iHashCode2 = (iA2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.k;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.l;
        return Boolean.hashCode(this.m) + ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.b, "ReactionModel(id=", ", userRemoteId=");
        sbP.append(this.c);
        sbP.append(", isLikedByCurrentUser=");
        sbP.append(this.d);
        sbP.append(", descriptionText=");
        sbP.append(this.e);
        sbP.append(", actionLink=");
        sbP.append(this.f);
        sbP.append(", viewReactorsActionLink=");
        sbP.append(this.g);
        sbP.append(", feedItemId=");
        sbP.append(this.h);
        sbP.append(", commentCount=");
        sbP.append(this.i);
        sbP.append(", commentDescription=");
        sbP.append(this.j);
        rr4.B(sbP, ", oldestCommentsLink=", this.k, ", newestCommentsLink=", this.l);
        return coi.m(sbP, ", loading=", this.m, ")");
    }
}
