package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dz1 {
    public final long a;
    public final vie b;
    public final String c;
    public final double d;
    public final lqq e;
    public final String f;
    public final String g;

    public dz1(long j, vie vieVar, String str, double d, lqq lqqVar, String str2, String str3) {
        str.getClass();
        lqqVar.getClass();
        this.a = j;
        this.b = vieVar;
        this.c = str;
        this.d = d;
        this.e = lqqVar;
        this.f = str2;
        this.g = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dz1)) {
            return false;
        }
        dz1 dz1Var = (dz1) obj;
        return gz1.a(this.a, dz1Var.a) && this.b.equals(dz1Var.b) && Intrinsics.f(this.c, dz1Var.c) && Double.compare(this.d, dz1Var.d) == 0 && this.e == dz1Var.e && Intrinsics.f(this.f, dz1Var.f) && Intrinsics.f(this.g, dz1Var.g);
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + jg3.a(this.d, fbu.a(jwo.a(this.b, Long.hashCode(this.a) * 31, 31), 31, this.c), 31)) * 31;
        String str = this.f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String strB = gz1.b(this.a);
        StringBuilder sb = new StringBuilder("ArPoi(id=");
        sb.append(strB);
        sb.append(", location=");
        sb.append(this.b);
        sb.append(", name=");
        sb.append(this.c);
        sb.append(", popularity=");
        sb.append(this.d);
        sb.append(", type=");
        sb.append(this.e);
        sb.append(", locationLabel=");
        sb.append(this.f);
        return u.q(sb, ", typeLabel=", this.g, ")");
    }
}
