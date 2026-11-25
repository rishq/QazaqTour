package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class liz extends piz {
    public final y60 a;
    public final String b;
    public final ArrayList c;
    public final String d;
    public final String e;
    public final int f;
    public final String g;
    public final String h;
    public final String i;
    public final h80 j;
    public final int k;
    public final apy l;

    public liz(y60 y60Var, String str, ArrayList arrayList, String str2, String str3, int i, String str4, String str5, String str6, h80 h80Var, int i2) {
        y60Var.getClass();
        str.getClass();
        str2.getClass();
        str5.getClass();
        str6.getClass();
        h80Var.getClass();
        this.a = y60Var;
        this.b = str;
        this.c = arrayList;
        this.d = str2;
        this.e = str3;
        this.f = i;
        this.g = str4;
        this.h = str5;
        this.i = str6;
        this.j = h80Var;
        this.k = i2;
        this.l = new apy(str5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof liz)) {
            return false;
        }
        liz lizVar = (liz) obj;
        return Intrinsics.f(this.a, lizVar.a) && Intrinsics.f(this.b, lizVar.b) && this.c.equals(lizVar.c) && Intrinsics.f(this.d, lizVar.d) && this.e.equals(lizVar.e) && this.f == lizVar.f && this.g.equals(lizVar.g) && Intrinsics.f(this.h, lizVar.h) && Intrinsics.f(this.i, lizVar.i) && Intrinsics.f(this.j, lizVar.j) && this.k == lizVar.k;
    }

    public final int hashCode() {
        return Integer.hashCode(this.k) + ((this.j.hashCode() + fbu.a(fbu.a(jg3.b(fbu.a(d6e.a(this.f, fbu.a(fbu.a(jwo.c(this.c, fbu.a(this.a.hashCode() * 31, 31, this.b), 31), 31, this.d), 31, this.e), 31), 31, this.g), 31, false), 31, this.h), 961, this.i)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CoreUiModel(id=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", subtitleItems=");
        sb.append(this.c);
        sb.append(", locationText=");
        sb.append(this.d);
        sb.append(", lengthAndTimeText=");
        fbu.s(this.f, this.e, ", imageCount=", ", profilePhotoUrl=", sb);
        rr4.B(sb, this.g, ", forExploreListPage=false, imageContentDescription=", this.h, ", staticMapUrl=");
        sb.append(this.i);
        sb.append(", parkId=null, difficulty=");
        sb.append(this.j);
        sb.append(", reviewCount=");
        return d6e.q(sb, ")", this.k);
    }
}
