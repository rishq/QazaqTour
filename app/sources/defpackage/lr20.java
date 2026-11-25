package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class lr20 {
    public static final kr20 Companion = new kr20();
    public static final xvh[] q = {null, null, null, null, null, null, null, null, null, null, null, null, null, myh.a(f2i.PUBLICATION, new wx10(11)), null, null};
    public final long a;
    public final long b;
    public final long c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final int j;
    public final double k;
    public final double l;
    public final Double m;
    public final g50 n;
    public final Boolean o;
    public final boolean p;

    public /* synthetic */ lr20(int i, long j, long j2, long j3, String str, String str2, String str3, String str4, String str5, String str6, int i2, double d, double d2, Double d3, g50 g50Var, Boolean bool, boolean z) {
        if (65535 != (i & 65535)) {
            waj.j0(i, 65535, jr20.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = str5;
        this.i = str6;
        this.j = i2;
        this.k = d;
        this.l = d2;
        this.m = d3;
        this.n = g50Var;
        this.o = bool;
        this.p = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lr20)) {
            return false;
        }
        lr20 lr20Var = (lr20) obj;
        return this.a == lr20Var.a && this.b == lr20Var.b && this.c == lr20Var.c && Intrinsics.f(this.d, lr20Var.d) && Intrinsics.f(this.e, lr20Var.e) && Intrinsics.f(this.f, lr20Var.f) && Intrinsics.f(this.g, lr20Var.g) && Intrinsics.f(this.h, lr20Var.h) && Intrinsics.f(this.i, lr20Var.i) && this.j == lr20Var.j && Double.compare(this.k, lr20Var.k) == 0 && Double.compare(this.l, lr20Var.l) == 0 && Intrinsics.f(this.m, lr20Var.m) && this.n == lr20Var.n && Intrinsics.f(this.o, lr20Var.o) && this.p == lr20Var.p;
    }

    public final int hashCode() {
        int iA = fbu.a(u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.i;
        int iA2 = jg3.a(this.l, jg3.a(this.k, d6e.a(this.j, (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, 31), 31), 31);
        Double d = this.m;
        int iHashCode5 = (iA2 + (d == null ? 0 : d.hashCode())) * 31;
        g50 g50Var = this.n;
        int iHashCode6 = (iHashCode5 + (g50Var == null ? 0 : g50Var.hashCode())) * 31;
        Boolean bool = this.o;
        return Boolean.hashCode(this.p) + ((iHashCode6 + (bool != null ? bool.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "WaypointDraft(localId=", ", canonicalId=");
        sbP.append(this.b);
        u.B(this.c, ", mapLocalId=", ", name=", sbP);
        rr4.B(sbP, this.d, ", nameLocale=", this.e, ", nameOriginal=");
        rr4.B(sbP, this.f, ", description=", this.g, ", descriptionLocale=");
        rr4.B(sbP, this.h, ", descriptionOriginal=", this.i, ", order=");
        sbP.append(this.j);
        sbP.append(", latitude=");
        sbP.append(this.k);
        jg3.o(sbP, ", longitude=", this.l, ", altitudeHAE=");
        sbP.append(this.m);
        sbP.append(", waypointCategory=");
        sbP.append(this.n);
        sbP.append(", isPublic=");
        sbP.append(this.o);
        sbP.append(", isGlobal=");
        sbP.append(this.p);
        sbP.append(")");
        return sbP.toString();
    }

    public lr20(long j, long j2, long j3, String str, String str2, String str3, String str4, String str5, String str6, int i, double d, double d2, Double d3, g50 g50Var, Boolean bool, boolean z) {
        str.getClass();
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = str5;
        this.i = str6;
        this.j = i;
        this.k = d;
        this.l = d2;
        this.m = d3;
        this.n = g50Var;
        this.o = bool;
        this.p = z;
    }
}
