package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oz00 {
    public final y60 a;
    public final String b;
    public final String c;
    public final String d;
    public final double e;
    public final Integer f;
    public final String g;
    public final double h;
    public final String i;
    public final Integer j;
    public final List k;
    public final String l;
    public final String m;
    public final vie n;

    public oz00(y60 y60Var, String str, String str2, String str3, double d, Integer num, String str4, double d2, String str5, Integer num2, List list, String str6, String str7, vie vieVar) {
        list.getClass();
        this.a = y60Var;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = d;
        this.f = num;
        this.g = str4;
        this.h = d2;
        this.i = str5;
        this.j = num2;
        this.k = list;
        this.l = str6;
        this.m = str7;
        this.n = vieVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oz00)) {
            return false;
        }
        oz00 oz00Var = (oz00) obj;
        return this.a.equals(oz00Var.a) && this.b.equals(oz00Var.b) && this.c.equals(oz00Var.c) && this.d.equals(oz00Var.d) && Double.compare(this.e, oz00Var.e) == 0 && Intrinsics.f(this.f, oz00Var.f) && this.g.equals(oz00Var.g) && n3l.g(this.h, oz00Var.h) && this.i.equals(oz00Var.i) && Intrinsics.f(this.j, oz00Var.j) && Intrinsics.f(this.k, oz00Var.k) && Intrinsics.f(this.l, oz00Var.l) && Intrinsics.f(this.m, oz00Var.m) && Intrinsics.f(this.n, oz00Var.n);
    }

    public final int hashCode() {
        int iA = jg3.a(this.e, fbu.a(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31);
        Integer num = this.f;
        int iA2 = fbu.a(jg3.a(this.h, fbu.a((iA + (num == null ? 0 : num.hashCode())) * 31, 31, this.g), 31), 31, this.i);
        Integer num2 = this.j;
        int iB = fbu.b((iA2 + (num2 == null ? 0 : num2.hashCode())) * 31, 31, this.k);
        String str = this.l;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.m;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        vie vieVar = this.n;
        return iHashCode2 + (vieVar != null ? vieVar.hashCode() : 0);
    }

    public final String toString() {
        String strK = n3l.k(this.h);
        StringBuilder sb = new StringBuilder("Trail(identity=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", url=");
        rr4.B(sb, this.c, ", location=", this.d, ", rating=");
        sb.append(this.e);
        sb.append(", difficultyRating=");
        sb.append(this.f);
        rr4.B(sb, ", routeType=", this.g, ", length=", strK);
        sb.append(", elevationGain=");
        sb.append(this.i);
        sb.append(", durationMinutes=");
        sb.append(this.j);
        sb.append(", features=");
        sb.append(this.k);
        sb.append(", profilePhotoUrl=");
        sb.append(this.l);
        sb.append(", curatedDescription=");
        sb.append(this.m);
        sb.append(", trailheadLocation=");
        sb.append(this.n);
        sb.append(")");
        return sb.toString();
    }
}
