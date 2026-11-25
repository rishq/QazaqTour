package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a36 {
    public final String a;
    public final boolean b;
    public final String c;
    public final jpx d;
    public final String e;
    public final long f;
    public final x0 g;
    public final sdi h;
    public final boolean i;
    public final sdi j;
    public final boolean k;

    public a36(String str, boolean z, String str2, jpx jpxVar, String str3, long j, x0 x0Var, sdi sdiVar, boolean z2, sdi sdiVar2) {
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = z;
        this.c = str2;
        this.d = jpxVar;
        this.e = str3;
        this.f = j;
        this.g = x0Var;
        this.h = sdiVar;
        this.i = z2;
        this.j = sdiVar2;
        this.k = sdiVar2 != null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a36)) {
            return false;
        }
        a36 a36Var = (a36) obj;
        return this.a.equals(a36Var.a) && this.b == a36Var.b && Intrinsics.f(this.c, a36Var.c) && Intrinsics.f(this.d, a36Var.d) && Intrinsics.f(this.e, a36Var.e) && this.f == a36Var.f && this.g.equals(a36Var.g) && Intrinsics.f(this.h, a36Var.h) && this.i == a36Var.i && Intrinsics.f(this.j, a36Var.j);
    }

    public final int hashCode() {
        int iA = fbu.a(jg3.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        jpx jpxVar = this.d;
        int iHashCode = (this.g.hashCode() + u.b(fbu.a((iA + (jpxVar == null ? 0 : jpxVar.hashCode())) * 31, 31, this.e), 31, this.f)) * 31;
        sdi sdiVar = this.h;
        int iB = jg3.b((iHashCode + (sdiVar == null ? 0 : sdiVar.hashCode())) * 31, 31, this.i);
        sdi sdiVar2 = this.j;
        return iB + (sdiVar2 != null ? sdiVar2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbR = sh5.r(this.b, "ConnectionSuggestionItemModel(name=", this.a, ", isPro=", ", suggestionContextText=");
        sbR.append(this.c);
        sbR.append(", suggestionContext=");
        sbR.append(this.d);
        sbR.append(", profileImageUrl=");
        sh5.t(this.f, this.e, ", userId=", sbR);
        sbR.append(", connectionButtonStatus=");
        sbR.append(this.g);
        sbR.append(", action=");
        sbR.append(this.h);
        sbR.append(", isLoading=");
        sbR.append(this.i);
        sbR.append(", dismissAction=");
        sbR.append(this.j);
        sbR.append(")");
        return sbR.toString();
    }
}
