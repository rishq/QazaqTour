package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class k60 {
    public final j60 a;
    public final long b;
    public final i70 c;
    public final String d;
    public final String e;
    public final double f;
    public final long g;
    public final String h;
    public final String i;
    public final String j;

    public k60(j60 j60Var, long j, i70 i70Var, String str, String str2, double d, long j2, String str3, String str4, String str5) {
        this.a = j60Var;
        this.b = j;
        this.c = i70Var;
        this.d = str;
        this.e = str2;
        this.f = d;
        this.g = j2;
        this.h = str3;
        this.i = str4;
        this.j = str5;
    }

    public final String a() {
        return this.e;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k60)) {
            return false;
        }
        k60 k60Var = (k60) obj;
        if (!Intrinsics.f(this.a, k60Var.a) || this.b != k60Var.b || !Intrinsics.f(this.c, k60Var.c) || !Intrinsics.f(this.d, k60Var.d) || !Intrinsics.f(this.e, k60Var.e) || Double.compare(this.f, k60Var.f) != 0 || this.g != k60Var.g) {
            return false;
        }
        String str = k60Var.h;
        String str2 = this.h;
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
        return zEquals && Intrinsics.f(this.i, k60Var.i) && Intrinsics.f(this.j, k60Var.j);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + u.b(this.a.hashCode() * 31, 31, this.b)) * 31;
        String str = this.d;
        int iB = u.b(jg3.a(this.f, fbu.a((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.e), 31), 31, this.g);
        String str2 = this.h;
        int iA = fbu.a((iB + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.i);
        String str3 = this.j;
        return iA + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String strJ = d6e.j(this.b, "CanonicalId(value=", ")");
        String strB = d6e.B("MapUrl(value=", this.d, ")");
        String strB2 = d6e.B("Name(value=", this.e, ")");
        String strH = u.h("Popularity(value=", this.f, ")");
        String strJ2 = d6e.j(this.g, "RowId(value=", ")");
        String str = this.h;
        String strB3 = str == null ? "null" : d6e.B("DisplayName(value=", str, ")");
        String strB4 = d6e.B("Slug(value=", this.i, ")");
        String strB5 = d6e.B("Type(value=", this.j, ")");
        StringBuilder sb = new StringBuilder("Area(aspectCounts=");
        sb.append(this.a);
        sb.append(", canonicalId=");
        sb.append(strJ);
        sb.append(", location=");
        sb.append(this.c);
        sb.append(", mapUrl=");
        sb.append(strB);
        sb.append(", name=");
        rr4.B(sb, strB2, ", popularity=", strH, ", rowId=");
        rr4.B(sb, strJ2, ", displayName=", strB3, ", slug=");
        return rr4.r(sb, strB4, ", type=", strB5, ")");
    }

    public /* synthetic */ k60(j60 j60Var, long j, i70 i70Var, String str) {
        this(j60Var, j, i70Var, null, str, 0.0d, 0L, null, "", "park");
    }
}
