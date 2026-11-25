package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class u2v {
    public final Double a;
    public final v2v b;
    public final v2v c;
    public final v2v d;
    public final List e;
    public final List f;
    public final List g;
    public final List h;
    public final List i;
    public final List j;

    public u2v(Double d, v2v v2vVar, v2v v2vVar2, v2v v2vVar3, List list, List list2, List list3, List list4, List list5, List list6) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        list5.getClass();
        list6.getClass();
        this.a = d;
        this.b = v2vVar;
        this.c = v2vVar2;
        this.d = v2vVar3;
        this.e = list;
        this.f = list2;
        this.g = list3;
        this.h = list4;
        this.i = list5;
        this.j = list6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u2v)) {
            return false;
        }
        u2v u2vVar = (u2v) obj;
        return Intrinsics.f(this.a, u2vVar.a) && Intrinsics.f(this.b, u2vVar.b) && Intrinsics.f(this.c, u2vVar.c) && Intrinsics.f(this.d, u2vVar.d) && Intrinsics.f(this.e, u2vVar.e) && Intrinsics.f(this.f, u2vVar.f) && Intrinsics.f(this.g, u2vVar.g) && Intrinsics.f(this.h, u2vVar.h) && Intrinsics.f(this.i, u2vVar.i) && Intrinsics.f(this.j, u2vVar.j);
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        v2v v2vVar = this.b;
        int iHashCode2 = (iHashCode + (v2vVar == null ? 0 : v2vVar.hashCode())) * 31;
        v2v v2vVar2 = this.c;
        int iHashCode3 = (iHashCode2 + (v2vVar2 == null ? 0 : v2vVar2.hashCode())) * 31;
        v2v v2vVar3 = this.d;
        return this.j.hashCode() + fbu.b(fbu.b(fbu.b(fbu.b(fbu.b((iHashCode3 + (v2vVar3 != null ? v2vVar3.hashCode() : 0)) * 31, 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Filters(minRating=");
        sb.append(this.a);
        sb.append(", elevationGain=");
        sb.append(this.b);
        sb.append(", highestPoint=");
        sb.append(this.c);
        sb.append(", length=");
        sb.append(this.d);
        sb.append(", difficulty=");
        rr4.C(sb, this.e, ", activity=", this.f, ", feature=");
        rr4.C(sb, this.g, ", suitability=", this.h, ", routeType=");
        sb.append(this.i);
        sb.append(", trailTraffic=");
        sb.append(this.j);
        sb.append(")");
        return sb.toString();
    }
}
