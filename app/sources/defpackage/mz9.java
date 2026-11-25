package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mz9 {
    public static final mz9 m = new mz9("", "", "", "", y9a.b, "", new kdr(""), "", "", "", "", false);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final List e;
    public final String f;
    public final p2j g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final boolean l;

    public mz9(String str, String str2, String str3, String str4, List list, String str5, p2j p2jVar, String str6, String str7, String str8, String str9, boolean z) {
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = list;
        this.f = str5;
        this.g = p2jVar;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = str9;
        this.l = z;
    }

    public static mz9 a(mz9 mz9Var, String str, String str2, String str3, String str4, List list, String str5, p2j p2jVar, String str6, String str7, String str8, String str9, boolean z, int i) {
        if ((i & 1) != 0) {
            str = mz9Var.a;
        }
        String str10 = str;
        if ((i & 2) != 0) {
            str2 = mz9Var.b;
        }
        String str11 = str2;
        String str12 = (i & 4) != 0 ? mz9Var.c : str3;
        String str13 = (i & 8) != 0 ? mz9Var.d : str4;
        List list2 = (i & 16) != 0 ? mz9Var.e : list;
        String str14 = (i & 32) != 0 ? mz9Var.f : str5;
        p2j p2jVar2 = (i & 64) != 0 ? mz9Var.g : p2jVar;
        String str15 = (i & 128) != 0 ? mz9Var.h : str6;
        String str16 = (i & 256) != 0 ? mz9Var.i : str7;
        String str17 = (i & 512) != 0 ? mz9Var.j : str8;
        String str18 = (i & 1024) != 0 ? mz9Var.k : str9;
        boolean z2 = (i & 2048) != 0 ? mz9Var.l : z;
        mz9Var.getClass();
        list2.getClass();
        str17.getClass();
        return new mz9(str10, str11, str12, str13, list2, str14, p2jVar2, str15, str16, str17, str18, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mz9)) {
            return false;
        }
        mz9 mz9Var = (mz9) obj;
        return this.a.equals(mz9Var.a) && this.b.equals(mz9Var.b) && this.c.equals(mz9Var.c) && this.d.equals(mz9Var.d) && Intrinsics.f(this.e, mz9Var.e) && this.f.equals(mz9Var.f) && this.g.equals(mz9Var.g) && this.h.equals(mz9Var.h) && this.i.equals(mz9Var.i) && this.j.equals(mz9Var.j) && this.k.equals(mz9Var.k) && this.l == mz9Var.l;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.l) + fbu.a(fbu.a(fbu.a(fbu.a((this.g.hashCode() + fbu.a(fbu.b(fbu.a(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f)) * 31, 31, this.h), 31, this.i), 31, this.j), 31, this.k);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("EditProfileViewState(firstName=", this.a, ", lastName=", this.b, ", email=");
        rr4.B(sbW, this.c, ", phoneNumber=", this.d, ", favoriteActivityTags=");
        sbW.append(this.e);
        sbW.append(", locationId=");
        sbW.append(this.f);
        sbW.append(", locationName=");
        sbW.append(this.g);
        sbW.append(", firstNameError=");
        sbW.append(this.h);
        sbW.append(", lastNameError=");
        rr4.B(sbW, this.i, ", emailError=", this.j, ", phoneNumberError=");
        sbW.append(this.k);
        sbW.append(", showLoading=");
        sbW.append(this.l);
        sbW.append(")");
        return sbW.toString();
    }
}
