package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t3v implements y3v {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Long e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final apb j;
    public final List k;

    public t3v(String str, String str2, String str3, String str4, Long l, String str5, String str6, String str7, String str8, apb apbVar, List list) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str6.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = l;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = apbVar;
        this.k = list;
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
        if (!(obj instanceof t3v)) {
            return false;
        }
        t3v t3vVar = (t3v) obj;
        return Intrinsics.f(this.a, t3vVar.a) && Intrinsics.f(this.b, t3vVar.b) && Intrinsics.f(this.c, t3vVar.c) && Intrinsics.f(this.d, t3vVar.d) && Intrinsics.f(this.e, t3vVar.e) && Intrinsics.f(this.f, t3vVar.f) && Intrinsics.f(this.g, t3vVar.g) && Intrinsics.f(this.h, t3vVar.h) && Intrinsics.f(this.i, t3vVar.i) && this.j == t3vVar.j && Intrinsics.f(this.k, t3vVar.k);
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
        int iA2 = fbu.a((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.g);
        String str2 = this.h;
        int iHashCode2 = (iA2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.i;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        apb apbVar = this.j;
        return this.k.hashCode() + ((iHashCode3 + (apbVar != null ? apbVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Place(name=", this.a, ", highlightedName=", this.b, ", objectId=");
        rr4.B(sbW, this.c, ", subtext=", this.d, ", id=");
        h18.s(sbW, this.e, ", queryId=", this.f, ", shortName=");
        rr4.B(sbW, this.g, ", stateName=", this.h, ", countryName=");
        sbW.append(this.i);
        sbW.append(", placeSubType=");
        sbW.append(this.j);
        sbW.append(", relatedLists=");
        return u.l(")", sbW, this.k);
    }

    public t3v(String str, String str2, String str3, String str4, Long l, String str5, String str6, apb apbVar) {
        this(str, str2, str3, str4, l, null, "", str5, str6, apbVar, y9a.b);
    }
}
