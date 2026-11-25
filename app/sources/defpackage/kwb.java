package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kwb extends pwb {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final Integer h;
    public final List i;
    public final List j;
    public final ppx k;

    public kwb(String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, List list, List list2, ppx ppxVar) {
        str2.getClass();
        str3.getClass();
        list.getClass();
        list2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = num;
        this.i = list;
        this.j = list2;
        this.k = ppxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kwb)) {
            return false;
        }
        kwb kwbVar = (kwb) obj;
        return this.a.equals(kwbVar.a) && Intrinsics.f(this.b, kwbVar.b) && Intrinsics.f(this.c, kwbVar.c) && Intrinsics.f(this.d, kwbVar.d) && Intrinsics.f(this.e, kwbVar.e) && Intrinsics.f(this.f, kwbVar.f) && Intrinsics.f(this.g, kwbVar.g) && Intrinsics.f(this.h, kwbVar.h) && Intrinsics.f(this.i, kwbVar.i) && Intrinsics.f(this.j, kwbVar.j) && this.k.equals(kwbVar.k);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.h;
        return this.k.hashCode() + fbu.b(fbu.b((iHashCode4 + (num != null ? num.hashCode() : 0)) * 31, 31, this.i), 31, this.j);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Park(objectId=", this.a, ", name=", this.b, ", highlightedName=");
        rr4.B(sbW, this.c, ", shortName=", this.d, ", typeLabel=");
        rr4.B(sbW, this.e, ", locationLabel=", this.f, ", areaType=");
        h18.u(sbW, this.g, ", trailsCount=", this.h, ", guides=");
        rr4.C(sbW, this.i, ", curatedLists=", this.j, ", locationInfo=");
        sbW.append(this.k);
        sbW.append(")");
        return sbW.toString();
    }
}
