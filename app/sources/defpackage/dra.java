package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dra {
    public final long a;
    public final long b;
    public final String c;
    public final nmq d;
    public final String e;
    public final String f;
    public final smq g;
    public final Double h;
    public final boolean i;
    public final String j;
    public final String k;

    public dra(long j, long j2, String str, nmq nmqVar, String str2, String str3, smq smqVar, Double d, boolean z, String str4, String str5) {
        str.getClass();
        str2.getClass();
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = nmqVar;
        this.e = str2;
        this.f = str3;
        this.g = smqVar;
        this.h = d;
        this.i = z;
        this.j = str4;
        this.k = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dra)) {
            return false;
        }
        dra draVar = (dra) obj;
        return this.a == draVar.a && this.b == draVar.b && Intrinsics.f(this.c, draVar.c) && Intrinsics.f(this.d, draVar.d) && Intrinsics.f(this.e, draVar.e) && Intrinsics.f(this.f, draVar.f) && this.g.equals(draVar.g) && Intrinsics.f(this.h, draVar.h) && this.i == draVar.i && Intrinsics.f(this.j, draVar.j) && Intrinsics.f(this.k, draVar.k);
    }

    public final int hashCode() {
        int iA = fbu.a(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        nmq nmqVar = this.d;
        int iA2 = fbu.a((iA + (nmqVar == null ? 0 : nmqVar.hashCode())) * 31, 31, this.e);
        String str = this.f;
        int iHashCode = (this.g.hashCode() + ((iA2 + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        Double d = this.h;
        int iB = jg3.b((iHashCode + (d == null ? 0 : d.hashCode())) * 31, 31, this.i);
        String str2 = this.j;
        int iHashCode2 = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.k;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityPoiData(_rowId=", ", canonicalPoiId=");
        jg3.j(this.b, ", name=", this.c, sbP);
        sbP.append(", description=");
        sbP.append(this.d);
        sbP.append(", poiType=");
        sbP.append(this.e);
        sbP.append(", poiTypeLabel=");
        sbP.append(this.f);
        sbP.append(", coordinates=");
        sbP.append(this.g);
        sbP.append(", popularity=");
        sbP.append(this.h);
        sbP.append(", hasProfilePhoto=");
        sbP.append(this.i);
        rr4.B(sbP, ", category=", this.j, ", locationLabel=", this.k);
        sbP.append(")");
        return sbP.toString();
    }
}
