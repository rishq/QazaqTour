package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class szc {
    public final String a;
    public final vie b;
    public final double c;
    public final rzc d;
    public final vie e;

    public szc(String str, vie vieVar, double d, rzc rzcVar, vie vieVar2) {
        rzcVar.getClass();
        this.a = str;
        this.b = vieVar;
        this.c = d;
        this.d = rzcVar;
        this.e = vieVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof szc)) {
            return false;
        }
        szc szcVar = (szc) obj;
        return this.a.equals(szcVar.a) && Intrinsics.f(this.b, szcVar.b) && Double.compare(this.c, szcVar.c) == 0 && this.d == szcVar.d && Intrinsics.f(this.e, szcVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        vie vieVar = this.b;
        int iHashCode2 = (this.d.hashCode() + jg3.a(this.c, (iHashCode + (vieVar == null ? 0 : vieVar.hashCode())) * 31, 31)) * 31;
        vie vieVar2 = this.e;
        return iHashCode2 + (vieVar2 != null ? vieVar2.hashCode() : 0);
    }

    public final String toString() {
        return "ExploreFilterItem(objectId=" + d6e.B("ObjectId(value=", this.a, ")") + ", location=" + this.b + ", popularity=" + u.h("Popularity(value=", this.c, ")") + ", type=" + this.d + ", clusterLocation=" + this.e + ")";
    }
}
