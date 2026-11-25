package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ilq {
    public final long a;
    public final String b;
    public final mmq c;
    public final lqq d;
    public final String e;
    public final String f;
    public final vie g;
    public final lpq h;
    public final boolean i;
    public final mpq j;
    public final ylq k;
    public final List l;
    public final List m;

    public ilq(long j, String str, mmq mmqVar, lqq lqqVar, String str2, String str3, vie vieVar, lpq lpqVar, boolean z, mpq mpqVar, ylq ylqVar, List list, List list2) {
        str.getClass();
        lqqVar.getClass();
        list.getClass();
        list2.getClass();
        this.a = j;
        this.b = str;
        this.c = mmqVar;
        this.d = lqqVar;
        this.e = str2;
        this.f = str3;
        this.g = vieVar;
        this.h = lpqVar;
        this.i = z;
        this.j = mpqVar;
        this.k = ylqVar;
        this.l = list;
        this.m = list2;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0044  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj instanceof ilq) {
                ilq ilqVar = (ilq) obj;
                if (ulq.b(this.a, ilqVar.a) && Intrinsics.f(this.b, ilqVar.b) && Intrinsics.f(this.c, ilqVar.c) && this.d == ilqVar.d) {
                    String str = ilqVar.e;
                    String str2 = this.e;
                    if (str2 == null) {
                        if (str == null) {
                            zEquals = true;
                        } else {
                            zEquals = false;
                        }
                    } else if (str == null) {
                        zEquals = false;
                    } else {
                        zEquals = str2.equals(str);
                    }
                    if (zEquals && Intrinsics.f(this.f, ilqVar.f) && this.g.equals(ilqVar.g) && Intrinsics.f(this.h, ilqVar.h) && this.i == ilqVar.i && Intrinsics.f(this.j, ilqVar.j) && this.k == ilqVar.k && Intrinsics.f(this.l, ilqVar.l) && Intrinsics.f(this.m, ilqVar.m)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iA = fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
        mmq mmqVar = this.c;
        int iHashCode = (this.d.hashCode() + ((iA + (mmqVar == null ? 0 : mmqVar.hashCode())) * 31)) * 31;
        String str = this.e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iA2 = jwo.a(this.g, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        lpq lpqVar = this.h;
        int iB = jg3.b((iA2 + (lpqVar == null ? 0 : Double.hashCode(lpqVar.a))) * 31, 31, this.i);
        mpq mpqVar = this.j;
        int iHashCode3 = (iB + (mpqVar == null ? 0 : mpqVar.hashCode())) * 31;
        ylq ylqVar = this.k;
        return this.m.hashCode() + fbu.b((iHashCode3 + (ylqVar != null ? ylqVar.hashCode() : 0)) * 31, 31, this.l);
    }

    public final String toString() {
        String strC = ulq.c(this.a);
        String strB = d6e.B("PoiName(value=", this.b, ")");
        String str = this.e;
        String strB2 = str == null ? "null" : d6e.B("PoiTypeLabel(value=", str, ")");
        StringBuilder sbW = rr4.w("Poi(id=", strC, ", name=", strB, ", description=");
        sbW.append(this.c);
        sbW.append(", poiType=");
        sbW.append(this.d);
        sbW.append(", poiTypeLabel=");
        rr4.B(sbW, strB2, ", poiLocationLabel=", this.f, ", coordinates=");
        sbW.append(this.g);
        sbW.append(", popularity=");
        sbW.append(this.h);
        sbW.append(", hasProfilePhoto=");
        sbW.append(this.i);
        sbW.append(", profilePhoto=");
        sbW.append(this.j);
        sbW.append(", category=");
        sbW.append(this.k);
        sbW.append(", trailsNearby=");
        sbW.append(this.l);
        sbW.append(", relatedReviews=");
        return u.l(")", sbW, this.m);
    }
}
