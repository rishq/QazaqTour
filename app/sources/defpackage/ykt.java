package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ykt {
    public final boolean a;
    public final xlt b;
    public final String c;
    public final Float d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final tfg i;
    public final wkt j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final tfg p;
    public final String q;
    public final String r;
    public final String s;
    public final String t;
    public final boolean u;
    public final cot v;
    public final boolean w;
    public final ylt x;

    public ykt(boolean z, xlt xltVar, String str, Float f, String str2, String str3, String str4, String str5, tfg tfgVar, wkt wktVar, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, tfg tfgVar2, String str6, String str7, String str8, String str9, boolean z7, cot cotVar, boolean z8, ylt yltVar) {
        xltVar.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        tfgVar.getClass();
        wktVar.getClass();
        tfgVar2.getClass();
        this.a = z;
        this.b = xltVar;
        this.c = str;
        this.d = f;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = str5;
        this.i = tfgVar;
        this.j = wktVar;
        this.k = z2;
        this.l = z3;
        this.m = z4;
        this.n = z5;
        this.o = z6;
        this.p = tfgVar2;
        this.q = str6;
        this.r = str7;
        this.s = str8;
        this.t = str9;
        this.u = z7;
        this.v = cotVar;
        this.w = z8;
        this.x = yltVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ykt)) {
            return false;
        }
        ykt yktVar = (ykt) obj;
        return this.a == yktVar.a && Intrinsics.f(this.b, yktVar.b) && Intrinsics.f(this.c, yktVar.c) && Intrinsics.f(this.d, yktVar.d) && Intrinsics.f(this.e, yktVar.e) && Intrinsics.f(this.f, yktVar.f) && Intrinsics.f(this.g, yktVar.g) && Intrinsics.f(this.h, yktVar.h) && Intrinsics.f(this.i, yktVar.i) && Intrinsics.f(this.j, yktVar.j) && this.k == yktVar.k && this.l == yktVar.l && this.m == yktVar.m && this.n == yktVar.n && this.o == yktVar.o && Intrinsics.f(this.p, yktVar.p) && Intrinsics.f(this.q, yktVar.q) && Intrinsics.f(this.r, yktVar.r) && Intrinsics.f(this.s, yktVar.s) && Intrinsics.f(this.t, yktVar.t) && this.u == yktVar.u && Intrinsics.f(this.v, yktVar.v) && this.w == yktVar.w && Intrinsics.f(this.x, yktVar.x);
    }

    public final int hashCode() {
        int iA = fbu.a((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31, 31, this.c);
        Float f = this.d;
        int iB = fbu.b(jg3.b(jg3.b(jg3.b(jg3.b(jg3.b((this.j.hashCode() + fbu.b(fbu.a(fbu.a(fbu.a(fbu.a((iA + (f == null ? 0 : f.hashCode())) * 31, 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i.b)) * 31, 31, this.k), 31, this.l), 31, this.m), 31, this.n), 31, this.o), 31, this.p.b);
        String str = this.q;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.r;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.s;
        int iB2 = jg3.b((this.v.hashCode() + jg3.b(fbu.a((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.t), 31, this.u)) * 31, 31, this.w);
        ylt yltVar = this.x;
        return iB2 + (yltVar != null ? yltVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReviewItemDataViewState(followStatusButtonVisibility=");
        sb.append(this.a);
        sb.append(", followStatusViewState=");
        sb.append(this.b);
        sb.append(", userDisplayName=");
        sb.append(this.c);
        sb.append(", rating=");
        sb.append(this.d);
        sb.append(", timeDescription=");
        rr4.B(sb, this.e, ", profileImageUrl=", this.f, ", relatedActivityLink=");
        rr4.B(sb, this.g, ", replyTimeDescription=", this.h, ", activityTags=");
        sb.append(this.i);
        sb.append(", commentData=");
        sb.append(this.j);
        sb.append(", defaultCommentContainerVisibility=");
        cy3.r(", commentVisibility=", ", firstCommentContainerVisibility=", sb, this.k, this.l);
        cy3.r(", replyVisibility=", ", relatedActivityVisibility=", sb, this.m, this.n);
        sb.append(this.o);
        sb.append(", ratingReasonTags=");
        sb.append(this.p);
        sb.append(", parkingText=");
        rr4.B(sb, this.q, ", conditionsText=", this.r, ", difficultyText=");
        rr4.B(sb, this.s, ", activityType=", this.t, ", belongsToCurrentUser=");
        sb.append(this.u);
        sb.append(", remoteIds=");
        sb.append(this.v);
        sb.append(", isMenuAvailable=");
        sb.append(this.w);
        sb.append(", helpfulData=");
        sb.append(this.x);
        sb.append(")");
        return sb.toString();
    }
}
