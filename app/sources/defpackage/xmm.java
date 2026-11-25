package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xmm {
    public final String a;
    public final tmm b;
    public final double c;
    public final double d;
    public final umm e;
    public final umm f;
    public final wmm g;

    public xmm(String str, tmm tmmVar, double d, double d2, umm ummVar, umm ummVar2, wmm wmmVar) {
        str.getClass();
        tmmVar.getClass();
        wmmVar.getClass();
        this.a = str;
        this.b = tmmVar;
        this.c = d;
        this.d = d2;
        this.e = ummVar;
        this.f = ummVar2;
        this.g = wmmVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xmm)) {
            return false;
        }
        xmm xmmVar = (xmm) obj;
        return Intrinsics.f(this.a, xmmVar.a) && this.b == xmmVar.b && n3l.g(this.c, xmmVar.c) && n3l.g(this.d, xmmVar.d) && this.e.equals(xmmVar.e) && this.f.equals(xmmVar.f) && this.g == xmmVar.g;
    }

    public final int hashCode() {
        return this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + jg3.a(this.d, jg3.a(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31), 31)) * 31)) * 31);
    }

    public final String toString() {
        String strA = pq4.a(this.a);
        String strK = n3l.k(this.c);
        String strK2 = n3l.k(this.d);
        StringBuilder sb = new StringBuilder("Climb(id=");
        sb.append(strA);
        sb.append(", difficulty=");
        sb.append(this.b);
        sb.append(", distanceTotal=");
        rr4.B(sb, strK, ", gainTotal=", strK2, ", start=");
        sb.append(this.e);
        sb.append(", end=");
        sb.append(this.f);
        sb.append(", type=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }
}
