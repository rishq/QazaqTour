package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s60 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final k70 f;
    public final r60 g;
    public final String h;

    public s60(String str, String str2, String str3, String str4, String str5, k70 k70Var, r60 r60Var, String str6) {
        str3.getClass();
        str4.getClass();
        r60Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = k70Var;
        this.g = r60Var;
        this.h = str6;
    }

    public static s60 a(s60 s60Var, String str) {
        String str2 = s60Var.a;
        String str3 = s60Var.b;
        String str4 = s60Var.d;
        String str5 = s60Var.e;
        k70 k70Var = s60Var.f;
        r60 r60Var = s60Var.g;
        String str6 = s60Var.h;
        s60Var.getClass();
        str2.getClass();
        str3.getClass();
        str.getClass();
        str4.getClass();
        str5.getClass();
        r60Var.getClass();
        str6.getClass();
        return new s60(str2, str3, str, str4, str5, k70Var, r60Var, str6);
    }

    public final String b() {
        return this.c;
    }

    public final k70 c() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s60)) {
            return false;
        }
        s60 s60Var = (s60) obj;
        return Intrinsics.f(this.a, s60Var.a) && Intrinsics.f(this.b, s60Var.b) && Intrinsics.f(this.c, s60Var.c) && Intrinsics.f(this.d, s60Var.d) && Intrinsics.f(this.e, s60Var.e) && Intrinsics.f(this.f, s60Var.f) && Intrinsics.f(this.g, s60Var.g) && Intrinsics.f(this.h, s60Var.h);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
        k70 k70Var = this.f;
        return this.h.hashCode() + ((this.g.hashCode() + ((iA + (k70Var == null ? 0 : k70Var.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        String strB = d6e.B("Description(description=", this.a, ")");
        String strB2 = d6e.B("DescriptionHtml(descriptionHtml=", this.b, ")");
        String strH = sm30.H(this.c);
        String strB3 = d6e.B("NameWithoutTags(nameWithoutTags=", this.d, ")");
        String strB4 = d6e.B("Overview(overview=", this.e, ")");
        String strV = eg4.V(this.h);
        StringBuilder sbW = rr4.w("BasicInfo(description=", strB, ", descriptionHtml=", strB2, ", name=");
        rr4.B(sbW, strH, ", nameWithoutTags=", strB3, ", overview=");
        sbW.append(strB4);
        sbW.append(", profilePhoto=");
        sbW.append(this.f);
        sbW.append(", routeType=");
        sbW.append(this.g);
        sbW.append(", slug=");
        sbW.append(strV);
        sbW.append(")");
        return sbW.toString();
    }

    public /* synthetic */ s60(String str, k70 k70Var, r60 r60Var) {
        this("", "", str, "", "", k70Var, r60Var, "");
    }
}
