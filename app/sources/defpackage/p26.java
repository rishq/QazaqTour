package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p26 {
    public final String a;
    public final String b;
    public final jpx c;
    public final String d;
    public final long e;
    public final sdi f;
    public final sdi g;
    public final boolean h;

    public p26(String str, String str2, jpx jpxVar, String str3, long j, sdi sdiVar, sdi sdiVar2, boolean z) {
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = jpxVar;
        this.d = str3;
        this.e = j;
        this.f = sdiVar;
        this.g = sdiVar2;
        this.h = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p26)) {
            return false;
        }
        p26 p26Var = (p26) obj;
        return this.a.equals(p26Var.a) && Intrinsics.f(this.b, p26Var.b) && Intrinsics.f(this.c, p26Var.c) && Intrinsics.f(this.d, p26Var.d) && this.e == p26Var.e && Intrinsics.f(this.f, p26Var.f) && Intrinsics.f(this.g, p26Var.g) && this.h == p26Var.h;
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        jpx jpxVar = this.c;
        int iB = u.b(fbu.a((iA + (jpxVar == null ? 0 : jpxVar.hashCode())) * 31, 31, this.d), 31, this.e);
        sdi sdiVar = this.f;
        int iHashCode = (iB + (sdiVar == null ? 0 : sdiVar.hashCode())) * 31;
        sdi sdiVar2 = this.g;
        return Boolean.hashCode(this.h) + ((iHashCode + (sdiVar2 != null ? sdiVar2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ConnectionRequestItemModel(name=", this.a, ", suggestionContextText=", this.b, ", suggestionContext=");
        sbW.append(this.c);
        sbW.append(", profileImageUrl=");
        sbW.append(this.d);
        sbW.append(", userId=");
        sbW.append(this.e);
        sbW.append(", acceptLinkModel=");
        sbW.append(this.f);
        sbW.append(", rejectLinkModel=");
        sbW.append(this.g);
        sbW.append(", isPro=");
        sbW.append(this.h);
        sbW.append(")");
        return sbW.toString();
    }
}
