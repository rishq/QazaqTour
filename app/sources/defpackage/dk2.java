package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dk2 implements s63 {
    public final zg2 a;
    public final boolean b;
    public final String c;
    public final cpy d;
    public final String e;
    public final cpy f;
    public final String g;
    public final String h;
    public final x0 i;
    public final zvz j;

    public dk2(zg2 zg2Var, boolean z, String str, cpy cpyVar, String str2, cpy cpyVar2, String str3, String str4, x0 x0Var, zvz zvzVar) {
        zg2Var.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = zg2Var;
        this.b = z;
        this.c = str;
        this.d = cpyVar;
        this.e = str2;
        this.f = cpyVar2;
        this.g = str3;
        this.h = str4;
        this.i = x0Var;
        this.j = zvzVar;
    }

    public static dk2 a(zg2 zg2Var, boolean z, String str, cpy cpyVar, String str2, cpy cpyVar2, String str3, String str4, x0 x0Var, zvz zvzVar) {
        zg2Var.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new dk2(zg2Var, z, str, cpyVar, str2, cpyVar2, str3, str4, x0Var, zvzVar);
    }

    public final x0 b() {
        return this.i;
    }

    public final cpy c() {
        return this.d;
    }

    public final String d() {
        return this.c;
    }

    public final String e() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dk2)) {
            return false;
        }
        dk2 dk2Var = (dk2) obj;
        return Intrinsics.f(this.a, dk2Var.a) && this.b == dk2Var.b && Intrinsics.f(this.c, dk2Var.c) && Intrinsics.f(this.d, dk2Var.d) && Intrinsics.f(this.e, dk2Var.e) && Intrinsics.f(this.f, dk2Var.f) && Intrinsics.f(this.g, dk2Var.g) && Intrinsics.f(this.h, dk2Var.h) && Intrinsics.f(this.i, dk2Var.i) && Intrinsics.f(this.j, dk2Var.j);
    }

    public final zg2 f() {
        return this.a;
    }

    public final String g() {
        return this.h;
    }

    public final cpy h() {
        return this.f;
    }

    public final int hashCode() {
        int iA = fbu.a(jg3.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        cpy cpyVar = this.d;
        int iA2 = fbu.a((iA + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31, 31, this.e);
        cpy cpyVar2 = this.f;
        int iA3 = fbu.a(fbu.a((iA2 + (cpyVar2 == null ? 0 : cpyVar2.hashCode())) * 31, 31, this.g), 31, this.h);
        x0 x0Var = this.i;
        int iHashCode = (iA3 + (x0Var == null ? 0 : x0Var.hashCode())) * 31;
        zvz zvzVar = this.j;
        return iHashCode + (zvzVar != null ? zvzVar.hashCode() : 0);
    }

    public final String i() {
        return this.e;
    }

    public final zvz j() {
        return this.j;
    }

    public final boolean k() {
        return this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AuthSheetState(headerConfig=");
        sb.append(this.a);
        sb.append(", isLoading=");
        sb.append(this.b);
        sb.append(", emailInputText=");
        sb.append(this.c);
        sb.append(", emailErrorText=");
        sb.append(this.d);
        sb.append(", passwordInputText=");
        sb.append(this.e);
        sb.append(", passwordErrorText=");
        sb.append(this.f);
        sb.append(", firstNameInputText=");
        rr4.B(sb, this.g, ", lastNameInputText=", this.h, ", authSnackbarState=");
        sb.append(this.i);
        sb.append(", visibleDialog=");
        sb.append(this.j);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ dk2() {
        this(nat.P(bg2.b), false, "", null, "", null, "", "", null, null);
    }
}
