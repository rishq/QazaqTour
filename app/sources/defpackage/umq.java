package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class umq {
    public final long a;
    public final vie b;
    public final String c;
    public final lqq d;
    public final boolean e;
    public final double f;
    public final boolean g;

    public umq(double d, long j, vie vieVar, lqq lqqVar, String str, boolean z, boolean z2) {
        vieVar.getClass();
        str.getClass();
        lqqVar.getClass();
        this.a = j;
        this.b = vieVar;
        this.c = str;
        this.d = lqqVar;
        this.e = z;
        this.f = d;
        this.g = z2;
    }

    public static umq a(umq umqVar, boolean z) {
        long j = umqVar.a;
        vie vieVar = umqVar.b;
        String str = umqVar.c;
        lqq lqqVar = umqVar.d;
        boolean z2 = umqVar.e;
        double d = umqVar.f;
        vieVar.getClass();
        str.getClass();
        lqqVar.getClass();
        return new umq(d, j, vieVar, lqqVar, str, z2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof umq)) {
            return false;
        }
        umq umqVar = (umq) obj;
        return ulq.b(this.a, umqVar.a) && Intrinsics.f(this.b, umqVar.b) && Intrinsics.f(this.c, umqVar.c) && this.d == umqVar.d && this.e == umqVar.e && Double.compare(this.f, umqVar.f) == 0 && this.g == umqVar.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + jg3.a(this.f, jg3.b((this.d.hashCode() + fbu.a(jwo.a(this.b, Long.hashCode(this.a) * 31, 31), 31, this.c)) * 31, 31, this.e), 31);
    }

    public final String toString() {
        String strC = ulq.c(this.a);
        StringBuilder sb = new StringBuilder("PoiMarkerModel(id=");
        sb.append(strC);
        sb.append(", location=");
        sb.append(this.b);
        sb.append(", name=");
        sb.append(this.c);
        sb.append(", type=");
        sb.append(this.d);
        sb.append(", hasProfilePhoto=");
        sb.append(this.e);
        sb.append(", popularity=");
        sb.append(this.f);
        return coi.m(sb, ", isSelected=", this.g, ")");
    }

    public /* synthetic */ umq(long j, vie vieVar, String str, lqq lqqVar, boolean z, double d, boolean z2, int i) {
        this(d, j, vieVar, lqqVar, str, z, z2);
    }
}
