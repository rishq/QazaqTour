package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vrb extends jsb {
    public final long a;
    public final String b;
    public final String c;
    public final vie d;
    public final boolean e;
    public final boolean f;
    public final urb g;
    public final String h;
    public final double i;
    public final ArrayList j;
    public final int k;
    public final String l;
    public final String m;
    public final String n;
    public final trb o;
    public final List p;

    public vrb(long j, String str, String str2, vie vieVar, boolean z, boolean z2, urb urbVar, String str3, double d, ArrayList arrayList, int i, String str4, String str5, String str6, trb trbVar, List list) {
        urbVar.getClass();
        list.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = vieVar;
        this.e = z;
        this.f = z2;
        this.g = urbVar;
        this.h = str3;
        this.i = d;
        this.j = arrayList;
        this.k = i;
        this.l = str4;
        this.m = str5;
        this.n = str6;
        this.o = trbVar;
        this.p = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vrb)) {
            return false;
        }
        vrb vrbVar = (vrb) obj;
        return q6p.b(this.a, vrbVar.a) && this.b.equals(vrbVar.b) && Intrinsics.f(this.c, vrbVar.c) && this.d.equals(vrbVar.d) && this.e == vrbVar.e && this.f == vrbVar.f && this.g == vrbVar.g && this.h.equals(vrbVar.h) && Double.compare(this.i, vrbVar.i) == 0 && this.j.equals(vrbVar.j) && this.k == vrbVar.k && this.l.equals(vrbVar.l) && Intrinsics.f(this.m, vrbVar.m) && Intrinsics.f(this.n, vrbVar.n) && Intrinsics.f(this.o, vrbVar.o) && Intrinsics.f(this.p, vrbVar.p);
    }

    public final int hashCode() {
        int iA = fbu.a(q6p.c(this.a) * 31, 31, this.b);
        String str = this.c;
        int iA2 = fbu.a(d6e.a(this.k, jwo.c(this.j, jg3.a(this.i, fbu.a((this.g.hashCode() + jg3.b(jg3.b(jwo.a(this.d, (iA + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.e), 31, this.f)) * 31, 31, this.h), 31), 31), 31), 31, this.l);
        String str2 = this.m;
        int iHashCode = (iA2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.n;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        trb trbVar = this.o;
        return this.p.hashCode() + ((iHashCode2 + (trbVar != null ? trbVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String strD = q6p.d(this.a);
        String strB = d6e.B("ObjectId(value=", this.h, ")");
        String strH = u.h("Popularity(value=", this.i, ")");
        StringBuilder sbW = rr4.w("ExploreSearchPark(remoteId=", strD, ", name=", this.b, ", shortName=");
        sbW.append(this.c);
        sbW.append(", geoLocation=");
        sbW.append(this.d);
        sbW.append(", isInteractive=");
        cy3.r(", hasApplicableTrails=", ", parkType=", sbW, this.e, this.f);
        sbW.append(this.g);
        sbW.append(", objectId=");
        sbW.append(strB);
        sbW.append(", popularity=");
        sbW.append(strH);
        sbW.append(", displayLocations=");
        sbW.append(this.j);
        sbW.append(", trailCount=");
        jwo.n(this.k, ", locationLabel=", this.l, ", cityName=", sbW);
        rr4.B(sbW, this.m, ", stateName=", this.n, ", parkDownloadInfo=");
        sbW.append(this.o);
        sbW.append(", guides=");
        sbW.append(this.p);
        sbW.append(")");
        return sbW.toString();
    }
}
