package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s3v implements y3v {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Long e;
    public final String f;
    public final String g;
    public final xob h;
    public final List i;
    public final List j;

    public s3v(String str, String str2, String str3, String str4, Long l, String str5, String str6, xob xobVar, List list, List list2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str6.getClass();
        xobVar.getClass();
        list.getClass();
        list2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = l;
        this.f = str5;
        this.g = str6;
        this.h = xobVar;
        this.i = list;
        this.j = list2;
    }

    @Override // defpackage.y3v
    public final String a() {
        return this.c;
    }

    @Override // defpackage.y3v
    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s3v)) {
            return false;
        }
        s3v s3vVar = (s3v) obj;
        return Intrinsics.f(this.a, s3vVar.a) && Intrinsics.f(this.b, s3vVar.b) && Intrinsics.f(this.c, s3vVar.c) && Intrinsics.f(this.d, s3vVar.d) && Intrinsics.f(this.e, s3vVar.e) && Intrinsics.f(this.f, s3vVar.f) && Intrinsics.f(this.g, s3vVar.g) && this.h == s3vVar.h && Intrinsics.f(this.i, s3vVar.i) && Intrinsics.f(this.j, s3vVar.j);
    }

    @Override // defpackage.y3v
    public final String getName() {
        return this.a;
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        Long l = this.e;
        int iHashCode = (iA + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.f;
        return this.j.hashCode() + fbu.b((this.h.hashCode() + fbu.a((iHashCode + (str != null ? str.hashCode() : 0)) * 31, 31, this.g)) * 31, 31, this.i);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Park(name=", this.a, ", highlightedName=", this.b, ", objectId=");
        rr4.B(sbW, this.c, ", subtext=", this.d, ", id=");
        h18.s(sbW, this.e, ", queryId=", this.f, ", shortName=");
        sbW.append(this.g);
        sbW.append(", areaType=");
        sbW.append(this.h);
        sbW.append(", relatedGuides=");
        sbW.append(this.i);
        sbW.append(", relatedLists=");
        sbW.append(this.j);
        sbW.append(")");
        return sbW.toString();
    }

    public s3v(String str, String str2, String str3, String str4, Long l, xob xobVar, List list) {
        this(str, str2, str3, str4, l, null, "", xobVar, list, y9a.b);
    }
}
